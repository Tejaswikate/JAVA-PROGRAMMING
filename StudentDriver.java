import java.util.*;

class StudentDriver
{
    public static void main(String args[])
    {
        ArrayList<Studentinfo> li = new ArrayList<>();

        li.add(new Studentinfo(1, "Sarpunesh"));
        li.add(new Studentinfo(2, "Sarangi"));
        li.add(new Studentinfo(3, "sarvan"));

        Collections.sort(li, new NameComparator());

                    System.out.println(li);

    }
}