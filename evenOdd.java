import java.util.*;
class Main{
 public static void main(String args[]){
  Scanner sc=new Scanner(System.in);
  System.out.println("Enter the number to be check:");
  int a=sc.nextInt();
  if(a%2==0){
    System.out.println("The number "+a+" is even");
  }
  else{
    System.out.println("The number "+a+" is odd");
  }
 }
}
