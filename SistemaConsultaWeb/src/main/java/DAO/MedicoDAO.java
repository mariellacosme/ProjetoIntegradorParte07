package DAO;

import model.MedicoModel;
import util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class MedicoDAO {

    public void salvar(MedicoModel medico) throws SQLException {
        String sql = "INSERT INTO medico (nome, cpf, email, telefone, endereco, crm, especialidade, diasdisponiveis, horariosdisponiveis) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = DBConnection.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            stmt.setString(1, medico.getNome());
            stmt.setString(2, medico.getCpf());
            stmt.setString(3, medico.getEmail());
            stmt.setString(4, medico.getTelefone());
            stmt.setString(5, medico.getEndereco());
            stmt.setString(6, medico.getCrm());
            stmt.setString(7, medico.getEspecialidade());
            stmt.setString(8, medico.getDiasDisponiveis());
            stmt.setString(9, medico.getHorariosDisponiveis());

            stmt.executeUpdate();

            ResultSet rs = stmt.getGeneratedKeys();
            if (rs.next()) {
                medico.setId(rs.getInt(1));
            }
        }
    }

    public List<MedicoModel> listar() throws SQLException {
        List<MedicoModel> lista = new ArrayList<>();
        String sql = "SELECT * FROM medico";

        try (Connection conn = DBConnection.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql); ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                MedicoModel medico = new MedicoModel();
                medico.setId(rs.getInt("idmedico"));
                medico.setNome(rs.getString("nome"));
                medico.setCpf(rs.getString("cpf"));
                medico.setEmail(rs.getString("email"));
                medico.setTelefone(rs.getString("telefone"));
                medico.setEndereco(rs.getString("endereco"));
                medico.setCrm(rs.getString("crm"));
                medico.setEspecialidade(rs.getString("especialidade"));
                medico.setDiasDisponiveis(rs.getString("diasdisponiveis"));
                medico.setHorariosDisponiveis(rs.getString("horariosdisponiveis"));
                lista.add(medico);
            }
        }
        return lista;
    }
}
