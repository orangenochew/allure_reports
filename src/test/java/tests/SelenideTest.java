package tests;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.logevents.SelenideLogger;
import io.qameta.allure.selenide.AllureSelenide;
import org.junit.jupiter.api.Test;


import static com.codeborne.selenide.Selectors.withText;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.open;
import static org.openqa.selenium.By.linkText;

public class SelenideTest extends TestBase {

    @Test
    public void testIssueSearch() {
        SelenideLogger.addListener("allure", new AllureSelenide());

        open("https://github.com");

        $("[aria-label='Search or jump to, type / to search']").click();
        $("[aria-label='Search or jump to']").setValue("orangenochew/java_base_demoqa_tests").pressEnter();

        $(linkText("orangenochew/java_base_demoqa_tests")).click();
        $("[data-tab-item='issues']").click();
        $(withText("#6")).should(Condition.exist);
    }
}
