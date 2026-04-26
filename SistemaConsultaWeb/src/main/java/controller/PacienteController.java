package controller;

import service.PacienteService;
import model.PacienteModel;
import java.sql.SQLException;
import java.util.List;

public class PacienteController {

    private PacienteService service = new PacienteService();

    public void cadastrarPaciente(PacienteModel paciente) throws SQLException {
        service.cadastrarPaciente(paciente);
    }

    public List<PacienteModel> listarPacientes() throws SQLException {
        return service.listarPacientes();
    }
}
