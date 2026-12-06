public class nestedif 
{
    public static void main(String [] args)
    {
        int mark = 90;
        if(mark >= 90)
        {
            System.out.println("grade : O");
        }
        else if(mark >= 80 && mark <= 90)
        {
            System.out.println("grade : A");
        }
        else if(mark >= 70 && mark <= 79)
        {
            System.out.println("grade : B");
        }
        else
        {

            System.out.println("grade : C");
        }
    }   
}
