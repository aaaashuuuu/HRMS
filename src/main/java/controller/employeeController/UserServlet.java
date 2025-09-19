package controller.employeeController;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import jakarta.servlet.http.*;

import java.io.File;
import java.io.IOException;
import java.sql.Date;
import java.util.List;

import helper.employeeHelper.DesignationHelper;
import helper.employeeHelper.UserDetails;
import model.Users;
import model.Roles;
import model.Departments;
import model.Designations;

import service.employeeService.UserService;
import service.employeeService.RoleService;
import service.employeeService.DepartmentService;
import service.employeeService.DesignationService;
import util.PasswordEncryptor;
import util.EmailSender;

@WebServlet("/UserServlet")
@MultipartConfig(fileSizeThreshold = 1024 * 1024 * 2, // 2MB
maxFileSize = 1024 * 1024 * 10,      // 10MB
maxRequestSize = 1024 * 1024 * 50)   // 50MB
public class UserServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
  
    public UserServlet() {
        super();
        
    }

	
    private UserService userService;
    private RoleService roleService;
    private DepartmentService departmentService;
    private DesignationService designationService;

    public void init() {
        userService = new UserService();
        roleService = new RoleService();
        departmentService = new DepartmentService();
        designationService = new DesignationService();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String action = request.getParameter("action");
        if (action == null) action = "view";

        switch (action) {
            case "view": {
                List<UserDetails> users = userService.getAllUserDetails();
                List<Roles> roles = roleService.getAllRoles();
                List<Departments> departments = departmentService.getAllDepartments();
                List<DesignationHelper> designations = designationService.getAllDesignations();
                List<UserDetails> managers = userService.getAllManagers(); 

                request.setAttribute("users", users);
                request.setAttribute("roles", roles);
                request.setAttribute("departments", departments);
                request.setAttribute("designations", designations);
                request.setAttribute("managers", managers);

                request.getRequestDispatcher("WEB-INF/views/employeeViews/userView.jsp").forward(request, response);
                break;
            }

            case "edit": {
                int userId = Integer.parseInt(request.getParameter("userId"));
                UserDetails user = userService.getUserDetailsById(userId);
                List<Roles> roles = roleService.getAllRoles();
                List<Departments> departments = departmentService.getAllDepartments();
                List<Designations> designations = DesignationService.getDesignationsByDepartment(user.getDepartmentId());
                List<UserDetails> managers = userService.getAllManagers();

                request.setAttribute("user", user);
                request.setAttribute("roles", roles);
                request.setAttribute("departments", departments);
                request.setAttribute("designations", designations);
                request.setAttribute("managers", managers);
                request.setAttribute("showUpdateModal", true);

                request.getRequestDispatcher("WEB-INF/views/employeeViews/userView.jsp").forward(request, response);
                break;
            }
        }
    }

	
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String action = request.getParameter("action");

        switch (action) {
            case "add": {
                String firstName = request.getParameter("firstName");
                String lastName = request.getParameter("lastName");
                String email = request.getParameter("email");
                String plainPassword = request.getParameter("plainPassword");
                String contactNumber = request.getParameter("contactNumber");
                int roleId = Integer.parseInt(request.getParameter("roleId"));
                int departmentId = Integer.parseInt(request.getParameter("departmentId"));
                int designationId = Integer.parseInt(request.getParameter("designationId"));
                Date dateOfJoining = Date.valueOf(request.getParameter("dateOfJoining"));
                Date dateOfBirth = Date.valueOf(request.getParameter("dateOfBirth"));
                String address = request.getParameter("address");
                String aboutEmployee = request.getParameter("aboutEmployee");
                String status = request.getParameter("status");

	                int reportingManager = 0;
	                if (roleId != 1 && roleId != 2) {
	                    reportingManager = Integer.parseInt(request.getParameter("reportingManager"));
	                }

                Part filePart = request.getPart("profilePicture");
                String fileName = filePart.getSubmittedFileName();
                String uploadPath = getServletContext().getRealPath("") + File.separator + "images";
                File uploadDir = new File(uploadPath);
                if (!uploadDir.exists()) uploadDir.mkdir();
                filePart.write(uploadPath + File.separator + fileName);

                String hashedPassword = PasswordEncryptor.hashPassword(plainPassword);

                HttpSession session = request.getSession();
                UserDetails creator = (UserDetails) session.getAttribute("employee");
                String createdBy = creator.getFirstName() + " " + creator.getLastName();

                Users u = new Users();
                u.setFirstName(firstName);
                u.setLastName(lastName);
                u.setEmail(email);
                u.setHashPassword(hashedPassword);
                u.setContactNumber(contactNumber);
                u.setRoleId(roleId);
                u.setDepartmentId(departmentId);
                u.setDesignationId(designationId);
                u.setDateOfJoining(dateOfJoining);
                u.setDateOfBirth(dateOfBirth);
                u.setAddress(address);
                u.setProfilePicture(fileName);
                u.setReportingManager(reportingManager);
                u.setAboutEmployee(aboutEmployee);
                u.setCreatedBy(createdBy);
                u.setStatus(status);

                boolean success = userService.addUser(u);

                if (success) {
                    EmailSender.sendWelcomeEmail(email, plainPassword);
                    response.sendRedirect("UserServlet?action=view&message=User+created+successfully!");
                } else {
                    response.sendRedirect("UserServlet?action=view&message=Failed+to+create+user.");
                }
                break;
            }

            // You can add "update" logic next
        }
    }

}
