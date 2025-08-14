package com.cucumber.stepdefinitions;

import com.cucumberpom.base.BaseTest;
import com.cucumberpom.pages.GestionModuloPimPage;

import io.cucumber.java.en.Then;

public class GestionModuloPimPageSteps extends BaseTest {
  GestionModuloPimPage crearPim = new GestionModuloPimPage();



  //
  @Then("^El usuario ingresa al modulo PIM$")
  public void elUsuarioIngresaAlModuloPim() throws InterruptedException

  {

	  crearPim.usuarioIngresaAlModuloPim();

  }

  @Then("^El usurio hace clic en ingresar empleado$")
  public void elUsuarioHaceClicEnIngresarEmpleado() throws InterruptedException

  {

	  crearPim.usuarioHaceClicEnIngresarEmpleado();

  }

  @Then("^El usurio ingresa el nombre completo y id del empleado$")
  public void elUsuarioIngresaElNombreCompletoYidDelEmpleado() throws InterruptedException

  {

	  crearPim.usuarioIngresaElNombreCompletoYidDelEmpleado();

  }
  
  @Then("^El usurio guarda el formulario con los datos$")
  public void elUsuarioGuardaElFormularioConLosDatos() throws InterruptedException

  {

	  crearPim.usuarioGuardaElFormularioConLosDatos();

  }


}
