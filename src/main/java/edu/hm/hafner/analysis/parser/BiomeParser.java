package edu.hm.hafner.analysis.parser;

import edu.hm.hafner.analysis.IssueBuilder;
import edu.hm.hafner.analysis.Report;
import edu.hm.hafner.analysis.Severity;
import edu.umd.cs.findbugs.annotations.CheckForNull;
import java.io.Serial;
import org.json.JSONArray;
import org.json.JSONObject;

/**
 * A parser for the JSON reports of Biome, created with {@code biome lint --reporter=json} or {@code biome ci
 * --reporter=json}. Lines and columns are 1-based, the end column is exclusive.
 *
 * @author Mayank
 * @see <a href="https://biomejs.dev/reference/reporters/">Biome reporters</a>
 */
public class BiomeParser extends JsonIssueParser {
    @Serial
    private static final long serialVersionUID = 4374950405627311585L;

    private static final String DIAGNOSTICS = "diagnostics";
    private static final String LOCATION = "location";
    private static final String START = "start";
    private static final String END = "end";
    private static final String LINE = "line";
    private static final String COLUMN = "column";

    @Override
    protected void parseJsonObject(final Report report, final JSONObject jsonReport, final IssueBuilder issueBuilder) {
        var diagnostics = jsonReport.optJSONArray(DIAGNOSTICS);
        if (diagnostics != null) {
            parseJsonArray(report, diagnostics, issueBuilder);
        }
    }

    @Override
    protected void parseJsonArray(final Report report, final JSONArray jsonReport, final IssueBuilder issueBuilder) {
        for (Object diagnostic : jsonReport) {
            if (diagnostic instanceof JSONObject object) {
                parseDiagnostic(report, object, issueBuilder);
            }
        }
    }

    private void parseDiagnostic(final Report report, final JSONObject diagnostic, final IssueBuilder issueBuilder) {
        var category = diagnostic.optString("category", "");
        issueBuilder
                .setMessage(diagnostic.optString("message", ""))
                .setType(category)
                .setCategory(getGroup(category))
                .setSeverity(mapSeverity(diagnostic.optString("severity", "")));

        var location = diagnostic.optJSONObject(LOCATION);
        if (location != null) {
            issueBuilder.setFileName(location.optString("path", "-"));
            setRange(location.optJSONObject(START), location.optJSONObject(END), issueBuilder);
        }

        report.add(issueBuilder.buildAndClean());
    }

    private void setRange(
            @CheckForNull final JSONObject start, @CheckForNull final JSONObject end, final IssueBuilder issueBuilder) {
        applyStart(start, issueBuilder, LINE, COLUMN);
        if (start == null || end == null) {
            return;
        }

        // the end column in Biome is exclusive, and equal to the start column if the range is empty
        var isSingleLine = start.optInt(LINE) == end.optInt(LINE);
        var columnEnd = Math.max(end.optInt(COLUMN) - 1, isSingleLine ? start.optInt(COLUMN) : 1);
        issueBuilder.setLineEnd(end.optInt(LINE)).setColumnEnd(columnEnd);
    }

    /**
     * Returns the group of a Biome category, i.e. the second segment of the path: for a lint rule like
     * {@code lint/suspicious/noDebugger} this is the rule group {@code suspicious}. Categories without a second segment
     * like {@code parse} or {@code format} are returned unchanged.
     *
     * @param category the category of the diagnostic
     * @return the group
     */
    private String getGroup(final String category) {
        var segments = category.split("/", -1);
        if (segments.length > 1 && !segments[1].isBlank()) {
            return segments[1];
        }
        return category;
    }

    private Severity mapSeverity(final String severity) {
        return switch (severity) {
            case "fatal", "error" -> Severity.ERROR;
            case "warning" -> Severity.WARNING_NORMAL;
            case "info", "information", "hint" -> Severity.WARNING_LOW;
            default -> Severity.WARNING_NORMAL;
        };
    }
}
