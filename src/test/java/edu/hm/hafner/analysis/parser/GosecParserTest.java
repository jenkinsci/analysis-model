package edu.hm.hafner.analysis.parser;

import static edu.hm.hafner.analysis.assertions.Assertions.*;

import edu.hm.hafner.analysis.FileReaderFactory;
import edu.hm.hafner.analysis.IssueParser;
import edu.hm.hafner.analysis.ParsingException;
import edu.hm.hafner.analysis.Report;
import edu.hm.hafner.analysis.Severity;
import edu.hm.hafner.analysis.assertions.SoftAssertions;
import edu.hm.hafner.analysis.registry.AbstractParserTest;
import edu.hm.hafner.analysis.registry.ParserRegistry;
import java.nio.file.FileSystems;
import org.junit.jupiter.api.Test;

/**
 * Tests the class {@link GosecParser}.
 *
 * @author Akash Manna
 */
class GosecParserTest extends AbstractParserTest {
    GosecParserTest() {
        super("gosec-report.json");
    }

    @Override
    protected void assertThatIssuesArePresent(final Report report, final SoftAssertions softly) {
        assertThat(report).hasSize(3);

        softly.assertThat(report.get(0))
                .hasFileName("cmd/server/main.go")
                .hasLineStart(42)
                .hasLineEnd(42)
                .hasColumnStart(13)
                .hasColumnEnd(13)
                .hasType("G304")
                .hasMessage("Potential file inclusion via variable")
                .hasSeverity(Severity.WARNING_HIGH);

        softly.assertThat(report.get(0).getDescription())
                .contains("CWE-22")
                .contains("https://cwe.mitre.org/data/definitions/22.html")
                .contains("os.Open(path)");

        softly.assertThat(report.get(1))
                .hasFileName("internal/db/query.go")
                .hasLineStart(15)
                .hasLineEnd(15)
                .hasColumnStart(10)
                .hasColumnEnd(10)
                .hasType("G201")
                .hasMessage("SQL string formatting detected")
                .hasSeverity(Severity.WARNING_NORMAL);

        softly.assertThat(report.get(2))
                .hasFileName("pkg/http/client.go")
                .hasLineStart(9)
                .hasLineEnd(9)
                .hasColumnStart(0)
                .hasColumnEnd(0)
                .hasType("-")
                .hasMessage("TLS MinVersion too low")
                .hasSeverity(Severity.WARNING_HIGH);
    }

    @Override
    protected IssueParser createParser() {
        return new GosecParser();
    }

    @Test
    void accepts() {
        var parser = new GosecParser();
        assertThat(parser.accepts(new FileReaderFactory(FileSystems.getDefault().getPath("gosec-report.json"))))
                .isTrue();
        assertThat(parser.accepts(new FileReaderFactory(FileSystems.getDefault().getPath("foo.txt"))))
                .isFalse();
    }

    @Test
    void brokenInput() {
        assertThatThrownBy(() -> parse("eclipse.txt")).isInstanceOf(ParsingException.class);
    }

    @Test
    void emptyInput() {
        var report = parse("issues-no-issues.json");

        assertThat(report).isEmpty();
    }

    @Test
    void shouldHandleMissingFields() {
        var report = parseStringContent("""
                {
                  "Issues": [
                    {
                      "details": "fallback handling"
                    }
                  ]
                }
                """);

        assertThat(report).hasSize(1);
        assertThat(report.get(0))
                .hasType("-")
                .hasSeverity(Severity.WARNING_NORMAL)
                .hasMessage("fallback handling")
                .hasFileName("-")
                .hasLineStart(0)
                .hasLineEnd(0)
                .hasColumnStart(0)
                .hasColumnEnd(0)
                .hasDescription("");
    }

    @Test
    void shouldParseSingleIssueObject() {
        var report = parseStringContent("""
                {
                  "rule_id": "G101",
                  "details": "single issue object",
                  "severity": "LOW",
                  "file": "main.go",
                  "line": 8,
                  "column": 3
                }
                """);

        assertThat(report).hasSize(1);
        assertThat(report.get(0))
                .hasFileName("main.go")
                .hasType("G101")
                .hasSeverity(Severity.WARNING_LOW)
                .hasMessage("single issue object")
                .hasLineStart(8)
                .hasLineEnd(8)
                .hasColumnStart(3)
                .hasColumnEnd(3);
    }

    @Test
    void shouldParseLineRangeOfMultiLineFinding() {
        var report = parseStringContent("""
                {
                  "Issues": [
                    {
                      "rule_id": "G201",
                      "details": "SQL string formatting",
                      "file": "db.go",
                      "line": "36-39",
                      "column": "5"
                    }
                  ]
                }
                """);

        assertThat(report).hasSize(1);
        assertThat(report.get(0))
                .hasFileName("db.go")
                .hasLineStart(36)
                .hasLineEnd(39)
                .hasColumnStart(5)
                .hasColumnEnd(5);
    }

    @Test
    void shouldFallBackToSingleLineForMalformedRange() {
        var report = parseStringContent("""
                [
                  {"details": "reversed", "file": "a.go", "line": "39-36"},
                  {"details": "open end", "file": "b.go", "line": "12-"},
                  {"details": "garbage", "file": "c.go", "line": "x-y"}
                ]
                """);

        assertThat(report).hasSize(3);
        assertThat(report.get(0)).hasLineStart(39).hasLineEnd(39);
        assertThat(report.get(1)).hasLineStart(12).hasLineEnd(12);
        assertThat(report.get(2)).hasLineStart(0).hasLineEnd(0);
    }

    @Test
    void shouldParseRootArray() {
        var report = parseStringContent("""
                [
                  {
                    "rule_id": "G401",
                    "details": "weak crypto primitive",
                    "severity": "HIGH",
                    "file": "crypto.go",
                    "line": 11,
                    "column": 5
                  }
                ]
                """);

        assertThat(report).hasSize(1);
        assertThat(report.get(0))
                .hasFileName("crypto.go")
                .hasType("G401")
                .hasSeverity(Severity.WARNING_HIGH)
                .hasMessage("weak crypto primitive")
                .hasLineStart(11)
                .hasColumnStart(5);
    }

    @Test
    void shouldIgnoreNonIssueRootObject() {
        var report = parseStringContent("""
                {
                  "Stats": {
                    "found": 0
                  }
                }
                """);

        assertThat(report).isEmpty();
    }

    @Test
    void shouldIgnoreNullIssueEntries() {
        var report = parseStringContent("""
                {
                  "Issues": [
                    null,
                    {
                      "rule_id": "G303",
                      "details": "insecure tempfile",
                      "file": "tmp.go",
                      "line": 5
                    }
                  ]
                }
                """);

        assertThat(report).hasSize(1);
        assertThat(report.get(0))
                .hasType("G303")
                .hasMessage("insecure tempfile")
                .hasFileName("tmp.go")
                .hasLineStart(5);
    }

    @Test
    void shouldDetectIssueByFileOnly() {
        var report = parseStringContent("""
                {
                  "file": "only-file.go"
                }
                """);

        assertThat(report).hasSize(1);
        assertThat(report.get(0))
                .hasFileName("only-file.go")
                .hasType("-")
                .hasMessage("Security issue detected")
                .hasSeverity(Severity.WARNING_NORMAL)
                .hasDescription("");
    }

    @Test
    void shouldDetectIssueByDetailsOnly() {
        var report = parseStringContent("""
                {
                  "details": "details-only payload"
                }
                """);

        assertThat(report).hasSize(1);
        assertThat(report.get(0))
                .hasFileName("-")
                .hasType("-")
                .hasMessage("details-only payload")
                .hasSeverity(Severity.WARNING_NORMAL)
                .hasDescription("");
    }

    @Test
    void shouldHandleCweAndCodeEdgeCases() {
        var report = parseStringContent("""
                [
                  {
                    "details": "blank cwe payload",
                    "cwe": {
                    }
                  },
                  {
                    "details": "code only payload",
                    "code": "token := readSecret()"
                  },
                  {
                    "details": "url only payload",
                    "cwe": {
                      "url": "https://cwe.mitre.org/data/definitions/79.html"
                    }
                  },
                  {
                    "details": "id only payload",
                    "cwe": {
                      "id": "79"
                    }
                  }
                ]
                """);

        assertThat(report).hasSize(4);
        assertThat(report.get(0)).hasDescription("");
        assertThat(report.get(1)).hasDescription("token := readSecret()");
        assertThat(report.get(2)).hasDescription("https://cwe.mitre.org/data/definitions/79.html");
        assertThat(report.get(3)).hasDescription("CWE-79");
    }

    @Test
    void shouldProvideDescriptorMetadata() {
        var descriptor = new ParserRegistry().get("gosec");

        assertThat(descriptor.getPattern()).isEqualTo("**/gosec-report.json");
        assertThat(descriptor.getHelp()).contains("gosec -fmt=json -out=gosec-report.json");
        assertThat(descriptor.getUrl()).isEqualTo("https://github.com/securego/gosec");
        assertThat(descriptor.hasHelp()).isTrue();
        assertThat(descriptor.hasUrl()).isTrue();
    }
}
