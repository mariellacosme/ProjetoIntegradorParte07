package DAO;

import model.PacienteModel;
import util.DBConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PacienteDAO {

    public void salvar(PacienteModel paciente) throws SQLException {
        String sql = "INSERT INTO paciente (nome, cpf, email, telefone, endereco, planodesaude) VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection conn = DBConnection.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            stmt.setString(1, paciente.getNome());
            stmt.setString(2, paciente.getCpf());
            stmt.setString(3, paciente.getEmail());
            stmt.setString(4, paciente.getTelefone());
            stmt.setString(5, paciente.getEndereco());
            stmt.setString(6, paciente.getPlanoDeSaude());

            stmt.executeUpdate();

            ResultSet rs = stmt.getGeneratedKeys();
            if (rs.next()) {
                paciente.setId(rs.getInt(1));
            }
        }
    }

    public List<PacienteModel> listar() throws SQLException {
        List<PacienteModel> lista = new ArrayList<>();
        String sql = "SELECT * FROM paciente";

        try (Connection conn = DBConnection.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql); ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                PacienteModel paciente = new PacienteModel();
                paciente.setId(rs.getInt("idpaciente"));
                paciente.setNome(rs.getString("nome"));
                paciente.setCpf(rs.getString("cpf"));
                paciente.setEmail(rs.getString("email"));
                paciente.setTelefone(rs.getString("telefone"));
                paciente.setEndereco(rs.getString("endereco"));
                paciente.setPlanoDeSaude(rs.getString("planodesaude"));
                lista.add(paciente);
            }
        }
        return lista;
    }
}
