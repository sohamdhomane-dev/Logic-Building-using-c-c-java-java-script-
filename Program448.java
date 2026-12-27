import java.util.*;

class Program448
{
    public static void main(String A[])
    {
        //not synchronised(not thread safe)
        HashMap <Integer, String> hobj = new HashMap<Integer, String> ();

        hobj.put(11, "Amit");
        hobj.put(12, "Sagar");   
        hobj.put(13, "Rohit");
        hobj.put(14, "Pooja");

        for(Map.Entry<Integer, String> eobj : hobj.entrySet())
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