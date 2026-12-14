package pages.mobile;

import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import utils.ConfigReader;

import java.time.Duration;

public class ArticlePage {

    private final WebDriverWait wait;

    private final By articleContent =
            By.id("org.wikipedia:id/page_fragment");

    private final By articleTitle = By.xpath(
            "//*[@resource-id='pcs']" +
                    "/android.view.View[1]/android.widget.TextView[1]"
    );

    private final By contentsButton =
            By.id("org.wikipedia:id/page_contents");

    private final By findInArticleButton =
            By.id("org.wikipedia:id/page_find_in_article");

    public ArticlePage(AndroidDriver driver) {

        this.wait = new WebDriverWait(
                driver,
                Duration.ofSeconds(
                        Long.parseLong(
                                ConfigReader.get("mobile.timeout"))
                )
        );
    }

    public boolean isArticleDisplayed() {

        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        articleContent)
        ).isDisplayed();
    }

    public String getArticleTitle() {

        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        articleTitle)
        ).getText();
    }

    public boolean isFindInArticleAvailable() {

        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        findInArticleButton)
        ).isDisplayed();
    }

    public void openContents() {

        wait.until(
                ExpectedConditions.elementToBeClickable(
                        contentsButton)
        ).click();
    }
}
