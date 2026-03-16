import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class App {

    public String getGreeting() {
        return "Hello world.";
    }

    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();

        // Open SauceDemo website
        driver.get("https://www.saucedemo.com/");
        driver.manage().window().maximize();

        Thread.sleep(3000); // wait 3 seconds

        // Enter username
        driver.findElement(By.id("user-name")).sendKeys("standard_user");

        Thread.sleep(3000); // wait 3 seconds

        // Enter password
        driver.findElement(By.id("password")).sendKeys("secret_sauce");

        Thread.sleep(3000); // wait 3 seconds

        // Click login button
        driver.findElement(By.id("login-button")).click();

        Thread.sleep(3000); // wait 3 seconds

        // Print greeting
        System.out.println(new App().getGreeting());

        Thread.sleep(3000); // wait before closing

        // Close browser
        driver.quit();
    }
}
