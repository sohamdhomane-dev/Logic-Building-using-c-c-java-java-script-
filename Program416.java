class Student
{
    public int Rno;
    public String name;
    public float marks;
    public String city;
}

class Program416
{
    public static void main(String A[])
    {
        Student sobj = new Student();

        sobj.Rno = 11;
        sobj.name = "Soham";
        sobj.marks = 85.78f;
        sobj.city = "pune";

        System.out.println(sobj);       
    }
}