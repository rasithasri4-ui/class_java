import java.util.Scanner;
public class Sample {
public static void main(String[] args){
Scanner sc = new Scanner(System.in);
System.out.println("Enter number 1: ");
int a = sc.nextInt();
System.out.println("Enter number 2: ");
int b = sc.nextInt();
System.out.println("Enter number 3: ");
int c = sc.nextInt();
int i = c - b;
int j = c- a;

if(i < j) {
System.out.println(" a catches the rat");
} else {
System.out.println(" b catches the rat");
} 
}
}