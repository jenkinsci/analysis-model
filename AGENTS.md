# Guidelines for Coding Agents

These guidelines are for coding agents and for everybody who contributes code to the Static Analysis Model and Parsers library.
See [CONTRIBUTING.md](CONTRIBUTING.md) for the contribution process.

## Project Structure

- `src/main/java`: the model (`edu.hm.hafner.analysis`), the parsers (`edu.hm.hafner.analysis.parser`), and the registry of all parsers (`edu.hm.hafner.analysis.registry`).
- `src/test/resources`: sample reports for the tests of the parsers.
- `SUPPORTED-FORMATS.md`: the list of all supported formats. This file is updated automatically by a GitHub workflow, do not edit it manually.

This library does not depend on Jenkins. It is used by the [Warnings plugin](https://github.com/jenkinsci/warnings-ng-plugin), the [Quality Monitor](https://github.com/uhafner/quality-monitor), and the autograding actions.

## Build and Tests

The build requires JDK 21 or newer. Use the Maven wrapper in the root folder of the repository:

- Run selected tests: `./mvnw -B -ntp -Dtest='IssueTest' test`
- Format the sources: `./mvnw -B -ntp spotless:apply`
- Run the static analysis without tests: `./mvnw -B -ntp -DskipTests verify`
- Run everything: `./mvnw -B -ntp verify`

Before you create a pull request, format the sources, and run the static analysis and the tests that are affected by your change.
New violations of Checkstyle, PMD, or SpotBugs break the build.
Fix a violation rather than suppressing it. If a suppression is unavoidable, then suppress only the rule that is actually reported.

## Code Conventions

Some of the existing code does not follow all of these conventions yet.
Apply them to new and changed code, but do not mix unrelated cleanups into a pull request.

- Do not use or return `null`. Use `Optional` or the null object pattern instead. Exceptions are APIs of other libraries that require `null`.
- If a method has JavaDoc, then document all parameters, the return value, and the exceptions. Methods without JavaDoc are fine.
- Results that have been serialized with previous versions must remain readable: keep serialized classes compatible.
- Keep the public API compatible, since several other projects depend on this library.
- A new parser requires a descriptor that is registered in `ParserRegistry`, and a test that reads a sample report.
- Keep changes small and focused. Do not add abstractions or conversions that no caller needs.

## Test Conventions

- Provide tests for each change. A bug fix needs a test that fails without the fix.
- Do not use instance fields in test classes. Use local variables, helper methods, and method parameters, e.g., `@TempDir final Path directory`. Constants are fine.
- Use the generated assertions in `edu.hm.hafner.analysis.assertions.Assertions` rather than those of AssertJ. This class also provides the methods of AssertJ, e.g., `assertThatThrownBy`.
- Prefer the generated assertions for properties: `assertThat(issue).hasFileName("file")` instead of `assertThat(issue.getFileName()).isEqualTo("file")`.
- Do not use reflection to access internals. If required, provide a package-private constructor or method annotated with `@VisibleForTesting`.
- Reference GitHub issues with the complete URL: `@Issue("https://github.com/jenkinsci/analysis-model/issues/<number>")`.

## Commits and Pull Requests

- Create a feature branch that is based on `main`.
- Use at most 72 characters in each line of a commit message.
- Describe what has been changed and why, and reference the related issue.
- State in the pull request which tests you actually ran.
- The author of a pull request is responsible for its content, also if it has been created with the help of an AI tool. Review and understand the changes before you submit them.
- Do not report security vulnerabilities in public issues or pull requests. Follow the [process of the Jenkins project](https://www.jenkins.io/security/reporting/) instead.

