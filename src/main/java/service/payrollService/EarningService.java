package service.payrollService;

import java.sql.SQLException;
import java.util.List;
import dao.payrollDAO.EarningDAO;
import helper.payrollHelper.EarningHelper;
import model.Earning;
import model.EarningType;

public class EarningService {

    EarningDAO dao = new EarningDAO();

    // ===== EarningType =====
    public int addEarningType(EarningType et) throws SQLException {
        return dao.insertEarningType(et);
    }

    public List<EarningType> listEarningTypes() throws SQLException {
        return dao.getEarningTypes();
    }

    public boolean updateEarningType(EarningType et) throws SQLException {
        return dao.updateEarningType(et);
    }

    public boolean deleteEarningType(int id) throws SQLException {
        return dao.deleteEarningType(id);
    }

    // ===== Earning =====
    public int addEarning(Earning e) throws SQLException {
        return dao.insertEarning(e);
    }

    public List<EarningHelper> listEarnings() throws SQLException {
        return dao.getAllEarnings();
    }

    public boolean updateEarning(Earning e) throws SQLException {
        return dao.updateEarning(e);
    }
    

    public boolean deleteEarning(int id) throws SQLException {
        return dao.deleteEarning(id);
    }
    
    public List<EarningHelper> fetchEarnings() throws SQLException {
        return dao.getAllEarnings();
    }
}
