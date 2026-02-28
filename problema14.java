import java.io.*;
class problema14{
    String buf = "";
    public void rezolva(String fisier)
    {
        int c,n=0,s=0;
        FileReader f = null;
        try {
            f = new FileReader(fisier);
            while ((c = f.read()) != -1) {
                if (c >= '0' && c <= '9') {
                    c = c - '0';
                    n = n * 10 + c;
                } else
                    break;
            }
            System.out.println("N=" + n);
            int nr=0;
            while ((c = f.read()) != -1 && n+1>0)
            {
                if(c >= '0' && c <= '9')
                {
                    c = c - '0';
                    nr=nr*10+c;
                }
                else {
                    System.out.println("Numar adaugat la suma:" + nr);
                    s = s + nr;
                    nr = 0;
                    n--;
                }
            }
            if(n==0)
            {
                s = s + nr;
                System.out.println("Numar adaugat la suma:" + nr);
            }

            System.out.println("Suma numerelor din fisier este : " + s);
            f.close();
        }
        catch (FileNotFoundException e)
        {
            System.out.println("Fisierul nu a fost gasit");
        }
        catch (IOException e)
        {
            System.out.println("Eroare la citire");
        }
    }
}
