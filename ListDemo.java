import java.util.*;
class ListDemo
{
public static void main(String args[])
{
  ArrayList<Integer> li=new ArrayList<>();
 li.add(1);
 li.add(2);
 li.add(3);
 System.out.println("Added elements into Created List: "+li);
 //Read
 System.out.println("Get specified element from list: " +li.get(2));
  //Update
 System.out.println("Updated List : "+li.set(0,4));
 //Delete
 System.out.println("After Deletion : " +li.remove(1));
}
}