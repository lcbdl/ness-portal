# sdp

0. prerequisites
   1. install vs code and make sure addon DevContainers has been installed\
      <img width="300px" src="./Docs/images/devcontainers.png" alt="/dev containers png" />
   2. create a .gradle folder at user's home folder(i.e., /home/hcuser) and change its mode
   ```
     cd ~
     mkdir .gradle
     chmod -R 777 .gradle
   ```
1. checkout source code
   ```shell
      git clone https://github.hc-sc.gc.ca/hs/sdp.git
   ```
2. naviate the checked out folder and open the folder in vs code
   ```shell
      code .
   ```
3. when the vs code is open, click the 'Reopen in Container'\
   <img width="300px" src="./Docs/images/open_in_container.png" alt="/open_in_container png" />

   - if this doesn't show up, we can always use the following command to reopen the workspace(menu 'View'-> 'Command Palette')
     <img width="300px" src="./Docs/images/reopen_in_container.png" alt="/open_in_container png" />

   (if VSCode reports 'Gradle error'(at the buttom of of VSCode), and the error is something like this:'It is currently in use by another Gradle instance', \
   then close VSCode and run the following command:

   ```
      find ~/.gradle -type f -name "*.lock" -delete
   ```

   then refresh VSCode Explorer)

4. after open in container successfully, we should see something like this:\
   <img width="300px" src="./Docs/images/addons.png" alt="/addon png" />

5. access database\

   - connect to database\
     <img width="600px" src="./Docs/images/database.png" alt="/database png" />
   - view database\
     <img width="600px" src="./Docs/images/database_view.png" alt="/view database png" />

6. run applications in debug mode\
   <img width="600px" src="./Docs/images/debug_applications.png" alt="/debug application png" /> \

   - this doesn't work for PPE, waiting for the vs code pull request being merged https://github.com/microsoft/vscode-spring-boot-dashboard/pull/339
     meanwhile, use the <img width="600px" src="/Docs/images/debug.png" alt="/debug png" />

7. use clamav docker container\

   - uncomment clamav service at .devcontainer/docker-compose.yml, and rebuild devcontainer\
   - change conf/sdp-external.properties to use the local claimav-api service:\

   ```
      #operation.clamAVURL=https://int-services3.dev.hc-sc.gc.ca/SDPServices
      operation.clamAVURL=http://localhost:8081
   ```

8. run build

   - run build without test, which will compile all required files

   ```shell
      gradle clean build -x test -x testCodeCoverageReport
   ```

   - run the following command to build images

   ```shell
     gradle bootBuildImage
   ```

   - build e2e docker image with PlayWright

   ```shell
     docker build test/ -t e2e
   ```

   - run the following command to run tests, include unit tests, integration tests and system tests(with test containers) and generate code coverage report

   ```shell
     # run all kinds of tests
     gradle test

     #or run partial test, for example, one test:
     gradle :external:test --tests ca.gc.hc.sdp.tests.controllers.DashboardControllerIntegrationTest.testResponseHubPage

     # run playwright tests
     gradle :external:test --tests ca.gc.hc.sdp.tests.controllers.DashboardControllerIntegrationTest.runPlayWrightTestSuits
     # the playwright test result will be at  external/build/ctrf-report.json


   ```

   - run the following command to run tests, include unit tests, integration tests and system tests(with test containers), generate code coverage report

   ```shell
   gradle check

   #the report will be at build/reports/jacoco/testCodeCoverageReport/html/index.html
   ```

9. make sure run the following command before each commit/push

   ```shell
      gradle clean build -x test -x testCodeCoverageReport
   ```

10. run playwright tests in DevContainer(currently only work with firefox)

```shell
  cd test

  # run playwright test against local server
  ENV=LOCAL npx playwright test --project=firefox
  ENV=LOCAL npx playwright test --project=firefox --ui --ui-host=0.0.0.0

  # run particular test
  ENV=LOCAL npx playwright test NESS/tests/active-stop-shipments.spec.ts  --project=firefox --ui --ui-host=0.0.0.0


   # run playwright test against DEV server
  ENV=DEV npx playwright test --project=firefox
  ENV=DEV npx playwright test --project=firefox --ui --ui-host=0.0.0.0

   # at Windows Powershell:
   npx cross-env ENV=LOCAL playwright test --project=chromium
   npx cross-env ENV=DEV playwright test --project=chromium --ui --ui-host=0.0.0.0

```

11. if we need to re-generate auditing table DDLs, we can add the following to launch.json and then run 'ExportAuditScript' at "Run and Debug"

```
{
   "type": "java",
   "name": "ExportAuditScript",
   "request": "launch",
   "mainClass": "ca.gc.hc.sdp.api.tool.ExportAuditScript"
},
```

12. build the release

1) update api/env.properties and external/env.properties with build information
2) push the change to git
3) find the release packages at
   https://jack.hc-sc.gc.ca/artifactory/webapp/#/builds/ (search 'sdp' to find the builds)
   (there are two entries with same Build ID, one is for external, the other is for api)
