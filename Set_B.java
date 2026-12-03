public class Set_B {
    public static void main(String[] args) {

        {
            int a = 10;
            if (a % 2 == 0) {
                System.out.println("Even Number....!");
            } else {
                System.out.println("Negative Number....!");
            }
        }

        {
            int num = 4826;
            int sum = 0;
            while (num > 0) {
                int digit = num % 10;
                sum += digit;
                num /= num;
            }
            System.out.println("Sum = " + sum);
        }

        {
            int sum = 0;
            for (int i = 1; i <= 4; i++) {
                sum += (i + 2);
            }
            System.out.println("Sum = " + sum);
        }

        {
            int a = 2;
            int b = 8;
            int c = 6;

            if (a < b && a < c) {
                System.out.println("A is Smaller...!");
            } else if (b < c) {
                System.out.println("B is Smaller...!");
            } else {
                System.out.println("C is Smaller...!");
            }
        }

        {
            for (int i = 4; i > 0; i--) {
                System.out.println("*  ");
            }
        }

        {
            int[] arr = { 0, 5, 0, 3, 12, 0, 8 };
            int index = 0;
            for (int i = 0; i < arr.length; i++) {
                if (arr[i] != 0) {
                    arr[index] = arr[i];
                    index++;
                }
            }
            while (index < arr.length) {
                arr[index] = 0;
                index++;
            }

            for (int i = 0; i < arr.length; i++) {
                System.out.print(arr[i] + ",");
            }

        }

        {
            String line = "madam";
            line = line.toLowerCase();

            char[] ch = line.toCharArray();

            boolean palindrome = true;

            for (int i = 0; i < ch.length / 2; i++) {

                if (ch[i] != ch[ch.length - 1 - i]) {
                    palindrome = false;
                    break;
                }
            }

            if (palindrome) {
                System.out.println("Palindrome");
            } else {
                System.out.println("Not a Palindrome");
            }
        }

        int one = 0;
        int zero = 0;
        int [] arr ={1, 1, 0, 1, 1, 1, 0, 1, 1};
        for(int i = 0;i<arr.length;i++){
            if(arr[i] == 1){
                one++;
            }else{
                zero++;
            }
        }

        if(one > zero){
            System.out.println("One is high frequency with : "+one);
        }else{
            System.out.println("Zero is high frequency with : "+zero);
        }
    }
}
