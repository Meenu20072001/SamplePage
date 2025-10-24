publimport java.util.Scanner;
public class first {
    public static void main(String args[]){
        Scanner scanner = new Scanner(System.in);

        System.out.print("What is your name: ");
        String name = scanner.nextLine();

        System.out.print("What is your age: ");
        int age = scanner.nextInt();
        
        System.out.println("Name :" + name + "\nAge: " + age);
    }
}
