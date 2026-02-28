import java.io.*;
public class problema3 {

    public void rezolva() throws  IOException{
        InputStreamReader isr = new InputStreamReader((System.in));
        BufferedReader br = new BufferedReader(isr);
        System.out.println("Introduceti numarul de elemente pentru multimea A: ");
        String s1=br.readLine();
        int n=Integer.parseInt(s1);
        System.out.println("Introduceti numarul de elemente pentru multimea B: ");
        String s2=br.readLine();
        int m=Integer.parseInt(s2);
        int[] A;
        A=new int[10];
        int[] B;
        B=new int[10];
        System.out.println("Introduceti elementele multimii A: ");
        for(int i = 0;i<n;i++)
        {
            String s3=br.readLine();
            int element=Integer.parseInt(s3);
            A[i]=element;
        }
        System.out.println("Introduceti elementele multimii B: ");
        for(int i = 0;i<m;i++)
        {
            String s4=br.readLine();
            int element=Integer.parseInt(s4);
            B[i]=element;
        }
        int[] C;
        C=new int[10];
        int index=0;
        for(int i = 0;i<n;i++)
        {
            int ok=1;
            for(int j = 0;j<m;j++)
            {
                if(A[i]==B[j])
                {
                    ok=0;
                    break;
                }
            }
            if(ok==1)
                C[index++]=A[i];
        }
        if (index==0)
            System.out.println("Multimile sunt identice.");
        else
        {
            System.out.println("Diferenta A / B este: ");
            for(int i = 0;i<index;i++)
            {
                System.out.print(C[i] + " ");
            }
        }
    }
}
