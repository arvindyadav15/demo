import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class PopUpAuth {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		System.setProperty("webdriver.driver.chrome", "C/eclipse/chromedriver/chromedriver.exe");
		WebDriver driver = new ChromeDriver(); 
		String username = "admin";
		String password = "admin";
		String URL = "https://" +username +":" +password +"@"+"the-internet.herokuapp.com/basic_auth";
		driver.get(URL);
		
		

	}

}
