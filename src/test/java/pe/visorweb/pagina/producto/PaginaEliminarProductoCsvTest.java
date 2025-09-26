package pe.visorweb.pagina.producto;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvFileSource;
import org.openqa.selenium.WebDriver;

import pe.visorweb.driver.VisorDriver;
import pe.visorweb.driver.VisorDriver.Navegador;
import pe.visorweb.pagina.login.PaginaLogin;
import pe.visorweb.pagina.producto.PaginaMantenimientoProducto;

public class PaginaEliminarProductoCsvTest {

	WebDriver driver;
	PaginaLogin paginaLogin;
	
	PaginaMantenimientoProducto paginaMantenimientoProducto;
	
	@BeforeEach
	void configuracionInicial() {
		driver = VisorDriver.getDriver(Navegador.CHROME);
		paginaLogin = new PaginaLogin(driver);
		paginaMantenimientoProducto = new PaginaMantenimientoProducto(driver);
	}
	
	@AfterEach
	void cerrarDriver() {
		driver.quit();
	}
	
	
	@CsvFileSource(resources = "/datos-eliminar-producto.csv", numLinesToSkip = 1)
	@ParameterizedTest
	void eliminar(
			String usuario,
			String clave,
			String mensajeEsperado) {
		paginaLogin.cargarPagina();
		paginaLogin.iniciarSesion(usuario, clave);
		
		paginaMantenimientoProducto.cargarPaginaMntProducto();
		paginaMantenimientoProducto.eliminarProducto();
		
		Assertions
		.assertThat(paginaMantenimientoProducto.getMensaje())
		.isEqualTo(mensajeEsperado);
		
	}
	
	
	@CsvFileSource(resources = "/datos-filaNoSeleccionada-producto.csv", numLinesToSkip = 1)
	@ParameterizedTest
	void eliminarSinSeleccionar(
			String usuario,
			String clave,
			String mensajeEsperado) {
		paginaLogin.cargarPagina();
		paginaLogin.iniciarSesion(usuario, clave);
		
		paginaMantenimientoProducto.cargarPaginaMntProducto();
		paginaMantenimientoProducto.clickbtnEliminar();
		paginaMantenimientoProducto.clickbtnSi();
	
		Assertions
			.assertThat(paginaMantenimientoProducto.getMensaje())
			.isEqualTo(mensajeEsperado);
	}
	
}
