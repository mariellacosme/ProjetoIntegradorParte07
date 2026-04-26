package model;

import java.time.LocalDate;
import java.time.LocalTime;

public class ConsultaModel {

    private int id;
    private int pacienteId;
    private int medicoId;
    private LocalDate data;
    private LocalTime hora;
    private String status;

    public ConsultaModel() {
    }

    public ConsultaModel(int pacienteId, int medicoId, LocalDate data, LocalTime hora, String status) {
        this.pacienteId = pacienteId;
        this.medicoId = medicoId;
        this.data = data;
        this.hora = hora;
        this.status = status;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getPacienteId() {
        return pacienteId;
    }

    public void setPacienteId(int pacienteId) {
        this.pacienteId = pacienteId;
    }

    public int getMedicoId() {
        return medicoId;
    }

    public void setMedicoId(int medicoId) {
        this.medicoId = medicoId;
    }

    public LocalDate getData() {
        return data;
    }

    public void setData(LocalDate data) {
        this.data = data;
    }

    public LocalTime getHora() {
        return hora;
    }

    public void setHora(LocalTime hora) {
        this.hora = hora;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
