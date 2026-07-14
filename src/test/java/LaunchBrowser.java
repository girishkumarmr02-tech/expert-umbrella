import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class LaunchBrowser {

    @Test
    public void launchGoogle() {

        WebDriverManager.chromedriver().setup();

        WebDriver driver = new ChromeDriver();

        driver.get("https://girish-mr-automation-1018506302493.asia-southeast1.run.app");

        System.out.println(driver.getTitle());

      //  driver.quit();
    }
}