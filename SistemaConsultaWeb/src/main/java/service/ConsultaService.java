package service;

import DAO.ConsultaDAO;
import model.ConsultaModel;
import java.sql.SQLException;
import java.util.List;

public class ConsultaService {

    private ConsultaDAO dao = new ConsultaDAO();

    public void agendarConsulta(ConsultaModel consulta) throws SQLException {
        if (consulta.getData().isBefore(java.time.LocalDate.now())) {
            throw new IllegalArgumentException("Data da consulta não pode ser no passado");
        }
        dao.salvar(consulta);
    }

    public List<ConsultaModel> listarConsultas() throws SQLException {
        return dao.listar();
    }
}
