package tests;

import com.codeborne.selenide.Condition;
import org.junit.jupiter.api.Test;


import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.open;

/**
 *
 */
public class TextBoxTests extends TestBase {    //extends TestBase - чтобы класс видел TestBase



    @Test
    void succesfulFillFormTest(){
        open("/text-box");

        $("[id=userName]").setValue("Artyom76");
        $("[id=userEmail]").setValue("Artyom76@gmail.com"); // Вводим значения
        $("[id=currentAddress]").setValue("Yaroslavl'");
        $("[id=permanentAddress]").setValue("Danilov");

        $("[id=submit]").click(); // клик на кнопку Submit

        $("[id=output] [id=name]").shouldHave(text("Artyom76"));    // поиск элемента внутри второго элемента с id
        $("[id=output] [id=email]").shouldHave(text("Artyom76@gmail.com")); // Проверяем значения
        $("[id=output] [id=currentAddress]").shouldHave(text("Yaroslavl'"));
        $("[id=output] [id=permanentAddress]").shouldHave(text("Danilov"));
    }
    @Test
    void onlyRequiredFieldSuccesfulTest2() {
        open("/text-box");

        $("[id=userName]").setValue("Artyom");
        $("[id=userEmail]").setValue("Artyom76@gmail.com");

        $("[id=submit]").click();

        $("[id=output] [id=name]").shouldHave(text("Artyom"));
        $("[id=output] [id=email]").shouldHave(text("Artyom76@gmail.com"));
    }
    @Test
    void firstNegativeTest(){
        open("/text-box");

        $("[id=userName]").setValue("Artyom76");
        $("[id=userEmail]").setValue("Artyom76gmail.com"); // Невалидный email
        $("[id=currentAddress]").setValue("Yaroslavl'");
        $("[id=permanentAddress]").setValue("Danilov");

        $("[id=submit]").click();
        $("#userEmail").shouldHave(Condition.cssClass("field-error")); // проверяю что есть ошибка
    }

}
