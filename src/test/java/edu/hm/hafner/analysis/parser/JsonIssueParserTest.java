package edu.hm.hafner.analysis.parser;

import static org.assertj.core.api.Assertions.*;

import edu.hm.hafner.analysis.IssueBuilder;
import edu.hm.hafner.analysis.ReaderFactory;
import edu.hm.hafner.analysis.Report;
import org.json.JSONObject;
import org.junit.jupiter.api.Test;

class JsonIssueParserTest {
    @SuppressWarnings("serial")
    private static final class TestJsonIssueParser extends JsonIssueParser {
        @Override
        protected Report parseReport(final ReaderFactory readerFactory) {
            return new Report();
        }

        void applyRange(final JSONObject range, final IssueBuilder builder) {
            applyZeroBasedRange(range, builder);
        }
    }

    @Test
    void shouldHandleExclusiveEndAtCharacterZeroOfNextLine() {
        var parser = new TestJsonIssueParser();
        var builder = new IssueBuilder();
        var range = new JSONObject("{\"start\":{\"line\":3,\"character\":10},\"end\":{\"line\":4,\"character\":0}}");

        parser.applyRange(range, builder);
        var issue = builder.build();

        assertThat(issue.getLineStart()).isEqualTo(4);
        assertThat(issue.getColumnStart()).isEqualTo(11);
        assertThat(issue.getLineEnd()).isEqualTo(4);
        assertThat(issue.getColumnEnd()).isEqualTo(11);
    }

    @Test
    void shouldIgnoreMissingCharacterColumns() {
        var parser = new TestJsonIssueParser();
        var builder = new IssueBuilder();
        var range = new JSONObject("{\"start\":{\"line\":3},\"end\":{\"line\":3}}");

        parser.applyRange(range, builder);
        var issue = builder.build();

        assertThat(issue.getLineStart()).isEqualTo(4);
        assertThat(issue.getColumnStart()).isZero();
        assertThat(issue.getLineEnd()).isEqualTo(4);
        assertThat(issue.getColumnEnd()).isZero();
    }

    @Test
    void shouldIgnoreNullOrNonNumericLine() {
        var parser = new TestJsonIssueParser();
        var builder = new IssueBuilder();
        var range = new JSONObject(
                "{\"start\":{\"line\":null,\"character\":4},\"end\":{\"line\":\"abc\",\"character\":2}}");

        parser.applyRange(range, builder);
        var issue = builder.build();

        assertThat(issue.getLineStart()).isZero();
        assertThat(issue.getColumnStart()).isZero();
        assertThat(issue.getLineEnd()).isZero();
        assertThat(issue.getColumnEnd()).isZero();
    }
}
