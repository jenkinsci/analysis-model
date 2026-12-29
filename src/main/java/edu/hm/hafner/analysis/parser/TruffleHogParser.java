package edu.hm.hafner.analysis.parser;

import org.apache.commons.lang3.StringUtils;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.json.JSONTokener;

import edu.hm.hafner.analysis.Issue;
import edu.hm.hafner.analysis.IssueBuilder;
import edu.hm.hafner.analysis.ParsingException;
import edu.hm.hafner.analysis.ReaderFactory;
import edu.hm.hafner.analysis.Report;
import edu.hm.hafner.analysis.Severity;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.Serial;

import static j2html.TagCreator.text;

/**
 * Parser for TruffleHog secret detection JSON reports. TruffleHog 3 writes one JSON object per line for each secret.
 *
 * @author Akash Manna
 * @see <a href="https://github.com/trufflesecurity/trufflehog">TruffleHog on GitHub</a>
 * @see <a href="https://trufflesecurity.com/trufflehog-enterprise">TruffleHog Enterprise</a>
 */
public class TruffleHogParser extends JsonIssueParser {
    @Serial
    private static final long serialVersionUID = 4815162342162342819L;

    private static final String RESULTS = "results";
    private static final String FINDINGS = "findings";
    private static final String FOUND_BY = "found_by";
    private static final String TYPE = "type";
    private static final String FILE_PATH = "file_path";
    private static final String LINE_NUMBER = "line_number";
    private static final String IS_VERIFIED = "is_verified";

    /* TruffleHog 3 names the properties of its report after the fields of its Go type. */
    private static final String TRUFFLEHOG_3_DETECTOR_NAME = "DetectorName";
    private static final String TRUFFLEHOG_3_DETECTOR_DESCRIPTION = "DetectorDescription";
    private static final String TRUFFLEHOG_3_VERIFIED = "Verified";
    private static final String TRUFFLEHOG_3_SOURCE_METADATA = "SourceMetadata";
    private static final String TRUFFLEHOG_3_DATA = "Data";
    private static final String TRUFFLEHOG_3_FILE = "file";
    private static final String TRUFFLEHOG_3_FILE_NAME = "filename"; // Google Cloud Storage
    private static final String TRUFFLEHOG_3_PATH = "path"; // Artifactory
    private static final String TRUFFLEHOG_3_LINE = "line";
    private static final String TRUFFLEHOG_3_CUSTOM_DETECTOR = "CustomRegex";
    private static final String TRUFFLEHOG_3_EXTRA_DATA = "ExtraData";
    private static final String TRUFFLEHOG_3_NAME = "name";
    private static final String TRUFFLEHOG_3_LOG_LEVEL = "level";

    @Override
    protected Report parseReport(final ReaderFactory readerFactory) throws ParsingException {
        var report = new Report();
        try (var reader = new BufferedReader(readerFactory.create());
                var issueBuilder = new IssueBuilder()) {
            var tokener = new JSONTokener(reader);
            var skippedValues = 0;
            while (tokener.nextClean() != 0) {
                tokener.back();
                skippedValues += parseValue(readerFactory, report, tokener.nextValue(), issueBuilder);
            }
            if (reader.read() != -1) { // the tokener also stops at a NUL character
                throw new ParsingException(readerFactory, "Report contains a NUL character");
            }
            if (skippedValues > 0) {
                report.logError(
                        "Skipped %d JSON values that are neither findings nor info messages of TruffleHog",
                        skippedValues);
            }
        } catch (IOException | JSONException e) {
            throw new ParsingException(e, readerFactory);
        }
        return report;
    }

    private int parseValue(
            final ReaderFactory readerFactory,
            final Report report,
            final Object value,
            final IssueBuilder issueBuilder) {
        if (value instanceof final JSONObject jsonObject) {
            parseJsonObject(report, jsonObject, issueBuilder);
            return isUnknown(jsonObject) ? 1 : 0;
        }
        if (value instanceof final JSONArray jsonArray) {
            parseJsonArray(report, jsonArray, issueBuilder);
            return countUnknown(jsonArray);
        }
        // Do not show the value, it might be a part of a secret
        throw new ParsingException(readerFactory, "Report contains a value that is not a JSON object or array");
    }

    private int countUnknown(final JSONArray jsonArray) {
        var unknown = 0;
        for (int i = 0; i < jsonArray.length(); i++) {
            var element = jsonArray.optJSONObject(i);
            if (element == null || (!element.has(FINDINGS) && isUnknown(element))) {
                unknown++;
            }
        }
        return unknown;
    }

    private boolean isUnknown(final JSONObject jsonObject) {
        return !jsonObject.has(RESULTS)
                && !jsonObject.has(TRUFFLEHOG_3_DETECTOR_NAME)
                && !jsonObject.optString(TRUFFLEHOG_3_LOG_LEVEL).startsWith("info");
    }

    @Override
    protected void parseJsonObject(final Report report, final JSONObject jsonReport, final IssueBuilder issueBuilder) {
        if (jsonReport.has(RESULTS)) {
            var results = jsonReport.getJSONArray(RESULTS);
            parseResultsArray(report, results, issueBuilder);
        } else if (jsonReport.has(TRUFFLEHOG_3_DETECTOR_NAME)) {
            report.add(convertTruffleHog3ToIssue(jsonReport, issueBuilder));
        }
    }

    @Override
    protected void parseJsonArray(final Report report, final JSONArray jsonReport, final IssueBuilder issueBuilder) {
        parseResultsArray(report, jsonReport, issueBuilder);
    }

    private void parseResultsArray(final Report report, final JSONArray array, final IssueBuilder issueBuilder) {
        for (int i = 0; i < array.length(); i++) {
            var result = array.optJSONObject(i);
            if (result != null && result.has(FINDINGS)) {
                var findings = result.getJSONArray(FINDINGS);
                for (int j = 0; j < findings.length(); j++) {
                    var finding = findings.getJSONObject(j);
                    report.add(convertToIssue(finding, issueBuilder));
                }
            } else if (result != null) {
                parseJsonObject(report, result, issueBuilder);
            }
        }
    }

    private Issue convertToIssue(final JSONObject finding, final IssueBuilder issueBuilder) {
        var type = firstNonBlank(finding, TYPE, FOUND_BY);
        var fileName = firstNonBlank(finding, FILE_PATH);
        var lineNumber = finding.optInt(LINE_NUMBER, 0);
        var message = buildMessage(finding);
        var isVerified = finding.optBoolean(IS_VERIFIED, false);
        var severity = isVerified ? Severity.ERROR : Severity.WARNING_NORMAL;

        return issueBuilder
                .setType(StringUtils.defaultIfBlank(type, "-"))
                .setMessage(message)
                .setFileName(fileName)
                .setLineStart(lineNumber)
                .setSeverity(severity)
                .buildAndClean();
    }

    private Issue convertTruffleHog3ToIssue(final JSONObject finding, final IssueBuilder issueBuilder) {
        var detector = finding.optString(TRUFFLEHOG_3_DETECTOR_NAME);
        var source = getSource(finding);

        return issueBuilder
                .setType(detector)
                .setMessage("Secret detected by: " + detector + getCustomName(finding))
                .setDescription(text(finding.optString(TRUFFLEHOG_3_DETECTOR_DESCRIPTION))
                        .render())
                .setFileName(firstNonBlank(source, TRUFFLEHOG_3_FILE, TRUFFLEHOG_3_FILE_NAME, TRUFFLEHOG_3_PATH))
                .setLineStart(source.optInt(TRUFFLEHOG_3_LINE))
                .setSeverity(finding.optBoolean(TRUFFLEHOG_3_VERIFIED) ? Severity.ERROR : Severity.WARNING_NORMAL)
                .buildAndClean();
    }

    /* All custom detectors have the same detector name. The other extra data might contain a part of a secret. */
    private String getCustomName(final JSONObject finding) {
        if (!TRUFFLEHOG_3_CUSTOM_DETECTOR.equals(finding.optString(TRUFFLEHOG_3_DETECTOR_NAME))) {
            return StringUtils.EMPTY;
        }
        var name =
                finding.optJSONObject(TRUFFLEHOG_3_EXTRA_DATA, new JSONObject()).optString(TRUFFLEHOG_3_NAME);
        return StringUtils.isBlank(name) ? StringUtils.EMPTY : " (" + name + ")";
    }

    /* The location is stored in a single property that is named after the scanned source, e.g., Filesystem or Git. */
    private JSONObject getSource(final JSONObject finding) {
        var data = finding.optJSONObject(TRUFFLEHOG_3_SOURCE_METADATA, new JSONObject())
                .optJSONObject(TRUFFLEHOG_3_DATA, new JSONObject());
        return data.keySet().stream().findFirst().map(data::optJSONObject).orElseGet(JSONObject::new);
    }

    private String buildMessage(final JSONObject finding) {
        var type = finding.optString(TYPE, "");
        var foundBy = finding.optString(FOUND_BY, "");

        if (!type.isEmpty() && !foundBy.isEmpty()) {
            return type + " (detected by: " + foundBy + ")";
        } else if (!type.isEmpty()) {
            return type;
        } else if (!foundBy.isEmpty()) {
            return "Secret detected by: " + foundBy;
        }
        return "Secret detected";
    }
}
