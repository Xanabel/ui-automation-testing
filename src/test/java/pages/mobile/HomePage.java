package pages.mobile;

import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import utils.ConfigReader;

import java.time.Duration;

public class HomePage {

    private final WebDriverWait wait;

    private final By navigationBar =
            By.id("org.wikipedia:id/main_nav_bar");

    private final By searchTab = By.xpath(
            "//*[@resource-id='org.wikipedia:id/main_nav_bar']" +
                    "//*[@text='Search']"
    );

    private final By searchButton = By.xpath(
            "//*[@resource-id='org.wikipedia:id/main_nav_bar']" +
                    "//*[@text='Search']/ancestor::*[@clickable='true'][1]"
    );

    public HomePage(AndroidDriver driver) {

        this.wait = new WebDriverWait(
                driver,
                Duration.ofSeconds(
                        Long.parseLong(
                                ConfigReader.get("mobile.timeout"))
                )
        );
    }

    public boolean isHomePageDisplayed() {

        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        navigationBar)
        ).isDisplayed();
    }

    public boolean isSearchAvailable() {

        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        searchTab)
        ).isDisplayed();
    }


    public void openSearch() {

        wait.until(d -> {

            By searchCard =
                    By.id("org.wikipedia:id/search_card");

            By searchInput =
                    By.id("org.wikipedia:id/search_src_text");

            By articleSearch =
                    By.id("org.wikipedia:id/page_toolbar_button_search");

            if (d.findElements(searchCard)
                    .stream().anyMatch(e -> e.isDisplayed())
                    || d.findElements(searchInput)
                    .stream().anyMatch(e -> e.isDisplayed())) {
                return true;
            }

            for (var element : d.findElements(searchButton)) {
                if (element.isDisplayed()) {
                    element.click();
                    return true;
                }
            }

            for (var element : d.findElements(articleSearch)) {
                if (element.isDisplayed()) {
                    element.click();
                    return true;
                }
            }

            return false;
        });
    }

}
