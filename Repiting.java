import java.util.Scanner;
public class Repiting{
    public static void main(String [] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("enter word:");
        String str=sc.nextLine();
        int max=0;
        char character = ' ';
        for(int i=0;i<str.length();i++){
            int count=0;
            for(int j=0;j<str.length();j++){
                if(str.charAt(i)==str.charAt(j))
                    count++;
            }
                if(count>max){
                    max=count;
                    character = str.charAt(i);
                }
               
            
        }
         System.out.println("most repating character:"+character);
         System.out.println("count"+max);


    }
}
