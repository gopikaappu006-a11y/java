import java.util.*;
class DataStructures
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        String newItem =sc.nextLine();
        List<String> products = new ArrayList<String>();
        products.add("mobile");
        products.add("laptop");
        products.add("AC");
        products.add("microwave");
        
        boolean is_there = false;
        for(String ele:products)
        {
            if(ele.equals(newItem)){
            is_there=true;
            break;
            }
        }
        if(is_there==true)
        {
            System.out.println("Already Exists");
        }
        else{
            products.add(newItem);
            System.out.println(products);
            System.out.println("Added succesfully");
        }
        /*if(products.contains(newItem))
        {
            System.out.println("Alreday exists");
        }
        else
        {
            products.add(newItem);
            System.out.println("Item added successfully");
            System.out.println(products);
        }*/
                 
        
    }
}
