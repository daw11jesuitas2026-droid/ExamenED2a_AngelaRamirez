package examen;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class FechaTest {
	@Test
	void CP1() {
		Boolean resultadoEsperado = Fecha.validarFecha(-1, 1, 1);
		Boolean resultadoObtenido = false;
		assertEquals(resultadoEsperado,resultadoObtenido);	
	}
	@Test
	void CP2() {
		Boolean resultadoEsperado = Fecha.validarFecha(1, -1, 1);
		Boolean resultadoObtenido = false;
		assertEquals(resultadoEsperado,resultadoObtenido);	
	}
	@Test
	void CP3() {
		Boolean resultadoEsperado = Fecha.validarFecha(1, 1, -1);
		Boolean resultadoObtenido = false;
		assertEquals(resultadoEsperado,resultadoObtenido);	
	}
	@Test
	void CP4() {
		Boolean resultadoEsperado = Fecha.validarFecha(1, 15, 1);
		Boolean resultadoObtenido = false;
		assertEquals(resultadoEsperado,resultadoObtenido);	
	}
	@Test
	void CP5() {
		Boolean resultadoEsperado = Fecha.validarFecha(41, 1, 1);
		Boolean resultadoObtenido = false;
		assertEquals(resultadoEsperado,resultadoObtenido);	
	}

}
