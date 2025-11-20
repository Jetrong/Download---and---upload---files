import com.codeborne.pdftest.PDF;
import com.codeborne.selenide.Condition;
import com.codeborne.selenide.Configuration;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;

import static com.codeborne.selenide.Selectors.byText;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.open;

public class SelenideFilesTests {

    @BeforeAll
    static void beforeAll(){
        Configuration.pageLoadStrategy = "eager";
    }

    @Test
    public void downloadFileTest() throws Exception{
        open("https://github.com/selenide/selenide/blob/main/README.md");
        File download = $("[data-testid = 'raw-button']").download();
        String result;

        try(InputStream is = new FileInputStream(download)){
            result = new String(is.readAllBytes(), "UTF-8");
        }
        assert(result).contains("Selenide = UI Testing Framework powered by Selenium WebDriver");
    }

    @Test
    public void uploadFiletest(){
        open("https://the-internet.herokuapp.com/upload");
        $("input[type = 'file']").uploadFromClasspath("example.txt");
        $("#file-submit").click();
        $("#uploaded-files")
                .shouldHave(
                        Condition.text("example.txt"));
    }

}
