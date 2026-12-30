package controller;
import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;


import javax.swing.table.DefaultTableModel;

// Definimos una clase publica para realizar los testeos 
public class ControladorClinicaTest {
    // Declaramos una instancia de la clase ControladorClinica
    //Para testear cada uno de sus metodos 
    ControladorClinica controlador = new ControladorClinica();
    // declaramos un modelo de la tabla que simula la UI
    private DefaultTableModel modelTabla;

    // Metodo que ejecuta antes de cada prueba
    @Before
    public void SetUp(){
        // Configuramos el modelo de la tabla para agregar 
        //Datos de prueba
        modelTabla = new DefaultTableModel(new Object[]{"Código", "Nombre", "Edad", "Diagnostico", "Ficha Ingreso"},0);

    }
    // prueba unitaria para testear el metodo AgregarRegistro
    @Test
    public void TestAgregarRegistro(){
        // llamamos el metodo para agregar para añadir un nuevo registro a la tabla 
        controlador.agregarRegistro("P001", "Carlos Gomez", "45", "Hipertension", "2023-11-01", modelTabla);
        //Verificamos que se haya agregado una fila a la tabla 
        assertEquals(1, modelTabla.getRowCount());
        // Verificamos que el valor de la primera columna sea 002
        assertEquals("P001", modelTabla.getValueAt(0, 0));
        //Verifico que el valor de la segunda columna sea Jaime
        assertEquals("Carlos Gomez", modelTabla.getValueAt(0, 1));

    }
    // Prueba unitaria para el metodo Eliminar
    @Test
    public void testEliminarRegistro(){
        // agregamos un registro para luego eliminarlo
        controlador.agregarRegistro("P003", "Luis Martinez", "50", "Asma", "2023-09-20", modelTabla);
        // verificamos que el metodo eliminar borre la fila 
        controlador.eliminarRegistro(modelTabla, 0);
        // verificamos que el numero de filas en la tabla sea 30
        assertEquals(0, modelTabla.getRowCount());
    }
    // Prueba unitaria para el metodo modificarRegistro
    @Test
    public void testModificarRegistro(){
        // Agregamos el registro para modificarlo
        controlador.agregarRegistro("P002", "Ana lopez", "30", "Diabetes", "2023-10-15", modelTabla);
        // llamamos el metodo de modificacion en el registro
        controlador.modificarRegistro("P002", "Ana Perez", "31", "Diabetes Tipo 2", "2023-11-01", modelTabla, 0);
        // vereficamos que el nombre de la segunda columna se haya actualizado 
        assertEquals("Ana Perez", modelTabla.getValueAt(0, 1));
        // Vereficamos que el tipo de edad de la tercerea columna se modifique 
        assertEquals("31", modelTabla.getValueAt(0, 2));
    }
}
