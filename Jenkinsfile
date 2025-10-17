pipeline {
  agent {
    label 'standardv1'
  }
  options { disableConcurrentBuilds() }

  environment {
    containerRegistryCredentials = credentials('ARTIFACTORY_PUBLISH')
    containerRegistry = 'jack.hc-sc.gc.ca'
    containerRegistryPull = 'jack.hc-sc.gc.ca'
  }

  stages {
    stage('Setup') {
      steps {
        checkout scm
        script {
          // Setup Artifactory connection
          artifactoryServer = Artifactory.server 'default'

          // docker
          artifactoryDocker = Artifactory.docker server: artifactoryServer

          // gradle
          artifactoryGradle = Artifactory.newGradleBuild()
          artifactoryGradle.useWrapper = true
          artifactoryGradle.usesPlugin = true
          artifactoryGradle.deployer.deployArtifacts = true
          artifactoryGradle.deployer repo: 'gradle-local', server: artifactoryServer
          artifactoryGradle.resolver repo: 'maven-central-cache', server: artifactoryServer

          buildInfo = Artifactory.newBuildInfo()
        }
      }
    }


    stage("Build") {
      steps {
        sh './gradlew clean build -x test'
        stash name: 'api', includes: 'api/build/libs/*.*'
        stash name: 'external', includes: 'external/build/libs/*.*'
      }
    }

    stage('Publish') {
      stages {
        stage('Publish') {
          stages {
            stage('Setup') {
              steps {
                script {
                  def subProperties = readProperties  file: "api/env.properties"

                  //Get basic meta-data
                  appGroup = subProperties.APPLICATION_GROUP
                  appName = subProperties.APPLICATION_NAME
                  appVersion = subProperties.APPLICATION_VERSION
                  buildId = subProperties.APPLICATION_BUILD_NUMBER
                  version = appVersion + "." + (buildId ? buildId : "MANUAL-BUILD")
                  module = appGroup
                }
              }
            }

            stage("Publish to Artifactory") {
              steps {
                script {
                  unstash name: 'api'
                  def buildInfoTemp
                  buildInfoTemp = artifactoryGradle.run rootDir: ".", buildFile: 'build.gradle', tasks: ":api:artifactoryPublish"
                  artifactoryServer.publishBuildInfo buildInfoTemp
                }
                script {
                  unstash name: 'external'
                  def buildInfoTemp
                  buildInfoTemp = artifactoryGradle.run rootDir: ".", buildFile: 'build.gradle', tasks: ":external:artifactoryPublish"
                  artifactoryServer.publishBuildInfo buildInfoTemp
                }
              }
            }
          }
        }
      }
    }
  }
  post {
    cleanup {
      script {
        cleanWs()
      }
    }
  }
}