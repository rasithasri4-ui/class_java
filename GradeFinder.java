import java.util.Scanner;
public class GradeFinder{
public static void main(String[] args){
int m1, m2, m3, m4, m5;
Scanner sc = new Scanner(System.in);
System.out.println("Enter 5 Subject Marks: ");
m1 = sc.nextInt();
m2 = sc.nextInt();
m3 = sc.nextInt();
m4 = sc.nextInt();
m5 = sc.nextInt();
float avg = (m1 + m2 + m3 + m4 + m5)/5;
if(100 >= avg && avg >= 90){
System.out.println("Grade A");
}
else if(90 >= avg && avg >= 81){
System.out.println("Grade B");
}
else if(80 >= avg && avg >= 71){
System.out.println("Grade C");
}
else if(70 >= avg && avg >= 61){
System.out.println("Grade D");
} else { 
System.out.println("Fail");
}
}
}