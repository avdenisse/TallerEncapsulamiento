package service;

import model.Consulta;

import java.util.ArrayList;

public class GestionConsulta implements  IServiceConsulta {
    ArrayList<Consulta> consultas = new ArrayList<>();
    @Override
    public void agregarConsulta(Consulta consulta) {
        consultas.add(consulta);
        System.out.println("Consulta agregada exitosamente");

    }

    @Override
    public void mostrarConsulta(int idConsulta) {
        boolean encontrada= false;
        for(Consulta c : consultas){
            if(c.getIdConsulta() == idConsulta){
                System.out.println("INFORME DE CONSULTA");
                System.out.println("ID Consulta: " + c.getIdConsulta());
                System.out.println("CIF del estudiante: " + c.getEstudiante().getCif());
                System.out.println("Nombre del paciente: " + c.getEstudiante().getNombre());
                System.out.println("Apellido del paciente: " + c.getEstudiante().getApellido());
                System.out.println("Edad del paciente: " + c.getEstudiante().getEdad());
                System.out.println("Carrera: "  + c.getEstudiante().getCarrera());
                System.out.println("Fecha: " + c.getFecha());
                System.out.println("Motivo de consulta: " + c.getMotivo());
                System.out.println("Diagnostico: " + c.getDiagnostico());
                System.out.println("Nombre del medico" + c.getMedico().getNombre());
                System.out.println("Apellido del medico" + c.getMedico().getApellido());
                System.out.println("Especialidad: "  + c.getMedico().getEspecialidad());
                encontrada= true;
            }
            else{
                System.out.println("Consulta no encontrada");
            }
        }

    }
}
