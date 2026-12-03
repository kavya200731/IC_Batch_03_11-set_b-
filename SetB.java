import java.util.Scanner;

public class SetB{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        {
            double p = 10000;
            double t = 2;
            double r = 5;

            double SI = (p*t*r)/100;
            System.out.println("Simple Intrest for "+t +" years "+SI);
            System.out.println("Total Repayment Amount : "+(p+SI));
        }

        {
            char ch = 'a';

            if (Character.isUpperCase(ch)) {
                System.out.println("Character is an Upper case......! ");
            } else if (Character.isLowerCase(ch)) {
                System.out.println("Character is an Lower case.....!");
            } else if (Character.isDigit(ch)) {
                System.out.println("It ia an Digit.....!");
            } else {
                System.out.println("it is an Special character.....!");
            }  
        }

        {
            int digit = 231;
            int product = 1;
            if(digit == 0){
                System.out.println("Prduct : 0");
            }else{
                while(digit > 0){
                    int num = digit % 10;
                    product *= num;
                    digit = digit/10;  
                }
            }
            
            System.out.println("Product of the given digit " +product);
        }

        {
            int n = 10;
            int a = 0;
            int b = 1;
            for(int i=0;i<=n;i++){
                System.out.print(a+",");
                int c = a+b;
                a = b;
                b = c;  
            }
        }

        {
            System.out.println("\n");
            int [] arr = {10,20,0,-2,-5,-25,0,30,50,-22,-33};
            int p = 0;
            int n = 0;
            int z = 0; 
            for(int i =0;i<arr.length;i++){
                if (arr[i] > 0) {
                    p++;
                } else if (arr[i] < 0) {
                    n++;
                } else {
                    z++;
                }
            }
            System.out.println("Total Positive :"+p+"\nTotal Negative : "+n+"\nTotal Zero's : "+z);

        }


        {
             int[] arr = {34, 35, 37, 38, 39, 40};

            int start = arr[0];
            int end = arr[arr.length - 1];

            int expectedSum = 0;
            int actualSum = 0;

            for (int i = start; i <= end; i++) {
                expectedSum += i;
            }

            for (int i = 0; i < arr.length; i++) {
                actualSum += arr[i];
            }

            int missing = expectedSum - actualSum;

            System.out.println("Missing number is: " + missing);
        }

        {
            //ATM
            final int pin = 9515;
            
            int attempt = 3;
            System.out.println("Total no.of attempts : "+attempt);
            while(attempt > 0){
                System.out.print("Enter pin : ");
                int userpin = sc.nextInt();
                if (pin == userpin) {
                    System.out.println("Access Granted....!");
                    return;
                }else{
                    attempt--;
                    if(attempt == 0){
                        System.out.println("Access not Granted...!");
                    }else{
                        System.out.println("Remaining Attempts...!"+attempt);
                    }
                    
                }
            }
        }

        
       
    }
}