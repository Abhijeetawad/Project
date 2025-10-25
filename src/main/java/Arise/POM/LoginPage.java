package Arise.POM;

import Arise.Base.BaseTest;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import java.time.Duration;
import java.util.List;

public class LoginPage {


    @FindBy (xpath="//a[text()='Practice']")private WebElement btnPractice;
    @FindBy (xpath="//a[text()='Test Login Page']")private WebElement btnTestLogin;
    @FindBy (xpath="//input[@name='username']")private WebElement inpUsername;
    @FindBy (xpath="//input[@name='password']")private WebElement inpPassword;
    @FindBy (xpath="//button[@id='submit']")private WebElement btnSubmit;
    @FindBy (xpath="//h1[text()='Logged In Successfully']")private List<WebElement> txtLogin;

    public LoginPage(){
        PageFactory.initElements(BaseTest.driver,this);
    }

    public void login(){
        WebDriverWait wait=new WebDriverWait(BaseTest.driver, Duration.ofSeconds(60));
        wait.until(ExpectedConditions.visibilityOf(btnPractice)).click();
        wait.until(ExpectedConditions.visibilityOf(btnTestLogin)).click();
    }
    public void credentials(String username,String password)
    {
        WebDriverWait wait=new WebDriverWait(BaseTest.driver, Duration.ofSeconds(60));
        wait.until(ExpectedConditions.visibilityOf(inpUsername)).sendKeys(username);
        wait.until(ExpectedConditions.visibilityOf(inpPassword)).sendKeys(password);
        wait.until(ExpectedConditions.visibilityOf(btnSubmit)).click();

    }
    public void verify(String text)
    {
        WebDriverWait wait=new WebDriverWait(BaseTest.driver, Duration.ofSeconds(60));
        String actual=wait.until(ExpectedConditions.visibilityOf(BaseTest.driver.findElement(By.xpath("(//*[text()='"+text+"'])[1]")))).getText();
        Assert.assertEquals(actual,text);
    }

}
