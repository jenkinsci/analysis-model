package edu.hm.hafner.analysis.parser;

import static edu.hm.hafner.analysis.assertions.Assertions.*;

import edu.hm.hafner.analysis.IssueParser;
import edu.hm.hafner.analysis.ParsingException;
import edu.hm.hafner.analysis.Report;
import edu.hm.hafner.analysis.Severity;
import edu.hm.hafner.analysis.assertions.SoftAssertions;
import edu.hm.hafner.analysis.registry.AbstractParserTest;
import org.junit.jupiter.api.Test;

/**
 * Tests the class {@link BiomeParser}.
 *
 * @author Mayank
 */
class BiomeParserTest extends AbstractParserTest {
    BiomeParserTest() {
        super("biome.json");
    }

    @Override
    protected void assertThatIssuesArePresent(final Report report, final SoftAssertions softly) {
        softly.assertThat(report).hasSize(14);
        assertThatReportHasSeverities(report, 8, 0, 5, 1);

        softly.assertThat(report.get(0))
                .hasFileName("src/util.ts")
                .hasLineStart(2)
                .hasColumnStart(3)
                .hasLineEnd(2)
                .hasColumnEnd(5)
                .hasType("lint/style/useConst")
                .hasCategory("style")
                .hasMessage("This let declares a variable that is only assigned once.")
                .hasSeverity(Severity.WARNING_LOW);
        softly.assertThat(report.get(1))
                .hasFileName("src/multi.js")
                .hasLineStart(1)
                .hasColumnStart(18)
                .hasLineEnd(3)
                .hasColumnEnd(1)
                .hasType("lint/complexity/useArrowFunction")
                .hasCategory("complexity")
                .hasMessage("This function expression can be turned into an arrow function.")
                .hasSeverity(Severity.WARNING_NORMAL);
        softly.assertThat(report.get(7))
                .hasFileName("src/broken.js")
                .hasLineStart(2)
                .hasColumnStart(1)
                .hasLineEnd(2)
                .hasColumnEnd(1)
                .hasType("parse")
                .hasCategory("parse")
                .hasMessage("expected `)` but instead the file ends")
                .hasSeverity(Severity.ERROR);
        softly.assertThat(report.get(8))
                .hasFileName("src/broken.js")
                .hasLineStart(0)
                .hasColumnStart(0)
                .hasLineEnd(0)
                .hasColumnEnd(0)
                .hasType("format")
                .hasCategory("format")
                .hasMessage("Code formatting aborted due to parsing errors. "
                        + "To format code with errors, enable the 'formatter.formatWithErrors' option.")
                .hasSeverity(Severity.ERROR);
        softly.assertThat(report.get(12))
                .hasFileName("src/sample.js")
                .hasLineStart(3)
                .hasColumnStart(3)
                .hasLineEnd(3)
                .hasColumnEnd(11)
                .hasType("lint/suspicious/noDebugger")
                .hasCategory("suspicious")
                .hasMessage("This is an unexpected use of the debugger statement.")
                .hasSeverity(Severity.ERROR);
    }

    @Override
    protected IssueParser createParser() {
        return new BiomeParser();
    }

    @Test
    void shouldMapAllSeverities() {
        var report = parseStringContent("""
                {
                  "diagnostics": [
                    {"severity": "fatal", "category": "internalError/fs", "message": "fatal"},
                    {"severity": "error", "category": "lint/style/noVar", "message": "error"},
                    {"severity": "warning", "category": "lint/style/noVar", "message": "warning"},
                    {"severity": "info", "category": "lint/style/noVar", "message": "info"},
                    {"severity": "information", "category": "lint/style/noVar", "message": "information"},
                    {"severity": "hint", "category": "lint/style/noVar", "message": "hint"},
                    {"severity": "unknown", "category": "lint/style/noVar", "message": "unknown"}
                  ]
                }
                """);

        assertThat(report).hasSize(7);
        assertThat(report.get(0))
                .hasSeverity(Severity.ERROR)
                .hasType("internalError/fs")
                .hasCategory("fs");
        assertThat(report.get(1)).hasSeverity(Severity.ERROR);
        assertThat(report.get(2)).hasSeverity(Severity.WARNING_NORMAL);
        assertThat(report.get(3)).hasSeverity(Severity.WARNING_LOW);
        assertThat(report.get(4)).hasSeverity(Severity.WARNING_LOW);
        assertThat(report.get(5)).hasSeverity(Severity.WARNING_LOW);
        assertThat(report.get(6)).hasSeverity(Severity.WARNING_NORMAL);
    }

    @Test
    void shouldReadDiagnosticWithoutLocation() {
        var report = parseStringContent("""
                {
                  "summary": {"errors": 1, "warnings": 0, "infos": 0},
                  "diagnostics": [
                    {"severity": "error", "message": "No files were processed.", "category": "noFilesWereProcessed"}
                  ],
                  "command": "lint"
                }
                """);

        assertThat(report).hasSize(1);
        assertThat(report.get(0))
                .hasFileName("-")
                .hasLineStart(0)
                .hasType("noFilesWereProcessed")
                .hasCategory("noFilesWereProcessed")
                .hasMessage("No files were processed.");
    }

    @Test
    void shouldReadReportWithoutDiagnostics() {
        assertThat(parseStringContent("""
                {"summary": {"errors": 0, "warnings": 0, "infos": 0}, "diagnostics": [], "command": "lint"}
                """)).isEmpty();
        assertThat(parseStringContent("{\"command\": \"lint\"}")).isEmpty();
    }

    @Test
    void brokenInput() {
        assertThatThrownBy(() -> parse("eclipse.txt")).isInstanceOf(ParsingException.class);
    }
}
