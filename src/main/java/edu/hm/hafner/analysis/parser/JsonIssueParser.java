package edu.hm.hafner.analysis.parser;

import static j2html.TagCreator.join;

import edu.hm.hafner.analysis.IssueBuilder;
import edu.hm.hafner.analysis.IssueParser;
import edu.hm.hafner.analysis.ParsingException;
import edu.hm.hafner.analysis.ReaderFactory;
import edu.hm.hafner.analysis.Report;
import edu.umd.cs.findbugs.annotations.CheckForNull;
import j2html.tags.DomContent;
import j2html.tags.Text;
import java.io.IOException;
import java.io.Serial;
import java.util.ArrayList;
import java.util.List;
import java.util.StringJoiner;
import org.apache.commons.lang3.StringUtils;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.json.JSONTokener;

/**
 * Base class for parsers that operate on a `*.json` file that contains issues in a JSON data structure.
 *
 * @author Ullrich Hafner
 */
public abstract class JsonIssueParser extends IssueParser {
    @Serial
    private static final long serialVersionUID = -4062256623915009878L;

    private static final String RANGE_START = "start";
    private static final String RANGE_END = "end";
    private static final String RANGE_LINE = "line";
    private static final String RANGE_CHARACTER = "character";

    @Override
    protected Report parseReport(final ReaderFactory readerFactory) throws ParsingException {
        var report = new Report();
        try (var reader = readerFactory.create();
                var issueBuilder = new IssueBuilder()) {
            var parsedValue = new JSONTokener(reader).nextValue();
            if (parsedValue instanceof final JSONObject jsonReport) {
                parseJsonObject(report, jsonReport, issueBuilder);
            } else if (parsedValue instanceof final JSONArray jsonReport) {
                parseJsonArray(report, jsonReport, issueBuilder);
            } else if (JSONObject.NULL.equals(parsedValue)) {
                return parseNull(readerFactory);
            } else {
                throw new ParsingException(readerFactory, "Cannot process parsed JSON object '%s'", parsedValue);
            }
        } catch (IOException | JSONException | ClassCastException e) {
            throw new ParsingException(e, readerFactory);
        }
        return report;
    }

    @Override
    public boolean accepts(final ReaderFactory readerFactory) {
        return readerFactory.getFileName().endsWith(".json");
    }

    /**
     * Parses the specified JSON object and populates the provided report with all issues.
     *
     * @param report the report to fill
     * @param jsonReport the input JSON report given as JSON object
     * @param issueBuilder build to be used to create issues
     */
    protected void parseJsonObject(final Report report, final JSONObject jsonReport, final IssueBuilder issueBuilder) {
        // by default, no issues are reported
    }

    /**
     * Parses the specified JSON object and populates the provided report with all issues.
     *
     * @param report the report to fill
     * @param jsonReport the input JSON report given as JSON array
     * @param issueBuilder build to be used to create issues
     */
    protected void parseJsonArray(final Report report, final JSONArray jsonReport, final IssueBuilder issueBuilder) {
        // by default, no issues are reported
    }

    /**
     * Handles a report that contains just the JSON value {@code null}. By default, such a report is not valid.
     *
     * @param readerFactory provides a reader to the report
     * @return the report to use
     * @throws ParsingException if the parser does not expect such a report
     */
    protected Report parseNull(final ReaderFactory readerFactory) throws ParsingException {
        throw new ParsingException(readerFactory, "Cannot process parsed JSON object '%s'", JSONObject.NULL);
    }

    protected void applyStart(
            @CheckForNull final JSONObject start,
            final IssueBuilder issueBuilder,
            final String lineKey,
            final String columnKey) {
        if (start == null) {
            return;
        }

        issueBuilder.setLineStart(start.optInt(lineKey)).setColumnStart(start.optInt(columnKey));
    }

    protected void applyEnd(
            @CheckForNull final JSONObject end,
            final IssueBuilder issueBuilder,
            final String lineKey,
            final String columnKey) {
        if (end == null) {
            return;
        }

        issueBuilder.setLineEnd(end.optInt(lineKey)).setColumnEnd(end.optInt(columnKey));
    }

    /**
     * Applies a range in the format of the Language Server Protocol: an object with a {@code start} and an {@code end}
     * position, each with a {@code line} and a {@code character}. Lines and characters are 0-based, and the end
     * character is exclusive. So lines and the start column are converted to 1-based values, while the end character
     * already is the 1-based end column. An empty range within a line marks the start position. A position without a
     * line is skipped.
     *
     * @param range the range, may be {@code null}
     * @param issueBuilder the issue builder to set the location
     */
    protected void applyZeroBasedRange(@CheckForNull final JSONObject range, final IssueBuilder issueBuilder) {
        if (range == null) {
            return;
        }

        var start = Position.fromJson(range.optJSONObject(RANGE_START));
        var end = Position.fromJson(range.optJSONObject(RANGE_END));

        if (start != null) {
            issueBuilder.setLineStart(start.line() + 1);
        }

        if (end == null) {
            if (start != null && start.character().isPresent()) {
                issueBuilder.setColumnStart(start.character().getAsInt() + 1);
            }
            return;
        }

        if (start != null && end.line() > start.line() && end.character().orElse(-1) == 0) {
            issueBuilder.setLineEnd(end.line());
            return;
        }

        issueBuilder.setLineEnd(end.line() + 1);

        if (start != null && start.character().isPresent() && end.character().isPresent()) {
            issueBuilder.setColumnStart(start.character().getAsInt() + 1);
            int columnEnd = end.character().getAsInt();
            if (start.line() == end.line()) {
                columnEnd = Math.max(columnEnd, start.character().getAsInt() + 1);
            }
            issueBuilder.setColumnEnd(columnEnd);
        }
    }

    private record Position(int line, java.util.OptionalInt character) {
        @CheckForNull
        private static Position fromJson(@CheckForNull final JSONObject position) {
            if (position == null) {
                return null;
            }
            int line = position.optInt(RANGE_LINE, -1);
            if (line < 0) {
                return null;
            }
            Object rawChar = position.opt(RANGE_CHARACTER);
            var character = rawChar instanceof Number number
                    ? java.util.OptionalInt.of(number.intValue())
                    : java.util.OptionalInt.empty();
            return new Position(line, character);
        }
    }

    private static boolean hasInt(final JSONObject object, final String key) {
        return object.has(key) && object.opt(key) instanceof Number;
    }

    @CheckForNull
    private static JSONObject optPosition(final JSONObject range, final String key) {
        var position = range.optJSONObject(key);
        if (position == null) {
            return null;
        }
        Object line = position.opt(RANGE_LINE);
        if (!(line instanceof Number number) || number.intValue() < 0) {
            return null;
        }
        return position;
    }

    protected static String firstNonBlank(@CheckForNull final JSONObject jsonObject, final String... keys) {
        if (jsonObject == null) {
            return "";
        }

        for (String key : keys) {
            var value = jsonObject.optString(key, "").trim();
            if (!value.isBlank()) {
                return value;
            }
        }
        return "";
    }

    protected static String getStringOrDefaultIfBlank(
            @CheckForNull final JSONObject jsonObject, final String key, final String defaultValue) {
        if (jsonObject == null) {
            return defaultValue;
        }

        var value = jsonObject.optString(key, "");
        return StringUtils.defaultIfBlank(value, defaultValue);
    }

    /**
     * Joins a list of {@link DomContent} elements, inserting the specified {@code separator} between each adjacent
     * pair. Returns the result as a single {@link DomContent} suitable for embedding in an HTML description.
     *
     * @param contents the list of content elements to join
     * @param separator the separator to insert between adjacent elements
     * @return the joined {@link DomContent}
     */
    static DomContent joinWithSeparator(final List<DomContent> contents, final Text separator) {
        var joined = new ArrayList<DomContent>();
        var it = contents.iterator();
        while (it.hasNext()) {
            joined.add(it.next());
            if (it.hasNext()) {
                joined.add(separator);
            }
        }
        return join(joined.toArray());
    }

    /**
     * Builds an HTML description from a JSON array of path segments, joined with right angle quotation mark separators
     * and wrapped in a {@code <p>} tag with the given label. Returns an empty string if the array is {@code null},
     * empty, or contains only {@code null} values.
     *
     * @param array the JSON array of path segments (may be {@code null})
     * @param label the bold label to prefix the path, e.g. {@code "Location"} or {@code "Path"}
     * @return the HTML description string, or an empty string if no meaningful content
     */
    @SuppressWarnings("ReferenceEquality")
    protected static String buildJsonArrayDescription(@CheckForNull final JSONArray array, final String label) {
        if (array == null || array.isEmpty()) {
            return "";
        }

        var joiner = new StringJoiner(" &rsaquo; ");
        for (int i = 0; i < array.length(); i++) {
            var segment = array.opt(i);
            if (segment != null && segment != JSONObject.NULL) {
                joiner.add(String.valueOf(segment));
            }
        }
        var path = joiner.toString();
        return path.isEmpty() ? "" : "<p><strong>" + label + ":</strong> " + path + "</p>";
    }
}
