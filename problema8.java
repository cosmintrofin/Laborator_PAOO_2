import java.io.*;

public class problema8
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
        int produs_linii_pare_coloane_impare=1;
        int suma_elementelor_pozitive_impare=0;
        int nr_negative=0,nr_zero=0,nr_pozitive=0;
        System.out.println("Introduceti elementele : ");
        for(int i = 0;i<n;i++)
            for(int j = 0;j<n;j++)
            {
                String s2=br.readLine();
                int element=Integer.parseInt(s2);
                A[i][j]=element;
                if(i%2==0 && j%2==1)
                    produs_linii_pare_coloane_impare=produs_linii_pare_coloane_impare*A[i][j];
                if(A[i][j]>0 && A[i][j]%2==1)
                    suma_elementelor_pozitive_impare=suma_elementelor_pozitive_impare+A[i][j];
                if(A[i][j]<0)
                    nr_negative++;
                else if(A[i][j]==0)
                    nr_zero++;
                else
                    nr_pozitive++;
            }
        System.out.println("Produsul elementelor de pe liniile pare si coloanele impare este : " + produs_linii_pare_coloane_impare);
        System.out.println("Suma elementelor de pe pozitive impare este : " + suma_elementelor_pozitive_impare);
        System.out.println("Matricea are " + nr_negative + " elemente negative " + nr_zero + " elemente nule " + nr_pozitive + " elemente pozitive.");
        System.out.println("Elementele de pe liniile impare si coloanele divizibile cu 3 sunt:");
        for(int i = 0;i<n;i++)
            for(int j = 0;j<n;j++)
                if(i%2==1 && j%3==0)
                    System.out.print(A[i][j] + " ");
        System.out.println();
    }
}
