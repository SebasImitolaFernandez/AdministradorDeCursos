/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import java.util.ArrayList;

public class Curso {
    private String idCurso;
    private String nombreCurso;
    private ArrayList<Alumno> alumnos; 
    public Curso(String idCurso, String nombreCurso) {
        this.idCurso = idCurso;
        this.nombreCurso = nombreCurso;
        this.alumnos = new ArrayList<>();
    }

    // Getters
    public String getIdCurso() { return idCurso; }
    public String getNombreCurso() { return nombreCurso; }
    public ArrayList<Alumno> getAlumnos() { return alumnos; }

    @Override
    public String toString() {
        return idCurso + " - " + nombreCurso;
    }
}
