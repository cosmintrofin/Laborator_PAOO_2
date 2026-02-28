import java.io.*;

public class problema9
{
    public void rezolva() throws  IOException
    {
        InputStreamReader isr = new InputStreamReader((System.in));
        BufferedReader br = new BufferedReader(isr);
        System.out.println("Introduceti numarul de linii si coloane: ");
        String s1=br.readLine();
        int n=Integer.parseInt(s1);
        System.out.println("Introduceti valoarea cautata: ");
        String s2=br.readLine();
        int X=Integer.parseInt(s2);
        int cnt=0;
        int[][] A;
        A=new int[10][10];
        System.out.println("Introduceti elementele : ");
        for(int i = 0;i<n;i++)
            for(int j = 0;j<n;j++)
            {
                String s3=br.readLine();
                int element=Integer.parseInt(s3);
                A[i][j]=element;
                if(X==element)
                    cnt++;
            }
        System.out.println("Valoarea " + X +" apare de " + cnt + " ori.");
    }
}