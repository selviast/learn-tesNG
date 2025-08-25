package dibimbing.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;

public class BasePage {
    protected WebDriver driver;

    public BasePage(WebDriver driver) {
        this.driver = driver;
        // This line initializes all WebElements annotated with @FindBy
        PageFactory.initElements(driver, this);
    }
}

