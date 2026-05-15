import model.Consulta;
import model.Estudiante;
import model.Medico;
import service.GestionConsulta;

public class Main {
    public static void main(String[] args) {
        Estudiante estudiante1 = new Estudiante(
                23021631,
                "Avril",
                "Quezada",
                20,
                "Administracion de Empresas"
        );
        Medico medico1 = new Medico(
                23035,
                "Juan",
                "Espinoza",
                "Ortopedia"

        );
        Consulta consulta1 = new Consulta(
                1,
                "Caida y dolor intenso en la mano derecha",
                "14/05/2026",
                "Fractura de la mano derecha",
                estudiante1,
                medico1
        );

        GestionConsulta gestionConsulta = new GestionConsulta();
        gestionConsulta.agregarConsulta(consulta1);
        gestionConsulta.mostrarConsulta(1);
    }
}
