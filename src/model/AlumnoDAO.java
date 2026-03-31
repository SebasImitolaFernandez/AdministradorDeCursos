



package model;

import java.io.*;
import java.util.ArrayList;

public class AlumnoDAO {
    private final String FILE_NAME = "alumnos.txt";

    public void guardarLista(ArrayList<Alumno> lista) throws IOException {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(FILE_NAME))) {
            for (Alumno a : lista) {
                bw.write(a.toString());
                bw.newLine();
            }
        }
    }

    public ArrayList<Alumno> cargarLista() throws IOException {
        ArrayList<Alumno> lista = new ArrayList<>();
        File file = new File(FILE_NAME);
        if (!file.exists()) return lista;

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                String[] datos = linea.split(";");
                if (datos.length == 5) {
                    lista.add(new Alumno(datos[0], datos[1], Integer.parseInt(datos[2]), datos[3], datos[4]));
                }
            }
        }
        return lista;
    }
}