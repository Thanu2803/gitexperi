import java.util.Scanner;

public class employee{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enetr the number of employees");
        int no=sc.sc.nextInt();
        Employees employees[]=new Employees[no];
        for (int i = 0; i < no; i++) {
            System.out.println("Enter employee name ,id ,department");
            String name = sc.nextLine();
            sc.next();
            int id=sc.nextInt();
            double dept = sc.nextDouble();
            employees[i]=new Employee(name,id,dept);
        }
        System.out.println("The Employees list:");
        
        for (Object elem : col) {
            
        }


    }
//     public static void main(String[] args) {
//         Scanner sc=new Scanner(System.in);
//         System.out.println("Enter the employee Details\nname:");
//         String name=sc.nextLine();

//     int id;
//     String name;
//     String department;

//     void getData() {
//         Scanner sc = new Scanner(System.in);

//         System.out.print("Enter Employee ID: ");
//         id = sc.nextInt();
//         sc.nextLine(); 

//         System.out.print("Enter Employee Name: ");
//         name = sc.nextLine();

//         System.out.print("Enter Department: ");
//         department = sc.nextLine();
//     }

//     void display() {
//         System.out.println("\nEmployee Details");
//         System.out.println("ID: " + id);
//         System.out.println("Name: " + name);
//         System.out.println("Department: " + department);
//     }

//     public static void main(String[] args) {
//         Employee e = new Employee();

//         e.getData();
//         e.display();
//     }
// }          

//     }
// }
class Employee{
    private String name;
    private int id;
    private double department;
    public Employee(String name, int id, double department) {
        this.name = name;
        this.id = id;
        this.department = department;
    }
    @Override
    public String toString() {
        return "Employee [name=" + name + ", id=" + id + ", department=" + department + "]";
    }
    
}