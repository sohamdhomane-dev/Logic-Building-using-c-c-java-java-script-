import java.util.*;

class Program442
{
    public static void main(String A[])
    {
        //not synchronised(not thread safe)
        HashMap <Integer, String> hobj = new HashMap<Integer, String> ();

        hobj.put(11, "Amit");
        hobj.put(12, "Amit");   //duplicate value allowed
        hobj.put(13, "Rohit");
        hobj.put(14, "Pooja");
        hobj.put(13, "RohitX");  //duplicate key not allowed

        System.out.println(hobj);   //{11=Amit, 12=Amit, 13=RohitX, 14=Pooja}
    }
}