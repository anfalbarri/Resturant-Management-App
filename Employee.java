package restaurantmanagementapp;

public class Employee extends Person {

    private String employeeId;
    private String position;

    public Employee() {

    }

    public Employee(String name, String contactNumber, String email, String employeeId, String position) {
        super(name, contactNumber, email);
        this.employeeId = employeeId;
        this.position = position;
    }

    public String getEmployeeId() {
        return employeeId;
    }

    public void setEmployeeId(String employeeId) {
        this.employeeId = employeeId;
    }

    public String getPosition() {
        return position;
    }

    public void setPosition(String position) {
        this.position = position;
    }

    @Override
    public String toString() {
        return super.toString() + ", Employee ID: " + employeeId + ", Position: " + position;
    }

    @Override
    public boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }

        if (this == obj) {
            return true;
        }

        if (!(obj instanceof Employee)) {
            return false;
        }

        Employee employee = (Employee) obj;
        return employeeId.equals(employee.employeeId);
    }

}//Employee
