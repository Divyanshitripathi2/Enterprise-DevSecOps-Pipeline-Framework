// vars/dastScan.groovy
def call(Map config) {
    echo "Performing DAST scan..."
    // Example using a generic DAST tool
    withCredentials([
        // DAST tool credentials here
    ]) {
        def result = sh(script: 'dast-scanner --target ${config.appUrl} --profile "full-scan"', returnStatus: true)
        if (result != 0) {
            return "FAIL"
        }
    }
    return "SUCCESS"
}
