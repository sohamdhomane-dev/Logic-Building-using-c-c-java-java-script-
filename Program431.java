import java.util.*;

class Program431
{
    public static void main(String A[])
    {
        //LIFO
        Stack <String> sobj = new Stack <String> ();

        System.out.println(sobj.empty());       //true

        sobj.push("Pune");
        sobj.push("Nashik");
        sobj.push("Mumbai");
        sobj.push("Satara");
        
        System.out.println(sobj.empty());       //false
        System.out.println(sobj);               //[Pune, Nashik, Mumbai, Satara]

        System.out.println(sobj.search("Nashik"));       //3
        System.out.println(sobj.search("Satara"));       //1
        System.out.println(sobj.search("Sangli"));       //-1
        
        sobj.clear();

    }
}