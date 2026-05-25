import org.openqa.selenium.By;
        import org.openqa.selenium.WebDriver;
        import org.openqa.selenium.WebElement;
        import org.openqa.selenium.chrome.ChromeDriver;
        import org.openqa.selenium.support.ui.ExpectedConditions;
        import org.openqa.selenium.support.ui.Select;
        import org.openqa.selenium.support.ui.WebDriverWait;

        import java.time.Duration;
        import java.util.List;

public class relativexpathtest5 {
    public static void main(String[] args) {
        System.setProperty("webdriver.chrome.driver", "C:\\Users\\vikram\\Downloads\\chromedriver-win32 (4)\\chromedriver-win32\\chromedriver.exe");
        WebDriver driver = new ChromeDriver();
        driver.get("https://qatunes.ccbp.tech/");
        WebElement dropdownel = driver.findElement(By.xpath("//select[@id='genre']"));
        Select genreselect = new Select(dropdownel);
        genreselect.selectByValue("pop");
        WebElement getbtnel = driver.findElement(By.xpath("//button[@id='getButton']"));
        getbtnel.click();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//li[@class='song-title']")));
        List<WebElement> songtitlesel = driver.findElements(By.xpath("//li[@class='song-title']"));
        System.out.println(songtitlesel.size() + " songs displayed ");
        genreselect.selectByValue("rock");
        getbtnel.click();
        WebDriverWait wait2 = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait2.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//li[@class='song-title']")));
        List<WebElement> songtitlesel2 = driver.findElements(By.xpath("//li[@class='song-title']"));
        System.out.println(songtitlesel2.size() + " songs displayed ");
        driver.quit();
    }
}
