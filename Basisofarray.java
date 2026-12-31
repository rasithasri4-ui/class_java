public class Basisofarray{
public static void main(String [] args){
int [] arr={ 
2,5,7,3,9
};
int size=5;
int[] arr1=new int[size];
 
for(int i=0; i<arr.length ;i++){
for(int j=i+1; j<arr.length ;j++){
if(arr[i]<arr[j]){
int temp=arr[i];
arr[i]=arr[j];
arr[j]=temp;
}}}
System.out.println("sorted array");
for(int i=0;i<arr.length;i++){
System.out.print(arr[i] +"");}

  
}}