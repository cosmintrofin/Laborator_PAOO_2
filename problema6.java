import java.io.*;
public class problema6 {

    public void rezolva() throws  IOException{
        InputStreamReader isr = new InputStreamReader((System.in));
        BufferedReader br = new BufferedReader(isr);
        System.out.println("Introduceti numarul de elemente: ");
        String s1=br.readLine();
        int n=Integer.parseInt(s1);
        int[] v;
        v=new int[100];
        int[] w;
        w=new int[100];
        System.out.println("Introduceti elementele : ");
        for(int i = 0;i<n;i++)
        {
            String s2=br.readLine();
            int element=Integer.parseInt(s2);
            v[i]=element;
            w[i]=v[i]*v[i];
        }
        System.out.println("Vectorul v este: ");
        for(int i = 0;i<n;i++)
        {
            System.out.print(v[i] + " ");
        }
        System.out.println();
        System.out.println("Vectorul w este: ");
        for(int i = 0;i<n;i++)
        {
            System.out.print(w[i] + " ");
        }
    }
}
