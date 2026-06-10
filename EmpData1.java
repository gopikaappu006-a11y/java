
class Employee1
{
    int id;
    String name;
    int salary;
    String email;
    String role;
    static String company = "google";

    public Employee1(int id,String name,int salary,String email,String role)
    {
        this.id=id;
        this.name=name;
        this.salary=salary;
        this.email=email;
        this.role=role;
    }

    public void displayDetails()
    {
        System.out.println("Id is :" +this.id);
        System.out.println("name is :" +this.name);
        System.out.println("salary is :" +this.salary);
        System.out.println("email is :" +this.email);
        System.out.println("role is :" +this.role);
        System.out.println("comapany is :" +Employee1.company);
        System.out.println("----------------------------");
    }
}
    public class EmpData1
    {
        public static void main(String args[])
        {
            Employee1 e1 = new Employee1(459,"gopika",50000,"Gopika@gmail.com","data analyst");
            Employee1 e2 = new Employee1(451,"appu",50000,"Appu@gmail.com","data analyst");
            e1.displayDetails();
            e2.displayDetails();
            
        }
    }


