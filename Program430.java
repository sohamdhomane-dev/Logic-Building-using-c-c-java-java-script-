import java.util.*;

class Program430
{
    public static void main(String A[])
    {
        Stack <String> sobj = new Stack <String> ();


        sobj.push("Pune");
        sobj.push("Nashik");
        sobj.push("Mumbai");
        sobj.push("Satara");
        
        System.out.println(sobj);
        
        System.out.println(sobj.pop());
        
        System.out.println(sobj);

        System.out.println(sobj.peek());

        System.out.println(sobj);

        /*
        [Pune, Nashik, Mumbai, Satara]
        Satara
        [Pune, Nashik, Mumbai]
        Mumbai
        [Pune, Nashik, Mumbai] 
        */
    }
}