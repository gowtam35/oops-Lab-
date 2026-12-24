import java.util.Scanner;

class lab2a {
    public static void main(String args[]) {
    	
        Scanner Input = new Scanner(System.in);
    	// Taking restaurant name
        System.out.print("Enter Restaurant Name: ");
        String rname = Input.next();
        System.out.println("Restaurant Name = " + rname);
        //taking Total Bill amount
        System.out.print("Enter Total Bill Amount: ");
        Float bill_amount = Input.nextFloat();
        System.out.println("Total bill amount = " + bill_amount);
        //Taking Tip Percentage
        System.out.print("Enter the Tip percentage: ");
        int tip_percentage = Input.nextInt();
        System.out.println("Tip percentage " + tip_percentage);
        //Number of people
        System.out.print("Enter No.of people: ");
        int people = Input.nextInt();
        System.out.println("No.of People " + people);
        float final_Bill = bill_amount+tip_percentage*bill_amount/100;
        float price_per_person = final_Bill/people;
        System.out.println("Final Bill Amount: "+ final_Bill);
        System.out.println("Price for each person: "+ price_per_person);

    }
}