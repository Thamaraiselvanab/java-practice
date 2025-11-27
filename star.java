import java.util.Scanner;
public class star {
    public static void main(String[] args)
    { 
        Scanner scan = new Scanner(System.in);
        int n =scan.nextInt();
        int k= scan.nextInt();
        int []a=new int [n];
        for(int i=0;i<n;i++)
        {
            a[i]= scan.nextInt();   
        }
        int res=highestnumber(a,k);
        System.out.print(res);
         
    }
    public static int highestnumber(int[]a,int k)
    {
        int index=-1;
        for(int i=0;i<a.length;i++)
        {
            if(a[i]==k)
            {
                index=i;
                
            }
        }
        return index;
        

    }
}
 

