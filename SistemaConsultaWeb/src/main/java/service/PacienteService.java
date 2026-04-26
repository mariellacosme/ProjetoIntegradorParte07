package service;

import DAO.PacienteDAO;
import model.PacienteModel;
import util.ValidationUtil;
import java.sql.SQLException;
import java.util.List;

public class PacienteService {

    private PacienteDAO dao = new PacienteDAO();

    public void cadastrarPaciente(PacienteModel paciente) throws SQLException {
        
        if (!ValidationUtil.isValidCPF(paciente.getCpf())) {
            throw new IllegalArgumentException("CPF inválido");
        }
        if (!ValidationUtil.isValidEmail(paciente.getEmail())) {
            throw new IllegalArgumentException("Email inválido");
        }
        if (!ValidationUtil.isValidTelefone(paciente.getTelefone())) {
            throw new IllegalArgumentException("Telefone inválido");
        }
        dao.salvar(paciente);
    }

    public List<PacienteModel> listarPacientes() throws SQLException {
        return dao.listar();
    }
}