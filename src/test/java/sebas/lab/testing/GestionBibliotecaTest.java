package sebas.lab.testing;

import org.junit.Test;
import static org.junit.Assert.*;
import java.util.List;

public class GestionBibliotecaTest {

    @Test
    public void testCalcularPrecioSinDescuento() {
        GestionBiblioteca gb = new GestionBiblioteca();
        double precio = 100.0;
        double resultado = gb.calcularPrecioConDescuento(precio, 0.0);
        assertEquals(100.0, resultado, 0.0001);
    }

    @Test
    public void testCalcularPrecioConDescuento50() {
        GestionBiblioteca gb = new GestionBiblioteca();
        double precio = 200.0;
        double resultado = gb.calcularPrecioConDescuento(precio, 50.0);
        assertEquals(100.0, resultado, 0.0001);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testCalcularPrecioPrecioNegativo() {
        GestionBiblioteca gb = new GestionBiblioteca();
        gb.calcularPrecioConDescuento(-10.0, 10.0);
    }

    @Test
    public void testLibroNoDisponible() {
        GestionBiblioteca gb = new GestionBiblioteca();
        // libro no fue agregado, debe retornar false
        assertFalse(gb.estaDisponible("LibroInexistente"));
    }

    @Test
    public void testLibroDisponibleDespuesDeAgregar() {
        GestionBiblioteca gb = new GestionBiblioteca();
        String titulo = "Don Quijote";
        boolean agregado = gb.agregarLibro(titulo);
        assertTrue("agregarLibro debe retornar true", agregado);
        assertTrue("estaDisponible debe retornar true después de agregar", gb.estaDisponible(titulo));
    }

    @Test
    public void testAgregarLibroExitoso() {
        GestionBiblioteca gb = new GestionBiblioteca();
        String titulo = "Cien Años de Soledad";
        boolean agregado = gb.agregarLibro(titulo);
        assertTrue("agregarLibro debe retornar true al agregar un libro nuevo", agregado);
        assertTrue(gb.estaDisponible(titulo));
        assertEquals(1, gb.getCantidadLibros());
    }

    @Test
    public void testAgregarLibroDuplicadoRetornaFalse() {
        GestionBiblioteca gb = new GestionBiblioteca();
        String titulo = "El Principito";
        boolean primero = gb.agregarLibro(titulo);
        boolean segundo = gb.agregarLibro(titulo); // intento duplicado
        assertTrue("primer agregado debe ser true", primero);
        assertFalse("segundo agregado (duplicado) debe ser false", segundo);
        assertEquals(1, gb.getCantidadLibros());
    }

    @Test
    public void testCategoriaPrincipiante() {
        GestionBiblioteca gb = new GestionBiblioteca();
        assertEquals("Principiante", gb.obtenerCategoriaLector(0));
    }

    @Test
    public void testCategoriaIntermedio() {
        GestionBiblioteca gb = new GestionBiblioteca();
        assertEquals("Intermedio", gb.obtenerCategoriaLector(5));
    }

    @Test(expected = IllegalArgumentException.class)
    public void testCategoriaConNumeroNegativo() {
        GestionBiblioteca gb = new GestionBiblioteca();
        gb.obtenerCategoriaLector(-1);
    }

    @Test
    public void testObtenerLibrosNuncaEsNull() {
        GestionBiblioteca gb = new GestionBiblioteca();
        List<String> lista = gb.obtenerLibrosDisponibles();
        assertNotNull("obtenerLibrosDisponibles no debe retornar null", lista);
    }

    @Test
    public void testObtenerLibrosRetornaCopia() {
        GestionBiblioteca gb = new GestionBiblioteca();
        gb.agregarLibro("LibroA");
        List<String> lista = gb.obtenerLibrosDisponibles();
        // modificar la lista retornada no debe afectar el estado interno
        lista.clear();
        assertEquals("La cantidad interna no debe cambiar al modificar la copia", 1, gb.getCantidadLibros());
    }
}
