package Crud;

import java.sql.*;
import java.util.Scanner;

public class EmployeeDepartment {
    private static final String DB_URL = "jdbc:postgresql://localhost:5432/advanced_java"; // Update with your database URL
    private static final String DB_USERNAME = "postgres";
    private static final String DB_PASSWORD = "Sequel88@#";

    private Connection connection;

    public EmployeeDepartment() {
        try {
            // Establish the connection
            connection = DriverManager.getConnection(DB_URL, DB_USERNAME, DB_PASSWORD);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Insert a new department
    public void insertDepartment(int deptId, String deptName) {
        String query = "INSERT INTO Department(dept_id, dept_name) VALUES(?, ?)";
        try (PreparedStatement stmt = connection.prepareStatement(query)) {
            stmt.setInt(1, deptId);
            stmt.setString(2, deptName);
            int rowsAffected = stmt.executeUpdate();
            System.out.println("Department inserted: " + rowsAffected);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Insert a new employee
    public void insertEmployee(int empId, String empName, int deptId, double salary) {
        // Check if dept_id exists before inserting the employee
        String deptCheckQuery = "SELECT COUNT(*) FROM Department WHERE dept_id = ?";
        try (PreparedStatement deptStmt = connection.prepareStatement(deptCheckQuery)) {
            deptStmt.setInt(1, deptId);
            ResultSet rs = deptStmt.executeQuery();
            rs.next();
            int deptCount = rs.getInt(1);
            if (deptCount == 0) {
                System.out.println("Department ID " + deptId + " does not exist. Please create the department first.");
                return;
            }

            // Insert employee if department exists
            String query = "INSERT INTO Employee(emp_id, emp_name, dept_id, salary) VALUES(?, ?, ?, ?)";
            try (PreparedStatement stmt = connection.prepareStatement(query)) {
                stmt.setInt(1, empId);
                stmt.setString(2, empName);
                stmt.setInt(3, deptId);
                stmt.setDouble(4, salary);
                int rowsAffected = stmt.executeUpdate();
                System.out.println("Employee inserted: " + rowsAffected);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Update an employee's details
    public void updateEmployee(int empId, String empName, int deptId, double salary) {
        String query = "UPDATE Employee SET emp_name = ?, dept_id = ?, salary = ? WHERE emp_id = ?";
        try (PreparedStatement stmt = connection.prepareStatement(query)) {
            stmt.setString(1, empName);
            stmt.setInt(2, deptId);
            stmt.setDouble(3, salary);
            stmt.setInt(4, empId);
            int rowsAffected = stmt.executeUpdate();
            System.out.println("Employee updated: " + rowsAffected);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Delete an employee by ID
    public void deleteEmployee(int empId) {
        String query = "DELETE FROM Employee WHERE emp_id = ?";
        try (PreparedStatement stmt = connection.prepareStatement(query)) {
            stmt.setInt(1, empId);
            int rowsAffected = stmt.executeUpdate();
            System.out.println("Employee deleted: " + rowsAffected);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Fetch employees along with their department by dept_id
    public void fetchEmployeesByDepartment(int deptId) {
        String query = "SELECT e.emp_id, e.emp_name, e.salary, d.dept_name " +
                "FROM Employee e JOIN Department d ON e.dept_id = d.dept_id " +
                "WHERE e.dept_id = ?";
        try (PreparedStatement stmt = connection.prepareStatement(query)) {
            stmt.setInt(1, deptId);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                int empId = rs.getInt("emp_id");
                String empName = rs.getString("emp_name");
                double salary = rs.getDouble("salary");
                String deptName = rs.getString("dept_name");
                System.out.println("Employee ID: " + empId + ", Name: " + empName + ", Salary: " + salary + ", Department: " + deptName);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // View all employees with department details
    public void viewAllEmployees() {
        String query = "SELECT e.emp_id, e.emp_name, e.salary, d.dept_name " +
                "FROM Employee e JOIN Department d ON e.dept_id = d.dept_id";
        try (PreparedStatement stmt = connection.prepareStatement(query)) {
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                int empId = rs.getInt("emp_id");
                String empName = rs.getString("emp_name");
                double salary = rs.getDouble("salary");
                String deptName = rs.getString("dept_name");
                System.out.println("Employee ID: " + empId + ", Name: " + empName + ", Salary: " + salary + ", Department: " + deptName);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        EmployeeDepartment app = new EmployeeDepartment();

        while (true) {
            System.out.println("\nMenu:");
            System.out.println("1. Insert Department");
            System.out.println("2. Insert Employee");
            System.out.println("3. Update Employee");
            System.out.println("4. Delete Employee");
            System.out.println("5. View All Employees");
            System.out.println("6. Fetch Employees by Department");
            System.out.println("7. Exit");
            System.out.print("Choose an option: ");
            int choice = scanner.nextInt();
            scanner.nextLine();  // Consume newline character

            switch (choice) {
                case 1:
                    System.out.print("Enter department ID: ");
                    int deptId = scanner.nextInt();
                    scanner.nextLine(); // Consume newline
                    System.out.print("Enter department name: ");
                    String deptName = scanner.nextLine();
                    app.insertDepartment(deptId, deptName);
                    break;
                case 2:
                    System.out.print("Enter employee ID: ");
                    int empId = scanner.nextInt();
                    scanner.nextLine(); // Consume newline
                    System.out.print("Enter employee name: ");
                    String empName = scanner.nextLine();
                    System.out.print("Enter department ID: ");
                    int deptIdForEmp = scanner.nextInt();
                    System.out.print("Enter salary: ");
                    double salary = scanner.nextDouble();
                    app.insertEmployee(empId, empName, deptIdForEmp, salary);
                    break;
                case 3:
                    System.out.print("Enter employee ID to update: ");
                    int empIdToUpdate = scanner.nextInt();
                    scanner.nextLine(); // Consume newline
                    System.out.print("Enter new employee name: ");
                    String newEmpName = scanner.nextLine();
                    System.out.print("Enter new department ID: ");
                    int newDeptId = scanner.nextInt();
                    System.out.print("Enter new salary: ");
                    double newSalary = scanner.nextDouble();
                    app.updateEmployee(empIdToUpdate, newEmpName, newDeptId, newSalary);
                    break;
                case 4:
                    System.out.print("Enter employee ID to delete: ");
                    int empIdToDelete = scanner.nextInt();
                    app.deleteEmployee(empIdToDelete);
                    break;
                case 5:
                    app.viewAllEmployees();
                    break;
                case 6:
                    System.out.print("Enter department ID to fetch employees: ");
                    int deptIdToFetch = scanner.nextInt();
                    app.fetchEmployeesByDepartment(deptIdToFetch);
                    break;
                case 7:
                    System.out.println("Exiting...");
                    return;
                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }
    }
}
