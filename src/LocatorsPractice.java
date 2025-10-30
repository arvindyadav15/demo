import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import sun.jvm.hotspot.utilities.Assert;

public class LocatorsPractice {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		System.setProperty("webdriver.driver.chrome", "C/eclipse/chromedriver/chromedriver.exe");
		WebDriver driver = new ChromeDriver(); 
		driver.get("https://rahulshettyacademy.com/locatorspractice");
		driver.findElement(By.id("inputUsername")).sendKeys("rahul");
		driver.findElement(By.cssSelector("input[name='inputPassword']")).sendKeys("rahulsetty");
		driver.findElement(By.cssSelector("button.signInBtn")).click();
		Thread.sleep(1000);
		String error = driver.findElement(By.cssSelector("p.error")).getText();
		System.out.println(error);
		driver.findElement(By.linkText("Forgot your password?")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//form/input[@placeholder='Name']")).sendKeys("Arvind");
		driver.findElement(By.cssSelector("*[placeholder='Email']")).sendKeys("arv.19@gmail.com");
		driver.findElement(By.xpath("//form/input[3]")).sendKeys("9320803321");
		driver.findElement(By.cssSelector("div button:nth-child(2)")).click();
		String newPass = driver.findElement(By.cssSelector("p[class='infoMsg']")).getText();
		System.out.println(newPass);
		String[] passArry= newPass.split("'");		
		driver.findElement(By.cssSelector("div button[class*='login']")).click();
		driver.findElement(By.id("inputUsername")).sendKeys("Arvind");
		driver.findElement(By.cssSelector("input[name='inputPassword']")).sendKeys(passArry[1]);
		driver.findElement(By.cssSelector("button.signInBtn")).click();
		Thread.sleep(1000);
		String msg = driver.findElement(By.cssSelector("div h2")).getText();
		System.out.println(msg);
		driver.close();
				
		
}
	
}

