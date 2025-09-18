/**
 * 
 */
/**
 * 
 */

//import java.util.Random;
//import java.util.Scanner;
//module Week3ClassProjectMe {
//	public class DiceRoller{
//		public static void main(String args[]) {
//			
//			
//			
//			System.out.print("ENter the num of dice: ");
//			Scanner input = new Scanner(System.in);
//			int numberOfDice = input.nextInt();
//			Random ranDom = new Random();
//			
//			System.out.print("Hi you rolled");
//			int total = 0;
//			int randomNumber = 0;
//			for(int i=0; i<numberOfDice; i++) {
//				//generate random numbers and store it
//				
//				randomNumber = ranDom.nextInt(6) + 1;
//				total = total + randomNumber;
//				System.out.print(randomNumber);
//				System.out.print("---");
//			}
//			System.out.print(" -");
//			
//			System.out.print("Total is " + total);
//			input.close();
//		}
//	}
//}



import java.util.Random;
import java.util.Scanner;

public class info {
    public static void main(String[] args) {
        System.out.print("Enter the number of dice: ");
        Scanner input = new Scanner(System.in);//tell u enter something promt

        int numberOfDice = input.nextInt();
        Random random = new Random();

        System.out.println("Hi! You rolled:");
        int total = 0;

        for (int i = 0; i < numberOfDice; i++) {
            // generate random numbers and store it
            int randomNumber = random.nextInt(6) + 1; // 1-6
            total += randomNumber;

            System.out.print(randomNumber + " ");
        }

        System.out.println(); // line break
        System.out.println("Total is: " + total);

        input.close();
    }
}
