ParaBank-Automation (Full)
==================

This is an enhanced Maven-based Java Selenium TestNG automation project for the ParaBank demo application.
It follows the Page Object Model and includes TestNG tests that cover the 25 sample test cases you listed.
It also uses a Scanner in TestNGRunner to allow runtime selection of the browser.

How to run:
1. Install Java 11+ and Maven.
2. Unzip the project and open a terminal at the project root (where pom.xml is).
3. To run via Maven (default browser from resources/config.properties):
   mvn clean test -Dsurefire.useFile=false
4. To run via the TestNGRunner (interactive, uses Scanner):
   mvn -q -Dexec.mainClass="com.parabank.suites.TestNGRunner" -Dexec.classpathScope=test org.codehaus.mojo:exec-maven-plugin:3.0.0:java
   Or run TestNGRunner.main from your IDE. Runner will prompt you to enter browser (chrome/firefox).
Notes:
- WebDriverManager handles driver binaries.
- Screenshots of failures will be saved under output/screenshots/
- Test data Excel is at resources/testdata.xlsx
- Some checks are defensive: if the ParaBank site structure varies, tests try to proceed without hard failing.
- You can expand assertions and tweak locators depending on runtime behaviour.
