package tests;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import pageobject.MainPage;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class FaqTest {

    private WebDriver driver;

    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();
        driver.get("https://qa-scooter.education-services.ru/");
    }

    @ParameterizedTest
    @MethodSource("accordeonFaq")
    public void checkQuestionAndAnswerInFaq(int questionNumber, String expectedAnswer) {
        MainPage mainPage = new MainPage(driver);
        mainPage.clickButtonCookie();
        mainPage.scrollToFaqSection();
        mainPage.clickQuestionInFaqSection(questionNumber);
        String actualAnswer = mainPage.getAnswerInFaqSection(questionNumber);

        assertEquals(expectedAnswer, actualAnswer);
    }

    static List<Arguments> accordeonFaq() {
        List<Arguments> data = new ArrayList<>();
        data.add(Arguments.of(1, "Сутки — 400 рублей. Оплата курьеру — наличными или картой."));
        data.add(Arguments.of(2, "Пока что у нас так: один заказ — один самокат. Если хотите покататься с друзьями, можете просто сделать несколько заказов — один за другим."));
        data.add(Arguments.of(3, "Допустим, вы оформляете заказ на 8 мая. Мы привозим самокат 8 мая в течение дня. Отсчёт времени аренды начинается с момента, когда вы оплатите заказ курьеру. Если мы привезли самокат 8 мая в 20:30, суточная аренда закончится 9 мая в 20:30."));
        data.add(Arguments.of(4, "Только начиная с завтрашнего дня. Но скоро станем расторопнее."));
        data.add(Arguments.of(5, "Пока что нет! Но если что-то срочное — всегда можно позвонить в поддержку по красивому номеру 1010."));
        data.add(Arguments.of(6, "Самокат приезжает к вам с полной зарядкой. Этого хватает на восемь суток — даже если будете кататься без передышек и во сне. Зарядка не понадобится."));
        data.add(Arguments.of(7, "Да, пока самокат не привезли. Штрафа не будет, объяснительной записки тоже не попросим. Все же свои."));
        data.add(Arguments.of(8, "Да, обязательно. Всем самокатов! И Москве, и Московской области."));
        return data;
    }

    @AfterEach
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
