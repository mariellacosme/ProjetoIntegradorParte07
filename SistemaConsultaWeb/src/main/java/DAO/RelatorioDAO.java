package DAO;

import model.RelatorioModel;
import util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class RelatorioDAO {

    public void salvar(RelatorioModel relatorio) throws SQLException {
        String sql = "INSERT INTO relatorio (consulta_id, tipo, datainicio, datafim, resumodeconsultas) VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = DBConnection.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            stmt.setInt(1, relatorio.getConsultaId());
            stmt.setString(2, relatorio.getTipo());
            stmt.setDate(3, Date.valueOf(relatorio.getDataInicio()));
            stmt.setDate(4, Date.valueOf(relatorio.getDataFim()));
            stmt.setString(5, relatorio.getResumoDeConsultas());

            stmt.executeUpdate();

            ResultSet rs = stmt.getGeneratedKeys();
            if (rs.next()) {
                relatorio.setId(rs.getInt(1));
            }
        }
    }

    public List<RelatorioModel> listar() throws SQLException {
        List<RelatorioModel> lista = new ArrayList<>();
        String sql = "SELECT * FROM relatorio";

        try (Connection conn = DBConnection.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql); ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                RelatorioModel r = new RelatorioModel();
                r.setId(rs.getInt("idrelatorio"));
                r.setConsultaId(rs.getInt("consulta_id"));
                r.setTipo(rs.getString("tipo"));
                r.setDataInicio(rs.getDate("datainicio").toLocalDate());
                r.setDataFim(rs.getDate("datafim").toLocalDate());
                r.setResumoDeConsultas(rs.getString("resumodeconsultas"));
                lista.add(r);
            }
        }
        return lista;
    }
}
