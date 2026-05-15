package model;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class Consulta {
    @NotNull
    private int idConsulta;
    @NotBlank
    private String motivo;
    @NotBlank
    private String fecha;
    @NotBlank
    private String diagnostico;
    private Estudiante estudiante;
    private Medico medico;

    public Consulta(int idConsulta, String motivo, String fecha, String diagnostico, Estudiante estudiante, Medico medico) {
        this.idConsulta = idConsulta;
        this.motivo = motivo;
        this.fecha = fecha;
        this.diagnostico = diagnostico;
        this.estudiante = estudiante;
        this.medico = medico;
    }

    public int getIdConsulta() {
        return idConsulta;
    }

    public void setIdConsulta(int idConsulta) {
        this.idConsulta = idConsulta;
    }

    public String getMotivo() {
        return motivo;
    }

    public void setMotivo(String motivo) {
        this.motivo = motivo;
    }

    public String getFecha() {
        return fecha;
    }

    public void setFecha(String fecha) {
        this.fecha = fecha;
    }

    public String getDiagnostico() {
        return diagnostico;
    }

    public void setDiagnostico(String diagnostico) {
        this.diagnostico = diagnostico;
    }

    public Estudiante getEstudiante() {
        return estudiante;
    }

    public void setEstudiante(Estudiante estudiante) {
        this.estudiante = estudiante;
    }

    public Medico getMedico() {
        return medico;
    }

    public void setMedico(Medico medico) {
        this.medico = medico;
    }
}
