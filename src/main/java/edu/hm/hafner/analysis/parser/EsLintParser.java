package edu.hm.hafner.analysis.parser;

import static j2html.TagCreator.code;
import static j2html.TagCreator.join;
import static j2html.TagCreator.li;
import static j2html.TagCreator.p;
import static j2html.TagCreator.pre;
import static j2html.TagCreator.ul;

import edu.hm.hafner.analysis.Issue;
import edu.hm.hafner.analysis.IssueBuilder;
import edu.hm.hafner.analysis.Report;
import edu.hm.hafner.analysis.Severity;
import j2html.tags.ContainerTag;
import j2html.tags.DomContent;
import java.io.Serial;
import org.apache.commons.lang3.StringUtils;
import org.json.JSONArray;
import org.json.JSONObject;

/**
 * A parser for EsLint JSON files.
 *
 * @author Ulrich Grave
 */
public class EsLintParser extends JsonIssueParser {
    @Serial
    private static final long serialVersionUID = -2455926786089596397L;

    // Parser for eslint --format json-with-metadata
    @Override
    protected void parseJsonObject(final Report report, final JSONObject jsonReport, final IssueBuilder issueBuilder) {
        var results = jsonReport.getJSONArray("results");
        for (Object result : results) {
            if (result instanceof JSONObject object) {
                parseMessages(report, object, issueBuilder);
            }
        }
    }

    // Parser for eslint --format json
    @Override
    protected void parseJsonArray(final Report report, final JSONArray jsonReport, final IssueBuilder issueBuilder) {
        for (Object issue : jsonReport) {
            if (issue instanceof JSONObject object) {
                parseMessages(report, object, issueBuilder);
            }
        }
    }

    private void parseMessages(final Report report, final JSONObject jsonReport, final IssueBuilder issueBuilder) {
        issueBuilder.setFileName(jsonReport.getString("filePath"));
        var messages = jsonReport.getJSONArray("messages");
        for (Object issue : messages) {
            if (issue instanceof JSONObject message) {
                report.add(convertToIssue(message, issueBuilder));
            }
        }
    }

    private Issue convertToIssue(final JSONObject jsonIssue, final IssueBuilder issueBuilder) {
        var lineStart = jsonIssue.optInt("line");
        var columnStart = jsonIssue.optInt("column");
        var lineEnd = jsonIssue.optInt("endLine");

        return issueBuilder
                .setType(jsonIssue.optString("ruleId", "None"))
                .setMessage(jsonIssue.optString("message", "n/a"))
                .setDescription(formatDescription(jsonIssue))
                .setSeverity(toSeverity(jsonIssue.optInt("severity")))
                .setLineStart(lineStart)
                .setColumnStart(columnStart)
                .setLineEnd(lineEnd)
                .setColumnEnd(toLastColumn(jsonIssue.optInt("endColumn"), lineStart == lineEnd ? columnStart : 1))
                .build();
    }

    private static int toLastColumn(final int endColumn, final int firstColumn) {
        return endColumn > firstColumn ? endColumn - 1 : endColumn; // the end column of ESLint is exclusive
    }

    private static String formatDescription(final JSONObject jsonIssue) {
        var fix = jsonIssue.optJSONObject("fix");
        if (fix != null) {
            var text = fix.getString("text");
            if (StringUtils.isNotBlank(text)) {
                return join(p("Fix:"), pre().with(code(text))).render();
            }
        }
        var suggestions = jsonIssue.optJSONArray("suggestions");
        if (suggestions != null) {
            ContainerTag ul = ul();
            for (Object issue : suggestions) {
                if (issue instanceof JSONObject suggestion) {
                    ul.with(li(formatSuggestion(suggestion)));
                }
            }
            return join(p("Suggestions:"), ul).render();
        }
        return "";
    }

    private static DomContent formatSuggestion(final JSONObject suggestion) {
        var desc = suggestion.getString("desc");
        var fix = suggestion.getJSONObject("fix");
        var text = fix.getString("text");
        return StringUtils.isBlank(text) ? p(desc) : join(p(desc), pre().with(code(text)));
    }

    private static Severity toSeverity(final int severity) {
        if (severity == 1) {
            return Severity.WARNING_NORMAL;
        } else {
            return Severity.ERROR;
        }
    }
}
