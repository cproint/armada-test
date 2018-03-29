# QA-Build-Acceptance-Testers

This repository contains QA Build Acceptance Tests. Currently there are 3 different Build Acceptance Testers

1. To Test UI (frontend aka browser based) functionality: Build_Acceptance_UI_Tester.java (PhantomJS/Selenium/Java/TestNG)
2. To Test Data Validation (Data integrity / data verification):  Build_Acceptance_Data_Validation_Tester.java (Java/TestNG)
3. To Test RESTAPIs (To validate output from RESTAPIs): Build_Acceptance_Rest_API_Tester.java (RestAssured/Java/TestNG)

The Goal: The above Testers (aka Test Cases under each Testers) should pass before a new build is being deployed on to QA env (Amazon Dev/Test) machine.

This is owned by QA Team at AMS.
