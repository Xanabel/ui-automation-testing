package tests.mobile;

import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.mobile.HomePage;
import pages.mobile.SearchPage;
import pages.mobile.ArticlePage;
import utils.ConfigReader;

import java.time.Duration;

public class WikipediaTest extends BaseMobileTest {

    private static final String SEARCH_QUERY = "Java";

    private static final String EXPECTED_ARTICLE =
            "Java (programming language)";

    private SearchPage searchForJava() {

        HomePage homePage = new HomePage(driver);
        SearchPage searchPage = new SearchPage(driver);

        homePage.openSearch();
        searchPage.openSearchInput();
        searchPage.enterSearchQuery(SEARCH_QUERY);

        return searchPage;
    }

    @Test(description = "MOB-01. Проверка запуска Wikipedia")
    public void checkAppLaunchTest() {

        String expectedPackage =
                ConfigReader.get("android.appPackage");

        WebDriverWait wait = new WebDriverWait(
                driver,
                Duration.ofSeconds(
                        Long.parseLong(
                                ConfigReader.get("mobile.timeout"))
                )
        );

        String actualPackage = wait.until(d -> {

            String currentPackage = driver.getCurrentPackage();

            return expectedPackage.equals(currentPackage)
                    ? currentPackage : null;
        });

        Assert.assertEquals(
                actualPackage,
                expectedPackage,
                "Приложение Wikipedia не запустилось"
        );
    }

    @Test(description = "MOB-02. Поиск статьи Java")
    public void searchJavaArticleTest() {

        SearchPage searchPage = searchForJava();

        Assert.assertTrue(
                searchPage.isJavaArticleDisplayed(),
                "Статья Java не найдена в результатах поиска"
        );

        Assert.assertEquals(
                searchPage.getSearchQuery(),
                SEARCH_QUERY,
                "Поисковый запрос не соответствует ожидаемому"
        );
    }

    @Test(description = "MOB-03. Открытие статьи и проверка заголовка")
    public void openJavaArticleTest() {

        SearchPage searchPage = searchForJava();

        searchPage.openJavaArticle();

        ArticlePage articlePage = new ArticlePage(driver);

        Assert.assertTrue(
                articlePage.isArticleDisplayed(),
                "Экран статьи не отображается"
        );

        Assert.assertEquals(
                articlePage.getArticleTitle(),
                EXPECTED_ARTICLE,
                "Заголовок статьи не соответствует ожидаемому"
        );

        Assert.assertTrue(
                articlePage.isFindInArticleAvailable(),
                "Кнопка поиска внутри статьи отсутствует"
        );
    }

    @Test(description = "MOB-04. Очистка поискового запроса")
    public void clearSearchQueryTest() {

        SearchPage searchPage = searchForJava();

        Assert.assertEquals(
                searchPage.getSearchQuery(),
                SEARCH_QUERY,
                "Поисковый запрос не введён"
        );

        searchPage.clearSearchQuery();

        Assert.assertTrue(
                searchPage.isSearchQueryEmpty(),
                "Поле поиска не было очищено"
        );
    }
}
