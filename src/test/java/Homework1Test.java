import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.*;

public class Homework1Test {

    @Test
    void yandexTest() {
        open("https://ya.ru/");
        $("textarea[placeholder='Найдётся всё']")
                .shouldBe(visible, enabled, editable)
                .setValue("hello world")
                .pressEnter();
        $("#search-result")
                .shouldBe(visible)
                .shouldHave(text("Hello, world!"));
    }
}
