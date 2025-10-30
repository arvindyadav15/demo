import java.io.IOException;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class UploadFile {

	public static void main(String[] args) throws InterruptedException, IOException {
		// TODO Auto-generated method stub
		System.setProperty("webdriver.driver.chrome", "C/eclipse/chromedriver/chromedriver.exe");
		WebDriver driver = new ChromeDriver(); 
		driver.get("https://www.ilovepdf.com/word_to_pdf");
		driver.findElement(By.linkText("Select WORD files")).click();
		Thread.sleep(1000);
		Runtime.getRuntime().exec("C:\\Users\\Arvind\\FileUpload.exe"); 
		
		
		
		
		

	}

}
