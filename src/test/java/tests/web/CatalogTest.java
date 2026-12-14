package tests.web;

import org.testng.Assert;
import org.testng.annotations.Test;
import pages.web.BookPage;
import pages.web.CatalogPage;

public class CatalogTest extends BaseWebTest {

    @Test(description = "WEB-01. Проверка главной страницы")
    public void checkHomePageTest() {

        CatalogPage catalogPage = new CatalogPage(driver);

        Assert.assertEquals(
                catalogPage.getPageHeading(),
                "All products",
                "Некорректный заголовок страницы"
        );

        Assert.assertTrue(
                catalogPage.getBooksCount() > 0,
                "В каталоге отсутствуют книги"
        );
    }

    @Test(description = "WEB-02. Переход в категорию Travel")
    public void checkCategoryTest() {

        CatalogPage catalogPage = new CatalogPage(driver);

        catalogPage.openCategory("Travel");

        Assert.assertEquals(
                catalogPage.getPageHeading(),
                "Travel",
                "Открылась неправильная категория"
        );

        Assert.assertTrue(
                catalogPage.getBooksCount() > 0,
                "Категория не содержит книг"
        );
    }

    @Test(description = "WEB-03. Открытие карточки книги")
    public void checkBookDetailsTest() {

        CatalogPage catalogPage = new CatalogPage(driver);

        String expectedTitle = catalogPage.getFirstBookTitle();

        BookPage bookPage = catalogPage.openFirstBook();

        Assert.assertEquals(
                bookPage.getBookTitle(),
                expectedTitle,
                "Название книги не соответствует выбранной"
        );
    }

    @Test(description = "WEB-04. Проверка цены и наличия книги")
    public void checkBookInformationTest() {

        CatalogPage catalogPage = new CatalogPage(driver);

        String expectedPrice = catalogPage.getFirstBookPrice();

        BookPage bookPage = catalogPage.openFirstBook();

        Assert.assertEquals(
                bookPage.getBookPrice(),
                expectedPrice,
                "Цена книги не соответствует цене в каталоге"
        );

        Assert.assertTrue(
                bookPage.getBookPrice().matches("£\\d+\\.\\d{2}"),
                "Некорректный формат цены"
        );

        Assert.assertTrue(
                bookPage.getAvailability().contains("In stock"),
                "Книга отсутствует в наличии"
        );
    }

    @Test(description = "WEB-05. Переход на следующую страницу")
    public void checkPaginationTest() {

        CatalogPage catalogPage = new CatalogPage(driver);

        String firstBookBefore =
                catalogPage.getFirstBookTitle();

        catalogPage.goToNextPage();

        Assert.assertTrue(
                catalogPage.getCurrentPage().startsWith("Page 2 of"),
                "Не удалось перейти на вторую страницу"
        );

        Assert.assertNotEquals(
                catalogPage.getFirstBookTitle(),
                firstBookBefore,
                "Содержимое каталога не изменилось"
        );
    }

    @Test(description = "WEB-06. Возврат на главную страницу")
    public void checkReturnToHomePageTest() {

        CatalogPage catalogPage = new CatalogPage(driver);

        catalogPage.openCategory("Travel");

        Assert.assertEquals(
                catalogPage.getPageHeading(),
                "Travel",
                "Категория не открылась"
        );

        catalogPage.goToHomePage();

        Assert.assertEquals(
                catalogPage.getPageHeading(),
                "All products",
                "Не удалось вернуться на главную страницу"
        );
    }
}
