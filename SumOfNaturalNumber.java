import java.util.Scanner;
public class SumOfNaturalNumber {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        //Ask the number from user
        System.out.println("Enter the number :");
        int number=in.nextInt();
        int sum=0;


        //Check if the number is positive or not ?
        if (number>0) {
            //Calculate the sum of natural number 
            for(int i =1; i<=number;i++){
                sum+=i;
            }
            System.out.println("The sum of natural number up to "+number+" is"+sum);

        }
        else{
            System.out.println("Please enter positive number .");
        }
        in.close();
    }
}
