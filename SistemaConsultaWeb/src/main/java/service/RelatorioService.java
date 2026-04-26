package service;

import DAO.RelatorioDAO;
import model.RelatorioModel;
import java.sql.SQLException;
import java.util.List;

public class RelatorioService {

    private RelatorioDAO dao = new RelatorioDAO();

    public void gerarRelatorio(RelatorioModel relatorio) throws SQLException {
        
        dao.salvar(relatorio);
    }

    public List<RelatorioModel> listarRelatorios() throws SQLException {
        return dao.listar();
    }
}