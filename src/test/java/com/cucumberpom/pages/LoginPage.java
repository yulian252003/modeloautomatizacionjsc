package com.cucumberpom.pages;

import java.time.Duration;

import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.cucumberpom.base.BaseTest;

public class LoginPage extends BaseTest {

  /// aqui
  @FindBy( css= "input[name=\"username\"]")
  WebElement userName;

  @FindBy(css = "input[type=\"password\"]")
  WebElement password;
  /// aqui

  @FindBy(css = "button[type=\"submit\"]")
  WebElement loginBtn;
  


  WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));

 

  public LoginPage() {
    PageFactory.initElements(driver, this);
  }

  
  public void verificarAreaLogin() throws InterruptedException {
	    try {

	    	WebElement loginTitulo = driver.findElement(By.className("orangehrm-login-title"));
	    	String textoLogin = loginTitulo.getText();
	    	String expectedTitle = "Login";
	    	Assert.assertEquals(expectedTitle, textoLogin);
	    } catch (Exception e) {
	      System.out.println("Options not available");
	    }

	  }

  public void doLoginAdministrador() throws InterruptedException {
	    String useer = prop.getProperty("userName");
	    String password = prop.getProperty("password");
	    doLogin(useer, password);
	    
	  }


  public void doLogin(String usuario, String contrasena) throws InterruptedException {
	    wait.until(ExpectedConditions.visibilityOf(userName)).sendKeys(usuario);
	    wait.until(ExpectedConditions.visibilityOf(password)).sendKeys(contrasena);
	    loginBtn.click();
	  }
 


}
