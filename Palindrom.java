import java.util.Scanner;

public class Palindrom {
    public static void main(String[] args) {
        int num,temp,remainder,sum=0;  //Variable Declaration
        Scanner sc=new Scanner(System.in); //Taking Input
        System.out.print("Enter a Number to Check : ");
        num=sc.nextInt();

        temp=num; //Storing the Original Input

        //Reverse the Number
        while(num>0){
            remainder=num%10;
            num=num/10;
            sum=(sum*10)+remainder;
        } 

        System.out.println("The Reversed Number is "+ sum);

        //Checking for Palindrom
        if(temp==sum) System.out.println("Palindrom");
        else System.out.println("Not Palindrom");
    }
}
