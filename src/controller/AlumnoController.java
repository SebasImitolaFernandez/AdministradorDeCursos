package controller;

import model.*;
import view.VentanaAlumnos;
import view.VentanaPrincipal;
import java.util.ArrayList;
import javax.swing.DefaultListModel;
import javax.swing.JOptionPane;

public class AlumnoController {

    private VentanaPrincipal vistaPrincipal;
    private VentanaAlumnos vistaAlumnos;
    private AlumnoDAO dao;
    private ArrayList<Alumno> lista;
    private DefaultListModel<String> modeloLista;

    public AlumnoController(VentanaPrincipal vistaPrincipal, AlumnoDAO dao) {
        this.vistaPrincipal = vistaPrincipal;
        this.dao = dao;
        this.modeloLista = new DefaultListModel<>();

        try {
            this.lista = dao.cargarLista();
        } catch (Exception e) {
            this.lista = new ArrayList<>();
        }

        this.vistaPrincipal.crearCurso.addActionListener(e -> accionCrearCurso());
        this.vistaPrincipal.gestionarAlumnos.addActionListener(e -> abrirVentanaAlumnos());
    }

    private void abrirVentanaAlumnos() {
        this.vistaAlumnos = new VentanaAlumnos(vistaPrincipal, true);
        this.vistaAlumnos.listaAlumnos.setModel(modeloLista);
        refrescarLista();

        this.vistaAlumnos.jButton1.addActionListener(e -> accionAgregar());
        this.vistaAlumnos.jButton2.addActionListener(e -> accionEliminar());

        this.vistaAlumnos.setVisible(true);
    }

    private void accionCrearCurso() {
        String id = vistaPrincipal.jTextField1.getText();
        String nombre = vistaPrincipal.jTextField2.getText();
        
        if (!id.isEmpty() && !nombre.isEmpty()) {
            JOptionPane.showMessageDialog(vistaPrincipal, "Curso creado: " + nombre);
            vistaPrincipal.jTextField1.setText("");
            vistaPrincipal.jTextField2.setText("");
        }
    }

    private void accionAgregar() {
        try {
            String d = vistaAlumnos.jTextField1.getText();
            String nom = vistaAlumnos.jTextField2.getText();
            String ape = vistaAlumnos.jTextField3.getText();
            int ed = Integer.parseInt(vistaAlumnos.jTextField4.getText());
            String cur = "General";

            Alumno nuevo = new Alumno(nom, ape, ed, cur, d);
            lista.add(nuevo);
            dao.guardarLista(lista);
            refrescarLista();
            limpiarCampos();
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(vistaAlumnos, "Error: La edad debe ser un número");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(vistaAlumnos, "Error al guardar");
        }
    }

    private void accionEliminar() {
        int filaSeleccionada = vistaAlumnos.listaAlumnos.getSelectedIndex();

        if (filaSeleccionada != -1) {
            int confirmacion = JOptionPane.showConfirmDialog(vistaAlumnos,
                    "¿Eliminar alumno?", "Confirmar",
                    JOptionPane.YES_NO_OPTION);

            if (confirmacion == JOptionPane.YES_OPTION) {
                lista.remove(filaSeleccionada);
                try {
                    dao.guardarLista(lista);
                    refrescarLista();
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(vistaAlumnos, "Error al actualizar archivo");
                }
            }
        }
    }

    private void refrescarLista() {
        modeloLista.clear();
        for (Alumno a : lista) {
            modeloLista.addElement(a.getDni() + " - " + a.getNombre() + " " + a.getApellido());
        }
    }

    private void limpiarCampos() {
        vistaAlumnos.jTextField1.setText("");
        vistaAlumnos.jTextField2.setText("");
        vistaAlumnos.jTextField3.setText("");
        vistaAlumnos.jTextField4.setText("");
    }
}