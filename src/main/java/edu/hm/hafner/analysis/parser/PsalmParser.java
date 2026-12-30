package edu.hm.hafner.analysis.parser;

import edu.hm.hafner.analysis.Issue;
import edu.hm.hafner.analysis.IssueBuilder;
import edu.hm.hafner.analysis.Report;
import java.io.Serial;
import org.apache.commons.lang3.StringUtils;
import org.json.JSONArray;
import org.json.JSONObject;

/**
 * A parser for Psalm JSON reports.
 *
 * @author Akash Manna
 * @see <a href="https://psalm.dev/">Psalm</a>
 * @see <a href="https://github.com/vimeo/psalm">Psalm on GitHub</a>
 */
public class PsalmParser extends JsonIssueParser {
    @Serial
    private static final long serialVersionUID = 8130060123329964716L;

    private static final String ISSUES = "issues";
    private static final String FILES = "files";
    private static final String FILE_NAME = "file_name";
    private static final String TYPE = "type";
    private static final String MESSAGE = "message";
    private static final String SEVERITY = "severity";
    private static final String LINE_FROM = "line_from";
    private static final String LINE_TO = "line_to";
    private static final String COLUMN_FROM = "column_from";
    private static final String COLUMN_TO = "column_to";
    private static final String UNDEFINED = "-";

    @Override
    protected void parseJsonObject(final Report report, final JSONObject jsonReport, final IssueBuilder issueBuilder) {
        parseIssues(report, jsonReport.optJSONArray(ISSUES), issueBuilder, UNDEFINED);

        var files = jsonReport.optJSONObject(FILES);
        if (files != null) {
            for (String fileName : files.keySet()) {
                var file = files.optJSONObject(fileName);
                if (file != null) {
                    parseIssues(report, file.optJSONArray(ISSUES), issueBuilder, fileName);
                }
            }
        }
    }

    @Override
    protected void parseJsonArray(final Report report, final JSONArray jsonReport, final IssueBuilder issueBuilder) {
        parseIssues(report, jsonReport, issueBuilder, UNDEFINED);
    }

    private void parseIssues(
            final Report report, final JSONArray issues, final IssueBuilder issueBuilder, final String fileName) {
        if (issues == null) {
            return;
        }

        for (int i = 0; i < issues.length(); i++) {
            var issue = issues.optJSONObject(i);
            if (issue != null) {
                report.add(convertToIssue(issue, issueBuilder, fileName));
            }
        }
    }

    private Issue convertToIssue(final JSONObject jsonIssue, final IssueBuilder issueBuilder, final String fileName) {
        var lineStart = jsonIssue.optInt(LINE_FROM, 0);
        var lineEnd = jsonIssue.optInt(LINE_TO, lineStart);
        var columnStart = jsonIssue.optInt(COLUMN_FROM, 0);

        return issueBuilder
                .setType(jsonIssue.optString(TYPE, UNDEFINED))
                .setMessage(jsonIssue.optString(MESSAGE, UNDEFINED))
                .guessSeverity(jsonIssue.optString(SEVERITY, "warning"))
                .setFileName(resolveFileName(jsonIssue, fileName))
                .setLineStart(lineStart)
                .setLineEnd(lineEnd)
                .setColumnStart(columnStart)
                .setColumnEnd(toInclusiveColumnEnd(jsonIssue.optInt(COLUMN_TO, 0), columnStart, lineStart == lineEnd))
                .buildAndClean();
    }

    /**
     * Converts Psalm's {@code column_to} (1-based, one past the last selected character) into an inclusive end column.
     * A missing {@code column_to} stays 0. On a single line, the end column is at least the start column, so an empty
     * selection still marks one column. On multiple lines, the end column is at least 1, so a selection that ends right
     * after a newline still has a valid end column.
     *
     * @param columnTo the {@code column_to} value of the Psalm issue, or 0 if missing
     * @param columnStart the start column of the issue
     * @param isSingleLine determines whether the issue starts and ends on the same line
     * @return the inclusive end column
     */
    private int toInclusiveColumnEnd(final int columnTo, final int columnStart, final boolean isSingleLine) {
        if (columnTo <= 0) {
            return 0;
        }
        var columnEnd = columnTo - 1;
        if (isSingleLine) {
            return Math.max(columnEnd, columnStart);
        }
        return Math.max(columnEnd, 1);
    }

    private String resolveFileName(final JSONObject issue, final String fileName) {
        var primary = issue.optString(FILE_NAME);
        return StringUtils.defaultIfBlank(primary, fileName);
    }
}
