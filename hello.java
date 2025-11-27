import java.util.Scanner;
public class hello { 
    
    public static void main(String[] args) {
       Scanner scan =new Scanner(System.in);
       String s=scan.nextLine();
       
       boolean[] counted =new boolean[s.length()];
       for(int i=0;i<s.length();i++)
       {
        if(counted[i])
        {
            continue;
        }
        int frequency=1;
        char ch=s.charAt(i);
        if(ch==' ')
            {
                continue;
            }
            counted[i]=true;
        for(int j=i+1;j<s.length();j++)
        {
            
            char chh=s.charAt(j);
            if(ch==chh)
            {
                frequency=frequency+1;
                counted[j]=true;
            }

        }
        System.out.println(ch+"="+frequency);
       }
    }


}
