import java.util.Scanner;

public class ShoppingCart {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        String[] cart = new String[3];
        
        int count = 0;
        
        String choice;

        do {

            if (count == 3) {
                
                System.out.println("Cart is full!");
                
                break;
                
            }

            System.out.print("Enter fruit: ");
            
            cart[count] = input.nextLine();
            
            count++;

            System.out.print("Add more? (yes/no): ");
            
            choice = input.nextLine();

        } 
            
        while (choice.equalsIgnoreCase("yes"));

        System.out.println("\nYour Cart:");
        
        for (int i = 0; i < count; i++) {
            
            System.out.println(cart[i]);
            
        }
    }
}
