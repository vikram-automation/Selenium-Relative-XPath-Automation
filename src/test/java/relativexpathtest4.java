
import org.openqa.selenium.By;
        import org.openqa.selenium.WebDriver;
        import org.openqa.selenium.WebElement;
        import org.openqa.selenium.chrome.ChromeDriver;
        import org.openqa.selenium.support.ui.ExpectedConditions;
        import org.openqa.selenium.support.ui.WebDriverWait;

        import java.time.Duration;
        import java.util.List;

public class relativexpathtest4 {
    public static void main(String[] args) {
        System.setProperty("webdriver.chrome.driver", "C:\\Users\\vikram\\Downloads\\chromedriver-win32 (4)\\chromedriver-win32\\chromedriver.exe");
        WebDriver driver = new ChromeDriver();
        driver.get("https://qawikisearch.ccbp.tech/");
        WebElement inputfeildel = driver.findElement(By.xpath("//input[@id='searchInput']"));
        inputfeildel.sendKeys("HTML");
        WebElement searchbtnel = driver.findElement(By.xpath("//button[@class='search-button']"));
        searchbtnel.click();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[@class='result-item']")));
        List<WebElement> searchel = driver.findElements(By.xpath("//div[@class='result-item']"));
        if(searchel.size()>0){
            System.out.println("Results Found " + searchel.size());
        }else{
            System.out.println("results not found");
        }
        driver.quit();
    }
}