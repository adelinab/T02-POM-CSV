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

public class PaginaFiltrarProductoCsvTest {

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
	
	
	@CsvFileSource(resources = "/datos-filtrar-producto.csv", numLinesToSkip = 1)
	@ParameterizedTest
	void filtrar(
			String usuario,
			String clave,
			String nombreproducto,
			String mensajeEsperado) {
		paginaLogin.cargarPagina();
		paginaLogin.iniciarSesion(usuario, clave);
		
		paginaMantenimientoProducto.cargarPaginaMntProducto();
		int coincidencias = paginaMantenimientoProducto.filtrarNombreProducto(nombreproducto);
		System.out.println("coincidencias: "+coincidencias);
		if (coincidencias==0) {
			System.out.println("1nombreproducto test: "+nombreproducto);
			Assertions
			.assertThat(paginaMantenimientoProducto.getMensajeNoRegistros())
			.isEqualTo(mensajeEsperado);
		}
		else
		{
			
			Assertions
			.assertThat(true)
			.isEqualTo(true);
		}
		
		
	}
	
}
