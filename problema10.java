import java.io.*;

public class problema10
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
                String s3=br.readLine();
                int element=Integer.parseInt(s3);
                A[i][j]=element;
            }
        int nr_max_linie=0,linie=0;
        for(int i = 0;i<n;i++)
        {
            int nr_linie=0;
            for(int j = 0;j<n;j++)
            {
                if(A[i][j]==1)
                {
                    nr_linie++;
                    linie=i;
                }

            }
            if(nr_linie>nr_max_linie)
                nr_max_linie=nr_linie;
        }
        System.out.println("Numarul maxim de 1 este " + nr_max_linie +" de pe linia " + linie + " .");
    }
}