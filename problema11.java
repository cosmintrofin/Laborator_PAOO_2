import java.io.*;
public class problema11
{
    public void rezolva() throws  IOException
    {
        InputStreamReader isr = new InputStreamReader((System.in));
        BufferedReader br = new BufferedReader(isr);
        System.out.println("Introduceti numarul de linii: ");
        String s1=br.readLine();
        int n=Integer.parseInt(s1);
        System.out.println("Introduceti numarul de coloane: ");
        String s2=br.readLine();
        int m=Integer.parseInt(s2);
        int[][] A;
        A=new int[10][10];
        int nr_linii_max=0;
        System.out.println("Introduceti elementele : ");
        for(int i = 0;i<n;i++)
        {
            int nrl = 0;
            for (int j = 0; j < m; j++) {
                String s3 = br.readLine();
                int element = Integer.parseInt(s3);
                A[i][j] = element;
                if(A[i][j]!=0)
                    nrl++;
            }
            if(nrl>nr_linii_max)
                nr_linii_max=nrl;
        }
        System.out.print("Linia/Liniile cu numar maxim de elemente nenule este: ");
        for(int i = 0;i<n;i++)
        {
            int nrl = 0;
            for (int j = 0; j < m; j++) {
                if(A[i][j]!=0)
                    nrl++;
            }
            if(nrl==nr_linii_max)
                System.out.print(i + " ");
        }
    }
}