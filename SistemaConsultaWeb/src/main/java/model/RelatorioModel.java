package model;

import java.time.LocalDate;

public class RelatorioModel {

    private int id;
    private int consultaId;
    private String tipo;
    private LocalDate dataInicio;
    private LocalDate dataFim;
    private String resumoDeConsultas;

    public RelatorioModel() {
    }

    public RelatorioModel(int consultaId, String tipo, LocalDate dataInicio, LocalDate dataFim, String resumoDeConsultas) {
        this.consultaId = consultaId;
        this.tipo = tipo;
        this.dataInicio = dataInicio;
        this.dataFim = dataFim;
        this.resumoDeConsultas = resumoDeConsultas;
    }

    // Getters e setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getConsultaId() {
        return consultaId;
    }

    public void setConsultaId(int consultaId) {
        this.consultaId = consultaId;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public LocalDate getDataInicio() {
        return dataInicio;
    }

    public void setDataInicio(LocalDate dataInicio) {
        this.dataInicio = dataInicio;
    }

    public LocalDate getDataFim() {
        return dataFim;
    }

    public void setDataFim(LocalDate dataFim) {
        this.dataFim = dataFim;
    }

    public String getResumoDeConsultas() {
        return resumoDeConsultas;
    }

    public void setResumoDeConsultas(String resumoDeConsultas) {
        this.resumoDeConsultas = resumoDeConsultas;
    }
}
