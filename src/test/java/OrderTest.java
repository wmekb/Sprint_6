import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import pages.MainPage;
import pages.OrderPage;

import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class OrderTest {

    private WebDriver driver;
    private MainPage mainPage;
    private OrderPage orderPage;

    @BeforeEach
    public void setUp() {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--no-sandbox", "--headless=new", "--disable-dev-shm-usage");
        driver = new ChromeDriver(options);
        driver.get("https://qa-scooter.education-services.ru/");

        mainPage = new MainPage(driver);
        orderPage = new OrderPage(driver);
        mainPage.acceptCookies();
    }

    @ParameterizedTest
    @MethodSource("orderData")
    public void orderCanBeCreatedFromTopButton(
            String name, String surname, String address, String metro, String phone,
            String date, String rentPeriod, String comment) {

        mainPage.clickTopOrderButton();
        orderPage.fillFirstScreen(name, surname, address, metro, phone);
        orderPage.clickNextButton();
        orderPage.fillSecondScreen(date, rentPeriod, comment);
        orderPage.clickOrderButton();
        orderPage.clickYesButton();

        assertTrue(orderPage.isOrderConfirmed());
    }

    @ParameterizedTest
    @MethodSource("orderData")
    public void orderCanBeCreatedFromBottomButton(
            String name, String surname, String address, String metro, String phone,
            String date, String rentPeriod, String comment) {

        mainPage.clickBottomOrderButton();
        orderPage.fillFirstScreen(name, surname, address, metro, phone);
        orderPage.clickNextButton();
        orderPage.fillSecondScreen(date, rentPeriod, comment);
        orderPage.clickOrderButton();
        orderPage.clickYesButton();

        assertTrue(orderPage.isOrderConfirmed());
    }

    @AfterEach
    public void tearDown() {
        driver.quit();
    }

    static Stream<Arguments> orderData() {
        return Stream.of(
                Arguments.of("Иван", "Иванов", "Москва, Тверская 1", "Сокольники", "+79001112233",
                        "15.09.2026", "сутки", "Побыстрее, пожалуйста"),
                Arguments.of("Мария", "Петрова", "Санкт-Петербург, Невский 10", "Черкизовская", "89007778899",
                        "20.09.2026", "трое суток", "Позвоните за час")
        );
    }
}