class Employee
{
    int id=459;
    static String name="Appu";
    float salary=50000.45f;
    String email="gopika@gmail.com";
    String role="dev";

    public static void display()
    {
        System.out.println("Name is : " +name);
    }
}
class EmpData
{
    public static void main(String args[])
    {
        Employee e = new Employee();
        System.out.println(e.name);
        e.display();
    }
}