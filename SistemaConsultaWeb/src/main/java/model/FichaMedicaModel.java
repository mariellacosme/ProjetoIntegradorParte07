package model;

import java.time.LocalDateTime;

public class FichaMedicaModel {

    private int id;
    private int pacienteId;
    private int medicoId;
    private String descricao;
    private LocalDateTime dataRegistro;

    public FichaMedicaModel() {
    }

    public FichaMedicaModel(int pacienteId, int medicoId, String descricao) {
        this.pacienteId = pacienteId;
        this.medicoId = medicoId;
        this.descricao = descricao;
        this.dataRegistro = LocalDateTime.now();
    }

    // Getters e setters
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

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public LocalDateTime getDataRegistro() {
        return dataRegistro;
    }

    public void setDataRegistro(LocalDateTime dataRegistro) {
        this.dataRegistro = dataRegistro;
    }
}
