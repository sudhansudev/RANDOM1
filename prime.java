import java.util.Scanner;
public class prime
{
    public static void main(String[] args)
    {
        Scanner obj = new Scanner(System.in);
        System.out.print("enter a number :"); 
        int num = obj.nextInt();
        int count = 0;
        
        if( num <= 1)
        {
            System.out.println("not prime .");
        }
        for(int i = 1; i <= num ; i++)
        {
            if(num % i == 0 )
            {
                count++;
            }
        }
        if(count == 2)
        {
            System.out.println(num +" is prime.");
        }
        else
        {
            System.out.println(num + " is not prime .");
        }
            
        }
        

    }   
