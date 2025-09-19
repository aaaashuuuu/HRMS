package dao.payrollDAO;

import java.sql.*;
import java.util.*;

import helper.payrollHelper.EarningHelper;
import model.Earning;
import model.EarningType;
import util.DatabaseConnection;

public class EarningDAO {

    Connection conn = DatabaseConnection.getConnection();

    // ===== CRUD for EarningType =====
    public int insertEarningType(EarningType earningType) throws SQLException {
        String sql = "INSERT INTO earning_type (earning_type_name) VALUES (?)";
        PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
        ps.setString(1, earningType.getEarningTypeName());
        ps.executeUpdate();

        try (ResultSet rs = ps.getGeneratedKeys()) {
            if (rs.next()) {
                int id = rs.getInt(1);
                earningType.setEarningTypeId(id);
                return id;
            }
        }
        return 0;
    }

    public List<EarningType> getEarningTypes() throws SQLException {
        List<EarningType> list = new ArrayList<>();
        String sql = "SELECT * FROM earning_type";
        PreparedStatement ps = conn.prepareStatement(sql);
        ResultSet rs = ps.executeQuery();
        while (rs.next()) {
            EarningType et = new EarningType();
            et.setEarningTypeId(rs.getInt("earning_type_id"));
            et.setEarningTypeName(rs.getString("earning_type_name"));
            list.add(et);
        }
        return list;
    }
    
    

    public boolean updateEarningType(EarningType earningType) throws SQLException {
        String sql = "UPDATE earning_type SET earning_type_name=? WHERE earning_type_id=?";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setString(1, earningType.getEarningTypeName());
        ps.setInt(2, earningType.getEarningTypeId());
        return ps.executeUpdate() > 0;
    }

    public boolean deleteEarningType(int id) throws SQLException {
        String sql = "DELETE FROM earning_type WHERE earning_type_id=?";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setInt(1, id);
        return ps.executeUpdate() > 0;
    }
    
    

    // ===== CRUD for Earning =====
    public List<EarningHelper> getAllEarnings() throws SQLException {
        List<EarningHelper> list = new ArrayList<>();

        String sql = "SELECT e.earning_id, e.earning_percentage, " +
                     "d.department_id, d.department_name, " +
                     "ds.designation_id, ds.designation_name, " +
                     "et.earning_type_id, et.earning_type_name " +
                     "FROM earning e " +
                     "JOIN departments d ON e.department_id = d.department_id " +
                     "JOIN designation ds ON e.designation_id = ds.designation_id " +
                     "JOIN earning_type et ON e.earning_type_id = et.earning_type_id";

        try (PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                EarningHelper earning = new EarningHelper();
                earning.setEarningId(rs.getInt("earning_id"));
                earning.setEarningPercentage(rs.getInt("earning_percentage"));

                earning.setDepartmentId(rs.getInt("department_id"));
                earning.setDepartmentName(rs.getString("department_name"));

                earning.setDesignationId(rs.getInt("designation_id"));
                earning.setDesignationName(rs.getString("designation_name"));

                earning.setEarningTypeId(rs.getInt("earning_type_id"));
                earning.setEarningTypeName(rs.getString("earning_type_name"));

                list.add(earning);
            }
        }
        return list;
    }
    
    
    
    
    public int insertEarning(Earning earning) throws SQLException {
        String sql = "INSERT INTO earning (earning_percentage, department_id, designation_id, earning_type_id) VALUES (?,?,?,?)";
        PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
        ps.setInt(1, earning.getEarningPercentage());
        ps.setInt(2, earning.getDepartmentId());
        ps.setInt(3, earning.getDesignationId());
        ps.setInt(4, earning.getEarningTypeId());
        ps.executeUpdate();

        try (ResultSet rs = ps.getGeneratedKeys()) {
            if (rs.next()) {
                int id = rs.getInt(1);
                earning.setEarningId(id);
                return id;
            }
        }
        return 0;
    }

//    public List<Earning> getEarnings() throws SQLException {
//        List<Earning> list = new ArrayList<>();
//        String sql = "SELECT * FROM earning";
//        PreparedStatement ps = conn.prepareStatement(sql);
//        ResultSet rs = ps.executeQuery();
//        while (rs.next()) {
//            Earning e = new Earning();
//            e.setEarningId(rs.getInt("earning_id"));
//            e.setEarningPercentage(rs.getInt("earning_percentage"));
//            e.setDepartmentId(rs.getInt("department_id"));
//            e.setDesignationId(rs.getInt("designation_id"));
//            e.setEarningTypeId(rs.getInt("earning_type_id"));
//            list.add(e);
//        }
//        return list;
//    }

    public boolean updateEarning(Earning earning) throws SQLException {
        String sql = "UPDATE earning SET earning_percentage=?, department_id=?, designation_id=?, earning_type_id=? WHERE earning_id=?";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setInt(1, earning.getEarningPercentage());
        ps.setInt(2, earning.getDepartmentId());
        ps.setInt(3, earning.getDesignationId());
        ps.setInt(4, earning.getEarningTypeId());
        ps.setInt(5, earning.getEarningId());
        return ps.executeUpdate() > 0;
    }

    public boolean deleteEarning(int id) throws SQLException {
        String sql = "DELETE FROM earning WHERE earning_id=?";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setInt(1, id);
        return ps.executeUpdate() > 0;
    }
    
    
}
