package pe.visorweb.pagina.producto;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvFileSource;
import org.openqa.selenium.WebDriver;

import pe.visorweb.driver.VisorDriver;
import pe.visorweb.driver.VisorDriver.Navegador;
import pe.visorweb.pagina.login.PaginaLogin;
import pe.visorweb.pagina.producto.PaginaActualizarProducto;
import pe.visorweb.pagina.producto.PaginaMantenimientoProducto;

public class PaginaEditarProductoCsvTest {

	WebDriver driver;
	PaginaLogin paginaLogin;
	PaginaActualizarProducto paginaActualizarProducto;
	PaginaMantenimientoProducto paginaMantenimientoProducto;
	
	@BeforeEach
	void configuracionInicial() {
		driver = VisorDriver.getDriver(Navegador.CHROME);
		paginaLogin = new PaginaLogin(driver);
		paginaActualizarProducto = new PaginaActualizarProducto(driver);
		paginaMantenimientoProducto = new PaginaMantenimientoProducto(driver);
	}
	
	@AfterEach
	void cerrarDriver() {
		driver.quit();
	}
	
	
	@CsvFileSource(resources = "/datos-editar-producto.csv", numLinesToSkip = 1)
	@ParameterizedTest
	void actualizar(
			String usuario,
			String clave,
			String nombreproducto,
			String categoria,
			String precio,
			String mensajeEsperado) {
		
		paginaLogin.cargarPagina();
		paginaLogin.iniciarSesion(usuario, clave);
		
		paginaActualizarProducto.cargarPagina();
		paginaActualizarProducto.guardar(nombreproducto, categoria, precio);
	
		Assertions
		.assertThat(paginaActualizarProducto.getMensaje())
		.isEqualTo(mensajeEsperado);
	}
	
	
	@CsvFileSource(resources = "/datos-filaNoSeleccionada-producto.csv", numLinesToSkip = 1)
	@ParameterizedTest
	void actualizarSinSeleccionar(
			String usuario,
			String clave,
			String mensajeEsperado) {
		paginaLogin.cargarPagina();
		paginaLogin.iniciarSesion(usuario, clave);
		
		paginaMantenimientoProducto.cargarPaginaMntProducto();
		paginaMantenimientoProducto.clickbtnFiltrar();
		paginaMantenimientoProducto.clickbtnActualizar();
	
		Assertions
			.assertThat(paginaMantenimientoProducto.getMensaje())
			.isEqualTo(mensajeEsperado);
	}
	
}
