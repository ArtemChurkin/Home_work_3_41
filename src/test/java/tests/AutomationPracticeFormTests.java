package tests;

import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.Condition.appear;
import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Selenide.*;
import static com.codeborne.selenide.Condition.cssValue;
import static com.codeborne.selenide.Selenide.$;



public class AutomationPracticeFormTests extends TestBase {

    @Test
    void succesfulFillTest(){

        open("/automation-practice-form");

        $("#firstName").setValue("Artyom");
        $("#lastName").setValue("Churkin");
        $("#userEmail").setValue("Artyom76@gmail.com");
        $("#gender-radio-1").click();
        $("#userNumber").setValue("8920111111");
        $("#dateOfBirthInput").click();

//        $(".react-datepicker__month-select").click();
//        $(byText("December")).click();
//        $(".react-datepicker__year-select").click();
//        $(byText("1989")).click();
//        $(".react-datepicker__year-select").click();
//        $(".react-datepicker__day react-datepicker__day--003 react-datepicker__day--weekend").click();

        $(".react-datepicker__month-select").selectOption("December");
        $(".react-datepicker__year-select").selectOption("1989");
        $(".react-datepicker__day.react-datepicker__day--003:not(.react-datepicker__day--outside-month)").click();

        $("#subjectsInput").setValue("Physics").pressEnter();
        $("#hobbies-checkbox-3").click();
        $("#uploadPicture").uploadFromClasspath("img/123.png");
        $("#currentAddress").setValue("Yaroslavl");
        $("#state").click();
        $("#react-select-3-input").setValue("NCR").pressEnter();
        $("#city").click();
        $("#react-select-4-input").setValue("Delhi").pressEnter();
        $("#submit").click();

        $(".modal-dialog").should(appear);
        $("[id=example-modal-sizes-title-lg]").shouldHave(text("Thanks for submitting the form"));
        $(".table-responsive").shouldHave(text("Artyom Churkin"), text("Artyom76@gmail.com"), text("Male"), text("8920111111"),
                text("03 December 1989"), text("Physics"), text("Musuc"), text("123.png"), text("Yaroslavl"), text("NCR"), text("Delhi"));

        $("#closeLargeModal").click();
    }
    @Test
    void onlyRequiredFieldSuccesfulTest() {

        open("/automation-practice-form");

        $("#firstName").setValue("Artyom");
        $("#lastName").setValue("Churkin");
        $("#userEmail").setValue("Artyom76@gmail.com");
        $("#gender-radio-1").click();
        $("#userNumber").setValue("8920111111");
        $("#submit").click();
        $("#closeLargeModal").click();
    }
    @Test
    void firstNegativeTest(){
        open("/automation-practice-form");
        $("#submit").click();
        $("#firstName").shouldHave(cssValue("border-color", "rgb(220, 53, 69)")); // проверяю что цвет бордера поменялся на красный
        $("#firstName").shouldHave(cssValue("background-image",
                "url(\"data:image/svg+xml,%3csvg xmlns='http://www.w3.org/2000/svg' viewBox='0 0 12 12' width='12' height='12' fill='none' stroke='%23dc3545'%3e%3ccircle cx='6' cy='6' r='4.5'/%3e%3cpath stroke-linejoin='round' d='M5.8 3.6h.4L6 6.5z'/%3e%3ccircle cx='6' cy='8.2' r='.6' fill='%23dc3545' stroke='none'/%3e%3c/svg%3e\")"
        )); // проверяю что появилась иконка с восклицательным знаком

    }
    @Test
    void secondNegativeTest(){
        open("/automation-practice-form");
        $("#firstName").setValue("Artyom");
        $("#lastName").setValue("Churkin");
        $("#userEmail").setValue("Artyom76gmail.com"); // Невалидный адрес почты
        $("#gender-radio-1").click();
        $("#userNumber").setValue("8920111111");
        $("#dateOfBirthInput").click();

        $(".react-datepicker__month-select").selectOption("December");
        $(".react-datepicker__year-select").selectOption("1989");
        $(".react-datepicker__day.react-datepicker__day--003:not(.react-datepicker__day--outside-month)").click();

        $("#subjectsInput").setValue("Physics").pressEnter();
        $("#hobbies-checkbox-3").click();
        $("#uploadPicture").uploadFromClasspath("img/123.png");
        $("#currentAddress").setValue("Yaroslavl");
        $("#state").click();
        $("#react-select-3-input").setValue("NCR").pressEnter();
        $("#city").click();
        $("#react-select-4-input").setValue("Delhi").pressEnter();
        $("#submit").click();

        $("#userEmail").shouldHave(cssValue("border-color", "rgb(220, 53, 69)")); // проверяю что цвет бордера поменялся на красный
        $("#userEmail").shouldHave(cssValue("background-image",
                "url(\"data:image/svg+xml,%3csvg xmlns='http://www.w3.org/2000/svg' viewBox='0 0 12 12' width='12' height='12' fill='none' stroke='%23dc3545'%3e%3ccircle cx='6' cy='6' r='4.5'/%3e%3cpath stroke-linejoin='round' d='M5.8 3.6h.4L6 6.5z'/%3e%3ccircle cx='6' cy='8.2' r='.6' fill='%23dc3545' stroke='none'/%3e%3c/svg%3e\")"
        ));
    }
    @Test
    void thirdNegativeTest() {
        open("/automation-practice-form");
        $("#firstName").setValue("Artyom");
        $("#lastName").setValue("Churkin");
        $("#userEmail").setValue("Artyom76@gmail.com");
        $("#gender-radio-1").click();
        $("#userNumber").setValue("ыуа234ап");  // Невалидный номер
        $("#dateOfBirthInput").click();

        $(".react-datepicker__month-select").selectOption("December");
        $(".react-datepicker__year-select").selectOption("1989");
        $(".react-datepicker__day.react-datepicker__day--003:not(.react-datepicker__day--outside-month)").click();

        $("#subjectsInput").setValue("Physics").pressEnter();
        $("#hobbies-checkbox-3").click();
        $("#uploadPicture").uploadFromClasspath("img/123.png");
        $("#currentAddress").setValue("Yaroslavl");
        $("#state").click();
        $("#react-select-3-input").setValue("NCR").pressEnter();
        $("#city").click();
        $("#react-select-4-input").setValue("Delhi").pressEnter();
        $("#submit").click();

        $("#userNumber").shouldHave(cssValue("border-color", "rgb(220, 53, 69)")); // проверяю что цвет бордера поменялся на красный
        $("#userNumber").shouldHave(cssValue("background-image",
                "url(\"data:image/svg+xml,%3csvg xmlns='http://www.w3.org/2000/svg' viewBox='0 0 12 12' width='12' height='12' fill='none' stroke='%23dc3545'%3e%3ccircle cx='6' cy='6' r='4.5'/%3e%3cpath stroke-linejoin='round' d='M5.8 3.6h.4L6 6.5z'/%3e%3ccircle cx='6' cy='8.2' r='.6' fill='%23dc3545' stroke='none'/%3e%3c/svg%3e\")"
        ));
    }

}
