package tests;

import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.Condition.appear;
import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Selenide.*;
import static com.codeborne.selenide.TypeOptions.text;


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

}
