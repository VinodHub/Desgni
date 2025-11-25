class EmployeeDo {

}

interface EmployeeDAO {
    void create(int id, String role);

    void delete(int id, String role);

    EmployeeDo get(int id, String role);
}

class EmployeeDAOImpl implements EmployeeDAO {

    @Override
    public void create(int id, String role) {
        System.out.println("Employee created");
    }

    @Override
    public void delete(int id, String role) {
        System.out.println("Employee removed");
    }

    @Override
    public EmployeeDo get(int id, String role) {
        System.out.println("Getting Employee Details");
        return new EmployeeDo();
    }
}

class EmployeeDAOPRoxy implements EmployeeDAO {

    EmployeeDAO employeeDAO;

    public EmployeeDAOPRoxy() {
        this.employeeDAO = new EmployeeDAOImpl();
    }

    @Override
    public void create(int id, String role) {
        if (role.equalsIgnoreCase("User")) {
            employeeDAO.create(id, role);
        } else {
            System.out.println("Employee created");
        }
    }

    @Override
    public void delete(int id, String role) {
        if (role.equalsIgnoreCase("User")) {
            employeeDAO.delete(id, role);
        } else {
            System.out.println("Employee removed");
        }
    }

    @Override
    public EmployeeDo get(int id, String role) {
        if (role.equalsIgnoreCase("User")) {
            return employeeDAO.get(id, role);
        } else {
            System.out.println("Getting Employee Details");
            return new EmployeeDo();
        }
    }
}

public class ProxyDesignMain {
    public static void main(String[] args) {
        EmployeeDo employeeDo = new EmployeeDo();
        EmployeeDAO employeeDAO = new EmployeeDAOPRoxy();
        employeeDAO.get(7,"user");
    }
}
