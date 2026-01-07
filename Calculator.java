import java.util.Scanner;

public class Calculator 
{
    public static void main(String[] args)
    {
        Scanner input = new Scanner(System.in);
        System.out.println("MENU");
        try{
        System.out.println(" 1. Addition");
        System.out.println(" 2. Subraction");
        System.out.println(" 3. Multiplication");
        System.out.println(" 4. Division");

        System.out.print("Choose an option from the menu: ");
        int OptionNum = input.nextInt();
        while (OptionNum  < 1 || OptionNum > 4) {
            System.out.print("Invalid. choose a valid option ");
            OptionNum  = input.nextInt();
        }


        System.out.print("Enter first number: ");
        int FirstNum = input.nextInt();
        System.out.print("Enter second number: ");
        int SecondNum = input.nextInt();



        int answer;
        switch(OptionNum){
            case 1: 
                answer= FirstNum + SecondNum;
                System.out.println("answer is: "+ answer);
                break;
            case 2: 
                answer= FirstNum - SecondNum;
                System.out.println("answer is: "+ answer);
                break;
            case 3: 
                answer= FirstNum *SecondNum;
                System.out.println("answer is: "+ answer);
                break;  
            case 4: 
                if (SecondNum != 0) {
                    answer = FirstNum / SecondNum;
                    System.out.println("answer is: "+ answer);
        } else {
            System.out.println("Error, Cannot divide by 0");
        }
                
                break; 

        }
         } catch (Exception e) {
            System.out.println("Input Error");
         }

    }
}