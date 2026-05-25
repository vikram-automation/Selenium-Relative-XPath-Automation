import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.List;

public class relativexpathtest3 {
    public static void main(String[] args) {
        System.setProperty("webdriver.chrome.driver", "C:\\Users\\vikram\\Downloads\\chromedriver-win32 (4)\\chromedriver-win32\\chromedriver.exe");
        WebDriver driver = new ChromeDriver();
        driver.get("https://qakeycode.ccbp.tech/");
        WebElement userinputel = driver.findElement(By.xpath("//input[@id='userInput']"));
        userinputel.sendKeys("hello");
        List<WebElement> keycodelistitems = driver.findElements(By.xpath("//li[@class='mt-1 keycode-item']"));
        if (keycodelistitems.size() == 5) {
            System.out.println("Found Five Key Codes " + keycodelistitems.size());
        } else {
            System.out.println("Mismatch in Key Code Count");
        }
        userinputel.sendKeys("world");
        List<WebElement> keycodelistitems2 = driver.findElements(By.xpath("//li[@class='mt-1 keycode-item']"));
        if (keycodelistitems2.size() == 10) {
            System.out.println("Found ten Key Codes " + keycodelistitems2.size());
        } else {
            System.out.println("Mismatch in Key Code Count");
        }
        driver.quit();
    }
}
