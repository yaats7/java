import java.util.Scanner;
public class human{
    public static void main(String args[])
    {   
        Scanner input=new Scanner(System.in);
        System.out.println("Enter the number");
        int n=input.nextInt();
        if(n<0)
        {
          System.out.print("invalid");      
        } 
	if(n<=17)
        {
          System.out.print("child");      
        } 
 
        else if(n<=59)
        {
            System.out.print("adult");
        }
        else if(n<=120)
        {
            System.out.print("senior");
        }
        else
	{
		System.out.print("invalid"); 	
        }
    }
}