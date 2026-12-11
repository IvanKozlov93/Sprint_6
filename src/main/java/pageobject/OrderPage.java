package pageobject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class OrderPage {

    private WebDriver driver;

    // Форма «Для кого самокат» :
    // Поле ввода «Имя»
    private By fieldName = By.xpath(".//input[@placeholder='* Имя']");

    // Поле ввода «Фамилия»
    private By fieldSurname = By.xpath(".//input[@placeholder='* Фамилия']");

    // Поле ввода «Адрес: куда привезти заказ»
    private By fieldAddress = By.xpath(".//input[@placeholder='* Адрес: куда привезти заказ']");

    // Выпадающий список «Станция метро»
    private By fieldMetroStation = By.xpath(".//input[@placeholder='* Станция метро']");

    // Поле ввода «Телефон: на него позвонит курьер»
    private By fieldPhone = By.xpath(".//input[@placeholder='* Телефон: на него позвонит курьер']");

    // Кнопка «Далее»
    private By buttonNext = By.className("Button_Middle__1CSJM");

    // Форма «Про аренду» :
    // Заголовок формы (чтобы кликнуть и закрыть календарь)
    private By header = By.className("Order_Header__BZXOb");

    // Выбор даты «Когда привезти самокат»
    private By fieldDate = By.xpath(".//input[@placeholder='* Когда привезти самокат']");

    // Выпадающий список «Срок аренды»
    private By dropDownRental = By.className("Dropdown-placeholder");

    // Чекбокс цвета самоката «чёрный жемчуг»
    private By checkboxBlack = By.id("black");

    // Чекбокс цвета самоката «серая безысходность»
    private By checkboxGrey = By.id("grey");

    // Поле ввода «Комментарий для курьера»
    private By fieldOfComment = By.xpath(".//input[@placeholder='Комментарий для курьера']");

    // Кнопка «Заказать» (внизу формы)
    private By buttonOrder = By.xpath(".//div[contains(@class, 'Order_Buttons')]//button[text()='Заказать']");

    // Всплывающие окна подтверждения :
    // Кнопка «Да»
    private By buttonAgree = By.xpath(".//button[text()='Да']");

    // Всплывающее окно «Заказ оформлен» :
    private By popUpOrderSuccess = By.xpath(".//div[contains(@class, 'Order_ModalHeader') and contains(text(), 'Заказ оформлен')]");

    public OrderPage(WebDriver driver) {
        this.driver = driver;
    }

    // Заполнить форму «Для кого самокат» и нажать «Далее»
    public void fillUserDeta(String name, String surname, String address, String stationName, String phone) {
        driver.findElement(fieldName).sendKeys(name);
        driver.findElement(fieldSurname).sendKeys(surname);
        driver.findElement(fieldAddress).sendKeys(address);

        // Выбор станции метро из выпадающего списка
        driver.findElement(fieldMetroStation).click();
        By stationLocator = By.xpath(".//div[@class='select-search__select']//div[text()='" + stationName + "']");
        driver.findElement(stationLocator).click();

        driver.findElement(fieldPhone).sendKeys(phone);
        driver.findElement(buttonNext).click();
    }

    // Заполнить форму «Про аренду» и нажать «Заказать»
    public void fillRentalDeta(String date, String duration, String color, String comment) {
        // Ввод даты и клик(Заголовок формы (чтобы кликнуть и закрыть календарь))
        driver.findElement(fieldDate).sendKeys(date);
        driver.findElement(header).click();

        // Выбор срока аренды из выпадающего списка
        driver.findElement(dropDownRental).click();
        By durationLocator = By.xpath(".//div[@class='Dropdown-root is-open']//div[text()='" + duration + "']");
        driver.findElement(durationLocator).click();

        // Выбор цвета самоката (с учетом если никакой не выберут(color = false))
        if ("black".equalsIgnoreCase(color)) {
            driver.findElement(checkboxBlack).click();
        } else if ("grey".equalsIgnoreCase(color)) {
            driver.findElement(checkboxGrey).click();
        }

        driver.findElement(fieldOfComment).sendKeys(comment);
        driver.findElement(buttonOrder).click();
    }

    // Подтвердить заказ во всплывающем окне
    public void confirmOrder() {
        new WebDriverWait(driver, Duration.ofSeconds(3))
                .until(ExpectedConditions.elementToBeClickable(buttonAgree));
        driver.findElement(buttonAgree).click();
    }

    // Проверить, что появилось окно об успешном оформлении заказа
    public boolean isOrderSuccessDisplayed() {
        new WebDriverWait(driver, Duration.ofSeconds(3))
                .until(ExpectedConditions.visibilityOfElementLocated(popUpOrderSuccess));
        return driver.findElement(popUpOrderSuccess).isDisplayed();
    }
}
