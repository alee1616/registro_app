package com.example.registro_app;

import com.example.registro_app.dao.EstudianteDAO;
import com.example.registro_app.modelos.Estudiante;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

public class EstudianteController {
    EstudianteDAO registros = new EstudianteDAO();
    @FXML
    private TextField txtnombre;
    @FXML
    private TextField txtnota;
    @FXML
    private Label lblPromedio;


    @FXML
    protected void onGuardarClick(){
        leerDatos();
        limpiarTextFields();
    }

    @FXML
    private void leerDatos(){
        String nombre = txtnombre.getText();
        int nota = Integer.parseInt(txtnota.getText());
        guardarDatos(nombre, nota);
    }

    private void guardarDatos(String nombre, int nota){
        Estudiante estudiate = new Estudiante(nombre, nota);
        registros.agregarEstudiante(estudiate);
    }

    private void mostrarPromedio(){
        lblPromedio.setText("Promedio: " + registros.getPromedio());
    }

    private void limpiarTextFields(){
        txtnombre.setText("");
        txtnota.setText("");
        mostrarPromedio();
    }



}
