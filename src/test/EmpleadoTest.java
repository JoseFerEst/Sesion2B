/**
 * 
 */
package test;

import static org.junit.jupiter.api.Assertions.*;


import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import pkg.Empleado;
import pkg.TipoEmpleado;

/**
 * 
 */
class EmpleadoTest {

	
	Empleado Empleado = new Empleado();
	/**
	 * @throws java.lang.Exception
	 */
	@BeforeAll
	static void setUpBeforeClass() throws Exception {
	}

	/**
	 * @throws java.lang.Exception
	 */
	@AfterAll
	static void tearDownAfterClass() throws Exception {
	}

	/**
	 * @throws java.lang.Exception
	 */
	@BeforeEach
	void setUp() throws Exception {
		Empleado = new Empleado();
	}

	/**
	 * @throws java.lang.Exception
	 */
	@AfterEach
	void tearDown() throws Exception {
	}

	
	/*------------------------------	testCalculoNominaBruta	------------------------------*/

	// Casos con tipo ENCARGADO
	/**
	 * Test method for {@link pkg.Empleado#calculoNominaBruta(pkg.Empleado.TipoEmpleado, float, float)}.
	 */
	@Test
	void testCalculoNominaBruta1A() {
        assertEquals(-1f, Empleado.calculoNominaBruta(TipoEmpleado.Encargado, -500f, -1f), 0.01f); 		// ventas y horas negativas

	}
	
	/**
	* Test method for {@link pkg.Empleado#calculoNominaBruta(pkg.Empleado.TipoEmpleado, float, float)}.
	*/
	@Test
	void testCalculoNominaBruta1B() {
		assertEquals(-1f, Empleado.calculoNominaBruta(TipoEmpleado.Encargado, -500f, 1f), 0.01f); 		// ventas y horas negativas

	}
	
	/**
	* Test method for {@link pkg.Empleado#calculoNominaBruta(pkg.Empleado.TipoEmpleado, float, float)}.
	*/
	@Test
	void testCalculoNominaBruta1C() {
		assertEquals(-1f, Empleado.calculoNominaBruta(TipoEmpleado.Encargado, 500f, -1f), 0.01f); 		// ventas y horas negativas

	}

	/**
	 * Test method for {@link pkg.Empleado#calculoNominaBruta(pkg.Empleado.TipoEmpleado, float, float)}.
	 */
	@Test
	void testCalculoNominaBruta2() {
        assertEquals(2800.0f, Empleado.calculoNominaBruta(TipoEmpleado.Encargado, 900f, 10f), 0.01f); 		// ventas <1000, horas <200		
	}

	/**
	 * Test method for {@link pkg.Empleado#calculoNominaBruta(pkg.Empleado.TipoEmpleado, float, float)}.
	 */
	@Test
	void testCalculoNominaBruta3() {
        assertEquals(3350.0f, Empleado.calculoNominaBruta(TipoEmpleado.Encargado, 1200f, 25f), 0.01f); 	// ventas 1000<x<1500, horas >200
	}

	/**
	 * Test method for {@link pkg.Empleado#calculoNominaBruta(pkg.Empleado.TipoEmpleado, float, float)}.
	 */
	@Test
	void testCalculoNominaBruta4() {
        assertEquals(3600.0f, Empleado.calculoNominaBruta(TipoEmpleado.Encargado, 1600f, 30f), 0.01f); 	// ventas >1500, horas >200
	}

	
	
	

    // Casos con tipo "Vendedor"
	/**
	 * Test method for {@link pkg.Empleado#calculoNominaBruta(pkg.Empleado.TipoEmpleado, float, float)}.
	 */
	@Test
	void testCalculoNominaBruta5A() {
        assertEquals(-1f, Empleado.calculoNominaBruta(TipoEmpleado.Vendedor, -100f, -2f), 0.01f);
	}
	
	/**
	 * Test method for {@link pkg.Empleado#calculoNominaBruta(pkg.Empleado.TipoEmpleado, float, float)}.
	 */
	@Test
	void testCalculoNominaBruta5B() {
        assertEquals(-1f, Empleado.calculoNominaBruta(TipoEmpleado.Vendedor, -100f, 2f), 0.01f);
	}
	
	/**
	 * Test method for {@link pkg.Empleado#calculoNominaBruta(pkg.Empleado.TipoEmpleado, float, float)}.
	 */
	@Test
	void testCalculoNominaBruta5c() {
        assertEquals(-1f, Empleado.calculoNominaBruta(TipoEmpleado.Vendedor, 100f, -2f), 0.01f);
	}

	/**
	 * Test method for {@link pkg.Empleado#calculoNominaBruta(pkg.Empleado.TipoEmpleado, float, float)}.
	 */
	@Test
	void testCalculoNominaBruta6() {
        assertEquals(2150.0f, Empleado.calculoNominaBruta(TipoEmpleado.Vendedor, 800f, 5f), 0.01f);
	}

	/**
	 * Test method for {@link pkg.Empleado#calculoNominaBruta(pkg.Empleado.TipoEmpleado, float, float)}.
	 */
	@Test
	void testCalculoNominaBruta7() {
        assertEquals(2730.0f, Empleado.calculoNominaBruta(TipoEmpleado.Vendedor, 1200f, 21f), 0.01f);
	}

	/**
	 * Test method for {@link pkg.Empleado#calculoNominaBruta(pkg.Empleado.TipoEmpleado, float, float)}.
	 */
	@Test
	void testCalculoNominaBruta8() {
        assertEquals(3100.0f, Empleado.calculoNominaBruta(TipoEmpleado.Vendedor, 2000f, 30f), 0.01f);
	}

	
	
	

    // Casos con tipo "Otro"
	/**
	 * Test method for {@link pkg.Empleado#calculoNominaBruta(pkg.Empleado.TipoEmpleado, float, float)}.
	 */
	@Test
	void testCalculoNominaBruta9A() {
        assertEquals(-1f, Empleado.calculoNominaBruta(TipoEmpleado.Otro, -500f, -5f), 0.01f);
	}
	
	/**
	 * Test method for {@link pkg.Empleado#calculoNominaBruta(pkg.Empleado.TipoEmpleado, float, float)}.
	 */
	@Test
	void testCalculoNominaBruta9B() {
        assertEquals(-1f, Empleado.calculoNominaBruta(TipoEmpleado.Otro, -500f, 5f), 0.01f);
	}
	
	/**
	 * Test method for {@link pkg.Empleado#calculoNominaBruta(pkg.Empleado.TipoEmpleado, float, float)}.
	 */
	@Test
	void testCalculoNominaBruta9C() {
        assertEquals(-1f, Empleado.calculoNominaBruta(TipoEmpleado.Otro, 500f, -5f), 0.01f);
	}

	/**
	 * Test method for {@link pkg.Empleado#calculoNominaBruta(pkg.Empleado.TipoEmpleado, float, float)}.
	 */
	@Test
	void testCalculoNominaBruta10() {
        assertEquals(-1f, Empleado.calculoNominaBruta(TipoEmpleado.Otro, 500f, 15f), 0.01f);
	}

	/**
	 * Test method for {@link pkg.Empleado#calculoNominaBruta(pkg.Empleado.TipoEmpleado, float, float)}.
	 */
	@Test
	void testCalculoNominaBruta11() {
        assertEquals(-1f, Empleado.calculoNominaBruta(TipoEmpleado.Otro, 1400f, 21f), 0.01f);
	}

	/**
	 * Test method for {@link pkg.Empleado#calculoNominaBruta(pkg.Empleado.TipoEmpleado, float, float)}.
	 */
	@Test
	void testCalculoNominaBruta12() {
        assertEquals(-1f, Empleado.calculoNominaBruta(TipoEmpleado.Otro, 1600f, 22f), 0.01f);
	}

	
	
	

	/*------------------------------	testCalculoNominaNeta	------------------------------*/
	/**
	 * Test method for {@link pkg.Empleado#calculoNominaNeta(float)}.
	 */
	@Test
	void testCalculoNominaNeta1() {
		assertEquals(-1f, Empleado.calculoNominaNeta(-500f), 0.01f); 		// negativa
	}


	/**
	 * Test method for {@link pkg.Empleado#calculoNominaNeta(float)}.
	 */
	@Test
	void testCalculoNominaNeta2() {
        assertEquals(2000.0f, Empleado.calculoNominaNeta(2000f), 0.01f); 	// <2100
	}
	
	/**
	 * Test method for {@link pkg.Empleado#calculoNominaNeta(float)}.
	 */
	@Test
	void testCalculoNominaNeta3() {
        assertEquals(1955.0f, Empleado.calculoNominaNeta(2300f), 0.01f); 	// 2100 < x < 2500
	}

	/**
	 * Test method for {@link pkg.Empleado#calculoNominaNeta(float)}.
	 */
	@Test
	void testCalculoNominaNeta4() {
        assertEquals(2214.0f, Empleado.calculoNominaNeta(2700f), 0.01f); 	// >2500
	}
}
