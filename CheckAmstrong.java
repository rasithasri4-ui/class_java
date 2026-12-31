import java.util.Scanner;
pu blic static void main(String[] args) {
int num, temp, sum = 0, len = 0, original;
Scanner sc =  new Scanner(System.in);
System.out.println("Enter a number: ");
num = sc.nextInt();
temp = num;
original = num;
while (temp > 0) {
int digit = temp % 10;
len++;
temp /= 10;
}
while(original > 0) {
int digit = original % 10;
sum += (int) Math.pow(digit,len);
original = original / 10;
}
if(num == sum){
System.out.println(num + " is a Amstrong");
} else { 
System.out.println(num + " is not a Amstrong");
}
sc.close();
}
}