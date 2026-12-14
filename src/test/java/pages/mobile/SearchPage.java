package pages.mobile;

import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import utils.ConfigReader;

import java.time.Duration;

public class SearchPage {

    private final AndroidDriver driver;
    private final WebDriverWait wait;

    private final By searchCard =
            By.id("org.wikipedia:id/search_card");

    private final By searchInput =
            By.id("org.wikipedia:id/search_src_text");

    private final By clearButton =
            By.id("org.wikipedia:id/search_close_btn");

    private final By widgetPopup =
            By.id("org.wikipedia:id/design_bottom_sheet");

    private final By closePopup = By.xpath(
            "//*[@resource-id='org.wikipedia:id/design_bottom_sheet']" +
                    "//*[@content-desc='Close']" +
                    "/ancestor::*[@clickable='true'][1]"
    );

    private final By javaArticle = By.xpath(
            "//*[@resource-id='org.wikipedia:id/fragment_search_results']" +
                    "//*[@text='Java (programming language)']"
    );

    private final By javaArticleButton = By.xpath(
            "//*[@resource-id='org.wikipedia:id/fragment_search_results']" +
                    "//*[@text='Java (programming language)']" +
                    "/ancestor::*[@clickable='true'][1]"
    );

    public SearchPage(AndroidDriver driver) {
        this.driver = driver;

        this.wait = new WebDriverWait(
                driver,
                Duration.ofSeconds(
                        Long.parseLong(
                                ConfigReader.get("mobile.timeout"))
                )
        );
    }

    public void openSearchInput() {

        wait.until(ExpectedConditions.or(
                ExpectedConditions.visibilityOfElementLocated(searchCard),
                ExpectedConditions.visibilityOfElementLocated(closePopup),
                ExpectedConditions.visibilityOfElementLocated(searchInput)
        ));

        if (driver.findElements(closePopup)
                .stream().anyMatch(WebElement::isDisplayed)) {

            wait.until(
                    ExpectedConditions.elementToBeClickable(closePopup)
            ).click();

            wait.until(
                    ExpectedConditions.invisibilityOfElementLocated(widgetPopup)
            );
        }

        if (driver.findElements(searchInput)
                .stream().anyMatch(WebElement::isDisplayed)) {
            return;
        }

        wait.until(
                ExpectedConditions.elementToBeClickable(searchCard)
        ).click();
    }

    public void enterSearchQuery(String query) {

        WebElement input = wait.until(
                ExpectedConditions.visibilityOfElementLocated(searchInput)
        );

        input.clear();
        input.sendKeys(query);
    }

    public boolean isJavaArticleDisplayed() {

        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(javaArticle)
        ).isDisplayed();
    }

    public void openJavaArticle() {

        wait.until(
                ExpectedConditions.elementToBeClickable(javaArticleButton)
        ).click();
    }

    public String getSearchQuery() {

        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(searchInput)
        ).getText();
    }

    public void clearSearchQuery() {

        wait.until(
                ExpectedConditions.elementToBeClickable(clearButton)
        ).click();
    }

    public boolean isSearchQueryEmpty() {

        return wait.until(d -> {

            WebElement input = d.findElement(searchInput);

            return input.getText().isEmpty()
                    || "true".equalsIgnoreCase(
                    input.getAttribute("showingHintText"));
        });
    }
}
