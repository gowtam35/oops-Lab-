import java.util.Scanner;

class lab2b {
    public static void main(String args[]) {
    	
        Scanner input = new Scanner(System.in);
    	
        System.out.print("Enter Student Roll Number: ");
        String Roll_number = input.next();
        System.out.print("Enter Student name : ");
        String student_name = input.next();
        System.out.print("Enter Maths Marks: ");
        int math_marks = input.nextInt();
        System.out.print("Enter Physics Marks: ");
        int physics_marks = input.nextInt();
        System.out.print("Enter JAVA Marks: ");
        int JAVA_marks = input.nextInt();
        int Total_marks = math_marks+physics_marks+JAVA_marks;
        System.out.println("REPORT CARD");
        System.out.println("MAths marks:"+ math_marks);
        System.out.println("Physics marks:"+ physics_marks);
        System.out.println("JAVA marks:"+ JAVA_marks);
        System.out.println("Total marks:"+ Total_marks);

        

    }
}
