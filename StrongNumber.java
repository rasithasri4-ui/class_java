import java.util.Scanner;
public class StrongNumber {
public static void main(String[] args) {
Scanner sc = new Scanner(System.in);
int num, temp, original, sum = 0;
System.out.print("Enter a number: ");
num = sc.nextInt();
temp = num;
sum = 0;
while (temp > 0) {
int digit = temp % 10;
original = 1;
for (int i = 1; i <= digit; i++) {
original *= i;
}
sum += original;
temp /= 10;
}
if (sum == num) {
System.out.println(num + " is a Strong Number");
} else {
System.out.println(num + " is not a Strong Number");
}
sc.close();
}
}
