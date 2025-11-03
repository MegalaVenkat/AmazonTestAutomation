package utilities;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

import java.awt.Desktop;
import java.io.File;
import java.io.InputStream;
import java.util.Properties;

public class ExtentManager {

    private static ExtentReports extent;
    private static Properties props = new Properties();

    static {
        try (InputStream in = ExtentManager.class.getClassLoader().getResourceAsStream("config.properties")) {
            props.load(in);
        } catch (Exception e) {
            System.out.println("Could not load config.properties: " + e.getMessage());
        }
    }

    public static ExtentReports getInstance() {
        if (extent == null) {
            String reportPath = System.getProperty("user.dir") + "/test-output/ExtentReport.html";
            ExtentSparkReporter spark = new ExtentSparkReporter(reportPath);
            spark.config().setTheme(Theme.STANDARD);
            spark.config().setDocumentTitle("Amazon Automation Report");
            spark.config().setReportName("Cucumber BDD Execution");
            extent = new ExtentReports();
            extent.attachReporter(spark);
        }
        return extent;
    }

    public static void openReportIfConfigured() {
        try {
            boolean open = Boolean.parseBoolean(props.getProperty("openReportAfterRun", "false"));
            if (open) {
                File htmlFile = new File(System.getProperty("user.dir") + "/test-output/ExtentReport.html");
                if (htmlFile.exists()) {
                    if (Desktop.isDesktopSupported()) {
                        Desktop.getDesktop().browse(htmlFile.toURI());
                    }
                }
            }
        } catch (Exception e) {
            System.out.println("Unable to open report automatically: " + e.getMessage());
        }
    }
}
