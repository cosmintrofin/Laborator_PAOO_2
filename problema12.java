import java.io.*;

import static java.util.Collections.swap;

public class problema12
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
        System.out.println("Introduceti elementele : ");
        for(int i = 0;i<n;i++)
            for (int j = 0; j < m; j++)
            {
                String s3 = br.readLine();
                int element = Integer.parseInt(s3);
                A[i][j] = element;
            }
        for(int i = 0;i<n;i++)
            for (int j = 0; j < m; j++)
            {
                if(A[i][j]>A[i][j+1])
                {
                    int aux=A[i][j];
                    A[i][j]=A[i][j+1];
                    A[i][j+1]=aux;
                }
            }
        int nr_max=0;
        for(int i = 0;i<n;i++)
        {
            int nr=m;
            for (int j = 0; j < m; j++)
            {
                if(A[i][j]==A[i][j+1])
                    nr--;
            }
            if(nr_max<nr)
                nr_max=nr;
        }
        int i,j;
        System.out.print("Linia/Liniile cu numar maxim de elemente distincte sunt : ");
        for(i = 0;i<n;i++)
        {
            int nr=m;
            for (j = 0; j < m; j++)
            {
                if(A[i][j]==A[i][j+1])
                    nr--;
            }
            if(nr_max==nr)
                System.out.print(i + " ");
        }
    }
}