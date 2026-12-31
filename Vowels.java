import java.util.Scanner;
public class Vowels {
public static void main(String[] args) {
Scanner sc = new Scanner(System.in);
System.out.print("Enter the letter: ");
char letter = sc.next().charAt(0);
switch(letter) {
case 'a':
System.out.print("It is vowel");
break;
case 'e':
System.out.print("It is vowel");
break;
case 'i':
System.out.print("It is vowel");
break;
case 'o':
System.out.print("It is vowel");
break;
case 'u':
System.out.print("It is vowel");
break;
default:
System.out.print("It is consonant");
break;
}
}}