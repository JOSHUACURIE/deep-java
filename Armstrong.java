 import java.util.Scanner;
 public class Armstrong{

Scanner input= new Scanner(System.in);
public void reverseString(){
System.out.println("Enter the name: ");
String name=input.nextLine();
 for (int i=name.length()-1;i>=0;i--){
    System.out.print(name.charAt(i));
 }
 System.out.println();
}

public static void main(String[] args) {
    Armstrong arm=new Armstrong();
    arm.reverseString();
}
 }