import java.util.*;

class HashTableCRUD
{
    public static void main(String args[])
    {
        Hashtable<Integer, String> ht = new Hashtable<>();

        // Create
        ht.put(1, "India");
        ht.put(2, "South Africa");
        ht.put(3, "Russia");

        // Read
        System.out.println("Read Elements from Hashtable:");
        for(Map.Entry<Integer, String> entry : ht.entrySet())
        {
            System.out.println(entry.getKey() + " ---> " + entry.getValue());
        }

        // Update
        ht.put(3, "UK");   // Updating value of key 3
        System.out.println("Updated Hashtable: " + ht);

        // Delete
        ht.remove(2);
        System.out.println("After Removing key 2: " + ht);
    }
}