# Assignment 5: Scripted CI Pipeline for Java Project

## Objective

The objective of this assignment is to create a **Scripted Jenkins CI Pipeline** for a Java-based project.

The pipeline performs code checkout, code stability analysis, code quality analysis, code coverage analysis, report generation, artifact publishing, and Slack/Email notifications.

The pipeline also provides users with options to skip different scans during build execution.

---

## Project Used

**Project:** Spring3HibernateApp

**GitHub Repository:** `https://github.com/opstree/spring3hibernate.git`

**Branch:** `master`

**Technology:** Java, Maven

---

## Pipeline Stages

The pipeline contains the following stages:

1. Code Checkout
2. Code Stability Analysis
3. Code Quality Analysis
4. Code Coverage Analysis
5. Generate Quality & Analysis Report
6. Approval Before Publishing
7. Publish Artifacts
8. Slack Notification
9. Email Notification

---

![alt text](./images/image-3.png)

## Pipeline Flow

```text
                    Code Checkout
                         |
                         v
                +-------------------+
                |   Parallel Scans  |
                +-------------------+
                  /        |        \
                 /         |         \
                v          v          v
        Code Stability  Code Quality  Code Coverage
                \         |         /
                 \        |        /
                  +-------+-------+
                          |
                          v
                Generate Reports
                          |
                          v
                   Approval Stage
                    /          \
                   /            \
               Approved        Denied
                  |               |
                  v               v
            Publish Artifact    Stop Publish
                  |
                  v
          Slack + Email Notification
```

---

## Build Parameters

The user can control the scans using build parameters.

![alt text](./images/image-1.png)

### RUN_STABILITY_SCAN

If enabled, the Code Stability scan will execute.

If disabled, the Code Stability scan will be skipped.

### RUN_QUALITY_SCAN

If enabled, the Code Quality Analysis will execute.

If disabled, the Code Quality Analysis will be skipped.

### RUN_COVERAGE_SCAN

If enabled, the Code Coverage Analysis will execute.

If disabled, the Code Coverage Analysis will be skipped.

---

## Parallel Execution

The following scans are executed in parallel:

* Code Stability Analysis
* Code Quality Analysis
* Code Coverage Analysis

Running these stages in parallel helps reduce the overall pipeline execution time.

---

![alt text](./images/image-6.png)

## Code Stability Analysis

The pipeline runs Maven tests to verify the stability of the application.

Example command:

```bash
mvn test
```

---

## Code Quality Analysis

The pipeline performs code quality analysis using Maven Checkstyle.

Example command:

```bash
mvn checkstyle:checkstyle
```

---

## Code Coverage Analysis

The pipeline generates code coverage using JaCoCo.

Example command:

```bash
mvn test jacoco:report
```

---

## Generate Report

After the parallel scans are completed, the pipeline generates and collects the required reports.

The generated reports are stored in the Jenkins workspace and can be viewed from the Jenkins build.

---
![alt text](./images/image.png)

## Approval Before Publishing

Before publishing the artifact, Jenkins asks for manual approval.

The user can select:

* **Approve** – Artifact publishing continues.
* **Deny** – Artifact publishing is skipped/stopped.

This approval step prevents an artifact from being published without manual confirmation.

---

## Publish Artifacts

If the approval is successful, the generated Java artifact is published/archived in Jenkins.

For example:

```text
target/*.war
```

The artifact can then be accessed from the Jenkins build's **Artifacts** section.

---

## Notifications

The pipeline sends notifications after the build.

### Slack Notification

Slack notification is sent for:

* Successful build
* Failed build
* Publication result

![alt text](./images/image-5.png)

### Email Notification

Email notification is sent after the pipeline execution with the build status.

---

![alt text](./images/image-4.png)

## Tools Used

| Tool       | Purpose                |
| ---------- | ---------------------- |
| Jenkins    | CI/CD Pipeline         |
| Git        | Source Code Management |
| GitHub     | Source Code Repository |
| Java       | Application            |
| Maven      | Build and Test         |
| Checkstyle | Code Quality           |
| JaCoCo     | Code Coverage          |
| Slack      | Build Notification     |
| Email      | Build Notification     |

---

## Expected Result

The Jenkins pipeline should:

* Checkout the Java project.
* Provide options to skip individual scans.
* Run enabled scans in parallel.
* Generate quality and coverage reports.
* Ask for manual approval before publishing.
* Publish the artifact only after approval.
* Send Slack notification.
* Send Email notification.
* Show the final build status in Jenkins.

---

## Conclusion

This assignment demonstrates how to create a **Scripted Jenkins CI Pipeline** for a Java application with parallel execution, configurable scans, report generation, manual approval, artifact publishing, and notification mechanisms.