import java.util.*;
public class collections1 
{
    public static void main(String[] args)
     {
           Scanner scan=new Scanner(System.in);
            String s=scan.nextLine();
            HashMap<Character,Integer> map=new HashMap<>();
            for(int i=0;i<s.length();i++)
            {
                char ch=s.charAt(i);
                if(ch==' ')
                {
                    continue;
                }
                if(map.containsKey(ch))
                {
                    map.put(ch,map.get(ch)+1);
                }
                else
                {
                    map.put(ch,1);
                }
            }
            for(Map.Entry<Character,Integer> entry:map.entrySet())
            {
                System.out.println(entry.getKey()+"="+entry.getValue());
            }    
    }
}
