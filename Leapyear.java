import java.util.*;
class Leapyear
{
    int year(int y)
    {
        if(y % 4 == 0)
        {
            System.out.println("it is a leapyear:");
        }
        else 
        {
            System.out.println("it is not a leapyear:");
        }
         return 0;
    }
}
class Main 
{
     public static void main (String[] args)
    {
       Scanner sc=new Scanner(System.in);
       int y=sc.nextInt();
       Leapyear l = new Leapyear();
       l.year(y);
    }
}
