package javapractice;

public class EmployeeManagment {

    int employeeid;
    Double  salary;
    String name ;

    static  String  companyname="infosys ";

    public EmployeeManagment(int employeeid ,Double  salary,String name){
        this.employeeid=employeeid;
        this.salary=salary;
        this.name=name;
    }

    public void display() {
        System.out.println(
                "ID: " + employeeid +
                        " | Name: " + name +
                        " | Salary: " + salary +
                        " | Company: " + companyname
        );
    }
    public static void   ChangeCompanyname(String newName){
        companyname=newName;

    }

    public static void main(String[] args) {

        EmployeeManagment emp1 =
                new EmployeeManagment(1, 10000.0, "Sushant");

        EmployeeManagment emp2 =
                new EmployeeManagment(3, 12000.0, "Kashiling");

        EmployeeManagment emp3 =
                new EmployeeManagment(2, 15000.0, "Sayli");

        System.out.println("Before changing company name:");

        emp1.display();
        emp2.display();
        emp3.display();

        EmployeeManagment.ChangeCompanyname(" TCS");


        System.out.println("\n after  changing company name:");

        emp1.display();
        emp2.display();
        emp3.display();

    }



}
