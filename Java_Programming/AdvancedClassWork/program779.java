import java.util.*;
class program778
{
    public static void main(String A[] ) 
    {
        Scanner sobj = new Scanner (System.in);

        HashMap <String , Integer> hobj = new HashMap < String, Integer>();



        System.out.println("Enter String");

        String str = sobj.nextLine();

        str = str.trim();

        str = str.replaceAll("\\s+"," ");

        String Tokes []= str.split(" ");

        int iCount=0;
        for (String s : Tokes)
        {
            if(hobj.containsKey(s))
            {
                iCount = hobj.get(s);
                hobj.put(s, iCount+1);

            }
            else
            {
                hobj.put(s, 1);
            }
        }
        System.out.println(hobj);
        
    }
}