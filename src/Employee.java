class Employee {
    //Hva er arv?
    //Hvorfor bruke arv?

    //Super og sub - Men akkurat nå kan du bare tenke at dette er en vanlig klasse.
    //public or private?
    private String name;
    private int idNumber;
    private double salary;

    //konstruktør, hvorfor vil vi ha det?
    public Employee(String name, int idNumber, double salary) {
        this.name = name;
        this.idNumber = idNumber;
        this.salary = salary;
    }
    public void iDidWork (){
        System.out.println("I did my work, can I go home now please?");
    }


    //Gjør printStatus/toString/get/set når/hvis det trengs
    public void printStatus(){
        System.out.println("Employee name: " +name);
        System.out.println("Employee ID number: " + idNumber);
        System.out.println("Employee salary: " + salary);
    }

    @Override
    public String toString() {
        return "Employee{" +
                "name='" + name + '\'' +
                ", idNumber=" + idNumber +
                ", salary=" + salary +
                '}';
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getIdNumber() {
        return idNumber;
    }

    public void setIdNumber(int idNumber) {
        this.idNumber = idNumber;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }
}
