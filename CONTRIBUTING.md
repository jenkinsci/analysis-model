# Contributing to the Static Analysis Model and Parsers Library

Thank you for your interest in the Static Analysis Model and Parsers library!
This document describes how to contribute code to this library.

There is a lot more to the Jenkins project than just code.
For information on contributing to the Jenkins project overall, check out the [Jenkins contributing landing page](https://www.jenkins.io/participate/).

## Finding a Topic

Have a look at the [open issues](https://github.com/jenkinsci/analysis-model/issues) if you do not have a specific topic in mind.
If you are planning a larger change or a new feature, then please open an issue first, so we can discuss the idea before you invest your time.

Please do not report security vulnerabilities in public issues or pull requests.
Follow the [process of the Jenkins project](https://www.jenkins.io/security/reporting/) instead.

## Parser Implementations

New parsers and fixes for existing parsers are the most common contributions to this library.
A new parser consists of the parser itself, a descriptor that is registered in the `ParserRegistry`, and a test that reads a sample report.
Please make sure that the sample report does not contain confidential data.

## Getting Started

The build requires JDK 21 or newer. Maven is provided by the Maven wrapper:

1. Fork this repository and clone your fork.
2. Build the library without running the tests: `./mvnw -DskipTests verify`

If you want to see your changes in a running Jenkins instance, or if you want to work on several of the related plugins and libraries, then use the [development environment for the Warnings and Coverage plugins](https://github.com/uhafner/warnings-ng-plugin-devenv).
It contains a preconfigured Jenkins instance (using Docker) and a project for IntelliJ IDEA.

## Coding Guidelines

The most important conventions for code and tests, and the commands to build, test, and format the library are summarized in [AGENTS.md](AGENTS.md).
They apply to all contributions, whether you are using a coding agent or not.
A complete description of the coding style (currently only available in German) is part of a [separate repository](https://github.com/uhafner/codingstyle).

The following tools check your changes automatically during the Maven build:

- [Spotless](https://github.com/diffplug/spotless) (formatting)
- [Checkstyle](https://checkstyle.org/)
- [PMD](https://pmd.github.io/)
- [SpotBugs](https://spotbugs.github.io)
- [Error Prone](https://errorprone.info)

If you use the development environment mentioned above, then the matching formatter and inspection settings for IntelliJ IDEA are already configured.

## Using AI Tools

You can use AI tools to create your contribution.
However, you are responsible for the result: please review, understand, and test the changes before you submit them, and be prepared to answer questions about them.

## Proposing Changes

All changes are submitted and reviewed using [GitHub pull requests](https://docs.github.com/en/pull-requests):

1. Create a feature branch in your fork that is based on `main`.
2. Implement your change and add tests for it.
3. Format the sources, and run the static analysis and the affected tests, see [AGENTS.md](AGENTS.md).
4. Push the branch to your fork and create a pull request for the branch `main` of `jenkinsci/analysis-model`.
5. Describe what you changed and why, and reference the related issue if there is one.
6. Wait for the results of the CI build and the review. Push additional commits to the same branch to address the feedback, the pull request will be updated automatically.

A maintainer assigns the required labels (so the label check fails until then) and merges the pull request once it is ready.
The change is then part of the next release.

## Copyright

The Static Analysis Model and Parsers library is licensed under the [MIT license](./LICENSE).
We consider all contributions as MIT unless it is explicitly stated otherwise.
MIT-incompatible code contributions will be rejected.
Contributions under MIT-compatible licenses may also be rejected if they are not ultimately necessary.
