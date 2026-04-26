package DAO;

import model.ConsultaModel;
import util.DBConnection;

import java.sql.*;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

public class ConsultaDAO {

    public void salvar(ConsultaModel consulta) throws SQLException {
        String sql = "INSERT INTO consulta (paciente_id, medico_id, data, hora, status) VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = DBConnection.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            stmt.setInt(1, consulta.getPacienteId());
            stmt.setInt(2, consulta.getMedicoId());
            stmt.setDate(3, Date.valueOf(consulta.getData()));
            stmt.setTime(4, Time.valueOf(consulta.getHora()));
            stmt.setString(5, consulta.getStatus());

            stmt.executeUpdate();

            ResultSet rs = stmt.getGeneratedKeys();
            if (rs.next()) {
                consulta.setId(rs.getInt(1));
            }
        }
    }

    public List<ConsultaModel> listar() throws SQLException {
        List<ConsultaModel> lista = new ArrayList<>();
        String sql = "SELECT * FROM consulta";

        try (Connection conn = DBConnection.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql); ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                ConsultaModel c = new ConsultaModel();
                c.setId(rs.getInt("idconsulta"));
                c.setPacienteId(rs.getInt("paciente_id"));
                c.setMedicoId(rs.getInt("medico_id"));
                c.setData(rs.getDate("data").toLocalDate());
                c.setHora(rs.getTime("hora").toLocalTime());
                c.setStatus(rs.getString("status"));
                lista.add(c);
            }
        }
        return lista;
    }
}
