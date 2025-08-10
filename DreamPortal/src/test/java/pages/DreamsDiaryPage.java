package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;

public class DreamsDiaryPage {

    private WebDriver driver;
    private By diaryRows = By.xpath("//table[@id='dreamsDiary']//tbody/tr");
    private By dreamTypeCells = By.xpath("//table[@id='dreamsDiary']//tbody/tr/td[3]");
    private By dreamNameCells = By.xpath("//table[@id='dreamsDiary']//tbody/tr/td[1]");

    public DreamsDiaryPage(WebDriver driver) {
        this.driver = driver;
    }

    public int getRowCount() {
        return driver.findElements(diaryRows).size();
    }

    public boolean areAllDreamTypesValid() {
        List<WebElement> types = driver.findElements(dreamTypeCells);
        for (WebElement cell : types) {
            String value = cell.getText().trim();
            if (!(value.equalsIgnoreCase("Good") || value.equalsIgnoreCase("Bad"))) {
                return false;
            }
        }
        return true;
    }

    public boolean areAllCellsFilled() {
        List<WebElement> rows = driver.findElements(diaryRows);
        for (WebElement row : rows) {
            List<WebElement> cells = row.findElements(By.tagName("td"));
            for (WebElement cell : cells) {
                if (cell.getText().trim().isEmpty()) {
                    return false;
                }
            }
        }
        return true;
    }

    public int countDreamOccurrences(String dreamName) {
        int count = 0;
        List<WebElement> names = driver.findElements(dreamNameCells);
        for (WebElement cell : names) {
            if (cell.getText().trim().equalsIgnoreCase(dreamName)) {
                count++;
            }
        }
        return count;
    }
}
