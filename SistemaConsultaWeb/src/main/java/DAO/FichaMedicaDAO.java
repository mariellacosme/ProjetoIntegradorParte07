package DAO;

import model.FichaMedicaModel;
import util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class FichaMedicaDAO {

    public void salvar(FichaMedicaModel ficha) throws SQLException {
        String sql = "INSERT INTO informacoesmedicas (paciente_id, medico_id, descricao) VALUES (?, ?, ?)";
        try (Connection conn = DBConnection.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            stmt.setInt(1, ficha.getPacienteId());
            stmt.setInt(2, ficha.getMedicoId());
            stmt.setString(3, ficha.getDescricao());

            stmt.executeUpdate();

            ResultSet rs = stmt.getGeneratedKeys();
            if (rs.next()) {
                ficha.setId(rs.getInt(1));
            }
        }
    }

    public List<FichaMedicaModel> listar() throws SQLException {
        List<FichaMedicaModel> lista = new ArrayList<>();
        String sql = "SELECT * FROM informacoesmedicas";

        try (Connection conn = DBConnection.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql); ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                FichaMedicaModel f = new FichaMedicaModel();
                f.setId(rs.getInt("idinformacoesmedicas"));
                f.setPacienteId(rs.getInt("paciente_id"));
                f.setMedicoId(rs.getInt("medico_id"));
                f.setDescricao(rs.getString("descricao"));
                f.setDataRegistro(rs.getTimestamp("dataregistro").toLocalDateTime());
                lista.add(f);
            }
        }
        return lista;
    }
}
