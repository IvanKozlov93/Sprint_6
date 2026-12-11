package tests;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import pageobject.MainPage;
import pageobject.OrderPage;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class OrderTest {

    private WebDriver driver;

    @BeforeEach
    public void setUp() {
        // Для проверки в разных браузерах:
        //driver = new FirefoxDriver();
        driver = new ChromeDriver();
        driver.get("https://qa-scooter.education-services.ru/");
    }

    @ParameterizedTest
    @MethodSource("orderData")
    public void checkOrderPage(
            String entryPoint,
            String name,
            String surname,
            String address,
            String metroStation,
            String phone,
            String deliveryDate,
            String rentalDuration,
            String color,
            String comment
    ) {
        MainPage mainPage = new MainPage(driver);
        mainPage.clickButtonCookie();

        // Условие выбора верхней, либо нижней кнопок "Заказать"
        if ("top".equalsIgnoreCase(entryPoint)) {
            mainPage.clickButtonOrderInTop();
        } else {
            mainPage.clickButtonOrderInBottom();
        }

        OrderPage orderPage = new OrderPage(driver);
        orderPage.fillUserDeta(name, surname, address, metroStation, phone);
        orderPage.fillRentalDeta(deliveryDate, rentalDuration, color, comment);
        orderPage.confirmOrder();

        assertTrue(orderPage.isOrderSuccessDisplayed(), "Окно об успешном оформлении заказа не появилось");
    }

    static List<Arguments> orderData() {
        List<Arguments> data = new ArrayList<>();
        data.add(Arguments.of(
                "top",
                "Иван",
                "Козлов",
                "корп.1129 кв.1",
                "Комсомольская",
                "+78005553535",
                "20.12.2026",
                "сутки",
                "black",
                "Приезжайте быстрее"
        ));
        data.add(Arguments.of(
                "bottom",
                "Анна",
                "Некозлова",
                "ул.Ивановскаяя д.8",
                "Сокольники",
                "+79038888883",
                "25.12.2026",
                "двое суток",
                "grey",
                "Я Вас жду"
        ));
        return data;
    }

    @AfterEach
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
