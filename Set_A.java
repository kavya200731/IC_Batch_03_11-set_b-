public class Set_A {
    public static void main(String[] args) {
        {
            int a = -10;
            if (a < 0) {
                System.out.println("Negative...!");
            } else if (a > 0) {
                System.out.println("positive...!");
            } else {
                System.out.println("Zero..!");
            }
        }

        {
            int num = 58392;
            int count = 0;
            while (num > 0) {
                num = num / 10;
                count++;
            }
            System.out.println("Count : " + count);
        }

        {
            int x = 1;
            for (int i = 1; i <= 5; i++) {
                x = x * 2;
            }
            System.out.println("X = " + x);
        }

        {
            int a = 20;
            int b = 100;
            int c = 50;
            if (a > b && a > c) {
                System.out.println("A id Big....!");
            } else if (b > c) {
                System.out.println("B is Big...!");
            } else {
                System.out.println("C is Big....!");
            }
        }

        {
            for (int i = 1; i <= 4; i++) {
                for (int j = 1; j <= i; j++) {
                    System.out.print(j + " ");
                }
                System.out.println();
            }
        }

        {
            // second largest
            int[] arr = { 12, 35, 1, 10, 34, 35 };
            int large = arr[0];
            int seclarge = arr[0];
            for (int i = 0; i < arr.length; i++) {
                if (arr[i] > large) {
                    seclarge = large;
                    large = arr[i];
                } else if (arr[i] < large && arr[i] > seclarge) {
                    seclarge = arr[i];
                }
            }
            System.out.println("Second Largest :" + seclarge);
        }

        {
            int[] arr = { 2, 3, 2, 5, 3, 2, 5, 7 };
            boolean[] visited = new boolean[arr.length];
            for (int i = 0; i < arr.length; i++) {
                if (visited[i])
                    continue;
                int count = 1;
                for (int j = i + 1; j < arr.length; j++) {
                    if (arr[i] == arr[j]) {
                        count++;
                        visited[j] = true;
                    }
                }
                System.out.println(arr[i] + " -> " + count + " times");
            }
        }

        {
            int [] arr = {2, 7, 4, 5, 3, 8, 1};
            int target = 9;
            for(int i = 0;i<arr.length;i++){
                for(int j =i+1; j<arr.length;j++){
                    if(arr[i]+arr[j] == target){
                        System.out.println("("+arr[i]+","+arr[j]+")");
                    }
                }
            }
        }
    }
}
