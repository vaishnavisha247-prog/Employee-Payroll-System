import java.util.ArrayList;

public abstract class Employee {
    private  final String  name;
    private final int id;

    public Employee(String name, int id) {
        this.name = name;
        this.id = id;
    }

    public String getName() {
       return name;
    }

    public int getId() {
        return id;
    }
    public abstract double calculateSalary();

    @Override
    public String toString() {
        return "Employee [ name = " +name+" , id = "+id+",salary = "+calculateSalary()+"]";
    }
}
class FullTimeEmployee extends Employee{
    private final double monthlySalary;

    public FullTimeEmployee(String name, int id ,double monthlySalary) {
        super(name,id);
        this.monthlySalary = monthlySalary;
    }

    @Override
    public double calculateSalary() {
        return monthlySalary;
    }
}
class PartTimeEmployee extends Employee{
    private   final int hoursWorked;
    private  final double hourlyRate;

    public PartTimeEmployee(String name, int id, int hoursWorked, double hourlyRate) {
        super(name, id);
        this.hoursWorked = hoursWorked;
        this.hourlyRate = hourlyRate;
    }

    @Override
    public double calculateSalary() {
        return hoursWorked*hourlyRate;
    }
}
class PayRollSystem{
    private final ArrayList<Employee> employeeList;

    public PayRollSystem() {
        employeeList = new ArrayList<>();
    }
    public void addEmployee(Employee employee){
        employeeList.add(employee);
    }
    public  void removeEmployee(int id){
        Employee employeeToRemove = null;
        for (Employee employee : employeeList) {
            if (employee.getId() == id) {
                employeeToRemove = employee;
                break;
            }
        }
        if(employeeToRemove != null){
                employeeList.remove(employeeToRemove);
            }
        }
        public void removeName(String name){
        Employee employeeNameToRemove = null;
        for (Employee employee:employeeList){
            if(employee.getName().equals(name)){
                employeeNameToRemove = employee;
                break;
            }
        }
        if(employeeNameToRemove != null){
            employeeList.remove(employeeNameToRemove);
        }
        }

    public void displayEmployee(){
        for (Employee employee :employeeList){
            System.out.println(employee);
        }
    }
}
class Main{
    public static void main(String[] args) {
        PayRollSystem payRollSystem = new PayRollSystem();
        FullTimeEmployee emp1 = new FullTimeEmployee("vikas" ,1,70000.0);
        PartTimeEmployee emp2 = new PartTimeEmployee("Monit",2,40,100);
        payRollSystem.addEmployee(emp1);
        payRollSystem.addEmployee(emp2);
        System.out.println("Initial Employee detail");
        payRollSystem.displayEmployee();
        System.out.println("Removing Employee");
        payRollSystem.removeEmployee(2);
        System.out.println("Remaining Employee details: ");
        payRollSystem.removeName("Monit");
        payRollSystem.displayEmployee();


    }
}