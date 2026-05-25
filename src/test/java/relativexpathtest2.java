import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class relativexpathtest2 {
    public static void main(String[] args) {
        System.setProperty("webdriver.chrome.driver", "C:\\Users\\vikram\\Downloads\\chromedriver-win32 (4)\\chromedriver-win32\\chromedriver.exe");
        WebDriver driver = new ChromeDriver();
        driver.get("https://qabloglist.ccbp.tech/");
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//li[@class='blog-item']")));
        List<WebElement> blogs = driver.findElements(By.xpath("//li[@class='blog-item']"));
        if (blogs.size() == 5) {
            System.out.println("5 Blog Items Found " + blogs.size());
        } else {
            System.out.println("Mismatch in Blog Item Count");
        }
        List<WebElement> blogtitles = driver.findElements(By.xpath("//h1[@class='blog-title']"));
        if (blogtitles.size() == 5) {
            System.out.println("5 Blog titles Found " + blogs.size());
        } else {
            System.out.println("Mismatch in Blog title Count");
        }
        List<WebElement> blogdescription = driver.findElements(By.xpath("//p[@class='blog-description']"));
        if (blogdescription.size() == 5) {
            System.out.println("5 Blog description Found " + blogs.size());
        } else {
            System.out.println("Mismatch in Blog description Count");
        }
        driver.quit();

    }
}