AmazonAutomationFramework - FINAL

How to run:
1. Download and extract this ZIP.
2. Import into your IDE (IntelliJ or VS Code) as a Maven project.
3. Ensure Java 11+ is installed.
4. To override browser: mvn clean test -Dbrowser=firefox
5. To override base URL: mvn clean test -DbaseUrl=https://www.amazon.in/
6. Reports: Extent HTML at test-output/ExtentReport.html . If config openReportAfterRun=true, the report will attempt to open automatically on the machine running the tests (Desktop supported).

Notes:
- Uses WebDriverManager to manage drivers.
- Element locators may vary by region; adjust page classes if selectors don't match.
