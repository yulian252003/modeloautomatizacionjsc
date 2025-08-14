package com.cucumberpom.pages;

import java.time.Duration;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.cucumberpom.base.BaseTest;
import com.cucumberpom.utils.MetodosGenerales;

public class GestionModuloPimPage extends BaseTest {

  @FindBy(linkText = "Add Employee")
  WebElement elemento;


  WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));

  public GestionModuloPimPage() {
    PageFactory.initElements(driver, this);
  }

  public String getTitle() {
    return driver.getTitle();
  }


  public void usuarioIngresaAlModuloPim() throws InterruptedException {
    try {

      WebElement pim = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("(//span[contains(@class, 'oxd-text oxd-text--span oxd-main-menu-item--name')])[2]")));
      pim.click();
      Thread.sleep(7000);
    } catch (Exception e) {
      System.out.println("Options not available");
    }

  }
  
  public void usuarioHaceClicEnIngresarEmpleado() throws InterruptedException {
	    try {

	      WebElement pim = wait.until(ExpectedConditions.elementToBeClickable(elemento));
	      pim.click();
	      Thread.sleep(7000);
	    } catch (Exception e) {
	      System.out.println("Options not available");
	    }

	  }
  
  public void usuarioIngresaElNombreCompletoYidDelEmpleado() {
	    Map<String, String> datos = MetodosGenerales.obtenerRegistroDisponibleYMarcarUsado("src/test/resources/datos.xlsx");

	    String primeroNombre = datos.get("Primer Nombre");
	    String segundoNombre = datos.get("Segundo Nombre");
	    String apellido = datos.get("Apellido");
	    String otroId = datos.get("Cedula");
	    String numeroLicenciaConduccion = datos.get("Licencia de conduccion");
	    String fechaExpiracionLicencia = datos.get("Fecha expiracion Licencia");
	    String fechaNacimiento = datos.get("Fecha de Nacimiento");
	    String numeroNacionalidad = datos.get("Numeronacionalidad");
	    int numeroNacionalidadInt = Integer.parseInt(numeroNacionalidad);
	    String numeroEstadoCivil = datos.get("Numero estado civil");
	    int numeronumeroEstadoCivilInt = Integer.parseInt(numeroEstadoCivil);
	    String genero = datos.get("Genero");
	    
	    
         System.out.println("OJOJOOOOOOOOOOOOOOOOOOOO" + numeroNacionalidadInt);
	    try {
	        WebElement campoPrimeroNombre = wait.until(
	            ExpectedConditions.visibilityOfElementLocated(By.name("firstName")) // Reemplaza esto
	        );
	        
	        WebElement campoSegundoNombre = wait.until(
		            ExpectedConditions.visibilityOfElementLocated(By.name("middleName")) // Reemplaza esto
		        );
	        
	        WebElement campoApellido = wait.until(
		            ExpectedConditions.visibilityOfElementLocated(By.name("lastName")) // Reemplaza esto
		        );
	        
	        campoPrimeroNombre.sendKeys(primeroNombre);
	        campoSegundoNombre.sendKeys(segundoNombre);
	        campoApellido.sendKeys(apellido);
	        
	        WebElement pim = wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("button[class=\"oxd-button oxd-button--medium oxd-button--secondary orangehrm-left-space\"]")));
	        pim.click();
	        Thread.sleep(7000);
	        
	        WebElement campoOtroId = wait.until(
		            ExpectedConditions.visibilityOfElementLocated(By.xpath("//label[text()=\"Other Id\"]/following::input[1]")) // Reemplaza esto
		        );

	        WebElement campoNumeroLicenciaConduccion = wait.until(
		            ExpectedConditions.visibilityOfElementLocated(By.xpath("//label[text()=\"Driver's License Number\"]/following::input[1]")) // Reemplaza esto
		        );
	        
	        WebElement campoFechaExpiracionLicencia = wait.until(
		            ExpectedConditions.visibilityOfElementLocated(By.xpath("//label[text()=\"License Expiry Date\"]/following::input[1]")) // Reemplaza esto
		        );
	        
	        campoOtroId.sendKeys(otroId);
	        campoNumeroLicenciaConduccion.sendKeys(numeroLicenciaConduccion);
	        campoFechaExpiracionLicencia.sendKeys(fechaExpiracionLicencia);
	        
	        //Thread.sleep(7000);
	        WebElement nacionalidad = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("(//div[@class='oxd-select-text oxd-select-text--active'])[1]")));
	        nacionalidad.click();
	       
	        MetodosGenerales.recorrerComos(driver, numeroNacionalidadInt);
	        
	        Thread.sleep(3000);
	        WebElement estadoMarital = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//label[text()='Marital Status']/following::div[contains(@class,'oxd-select-text')][1]")));
	        estadoMarital.click();
	        
	        MetodosGenerales.recorrerComos(driver, numeronumeroEstadoCivilInt);
	        
	        WebElement campoFechaNacimiento = wait.until(
		            ExpectedConditions.visibilityOfElementLocated(By.xpath("//label[text()=\"Date of Birth\"]/following::input[1]")) // Reemplaza esto
		        );
	        
	        campoFechaNacimiento.sendKeys(fechaNacimiento);
	     
	   
	        if (genero.equalsIgnoreCase("Hombre")) {
	            WebElement genderPerson = wait.until(ExpectedConditions.elementToBeClickable(
	                By.xpath("(//span[contains(@class, \"oxd-radio-input--active\")])[1]")
	            ));
	            genderPerson.click();
	        } else if (genero.equalsIgnoreCase("Mujer")) {
	            WebElement genderPerson = wait.until(ExpectedConditions.elementToBeClickable(
	                By.xpath("(//span[contains(@class, \"oxd-radio-input--active\")])[2]")
	            ));
	            genderPerson.click();
	        }
	        
	        
	    } catch (Exception e) {
	        System.out.println("Error al ingresar la matrícula: " + e.getMessage());
	    }
	}
  
  public void usuarioGuardaElFormularioConLosDatos() throws InterruptedException {
	    try {

	    	 WebElement guardar = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("(//button[@type=\"submit\" and contains(., \"Save\")])[1]")));
	    	 guardar.click();
	      Thread.sleep(5000);
	      
	      MetodosGenerales.marcarPrimerDisponibleComoUsado("src/test/resources/datos.xlsx");
	    } catch (Exception e) {
	      System.out.println("Options not available");
	    }

	  }
  
  
}
