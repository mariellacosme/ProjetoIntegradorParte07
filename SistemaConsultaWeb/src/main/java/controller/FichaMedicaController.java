package controller;

import service.FichaMedicaService;
import model.FichaMedicaModel;
import java.sql.SQLException;
import java.util.List;

public class FichaMedicaController {

    private FichaMedicaService service = new FichaMedicaService();

    public void registrarFicha(FichaMedicaModel ficha) throws SQLException {
        service.registrarFicha(ficha);
    }

    public List<FichaMedicaModel> listarFichas() throws SQLException {
        return service.listarFichas();
    }
}
