import java.util.*;

class Program450
{
    public static void main(String A[])
    {
        //not synchronised(not thread safe)
        TreeMap <Integer, String> tobj = new TreeMap<Integer, String> ();

        tobj.put(13, "Rohit");
        tobj.put(14, "Pooja");
        tobj.put(11, "Amit");
        tobj.put(12, "Sagar");   

        for(Map.Entry<Integer, String> eobj : tobj.entrySet())
        {
            System.out.println("Key : "  + eobj.getKey() + " Value : " + eobj.getValue());
        }
    }
}

/*
Key : 11 Value : Amit
Key : 12 Value : Sagar
Key : 13 Value : Rohit
Key : 14 Value : Pooja
*/