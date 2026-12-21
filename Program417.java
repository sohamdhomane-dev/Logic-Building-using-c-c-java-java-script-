class Student
{
    public int Rno;
    public String name;
    public float marks;
    public String city;

    public String toString()
    {
        return "Inside toString method";
    }
}

class Program417
{
    public static void main(String A[])
    {
        Student sobj = new Student();

        sobj.Rno = 11;
        sobj.name = "Soham";
        sobj.marks = 85.78f;
        sobj.city = "pune";


        System.out.println(sobj);       //implicite call to toString   
    }
}