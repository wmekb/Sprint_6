package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class OrderPage {

    private final WebDriver driver;

    // --- Первый экран «Для кого самокат» ---
    private final By nameField = By.xpath(".//input[@placeholder='* Имя']");
    private final By surnameField = By.xpath(".//input[@placeholder='* Фамилия']");
    private final By addressField = By.xpath(".//input[@placeholder='* Адрес: куда привезти заказ']");
    private final By metroField = By.xpath(".//input[@placeholder='* Станция метро']");
    private final By phoneField = By.xpath(".//input[@placeholder='* Телефон: на него позвонит курьер']");
    private final By nextButton = By.xpath(".//button[text()='Далее']");

    // --- Второй экран «Про аренду» ---
    private final By dateField = By.xpath(".//input[@placeholder='* Когда привезти самокат']");
    private final By rentPlaceholder = By.className("Dropdown-placeholder");
    private final By colorBlackCheckbox = By.id("black");
    private final By commentField = By.xpath(".//input[@placeholder='Комментарий для курьера']");
    private final By orderButton = By.xpath(".//div[starts-with(@class,'Order_Buttons')]//button[text()='Заказать']");

    // --- Модалка подтверждения и окно успеха ---
    private final By yesButton = By.xpath(".//button[text()='Да']");
    private final By orderConfirmedTitle = By.xpath(".//div[starts-with(@class,'Order_ModalHeader') and contains(text(),'Заказ оформлен')]");

    public OrderPage(WebDriver driver) {
        this.driver = driver;
    }

    // Заполнить первый экран
    public void fillFirstScreen(String name, String surname, String address, String metro, String phone) {
        driver.findElement(nameField).sendKeys(name);
        driver.findElement(surnameField).sendKeys(surname);
        driver.findElement(addressField).sendKeys(address);

        // Метро: клик по полю, ввод текста, выбор станции из выпадающего списка
        driver.findElement(metroField).click();
        driver.findElement(metroField).sendKeys(metro);
        By metroOption = By.xpath(".//div[@class='select-search__select']//div[text()='" + metro + "']");
        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.elementToBeClickable(metroOption)).click();

        driver.findElement(phoneField).sendKeys(phone);
    }

    public void clickNextButton() {
        driver.findElement(nextButton).click();
    }

    // Заполнить второй экран
    public void fillSecondScreen(String date, String rentPeriod, String comment) {
        driver.findElement(dateField).sendKeys(date);
        driver.findElement(dateField).sendKeys(Keys.ENTER);

        // Срок аренды (Dropdown)
        driver.findElement(rentPlaceholder).click();
        By rentOption = By.xpath(".//div[@class='Dropdown-option' and text()='" + rentPeriod + "']");
        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.elementToBeClickable(rentOption)).click();

        // Цвет
        driver.findElement(colorBlackCheckbox).click();

        // Комментарий
        driver.findElement(commentField).sendKeys(comment);
    }

    public void clickOrderButton() {
        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.elementToBeClickable(orderButton)).click();
    }

    public void clickYesButton() {
        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.elementToBeClickable(yesButton)).click();
    }

    public boolean isOrderConfirmed() {
        return new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.visibilityOfElementLocated(orderConfirmedTitle))
                .getText().contains("Заказ оформлен");
    }
}