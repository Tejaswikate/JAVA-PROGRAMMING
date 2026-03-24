import java.util.*;

class MapCRUD
{
    public static void main(String args[])
    {
        HashMap<Integer,String> hmap = new HashMap<>();

        // CREATE
        hmap.put(1,"Java");
        hmap.put(2,"C");
        hmap.put(3,"C++");

        // READ
        System.out.println("Before Update:");
        for(Map.Entry<Integer, String> entry : hmap.entrySet())
        {
            System.out.println(entry.getKey() + " ---> " + entry.getValue());
        }

        // UPDATE
        hmap.put(2,"Python");

        System.out.println("\nAfter Update:");
        for(Map.Entry<Integer, String> entry : hmap.entrySet())
        {
            System.out.println(entry.getKey() + " ---> " + entry.getValue());
        }

        // DELETE
        hmap.remove(3);

        System.out.println("\nAfter Delete:");
        for(Map.Entry<Integer, String> entry : hmap.entrySet())
        {
            System.out.println(entry.getKey() + " ---> " + entry.getValue());
        }
    }
}