package pages.web;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import utils.ConfigReader;

import java.time.Duration;

public class BookPage {

    private final WebDriverWait wait;

    private final By bookTitle =
            By.cssSelector(".product_main h1");

    private final By bookPrice =
            By.cssSelector(".product_main .price_color");

    private final By availability =
            By.cssSelector(".product_main .availability");

    public BookPage(WebDriver driver) {
        this.wait = new WebDriverWait(
                driver,
                Duration.ofSeconds(
                        Long.parseLong(ConfigReader.get("timeout"))
                )
        );
    }

    public String getBookTitle() {
        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(bookTitle)
        ).getText();
    }

    public String getBookPrice() {
        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(bookPrice)
        ).getText();
    }

    public String getAvailability() {
        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(availability)
        ).getText();
    }
}
