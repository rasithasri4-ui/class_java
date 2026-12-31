import java.util.Scanner;
public class House {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter array:");
        int arr[]=new int[5];
        for (int i=0;i<arr.length;i++){
              arr[i]= sc.nextInt();
        }
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i] +" ");
        }


        int prev2 = 0;
        int prev1 = 0;

        for (int i = 0; i < arr.length; i++) {

            int current;

            if (prev2 + arr[i] > prev1) {
                current = prev2 + arr[i];
            } else {
                current = prev1;
            }

            prev2 = prev1;
            prev1 = current;
        }

        System.out.println("Maximum money: " + prev1);
    }
}