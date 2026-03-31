package administrador_archivos;

import java.io.IOException;
import view.VentanaPrincipal;
import model.AlumnoDAO;
import controller.AlumnoController;

public class Administrador_archivos {

    public static void main(String[] args) throws IOException {
        VentanaPrincipal vista = new VentanaPrincipal();
        AlumnoDAO dao = new AlumnoDAO();
        
        // Iniciamos el controlador único pasándole la ventana principal
        new AlumnoController(vista, dao);
        
        vista.setVisible(true);
    }
}