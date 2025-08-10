package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class DreamsTotalPage {

    private WebDriver driver;

    public DreamsTotalPage(WebDriver driver) {
        this.driver = driver;
    }

    public int getStatValue(String statName) {
        String xpath = "//table[@id='dreamsTotal']//tbody/tr[td[1][normalize-space()='" + statName + "']]/td[2]";
        return Integer.parseInt(driver.findElement(By.xpath(xpath)).getText().trim());
    }
}
