import java.io.*;
public class problema5 {

    public void rezolva() throws  IOException{
        InputStreamReader isr = new InputStreamReader((System.in));
        BufferedReader br = new BufferedReader(isr);
        System.out.println("Introduceti numarul de elemente: ");
        String s1=br.readLine();
        int n=Integer.parseInt(s1);
        int[] x;
        x=new int[10];
        System.out.println("Introduceti elementele : ");
        for(int i = 0;i<n;i++)
        {
            String s2=br.readLine();
            int element=Integer.parseInt(s2);
            x[i]=element;
        }
        int[] y;
        y=new int[10];
        int m=0;
        for(int i = 0;i<n;i++)
        {
            if(x[i]>0)
            {
                y[m++]=x[i];
            }
        }
        System.out.println("Vectorul x este: ");
        for(int i = 0;i<n;i++)
        {
            System.out.print(x[i] + " ");
        }
        System.out.println();
        System.out.println("Vectorul y este: ");
        for(int i = 0;i<m;i++)
        {
            System.out.print(y[i] + " ");
        }
    }
}
