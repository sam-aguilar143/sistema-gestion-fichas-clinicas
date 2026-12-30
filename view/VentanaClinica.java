package view;

import controller.ControladorClinica;
import java.awt.*;
import java.awt.event.*;

import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;


public class VentanaClinica extends Frame {

    // Componentes de la interfaz gráfica
    private Label lblTitulo, lblCodigo, lblNombre, lblEdad, lblDiagnostico, lblFecha;
    private TextField txtCodigo, txtNombre, txtEdad,txtDiagnostico, txtFecha;
    private Button btnAgregar, btnConsultar, btnModificar, btnEliminar;
    private JTable tablaRegistroPaciente;
    private DefaultTableModel modeloTabla;
    private JScrollPane scrollPane;


    // Controlador
    ControladorClinica controlador = new ControladorClinica();

    // Constructor de la ventana
    public VentanaClinica() {
        setLayout(null);
        setSize(800, 400);
        setTitle("Registro de Pacientes - Clínica");
        setBackground(Color.LIGHT_GRAY);
        setLocationRelativeTo(null);
        configurarCamposDeEntradas();
        configurarBotonesDeEventos();
        //configurarTablaDeDatos();
        configurarTablaDeDatos();
        configurarEventos();
    }

    // Método de configuración para los campos de entrada
    private void configurarCamposDeEntradas() {
        lblTitulo = new Label("Sistema de Registro de Pacientes");
        lblTitulo.setFont(new Font("Arial", Font.BOLD, 20));
        lblTitulo.setBounds(50, 40, 500, 30);
        add(lblTitulo);

        lblCodigo = new Label("Código Paciente:");
        lblCodigo.setBounds(50, 100, 100, 20);
        add(lblCodigo);

        txtCodigo = new TextField();
        txtCodigo.setBounds(180, 100, 150, 20);
        add(txtCodigo);

        lblNombre = new Label("Nombre:");
        lblNombre.setBounds(50, 130, 80, 20);
        add(lblNombre);

        txtNombre = new TextField();
        txtNombre.setBounds(180, 130, 150, 20);
        add(txtNombre);

        lblEdad = new Label("Edad:");
        lblEdad.setBounds(50, 160, 100, 20);
        add(lblEdad);

        txtEdad = new TextField();
        txtEdad.setBounds(180, 160, 150, 20);
        add(txtEdad);

        lblDiagnostico = new Label("Diagnóstico:");
        lblDiagnostico.setBounds(50, 190, 120, 20);
        add(lblDiagnostico);

        txtDiagnostico = new TextField();
        txtDiagnostico.setBounds(180, 190, 150, 20);
        add(txtDiagnostico);

        lblFecha = new Label("Fecha de Ingreso:");
        lblFecha.setBounds(50, 220, 120, 20);
        add(lblFecha);

        txtFecha = new TextField();
        txtFecha.setBounds(180, 220, 150, 20);
        add(txtFecha);

    }
    // Metodo para configurar la tabla de datos 
    private void configurarTablaDeDatos(){
        //Definimos un Arreglo para las columnas de datos 
        String[] columnas = {"Codigo de paciente", "Nombre", "Edad", "Diagnostico", "Fecha Ingreso"};
        // creo un modelo de datos para la tabla 
        modeloTabla = new DefaultTableModel(columnas,0);
        // creo la tabla utilizando el modelo de datos
        tablaRegistroPaciente = new JTable(modeloTabla);
        // Agregamos un ScrollPane a la tabla 
        scrollPane = new JScrollPane(tablaRegistroPaciente);
        // Establecemos la posicion del Scroll que contiene la tabla 
        scrollPane.setBounds(350, 100, 400, 200);
        // agregamos el elemento a la ventana
        add(scrollPane);
    }


    // Método para configurar los botones
    private void configurarBotonesDeEventos() {
        btnAgregar = new Button("Agregar");
        btnAgregar.setBounds(50, 260, 100, 30);
        add(btnAgregar);

        btnConsultar = new Button("Consultar");
        btnConsultar.setBounds(50, 300, 100, 30);
        add(btnConsultar);

        btnModificar = new Button("Modificar");
        btnModificar.setBounds(180, 300, 100, 30);
        add(btnModificar);

        btnEliminar = new Button("Eliminar");
        btnEliminar.setBounds(180, 260, 100, 30);
        add(btnEliminar);
       
    }    
    // Metodo para configurar los eventos de cada boton
    private void configurarEventos(){
        // evento del boton agregar 
        btnAgregar.addActionListener(new ActionListener() {
            // metodo del boton 
            @Override
            public void actionPerformed(ActionEvent e){
                controlador.agregarRegistro(
                    txtCodigo.getText(),
                    txtNombre.getText(),
                    txtEdad.getText(),
                    txtDiagnostico.getText(),
                    txtFecha.getText(),
                    modeloTabla
                );
                
            } 
        });
        // Evento del boton consultar 
        btnConsultar.addActionListener(new ActionListener() {
            // Metodo del boton 
            @Override
            public void actionPerformed(ActionEvent e){
                //Obtenemos la fila indice seleccionada por el usuario
                int FilaSeleccionada = tablaRegistroPaciente.getSelectedRow();
                //Verifico si se ha seleccionado una fila
                if (FilaSeleccionada >= 0) {
                    controlador.consultarRegistro(FilaSeleccionada, modeloTabla, txtCodigo, txtNombre, txtEdad, txtDiagnostico, txtFecha);
                }

            }
        });
        // Evento del boton Modificar 
        btnModificar.addActionListener(new ActionListener() {
            // metodo del boton
            @Override
            public void actionPerformed(ActionEvent e){
                //Obtenemos la fila seleccionada de la tabla
                int FilaSeleccionada = tablaRegistroPaciente.getSelectedRow();
                //Verifico si hay una fila seleccionada
                if (FilaSeleccionada >= 0) {
                    controlador.modificarRegistro(
                        txtCodigo.getText(),
                        txtNombre.getText(),
                        txtEdad.getText(),
                        txtDiagnostico.getText(),
                        txtFecha.getText(),
                        modeloTabla,
                        FilaSeleccionada
                    );
                    
                }

            }
        });
        // Evento del boton eliminar 
        btnEliminar.addActionListener(new ActionListener() {
            // Metodo del boton
            @Override
            public void actionPerformed(ActionEvent e){
                //Obtenemos el indice de la fila seleccionada
                int FilaSeleccionada = tablaRegistroPaciente.getSelectedRow();
                //Verifico si el usuario selecciono un fila
                if (FilaSeleccionada >= 0) {
                    //Elimino el registro seleccionado
                    controlador.eliminarRegistro(modeloTabla, FilaSeleccionada);
                }
            }
        });
        // evento para cerrar la ventana
        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e){
                System.exit(0);
            }
        });
        // metodo para limpiar los campos de tecto
        
        
        
    }
}
