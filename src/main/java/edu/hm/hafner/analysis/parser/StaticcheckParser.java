package edu.hm.hafner.analysis.parser;

import edu.hm.hafner.analysis.Issue;
import edu.hm.hafner.analysis.IssueBuilder;
import edu.hm.hafner.analysis.ParsingException;
import edu.hm.hafner.analysis.ReaderFactory;
import edu.hm.hafner.analysis.Report;
import edu.umd.cs.findbugs.annotations.CheckForNull;
import java.io.IOException;
import java.io.Serial;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.json.JSONTokener;

/**
 * A parser for Staticcheck JSON output. Staticcheck writes one JSON object per line for each problem.
 *
 * @author Akash Manna
 * @see <a href="https://staticcheck.dev/">Staticcheck</a>
 * @see <a href="https://github.com/dominikh/go-tools">Staticcheck on GitHub</a>
 */
public class StaticcheckParser extends JsonIssueParser {
    @Serial
    private static final long serialVersionUID = 413414650434266749L;

    private static final String DIAGNOSTICS = "diagnostics";
    private static final String LOCATION = "location";
    private static final String END = "end";
    private static final String FILE = "file";
    private static final String LINE = "line";
    private static final String COLUMN = "column";
    private static final String CODE = "code";
    private static final String MESSAGE = "message";
    private static final String SEVERITY = "severity";

    @Override
    protected Report parseReport(final ReaderFactory readerFactory) throws ParsingException {
        var report = new Report();
        try (var reader = readerFactory.create();
                var issueBuilder = new IssueBuilder()) {
            var tokener = new JSONTokener(reader);
            while (hasNextValue(tokener)) {
                var parsedValue = tokener.nextValue();
                if (parsedValue instanceof final JSONObject jsonObject) {
                    parseJsonObject(report, jsonObject, issueBuilder);
                } else if (parsedValue instanceof final JSONArray jsonArray) {
                    parseJsonArray(report, jsonArray, issueBuilder);
                } else {
                    throw new ParsingException(readerFactory, "Cannot process parsed JSON object '%s'", parsedValue);
                }
            }
        } catch (IOException | JSONException e) {
            throw new ParsingException(e, readerFactory);
        }
        return report;
    }

    private boolean hasNextValue(final JSONTokener tokener) {
        if (tokener.nextClean() == 0) {
            return false;
        }
        tokener.back();
        return true;
    }

    @Override
    protected void parseJsonObject(final Report report, final JSONObject jsonReport, final IssueBuilder issueBuilder) {
        if (jsonReport.has(DIAGNOSTICS)) {
            parseDiagnostics(report, jsonReport.getJSONArray(DIAGNOSTICS), issueBuilder);
        } else if (looksLikeIssue(jsonReport)) {
            report.add(convertToIssue(jsonReport, issueBuilder));
        }
    }

    @Override
    protected void parseJsonArray(final Report report, final JSONArray jsonReport, final IssueBuilder issueBuilder) {
        parseDiagnostics(report, jsonReport, issueBuilder);
    }

    private void parseDiagnostics(final Report report, final JSONArray diagnostics, final IssueBuilder issueBuilder) {
        for (int i = 0; i < diagnostics.length(); i++) {
            var issue = diagnostics.optJSONObject(i);
            if (issue != null) {
                report.add(convertToIssue(issue, issueBuilder));
            }
        }
    }

    private boolean looksLikeIssue(final JSONObject jsonReport) {
        return jsonReport.has(MESSAGE) || jsonReport.has(CODE) || jsonReport.has(LOCATION);
    }

    private Issue convertToIssue(final JSONObject jsonIssue, final IssueBuilder issueBuilder) {
        issueBuilder
                .setType(jsonIssue.optString(CODE, "-"))
                .guessSeverity(jsonIssue.optString(SEVERITY, "warning"))
                .setMessage(jsonIssue.optString(MESSAGE));

        applyLocation(jsonIssue.optJSONObject(LOCATION), issueBuilder);
        applyExclusiveEnd(jsonIssue.optJSONObject(END), issueBuilder);

        return issueBuilder.buildAndClean();
    }

    private void applyLocation(final JSONObject location, final IssueBuilder issueBuilder) {
        if (location == null) {
            return;
        }

        issueBuilder.setFileName(location.optString(FILE));
        applyStart(location, issueBuilder, LINE, COLUMN);
        applyExclusiveEnd(location.optJSONObject(END), issueBuilder);
    }

    private void applyExclusiveEnd(@CheckForNull final JSONObject end, final IssueBuilder issueBuilder) {
        if (end == null) {
            return;
        }

        var column = end.optInt(COLUMN);
        issueBuilder
                .setLineEnd(end.optInt(LINE))
                .setColumnEnd(column > 1 ? column - 1 : column); // the end position in Go is exclusive
    }
}
