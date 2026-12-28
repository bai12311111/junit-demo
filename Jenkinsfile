// Jenkins Pipeline 声明式脚本：拉取代码 -> 编译 -> 运行 JUnit 测试 -> 归档测试报告
// 熟悉 Jenkins 工具使用
pipeline {
    agent any

    tools {
        maven 'maven-3.9'
        jdk 'jdk-11'
    }

    stages {
        stage('Checkout') {
            steps {
                echo '从 Git 仓库拉取代码'
                checkout scm
            }
        }

        stage('Build') {
            steps {
                sh 'mvn clean package -DskipTests'
            }
        }

        stage('Test') {
            steps {
                sh 'mvn test'
            }
            post {
                always {
                    junit 'target/surefire-reports/TEST-*.xml'
                }
            }
        }
    }

    post {
        success {
            echo '所有单元测试通过，构建成功！'
        }
        failure {
            echo '存在测试失败，请检查日志！'
        }
    }
}
