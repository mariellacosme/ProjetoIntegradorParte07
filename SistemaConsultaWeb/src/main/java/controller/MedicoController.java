package controller;

import service.MedicoService;
import model.MedicoModel;
import java.sql.SQLException;
import java.util.List;

public class MedicoController {

    private MedicoService service = new MedicoService();

    public void cadastrarMedico(MedicoModel medico) throws SQLException {
        service.cadastrarMedico(medico);
    }

    public List<MedicoModel> listarMedicos() throws SQLException {
        return service.listarMedicos();
    }
}
