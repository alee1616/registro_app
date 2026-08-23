package com.example.registro_app.dao;

import com.example.registro_app.modelos.Estudiante;

import java.util.ArrayList;
import java.util.List;

public class EstudianteDAO {
    private List<Estudiante> estudiantes;

    public EstudianteDAO() {
        estudiantes = new ArrayList<>();
    }

    public void agregarEstudiante(Estudiante estudiante) {
        estudiantes.add(estudiante);
    }

    public double getPromedio(){
        return estudiantes.stream().mapToInt(Estudiante::getNota).average
                ().orElse(0.0);
    }
}
