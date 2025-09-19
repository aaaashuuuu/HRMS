package dao.employeeDao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import helper.employeeHelper.UserDetails;
import model.Users;
import util.DatabaseConnection;

public class UserDAO {

	private Connection conn;
	public UserDAO() {
		conn = DatabaseConnection.getConnection();
	}
	
	
	
	
	
	 // Add new user
    public boolean addUser(Users u) {
        String sql = "INSERT INTO users (first_name, last_name, email, "
        		+ "hash_password, contact_number, role_id, department_id, designation_id, "
        		+ "date_of_joining, date_of_birth, address, profile_picture, reporting_manager, "
        		+ "about_employee, created_by, status) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, u.getFirstName());
            ps.setString(2, u.getLastName());
            ps.setString(3, u.getEmail());
            ps.setString(4, u.getHashPassword());
            ps.setString(5, u.getContactNumber());
            ps.setInt(6, u.getRoleId());
            ps.setInt(7, u.getDepartmentId());
            ps.setInt(8, u.getDesignationId());
            ps.setDate(9, u.getDateOfJoining());
            ps.setDate(10, u.getDateOfBirth());
            ps.setString(11, u.getAddress());
            ps.setString(12, u.getProfilePicture());
            
            if (u.getReportingManager() <= 0) {
                ps.setNull(13, java.sql.Types.INTEGER);
            } else {
                ps.setInt(13, u.getReportingManager());
            }

            ps.setString(14, u.getAboutEmployee());
            ps.setString(15, u.getCreatedBy());
            ps.setString(16, u.getStatus());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println(e.getMessage());
            return false;
        }
    }
    
    // Update user
    public boolean updateUser(Users u) {
        String sql = "UPDATE users SET first_name=?, last_name=?, contact_number=?, "
        		+ "role_id=?, department_id=?, designation_id=?, date_of_joining=?, "
        		+ "date_of_birth=?, address=?, profile_picture=?, reporting_manager=?, "
        		+ "about_employee=?, modified_by=?, status=? WHERE user_id=?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, u.getFirstName());
            ps.setString(2, u.getLastName());
            ps.setString(3, u.getContactNumber());
            ps.setInt(4, u.getRoleId());
            ps.setInt(5, u.getDepartmentId());
            ps.setInt(6, u.getDesignationId());
            ps.setDate(7, u.getDateOfJoining());
            ps.setDate(8, u.getDateOfBirth());
            ps.setString(9, u.getAddress());
            ps.setString(10, u.getProfilePicture());
            ps.setInt(11, u.getReportingManager());
            ps.setString(12, u.getAboutEmployee());
            ps.setString(13, u.getModifiedBy());
            ps.setString(14, u.getStatus());
            ps.setInt(15, u.getUserId());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    
    public  List<UserDetails> getAllUserDetails() {
        List<UserDetails> list = new ArrayList<>();
        String sql = "SELECT u.*, r.role_name, d.department_name, des.designation_name FROM users u " +
                     "JOIN roles r ON u.role_id = r.role_id " +
                     "JOIN departments d ON u.department_id = d.department_id " +
                     "JOIN designation des ON u.designation_id = des.designation_id";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                UserDetails user = new UserDetails();
                user.setUserId(rs.getInt("user_id"));
                user.setFirstName(rs.getString("first_name"));
                user.setLastName(rs.getString("last_name"));
                user.setEmail(rs.getString("email"));
                user.setContactNumber(rs.getString("contact_number"));
                user.setDateOfJoining(rs.getDate("date_of_joining"));
                user.setDateOfBirth(rs.getDate("date_of_birth"));
                user.setAddress(rs.getString("address"));
                user.setProfilePicture(rs.getString("profile_picture"));
                user.setReportingManager(rs.getInt("reporting_manager"));
                user.setAboutEmployee(rs.getString("about_employee"));
                user.setCreatedAt(rs.getTimestamp("created_at"));
                user.setCreatedBy(rs.getString("created_by"));
                user.setModifiedAt(rs.getTimestamp("modified_at"));
                user.setModifiedBy(rs.getString("modified_by"));
                user.setRoleName(rs.getString("role_name"));
                user.setDepartmentName(rs.getString("department_name"));
                user.setDesignationName(rs.getString("designation_name"));
                user.setStatus(rs.getString("status"));
                list.add(user);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }
    
    public  UserDetails getUserDetailsById(int userId) {
        UserDetails userDetails = null;
        String sql = "SELECT u.*, r.role_name, d.department_name, des.designation_name FROM users u " +
                     "JOIN roles r ON u.role_id = r.role_id " +
                     "JOIN departments d ON u.department_id = d.department_id " +
                     "JOIN designation des ON u.designation_id = des.designation_id " +
                     "WHERE u.user_id = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, userId);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    userDetails = new UserDetails();
                    userDetails.setUserId(rs.getInt("user_id"));
                    userDetails.setFirstName(rs.getString("first_name"));
                    userDetails.setLastName(rs.getString("last_name"));
                    userDetails.setEmail(rs.getString("email"));
                    userDetails.setContactNumber(rs.getString("contact_number"));
                    userDetails.setDateOfJoining(rs.getDate("date_of_joining"));
                    userDetails.setDateOfBirth(rs.getDate("date_of_birth"));
                    userDetails.setAddress(rs.getString("address"));
                    userDetails.setProfilePicture(rs.getString("profile_picture"));
                    userDetails.setReportingManager(rs.getInt("reporting_manager"));
                    userDetails.setAboutEmployee(rs.getString("about_employee"));
                    userDetails.setCreatedAt(rs.getTimestamp("created_at"));
                    userDetails.setCreatedBy(rs.getString("created_by"));
                    userDetails.setModifiedAt(rs.getTimestamp("modified_at"));
                    userDetails.setModifiedBy(rs.getString("modified_by"));
                    userDetails.setRoleName(rs.getString("role_name"));
                    userDetails.setDepartmentName(rs.getString("department_name"));
                    userDetails.setDesignationName(rs.getString("designation_name"));
                    userDetails.setStatus(rs.getString("status"));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return userDetails;
    }
    
    
    public List<UserDetails> getAllManagers() {
        List<UserDetails> list = new ArrayList<>();
        String sql = "SELECT u.*, r.role_name, d.department_name, des.designation_name FROM users u " +
                     "JOIN roles r ON u.role_id = r.role_id " +
                     "JOIN departments d ON u.department_id = d.department_id " +
                     "JOIN designation des ON u.designation_id = des.designation_id " +
                     "WHERE r.role_name = 'Manager'";

        try (PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                UserDetails user = new UserDetails();
                // map fields like in getAllUserDetails()
                list.add(user);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }




}
