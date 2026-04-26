package service;

import DAO.MedicoDAO;
import model.MedicoModel;
import util.ValidationUtil;
import java.sql.SQLException;
import java.util.List;

public class MedicoService {

    private MedicoDAO dao = new MedicoDAO();

    public void cadastrarMedico(MedicoModel medico) throws SQLException {
        if (!ValidationUtil.isValidCPF(medico.getCpf())) {
            throw new IllegalArgumentException("CPF inválido");
        }
        if (!ValidationUtil.isValidEmail(medico.getEmail())) {
            throw new IllegalArgumentException("Email inválido");
        }
        if (!ValidationUtil.isValidTelefone(medico.getTelefone())) {
            throw new IllegalArgumentException("Telefone inválido");
        }
        dao.salvar(medico);
    }

    public List<MedicoModel> listarMedicos() throws SQLException {
        return dao.listar();
    }
}
