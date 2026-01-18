# Enterprise DevSecOps Pipeline Framework

This project contains a modular Jenkins shared library for building and deploying applications to AWS and Azure.

## Project Structure

- `vars/`: This directory contains global variables and functions that can be called directly in a `Jenkinsfile`. The main entry point is `mainPipeline.groovy`.
- `src/`: This directory contains utility classes that can be used in the pipeline scripts.
- `resources/`: This directory contains non-Groovy files, such as configuration files or scripts, that can be loaded into the pipeline using the `libraryResource` step.

## How to Use

To use this shared library in your Jenkins pipeline, you need to configure it in your Jenkins master and then import it in your `Jenkinsfile`.

**Jenkinsfile example:**

```groovy
@Library('enterprise-devsecops-pipeline-framework') _

mainPipeline {
    // Configuration for the pipeline
}
```
