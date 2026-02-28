import java.io.*;
public class problema4 {

    public void rezolva() throws  IOException{
        InputStreamReader isr = new InputStreamReader((System.in));
        BufferedReader br = new BufferedReader(isr);
        System.out.println("Introduceti numarul de elemente: ");
        String s1=br.readLine();
        int n=Integer.parseInt(s1);
        int[] v;
        v=new int[10];
        int ok=1;
        System.out.println("Introduceti elementele : ");
        for(int i = 0;i<n;i++)
        {
            String s2=br.readLine();
            int element=Integer.parseInt(s2);
            v[i]=element;
            if(i>0 && v[i]<v[i-1])
                {
                    ok=0;
                }
        }
        System.out.println("Vectorul este: ");
        for(int i = 0;i<n;i++)
        {
            System.out.print(v[i] + " ");
        }
        System.out.println();
        if(ok==0)
            System.out.println("Vectorul nu este sortat crescator.");
        else
            System.out.println("Vectorul este sortat crescator.");
    }
}
