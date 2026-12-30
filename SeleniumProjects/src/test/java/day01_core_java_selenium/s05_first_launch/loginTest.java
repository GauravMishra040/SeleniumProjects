package day01_core_java_selenium.s05_first_launch;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class loginTest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		// Create ChromeDriver instance
        WebDriver driver = new ChromeDriver();

        // Open a website
        driver.get("https://www.google.com");

        // Maximize browser window
        driver.manage().window().maximize();

        // Print page title
        System.out.println(driver.getTitle());

        // Close browser
        driver.quit();

	}

}

