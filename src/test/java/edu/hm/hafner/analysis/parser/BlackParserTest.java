package edu.hm.hafner.analysis.parser;

import static edu.hm.hafner.analysis.assertions.Assertions.*;

import edu.hm.hafner.analysis.IssueParser;
import edu.hm.hafner.analysis.Report;
import edu.hm.hafner.analysis.Severity;
import edu.hm.hafner.analysis.assertions.SoftAssertions;
import edu.hm.hafner.analysis.registry.AbstractParserTest;
import edu.hm.hafner.analysis.registry.ParserRegistry;
import org.junit.jupiter.api.Test;

/**
 * Tests the class {@link BlackParser}.
 *
 * @author Akash Manna
 */
class BlackParserTest extends AbstractParserTest {
    BlackParserTest() {
        super("black-report.txt");
    }

    @Override
    protected void assertThatIssuesArePresent(final Report report, final SoftAssertions softly) {
        assertThat(report).hasSize(5);
        assertThatReportHasSeverities(report, 2, 0, 3, 0);

        // First issue: syntax error in src/main.py
        softly.assertThat(report.get(0))
                .hasFileName("src/main.py")
                .hasLineStart(5)
                .hasColumnStart(1)
                .hasMessage("invalid syntax")
                .hasCategory("syntax-error")
                .hasSeverity(Severity.ERROR);

        // Second issue: syntax error in tests/test_utils.py
        softly.assertThat(report.get(1))
                .hasFileName("tests/test_utils.py")
                .hasLineStart(12)
                .hasColumnStart(5)
                .hasMessage("expected an indented block after function definition on line 11")
                .hasCategory("syntax-error")
                .hasSeverity(Severity.ERROR);

        // Third issue: would reformat src/utils.py
        softly.assertThat(report.get(2))
                .hasFileName("src/utils.py")
                .hasMessage("\"src/utils.py\" would reformat by black")
                .hasCategory("formatting")
                .hasSeverity(Severity.WARNING_NORMAL);

        // Fourth issue: would reformat src/models.py
        softly.assertThat(report.get(3))
                .hasFileName("src/models.py")
                .hasMessage("\"src/models.py\" would reformat by black")
                .hasCategory("formatting")
                .hasSeverity(Severity.WARNING_NORMAL);

        // Fifth issue: reformatted src/config.py
        softly.assertThat(report.get(4))
                .hasFileName("src/config.py")
                .hasMessage("\"src/config.py\" reformatted by black")
                .hasCategory("formatting")
                .hasSeverity(Severity.WARNING_NORMAL);
    }

    @Override
    protected IssueParser createParser() {
        return new BlackParser();
    }

    /** Verifies that a report with no issues produces an empty result. */
    @Test
    void shouldHandleNoIssues() {
        var report = parse("black-report-no-issues.txt");

        assertThat(report).isEmpty();
    }

    /** Verifies that an empty input produces an empty result. */
    @Test
    void shouldHandleEmptyInput() {
        var report = parseStringContent("");

        assertThat(report).isEmpty();
    }

    /** Verifies parsing of a single syntax error from inline content. */
    @Test
    void shouldParseSingleSyntaxError() {
        var report = parseStringContent("error: cannot format app.py: Cannot parse: 10:3: invalid syntax\n");

        assertThat(report).hasSize(1);
        assertThat(report.get(0))
                .hasFileName("app.py")
                .hasLineStart(10)
                .hasColumnStart(3)
                .hasMessage("invalid syntax")
                .hasCategory("syntax-error")
                .hasSeverity(Severity.ERROR);
    }

    @Test
    void shouldParseBlack26Report() {
        var report = parse("black-26-report.txt");

        assertThat(report).hasSize(3);
        assertThat(report.get(0))
                .hasFileName("src/bad.py")
                .hasLineStart(1)
                .hasColumnStart(7)
                .hasMessage("ParseError: bad input")
                .hasCategory("syntax-error")
                .hasSeverity(Severity.ERROR);
        assertThat(report.get(1)).hasFileName("src/fmt.py").hasCategory("formatting");
        assertThat(report.get(2))
                .hasFileName("src/my dir/eof.py")
                .hasLineStart(2)
                .hasColumnStart(6)
                .hasMessage("TokenError: Unexpected EOF in multi-line statement")
                .hasCategory("syntax-error")
                .hasSeverity(Severity.ERROR);
    }

    @Test
    void shouldParseBlack26Point5Report() {
        var report = parse("black-26.5-report.txt");

        assertThat(report).hasSize(4);
        assertThatReportHasSeverities(report, 3, 0, 1, 0);
        assertThat(report.get(0))
                .hasFileName("src/bad.py")
                .hasLineStart(1)
                .hasColumnStart(7)
                .hasMessage("ParseError: bad input")
                .hasCategory("syntax-error");
        assertThat(report.get(1))
                .hasFileName("src/eof.py")
                .hasLineStart(1)
                .hasColumnStart(7)
                .hasMessage("TokenError: Unexpected EOF in multi-line statement")
                .hasCategory("syntax-error");
        assertThat(report.get(2)).hasFileName("src/fmt.py").hasCategory("formatting");
        assertThat(report.get(3))
                .hasFileName("src/word.py")
                .hasLineStart(1)
                .hasColumnStart(16)
                .hasMessage("ParseError: bad input")
                .hasCategory("syntax-error");
    }

    @Test
    void shouldParseBlack26Point5ErrorWithTargetVersion() {
        var report = parseStringContent("""
                error: cannot format src/bad.py: Cannot parse for target version Python 3.13: 1:7
                    return if you can
                          ^
                ParseError: bad input
                """);

        assertThat(report).hasSize(1);
        assertThat(report.get(0)).hasFileName("src/bad.py").hasMessage("ParseError: bad input");
    }

    @Test
    void shouldKeepFormattingNoticeAfterIncompleteBlack26Point5Error() {
        var report = parseStringContent("""
                error: cannot format bad.py: Cannot parse: 1:7
                would reformat fmt.py
                """);

        assertThat(report).hasSize(2);
        assertThat(report.get(0)).hasFileName("bad.py").hasMessage("cannot parse");
        assertThat(report.get(1)).hasFileName("fmt.py").hasCategory("formatting");
    }

    @Test
    void shouldParseErrorsWithTargetVersion() {
        var report = parseStringContent("""
                error: cannot format old.py: Cannot parse for target version Python 3.13: 1:7: return if you can
                error: cannot parse for target version Python 3.13: new.py:1:7
                    return if you can
                          ^
                ParseError: bad input
                """);

        assertThat(report).hasSize(2);
        assertThat(report.get(0)).hasFileName("old.py").hasMessage("return if you can");
        assertThat(report.get(1)).hasFileName("new.py").hasMessage("ParseError: bad input");
    }

    @Test
    void shouldKeepFollowingIssuesWhenErrorDetailsAreMissing() {
        var report = parseStringContent("""
                error: cannot parse: C:\\dir\\bad.py:1:7
                error: cannot parse: other.py:2:6
                would reformat fmt.py
                """);

        assertThat(report).hasSize(3);
        assertThat(report.get(0))
                .hasFileName("C:/dir/bad.py")
                .hasLineStart(1)
                .hasColumnStart(7)
                .hasMessage("cannot parse");
        assertThat(report.get(1)).hasFileName("other.py").hasMessage("cannot parse");
        assertThat(report.get(2)).hasFileName("fmt.py");
    }

    @Test
    void shouldIgnoreFormattingKeywordsInSourceCode() {
        var report = parseStringContent("""
                error: cannot parse: bad.py:1:7
                    reformatted = 1
                          ^
                ParseError: bad input
                """);

        assertThat(report).hasSize(1);
        assertThat(report.get(0)).hasFileName("bad.py").hasMessage("ParseError: bad input");
    }

    /** Verifies parsing of a "would reformat" line from inline content. */
    @Test
    void shouldParseWouldReformatNotice() {
        var report = parseStringContent("would reformat my_module.py\n");

        assertThat(report).hasSize(1);
        assertThat(report.get(0))
                .hasFileName("my_module.py")
                .hasMessage("\"my_module.py\" would reformat by black")
                .hasCategory("formatting")
                .hasSeverity(Severity.WARNING_NORMAL);
    }

    /** Verifies parsing of a "reformatted" line from inline content. */
    @Test
    void shouldParseReformattedNotice() {
        var report = parseStringContent("reformatted path/to/file.py\n");

        assertThat(report).hasSize(1);
        assertThat(report.get(0))
                .hasFileName("path/to/file.py")
                .hasMessage("\"path/to/file.py\" reformatted by black")
                .hasCategory("formatting")
                .hasSeverity(Severity.WARNING_NORMAL);
    }

    /** Verifies that summary and emoji lines are ignored (not parsed). */
    @Test
    void shouldIgnoreSummaryLines() {
        var report = parseStringContent("""
                Oh no!
                💥 💔 💥
                2 files would be reformatted, 1 file would be left unchanged.
                All done! ✨ 🍰 ✨
                """);

        assertThat(report).isEmpty();
    }

    /** Verifies handling of file paths with spaces and nested directories. */
    @Test
    void shouldHandleNestedPathWithSyntaxError() {
        var report = parseStringContent(
                "error: cannot format src/sub/module.py: Cannot parse: 42:10: unexpected EOF while parsing\n");

        assertThat(report).hasSize(1);
        assertThat(report.get(0))
                .hasFileName("src/sub/module.py")
                .hasLineStart(42)
                .hasColumnStart(10)
                .hasMessage("unexpected EOF while parsing")
                .hasCategory("syntax-error")
                .hasSeverity(Severity.ERROR);
    }

    /** Verifies that the descriptor metadata is correctly registered. */
    @Test
    void shouldProvideDescriptorMetadata() {
        var descriptor = new ParserRegistry().get("black");

        assertThat(descriptor.getPattern()).isEqualTo("**/black-report.txt");
        assertThat(descriptor.getHelp()).contains("black --check");
        assertThat(descriptor.getUrl()).isEqualTo("https://github.com/psf/black");
        assertThat(descriptor.getIconUrl())
                .isEqualTo("https://raw.githubusercontent.com/psf/black/main/docs/_static/logo2-readme.png");
        assertThat(descriptor.hasHelp()).isTrue();
        assertThat(descriptor.hasUrl()).isTrue();
    }
}
