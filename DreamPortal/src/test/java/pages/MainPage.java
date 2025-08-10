package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.Iterator;
import java.util.Set;

public class MainPage {

    private WebDriver driver;
    private By loadingAnimation = By.id("loadingAnimation");
    private By mainContent = By.id("mainContent");
    private By dreamButton = By.id("dreamButton");

    public String mainWindow;
    public String dreamsDiaryWindow;
    public String dreamsTotalWindow;

    public MainPage(WebDriver driver) {
        this.driver = driver;
    }

    public boolean isMainContentDisplayed() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        wait.until(ExpectedConditions.invisibilityOfElementLocated(loadingAnimation));
        WebElement content = wait.until(ExpectedConditions.visibilityOfElementLocated(mainContent));
        return content.isDisplayed();
    }

    public boolean isDreamButtonDisplayed() {
        return driver.findElement(dreamButton).isDisplayed();
    }

    public void clickDreamsButtonAndGetWindows() {
        mainWindow = driver.getWindowHandle();
        driver.findElement(dreamButton).click();

        Set<String> allWindows = driver.getWindowHandles();
        Iterator<String> it = allWindows.iterator();

        while (it.hasNext()) {
            String handle = it.next();
            if (!handle.equals(mainWindow)) {
                driver.switchTo().window(handle);
                String title = driver.getTitle();
                if (title.contains("Dreams Diary")) {
                    dreamsDiaryWindow = handle;
                } else if (title.contains("Dreams Total")) {
                    dreamsTotalWindow = handle;
                }
            }
        }
        driver.switchTo().window(mainWindow);
    }
}
