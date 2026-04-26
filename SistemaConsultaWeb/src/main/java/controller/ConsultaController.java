package controller;

import service.ConsultaService;
import model.ConsultaModel;
import java.sql.SQLException;
import java.util.List;

public class ConsultaController {

    private ConsultaService service = new ConsultaService();

    public void agendarConsulta(ConsultaModel consulta) throws SQLException {
        service.agendarConsulta(consulta);
    }

    public List<ConsultaModel> listarConsultas() throws SQLException {
        return service.listarConsultas();
    }
}
