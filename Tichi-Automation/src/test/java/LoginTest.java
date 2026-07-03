import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class LoginTest {

    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();

        driver.manage().window().maximize();

        driver.get("https://tichi-app-webapp-stage.web.app/login");

        driver.findElement(By.id("email"))
              .sendKeys("abinayasrig2@gmail.com");

        driver.findElement(By.id("password"))
              .sendKeys("QaTest@2026");

        driver.findElement(By.id("loginButton"))
              .click();

        System.out.println("Login Successful");

        driver.quit();
    }
}