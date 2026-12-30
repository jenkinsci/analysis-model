package edu.hm.hafner.analysis.parser;

import static edu.hm.hafner.analysis.assertions.Assertions.assertThat;
import static edu.hm.hafner.analysis.assertions.Assertions.assertThatThrownBy;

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
 * Tests the class {@link PsalmParser}.
 *
 * @author Akash Manna
 */
class PsalmParserTest extends AbstractParserTest {
    PsalmParserTest() {
        super("psalm-report.json");
    }

    @Override
    protected void assertThatIssuesArePresent(final Report report, final SoftAssertions softly) {
        softly.assertThat(report).hasSize(3);

        softly.assertThat(report.get(0))
                .hasFileName("src/NotificationSender.php")
                .hasLineStart(10)
                .hasLineEnd(12)
                .hasColumnStart(13)
                .hasColumnEnd(13)
                .hasType("PossiblyNullArgument")
                .hasMessage("Argument 1 of App\\Mailer::send cannot be null, possibly null value provided")
                .hasSeverity(Severity.ERROR)
                .hasCategory(DEFAULT_CATEGORY);

        softly.assertThat(report.get(1))
                .hasFileName("src/Tokens.php")
                .hasLineStart(9)
                .hasLineEnd(9)
                .hasColumnStart(9)
                .hasColumnEnd(10)
                .hasType("UnusedVariable")
                .hasMessage("$t is never referenced or the value is not used")
                .hasSeverity(Severity.ERROR);

        softly.assertThat(report.get(2))
                .hasFileName("src/UserService.php")
                .hasLineStart(9)
                .hasLineEnd(9)
                .hasColumnStart(22)
                .hasColumnEnd(31)
                .hasType("UndefinedMethod")
                .hasMessage("Method App\\UserRepository::findByUuid does not exist")
                .hasSeverity(Severity.ERROR);
    }

    @Override
    protected IssueParser createParser() {
        return new PsalmParser();
    }

    @Test
    void accepts() {
        var parser = new PsalmParser();

        assertThat(parser.accepts(new FileReaderFactory(FileSystems.getDefault().getPath("psalm-report.json"))))
                .isTrue();
        assertThat(parser.accepts(new FileReaderFactory(FileSystems.getDefault().getPath("psalm-report.xml"))))
                .isFalse();
    }

    @Test
    void brokenInput() {
        assertThatThrownBy(() -> parse("eclipse.txt")).isInstanceOf(ParsingException.class);
    }

    @Test
    void emptyInput() {
        var report = parseStringContent("{}");

        assertThat(report).isEmpty();
    }

    @Test
    void shouldReadTopLevelArrayOfPsalmJsonReport() {
        var report = parseStringContent("""
                [
                    {
                        "link": "https://psalm.dev/021",
                        "severity": "error",
                        "line_from": 3,
                        "line_to": 3,
                        "type": "UndefinedFunction",
                        "message": "Function foo does not exist",
                        "file_name": "src/a.php",
                        "file_path": "/work/src/a.php",
                        "snippet": "foo();",
                        "selected_text": "foo()",
                        "from": 28,
                        "to": 33,
                        "snippet_from": 28,
                        "snippet_to": 34,
                        "column_from": 1,
                        "column_to": 6,
                        "error_level": -1,
                        "shortcode": 21
                    }
                ]
                """);

        assertThat(report).hasSize(1);
        assertThat(report.get(0))
                .hasFileName("src/a.php")
                .hasType("UndefinedFunction")
                .hasMessage("Function foo does not exist")
                .hasSeverity(Severity.ERROR)
                .hasLineStart(3)
                .hasLineEnd(3)
                .hasColumnStart(1)
                .hasColumnEnd(5);
    }

    @Test
    void shouldMapInfoSeverityToLowWarning() {
        var report = parseStringContent("""
                [
                    {
                        "link": "https://psalm.dev/077",
                        "severity": "info",
                        "line_from": 9,
                        "line_to": 9,
                        "type": "UnusedVariable",
                        "message": "$t is never referenced or the value is not used",
                        "file_name": "src/Tokens.php",
                        "file_path": "src/Tokens.php",
                        "snippet": "        $t = bin2hex(random_bytes(8));",
                        "selected_text": "$t",
                        "from": 95,
                        "to": 97,
                        "snippet_from": 87,
                        "snippet_to": 125,
                        "column_from": 9,
                        "column_to": 11,
                        "shortcode": 77,
                        "error_level": -2,
                        "taint_trace": null,
                        "other_references": null,
                        "is_security": false,
                        "cwe_ids": []
                    }
                ]
                """);

        assertThat(report).hasSize(1);
        assertThat(report.get(0)).hasType("UnusedVariable").hasSeverity(Severity.WARNING_LOW);
    }

    @Test
    void shouldClampEmptySelectionToStartColumn() {
        var report = parseStringContent("""
                [
                    {
                        "severity": "error",
                        "line_from": 5,
                        "line_to": 5,
                        "type": "UndefinedConstant",
                        "message": "Empty selection",
                        "file_name": "src/Empty.php",
                        "column_from": 7,
                        "column_to": 7
                    }
                ]
                """);

        assertThat(report).hasSize(1);
        assertThat(report.get(0))
                .hasLineStart(5)
                .hasLineEnd(5)
                .hasColumnStart(7)
                .hasColumnEnd(7);
    }

    @Test
    void shouldKeepMultiLineEndColumnAtLeastOne() {
        var report = parseStringContent("""
                [
                    {
                        "severity": "error",
                        "line_from": 10,
                        "line_to": 12,
                        "type": "InvalidReturnStatement",
                        "message": "Selection ends at a newline",
                        "file_name": "src/MultiLine.php",
                        "column_from": 13,
                        "column_to": 1
                    }
                ]
                """);

        assertThat(report).hasSize(1);
        assertThat(report.get(0))
                .hasLineStart(10)
                .hasLineEnd(12)
                .hasColumnStart(13)
                .hasColumnEnd(1);
    }

    @Test
    void shouldAcceptEmptyTopLevelArray() {
        assertThat(parseStringContent("[]")).isEmpty();
    }

    @Test
    void shouldHandleIssuesNestedByFiles() {
        var report = parseStringContent("""
                {
                    "files": {
                        "src/Fallback.php": {
                            "issues": [
                                {
                                    "severity": "warning",
                                    "line_from": 7,
                                    "line_to": 9,
                                    "column_from": 3,
                                    "column_to": 11,
                                    "type": "MixedAssignment",
                                    "message": "Cannot infer assignment type"
                                }
                            ]
                        }
                    }
                }
                """);

        assertThat(report).hasSize(1);
        assertThat(report.get(0))
                .hasFileName("src/Fallback.php")
                .hasType("MixedAssignment")
                .hasSeverity(Severity.WARNING_NORMAL)
                .hasLineStart(7)
                .hasLineEnd(9)
                .hasColumnStart(3)
                .hasColumnEnd(10);
    }

    @Test
    void shouldHandleMissingFields() {
        var report = parseStringContent("""
                {
                    "issues": [
                        {
                            "severity": "warning"
                        }
                    ]
                }
                """);

        assertThat(report).hasSize(1);
        assertThat(report.get(0))
                .hasType("-")
                .hasMessage("-")
                .hasSeverity(Severity.WARNING_NORMAL)
                .hasFileName("-")
                .hasLineStart(0)
                .hasLineEnd(0)
                .hasColumnStart(0)
                .hasColumnEnd(0)
                .hasCategory(DEFAULT_CATEGORY);
    }

    @Test
    void shouldSkipNonObjectEntries() {
        var report = parseStringContent("""
                {
                    "issues": [
                        1,
                        "invalid",
                        {
                            "severity": "error",
                            "type": "InvalidScalarArgument",
                            "message": "Expected int but got string",
                            "file_name": "src/Parser.php"
                        }
                    ]
                }
                """);

        assertThat(report).hasSize(1);
        assertThat(report.get(0))
                .hasType("InvalidScalarArgument")
                .hasMessage("Expected int but got string")
                .hasFileName("src/Parser.php")
                .hasSeverity(Severity.ERROR);
    }

    @Test
    void shouldSkipNonObjectFileEntries() {
        var report = parseStringContent("""
                {
                    "files": {
                        "src/ignored.php": "invalid-entry",
                        "src/Valid.php": {
                            "issues": [
                                {
                                    "severity": "warning",
                                    "type": "PossiblyFalseReference",
                                    "message": "Value can be false",
                                    "line_from": 4,
                                    "column_from": 8
                                }
                            ]
                        }
                    }
                }
                """);

        assertThat(report).hasSize(1);
        assertThat(report.get(0))
                .hasFileName("src/Valid.php")
                .hasType("PossiblyFalseReference")
                .hasMessage("Value can be false")
                .hasSeverity(Severity.WARNING_NORMAL)
                .hasLineStart(4)
                .hasColumnStart(8);
    }

    @Test
    void shouldProvideDescriptorMetadata() {
        var descriptor = new ParserRegistry().get("psalm");

        assertThat(descriptor.getPattern()).isEqualTo("**/psalm-report.json");
        assertThat(descriptor.getHelp()).contains("psalm --output-format=json");
        assertThat(descriptor.getHelp()).contains("github.com/vimeo/psalm");
        assertThat(descriptor.getUrl()).isEqualTo("https://psalm.dev/");
        assertThat(descriptor.hasHelp()).isTrue();
        assertThat(descriptor.hasUrl()).isTrue();
    }
}
