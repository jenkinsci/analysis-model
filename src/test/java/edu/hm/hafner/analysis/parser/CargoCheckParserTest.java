package edu.hm.hafner.analysis.parser;

import static edu.hm.hafner.analysis.assertions.Assertions.assertThat;

import edu.hm.hafner.analysis.IssueParser;
import edu.hm.hafner.analysis.Report;
import edu.hm.hafner.analysis.Severity;
import edu.hm.hafner.analysis.assertions.SoftAssertions;
import edu.hm.hafner.analysis.registry.AbstractParserTest;
import org.junit.jupiter.api.Test;

/**
 * Tests the class {@link CargoCheckParser}.
 *
 * @author Gary Tierney
 */
class CargoCheckParserTest extends AbstractParserTest {
    CargoCheckParserTest() {
        super("CargoCheck.json");
    }

    @Override
    protected void assertThatIssuesArePresent(final Report report, final SoftAssertions softly) {
        softly.assertThat(report).hasSize(2);

        softly.assertThat(report.get(0))
                .hasFileName("packages/secspc/src/main.rs")
                .hasMessage("unused import: `secsp_analysis::input::FileId`")
                .hasCategory("unused_imports")
                .hasSeverity(Severity.WARNING_NORMAL)
                .hasLineStart(14)
                .hasLineEnd(14)
                .hasColumnStart(5)
                .hasColumnEnd(34);

        softly.assertThat(report.get(1))
                .hasFileName("packages/secspc/src/main.rs")
                .hasMessage("redundant closure found")
                .hasCategory("clippy::redundant_closure")
                .hasSeverity(Severity.WARNING_NORMAL)
                .hasLineStart(68)
                .hasLineEnd(68)
                .hasColumnStart(14)
                .hasColumnEnd(34);
    }

    /**
     * Rust errors without an error code, such as syntax errors, must not be skipped. The report also contains a
     * {@code failure-note} without an error code and without spans, which must still be ignored.
     */
    @Test
    void shouldReadErrorWithoutCode() {
        var report = parse("CargoCheck-error-without-code.json");

        assertThat(report).hasSize(1);
        assertThat(report.get(0))
                .hasFileName("src/main.rs")
                .hasMessage("expected `;`, found `println`")
                .hasCategory("")
                .hasSeverity(Severity.ERROR)
                .hasLineStart(2)
                .hasLineEnd(2)
                .hasColumnStart(14)
                .hasColumnEnd(14);
    }

    @Override
    protected IssueParser createParser() {
        return new CargoCheckParser();
    }
}
