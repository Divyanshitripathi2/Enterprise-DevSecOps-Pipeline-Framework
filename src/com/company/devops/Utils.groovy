// src/com/company/devops/Utils.groovy
package com.company.devops

class Utils implements Serializable {
    def script
    Utils(script) {
        this.script = script
    }

    def sayHello(String name) {
        script.echo "Hello, ${name}!"
    }
}
