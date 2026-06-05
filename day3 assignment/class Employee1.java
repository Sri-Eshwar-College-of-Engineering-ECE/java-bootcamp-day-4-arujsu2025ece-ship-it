class Employee {
    String employeeName;
    static int count = 0;

    Employee(String name) {
        employeeName = name;
        count++;
    }

    public static void main(String[] args) {
        Employee e1 = new Employee("Arun");
        Employee e2 = new Employee("Kumar");
        Employee e3 = new Employee("Ravi");

        System.out.println("Total Employees: " + count);
    }
}