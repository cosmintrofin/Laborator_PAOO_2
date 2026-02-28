import java.io.*;

public class problema7
{
    public void rezolva() throws  IOException
    {
        InputStreamReader isr = new InputStreamReader((System.in));
        BufferedReader br = new BufferedReader(isr);
        System.out.println("Introduceti numarul de linii si coloane: ");
        String s1=br.readLine();
        int n=Integer.parseInt(s1);
        int[][] A;
        A=new int[10][10];
        System.out.println("Introduceti elementele : ");
        for(int i = 0;i<n;i++)
            for(int j = 0;j<n;j++)
            {
                String s2=br.readLine();
                int element=Integer.parseInt(s2);
                A[i][j]=element;
            }
        int s=0;
        for(int i = 0;i<n;i++)
            s=s+A[0][i];
        for(int i = 1;i<n;i++)
            s=s+A[i][n-1];
        for(int i = n-2;i>=0;i--)
            s=s+A[n-1][i];
        for(int i = n-2;i>0;i--)
            s=s+A[0][i];
        System.out.println("Suma marginii este: " + s);
    }
}
