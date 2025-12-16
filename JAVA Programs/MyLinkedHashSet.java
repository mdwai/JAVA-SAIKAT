package MyLinkedHashSet;
import java.util.*;
public class MyLinkedHashSet
{
    public static void main(String[] args) {
        // Create LinkedHashSet
        LinkedHashSet<String> set = new LinkedHashSet<String>();
        // Add elements
        set.add("Vijay");
        set.add("Ravi");
        set.add("Ajay");
        // Traverse using Iterator
        Iterator<String> itr = set.iterator();
        while (itr.hasNext())
        {
            System.out.println(itr.next());
            set.add("Ajay");
            itr = set.iterator();
            while (itr.hasNext())
            {
                System.out.println("----");
                System.out.println(itr.next());
            }
            set.remove("Vijay");
            itr = set.iterator();
            while (itr.hasNext())
            {
                System.out.println(itr.next());
            }
        }
    }
}



