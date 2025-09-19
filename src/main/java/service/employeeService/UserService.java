package service.employeeService;

import java.util.List;

import dao.employeeDao.UserDAO;
import helper.employeeHelper.UserDetails;
import model.Users;

public class UserService {

	 private UserDAO userDAO;

	    public UserService() {
	        userDAO = new UserDAO();
	    }
	    
	    public boolean addUser(Users u) {
	        return userDAO.addUser(u);
	    }

	    public boolean updateUser(Users u) {
	        return userDAO.updateUser(u);
	    }
	    
	    public List<UserDetails> getAllUserDetails() {
	        return userDAO.getAllUserDetails();
	    }
	    
	    public  UserDetails getUserDetailsById(int userId) {
	    	return userDAO.getUserDetailsById(userId);
	    }
	    
	    public List<UserDetails> getAllManagers() {
	        return userDAO.getAllManagers();
	    }

	    


	   



}
