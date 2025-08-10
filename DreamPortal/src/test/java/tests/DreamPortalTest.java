package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.MainPage;
import pages.DreamsDiaryPage;
import pages.DreamsTotalPage;

public class DreamPortalTest extends BaseTest {

    MainPage mainPage;
    DreamsDiaryPage diaryPage;
    DreamsTotalPage totalPage;

    @Test(priority = 1)
    public void verifyMainContent() {
        mainPage = new MainPage(driver);
        Assert.assertTrue(mainPage.isMainContentDisplayed(), "❌ Main content not displayed");
        Assert.assertTrue(mainPage.isDreamButtonDisplayed(), "❌ Dreams button not displayed");
    }

    @Test(priority = 2)
    public void openWindows() {
        mainPage.clickDreamsButtonAndGetWindows();
    }

    @Test(priority = 3)
    public void verifyDreamsDiary() {
        driver.switchTo().window(mainPage.dreamsDiaryWindow);
        diaryPage = new DreamsDiaryPage(driver);

        Assert.assertEquals(diaryPage.getRowCount(), 10, "❌ Row count mismatch");
        Assert.assertTrue(diaryPage.areAllDreamTypesValid(), "❌ Invalid dream type found");
        Assert.assertTrue(diaryPage.areAllCellsFilled(), "❌ Empty cell found");
    }

    @Test(priority = 4)
    public void verifyDreamsTotalAndRecurring() {
        driver.switchTo().window(mainPage.dreamsTotalWindow);
        totalPage = new DreamsTotalPage(driver);

        Assert.assertEquals(totalPage.getStatValue("Good Dreams"), 6);
        Assert.assertEquals(totalPage.getStatValue("Bad Dreams"), 4);
        Assert.assertEquals(totalPage.getStatValue("Total Dreams"), 10);
        Assert.assertEquals(totalPage.getStatValue("Recurring Dreams"), 2);

        // Verify recurring from diary
        driver.switchTo().window(mainPage.dreamsDiaryWindow);
        int flyingCount = diaryPage.countDreamOccurrences("Flying over mountains");
        int mazeCount = diaryPage.countDreamOccurrences("Lost in maze");

        Assert.assertEquals(flyingCount, 3, "❌ Flying over mountains count mismatch");
        Assert.assertEquals(mazeCount, 2, "❌ Lost in maze count mismatch");

        driver.switchTo().window(mainPage.dreamsTotalWindow);
        Assert.assertEquals(totalPage.getStatValue("Recurring Dreams"), 2,
                "❌ Recurring Dreams count mismatch between Diary and Total table");
    }
}
