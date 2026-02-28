import java.io.*;
public class problema1 {

    public void rezolva() throws  IOException{
        InputStreamReader isr = new InputStreamReader((System.in));
        BufferedReader br = new BufferedReader(isr);
        System.out.println("Introduceti numarul de elemente: ");
        String s1=br.readLine();
        int n=Integer.parseInt(s1);
        int[] v;
        v=new int[10];
        int max=-1;
        System.out.println("Introduceti elementele : ");
        for(int i = 0;i<n;i++)
        {
            String s2=br.readLine();
            int element=Integer.parseInt(s2);
            v[i]=element;
            if(element>max)
                    max=element;
        }
        System.out.println("Vectorul este: ");
        for(int i = 0;i<n;i++)
        {
            System.out.print(v[i] + " ");
        }
        System.out.println();
        System.out.println("Elementul maxim este: " + max);
    }
}
