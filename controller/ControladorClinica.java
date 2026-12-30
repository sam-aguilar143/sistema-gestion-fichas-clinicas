package controller;
// Importamos librerias a utilizar 
import javax.swing.table.DefaultTableModel;

import model.RegistroPaciente;
import java.awt.TextField;
import java.util.ArrayList;

public class ControladorClinica{

// definimos una lista para almacenar los registros de los pacientes 
private ArrayList<RegistroPaciente> listaRegistros = new ArrayList<>();

// Metodo para agregar un nuevo registro a la lista y a la tabla 
public void agregarRegistro(String CodigoPaciente, String NombrePaciente, String Edad, String Diagnostico, String Fechaingreso,DefaultTableModel modelotabla){
    // creamos un objeto de la clase registro paciente 
    RegistroPaciente registro = new RegistroPaciente(CodigoPaciente,NombrePaciente,Integer.parseInt(Edad),Diagnostico,Fechaingreso);
    //Agregamos el objeto de la lista
    listaRegistros.add(registro);
    //Agrego una nueva fila a la tabla usando la tabla usando los datos del registro
    modelotabla.addRow(new Object[]{CodigoPaciente, NombrePaciente, Edad, Diagnostico, Fechaingreso}); 
}
// Metodo para consultar un registro de la tabla
public void consultarRegistro(int FilaSeleccionada, DefaultTableModel modeloTabla, TextField txtcodigo, TextField txtNombre, TextField txtedad, TextField txtdiagnostico, TextField txtFichaingreso){
    txtcodigo.setText(modeloTabla.getValueAt(FilaSeleccionada, 0).toString());
    txtNombre.setText(modeloTabla.getValueAt(FilaSeleccionada, 1).toString());
    txtedad.setText(modeloTabla.getValueAt(FilaSeleccionada, 2).toString());
    txtdiagnostico.setText(modeloTabla.getValueAt(FilaSeleccionada, 3).toString());
    txtFichaingreso.setText(modeloTabla.getValueAt(FilaSeleccionada, 4).toString());
}
 public void eliminarRegistro(DefaultTableModel modeloTabla, int FilaSeleccionada){
    // metodo para eliminar un registro de la lista y de la tabla
    listaRegistros.remove(FilaSeleccionada);
    //Elimino la fila de la tabla 
    modeloTabla.removeRow(FilaSeleccionada);
 }
 // Metodo para modificar un registro de la lista y de la tabla 
 public void modificarRegistro(String CodigoPaciente, String NombrePaciente, String Edad, String Diagnostico, String Fechaingreso, DefaultTableModel modeloTabla, int FilaSeleccionada){
    // Recuperamos el registro de lista en la fila seleccionada 
    RegistroPaciente registro = listaRegistros.get(FilaSeleccionada);
    // Actualizamos los datos del registro 
    registro.setCodigoPaciente(CodigoPaciente);
    registro.setNombrePaciente(NombrePaciente);
    registro.setEdad(FilaSeleccionada);
    registro.setDiagnostico(Diagnostico);
    registro.setFechaingreso(Fechaingreso);
    // Actualizamos los valores de la tabla con los nuevos datos ingresados
    modeloTabla.setValueAt(CodigoPaciente, FilaSeleccionada, 0);
    modeloTabla.setValueAt(NombrePaciente, FilaSeleccionada, 1);
    modeloTabla.setValueAt(Edad, FilaSeleccionada, 2);
    modeloTabla.setValueAt(Diagnostico, FilaSeleccionada, 3);
    modeloTabla.setValueAt(Fechaingreso, FilaSeleccionada, 4);
 }
}