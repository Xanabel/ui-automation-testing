package pages.web;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import utils.ConfigReader;

import java.time.Duration;

public class CatalogPage {

    private final WebDriver driver;
    private final WebDriverWait wait;

    private final By pageHeading = By.tagName("h1");

    private final By bookCards =
            By.cssSelector("article.product_pod");

    private final By firstBook =
            By.cssSelector("article.product_pod h3 a");

    private final By firstBookPrice =
            By.cssSelector("article.product_pod .price_color");

    private final By nextButton =
            By.cssSelector("li.next a");

    private final By currentPage =
            By.cssSelector("li.current");

    private final By homeLink =
            By.linkText("Books to Scrape");

    public CatalogPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(
                driver,
                Duration.ofSeconds(
                        Long.parseLong(ConfigReader.get("timeout"))
                )
        );
    }

    public String getPageHeading() {
        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(pageHeading)
        ).getText();
    }

    public int getBooksCount() {
        return wait.until(
                ExpectedConditions.visibilityOfAllElementsLocatedBy(bookCards)
        ).size();
    }

    public void openCategory(String categoryName) {
        wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.linkText(categoryName))
        ).click();
    }

    public String getFirstBookTitle() {
        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(firstBook)
        ).getDomAttribute("title");
    }

    public String getFirstBookPrice() {
        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(firstBookPrice)
        ).getText();
    }

    public BookPage openFirstBook() {
        wait.until(
                ExpectedConditions.elementToBeClickable(firstBook)
        ).click();

        return new BookPage(driver);
    }

    public void goToNextPage() {
        wait.until(
                ExpectedConditions.elementToBeClickable(nextButton)
        ).click();
    }

    public String getCurrentPage() {
        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(currentPage)
        ).getText();
    }

    public void goToHomePage() {
        wait.until(
                ExpectedConditions.elementToBeClickable(homeLink)
        ).click();
    }
}

