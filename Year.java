import java.util.Scanner;
public class Year {
public static void main(String[] args) {
int year;
Scanner sc = new Scanner(System.in);
System.out.print("Enter the year: ");
year = sc.nextInt();
if(year % 4 == 0) {
System.out.println("Leap year");
} else {
System.out.println("Non-leap year");
}
}
}