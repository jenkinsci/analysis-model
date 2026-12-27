package edu.hm.hafner.analysis.parser;

import edu.hm.hafner.analysis.Issue;
import edu.hm.hafner.analysis.IssueBuilder;
import edu.hm.hafner.analysis.ReaderFactory;
import edu.hm.hafner.analysis.Report;
import java.io.Serial;
import org.json.JSONArray;
import org.json.JSONObject;

/**
 * A parser for Revive JSON output.
 *
 * @author Akash Manna
 * @see <a href="https://github.com/mgechev/revive">Revive on GitHub</a>
 */
public class ReviveParser extends JsonIssueParser {
    @Serial
    private static final long serialVersionUID = 6839204587125048264L;

    private static final String LINE = "Line";
    private static final String COLUMN = "Column";

    /** Revive writes {@code null} rather than an empty array if there are no failures. */
    @Override
    protected Report parseNull(final ReaderFactory readerFactory) {
        return new Report();
    }

    @Override
    protected void parseJsonArray(final Report report, final JSONArray jsonReport, final IssueBuilder issueBuilder) {
        for (int i = 0; i < jsonReport.length(); i++) {
            var failure = jsonReport.optJSONObject(i);
            if (failure != null) {
                report.add(convertFailure(failure, issueBuilder));
            }
        }
    }

    private Issue convertFailure(final JSONObject failure, final IssueBuilder issueBuilder) {
        var position = failure.optJSONObject("Position", new JSONObject());
        var start = position.optJSONObject("Start", new JSONObject());
        applyStart(start, issueBuilder, LINE, COLUMN);
        applyEnd(position.optJSONObject("End", new JSONObject()), issueBuilder);

        return issueBuilder
                .setFileName(start.optString("Filename"))
                .setType(failure.optString("RuleName"))
                .setCategory(failure.optString("Category"))
                .setMessage(failure.optString("Failure"))
                .guessSeverity(failure.optString("Severity", "warning"))
                .buildAndClean();
    }

    private void applyEnd(final JSONObject end, final IssueBuilder issueBuilder) {
        var column = end.optInt(COLUMN);
        issueBuilder
                .setLineEnd(end.optInt(LINE))
                .setColumnEnd(column > 1 ? column - 1 : column); // the end position in Go is exclusive
    }

    @Override
    protected void parseJsonObject(final Report report, final JSONObject jsonReport, final IssueBuilder issueBuilder) {
        for (String fileName : jsonReport.keySet()) {
            var issues = jsonReport.optJSONArray(fileName);
            if (issues != null) {
                for (int i = 0; i < issues.length(); i++) {
                    var jsonIssue = issues.optJSONObject(i);
                    if (jsonIssue != null) {
                        report.add(convertToIssue(fileName, jsonIssue, issueBuilder));
                    }
                }
            }
        }
    }

    private Issue convertToIssue(final String fileName, final JSONObject jsonIssue, final IssueBuilder issueBuilder) {
        issueBuilder
                .setFileName(fileName)
                .setLineStart(jsonIssue.optInt("line", 0))
                .setColumnStart(jsonIssue.optInt("column", 0))
                .setType(jsonIssue.optString("rule", "-"))
                .setMessage(jsonIssue.optString("message", ""))
                .guessSeverity(jsonIssue.optString("severity", "warning"));

        return issueBuilder.buildAndClean();
    }
}
