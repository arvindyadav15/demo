import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import java.io.File;
import java.io.IOException;
import org.apache.commons.io.FileUtils; // Make sure to include Apache Commons IO in your project

public class ScreenshotExample {

    private static Object FileUtils;

	public static void main(String[] args) {
        // Set up ChromeDriver path (adjust as needed)
        System.setProperty("webdriver.chrome.driver", "path/to/chromedriver.exe"); 

        WebDriver driver = new ChromeDriver();

        try {
            driver.get("https://www.example.com"); // Navigate to a website

            // Cast WebDriver to TakesScreenshot
            TakesScreenshot ts = (TakesScreenshot) driver;

            // Capture the screenshot as a File
            File screenshotFile = ts.getScreenshotAs(OutputType.FILE);

            // Define the destination path
            String destinationPath = "C:\\screenshots\\example_screenshot.png"; 
            File destFile = new File(destinationPath);

            // Copy the screenshot to the destination
            FileUtils.
            copyFile(screenshotFile, destFile);

            System.out.println("Screenshot saved successfully at: " + destinationPath);

        } catch (IOException e) {
            System.err.println("Error saving screenshot: " + e.getMessage());
        } finally {
            driver.quit();
        }
    }
}