package edu.hm.hafner.analysis.parser;

import static edu.hm.hafner.analysis.assertions.Assertions.*;

import edu.hm.hafner.analysis.Report;
import edu.hm.hafner.analysis.Severity;
import edu.hm.hafner.analysis.assertions.SoftAssertions;
import edu.hm.hafner.analysis.registry.AbstractParserTest;
import org.junit.jupiter.api.Test;

/** Tests the class {@link GoVetParser}. */
class GoVetParserTest extends AbstractParserTest {
    GoVetParserTest() {
        super("govet.txt");
    }

    @Override
    protected GoVetParser createParser() {
        return new GoVetParser();
    }

    @Test
    void shouldParseOptionalColumn() {
        var report = parseStringContent("""
                ./main.go:12:5: unreachable code
                C:\\src\\main.go:12:5: unreachable code
                main.go:12: 404: missing
                """);

        assertThat(report).hasSize(3);
        assertThat(report.get(0))
                .hasFileName("./main.go")
                .hasLineStart(12)
                .hasColumnStart(5)
                .hasMessage("unreachable code");
        assertThat(report.get(1))
                .hasFileName("C:/src/main.go")
                .hasLineStart(12)
                .hasColumnStart(5)
                .hasMessage("unreachable code");
        assertThat(report.get(2))
                .hasFileName("main.go")
                .hasLineStart(12)
                .hasColumnStart(0)
                .hasMessage("404: missing");
    }

    @Test
    void shouldStripVetPrefixFromFileName() {
        var report = parseStringContent("""
                vet: ./main.go:3:7: undefined: x
                vet: ./other.go:5: undefined: y
                """);

        assertThat(report).hasSize(2);
        assertThat(report.get(0))
                .hasFileName("./main.go")
                .hasLineStart(3)
                .hasColumnStart(7)
                .hasMessage("undefined: x");
        assertThat(report.get(1))
                .hasFileName("./other.go")
                .hasLineStart(5)
                .hasColumnStart(0)
                .hasMessage("undefined: y");
    }

    @Override
    protected void assertThatIssuesArePresent(final Report report, final SoftAssertions softly) {
        assertThat(report).hasSize(2);

        softly.assertThat(report.get(0))
                .hasSeverity(Severity.WARNING_NORMAL)
                .hasLineStart(46)
                .hasLineEnd(46)
                .hasMessage("missing argument for Fatalf(\"%#v\"): format reads arg 2, have only 1 args")
                .hasFileName("ui_colored_test.go");
        softly.assertThat(report.get(1))
                .hasSeverity(Severity.WARNING_NORMAL)
                .hasLineStart(59)
                .hasLineEnd(59)
                .hasMessage("missing argument for Fatalf(\"%#v\"): format reads arg 2, have only 1 args")
                .hasFileName("ui_colored_test.go");
    }
}
