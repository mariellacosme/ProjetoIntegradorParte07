package controller;

import service.RelatorioService;
import model.RelatorioModel;
import java.sql.SQLException;
import java.util.List;

public class RelatorioController {

    private RelatorioService service = new RelatorioService();

    public void gerarRelatorio(RelatorioModel relatorio) throws SQLException {
        service.gerarRelatorio(relatorio);
    }

    public List<RelatorioModel> listarRelatorios() throws SQLException {
        return service.listarRelatorios();
    }
}
