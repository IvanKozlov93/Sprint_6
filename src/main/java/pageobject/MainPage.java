package pageobject;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class MainPage {

    private WebDriver driver;

    // Кнопка подтверждения КУКИ
    private By buttonCookie = By.className("App_CookieButton__3cvqF");

    // Верхняя кнопка «Заказать»
    private By buttonOrderInTop = By.className("Button_Button__ra12g");

    // Четвёртый шаг в разделе "Как это работает" (чтобы проскроллить до кнопки "Заказать")
    private By fourthStepInList = By.xpath(".//div[text()='Курьер забирает самокат']");

    // Нижняя кнопка «Заказать»
    private By buttonOrderInBottom = By.xpath(".//div[contains(@class, 'Home_FinishButton')]//button");

    // Раздел «Вопросы о важном»
    private By faqSection = By.className("Home_FourPart__1uthg");

    // Вопросы в разделе «Вопросы о важном»
    private String questionInFaqSection = "(.//div[@class='accordion__button'])";

    // Ответы в разделе «Вопросы о важном»
    private String answerInFaqSection = "(.//div[@class='accordion__panel'])";

    public MainPage(WebDriver driver) {
        this.driver = driver;
    }

    // Подтвердить КУКИ
    public void clickButtonCookie() {
        driver.findElement(buttonCookie).click();
    }

    // Нажать на верхнюю кнопку «Заказать»
    public void clickButtonOrderInTop() {
        driver.findElement(buttonOrderInTop).click();
    }

    // Проскроллить до - (Четвёртый шаг в разделе "Как это работает") нажать кнопку «Заказать»
    public void clickButtonOrderInBottom() {
        WebElement element = driver.findElement(fourthStepInList);
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView();", element);
        driver.findElement(buttonOrderInBottom).click();
    }

    // Проскроллить страницу до раздела «Вопросы о важном»
    public void scrollToFaqSection() {
        WebElement element = driver.findElement(faqSection);
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView();", element);
    }

    // «Вопросы о важном» Кликнуть по вопросу с номером от 1 до 8
    public void clickQuestionInFaqSection(int number) {
        By questionLocator = By.xpath(questionInFaqSection + "[" + number + "]");
        driver.findElement(questionLocator).click();
    }

    // «Вопросы о важном» Дождаться ответа на соответсвующий вопрос (от 1 до 8) и получить текст ответа
    public String getAnswerInFaqSection(int number) {
        By answerLocator = By.xpath(answerInFaqSection + "[" + number + "]");
        new WebDriverWait(driver, Duration.ofSeconds(3))
                .until(ExpectedConditions.visibilityOfElementLocated(answerLocator));
        return driver.findElement(answerLocator).getText();
    }
}
