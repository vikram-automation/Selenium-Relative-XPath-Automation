import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class relativexpathtest1 {
    public static void main(String[]args){
        System.setProperty("webdriver.chrome.driver","C:\\Users\\vikram\\Downloads\\chromedriver-win32 (4)\\chromedriver-win32\\chromedriver.exe");
        WebDriver driver = new ChromeDriver();
        driver.get("https://rahulnxttrendz.ccbp.tech/login");
        WebElement  usernameel = driver.findElement(By.xpath("//input[@id='username']"));
        usernameel.sendKeys("rahul");
        WebElement passwordel = driver.findElement(By.xpath("//input[@id='password']"));
        passwordel.sendKeys("rahul@2021");
        WebElement loginbtnel = driver.findElement(By.xpath("//button[@type='submit']"));
        loginbtnel.click();
        String expectedurl = "https://rahulnxttrendz.ccbp.tech/";
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.urlToBe(expectedurl));
        String currenturl = driver.getCurrentUrl();
        if (expectedurl.equals(currenturl)){
            System.out.println("login page navifation successfull");
            System.out.println(driver.getTitle());
        }
        WebElement shopnowbtnel = driver.findElement(By.xpath("//button[@class='shop-now-button']"));
        shopnowbtnel.click();
        String productpageurl = "https://rahulnxttrendz.ccbp.tech/products";
        WebDriverWait wait2 = new WebDriverWait(driver,Duration.ofSeconds(10));
        wait2.until(ExpectedConditions.urlToBe(productpageurl));
        String currenturl2 = driver.getCurrentUrl();
        if(productpageurl.equals(currenturl2)){
            System.out.println("Navigation to products page was successfull");
        }
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//ul[@class='products-list']")));

        // Verify the display of products on the products page
        List<WebElement> products = driver.findElements(By.xpath("//li[@class='product-item']"));

        if (products.size() > 0) {
            System.out.println("Products are displayed successfully on the products page: "+ products.size());
        } else {
            System.out.println("No products found on the products page.");
        }
        driver.quit();
    }
}
