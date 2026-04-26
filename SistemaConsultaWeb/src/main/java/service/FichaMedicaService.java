package service;

import DAO.FichaMedicaDAO;
import model.FichaMedicaModel;
import java.sql.SQLException;
import java.util.List;

public class FichaMedicaService {

    private FichaMedicaDAO dao = new FichaMedicaDAO();

    public void registrarFicha(FichaMedicaModel ficha) throws SQLException {
        dao.salvar(ficha);
    }

    public List<FichaMedicaModel> listarFichas() throws SQLException {
        return dao.listar();
    }
}