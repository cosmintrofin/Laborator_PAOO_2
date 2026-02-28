import java.io.*;
class problema13{
    String buf = "";
    public String citeste(String fisier)
    {
        int c;
        FileReader f = null;
        try {
            f = new FileReader(fisier);
            while ((c = f.read()) != -1)
            {
                buf = buf + (char)c;
            }
            f.close();
            return buf;
        }
        catch (FileNotFoundException e)
        {
            System.out.println("Fisierul nu a fost gasit");
            return null;
        }
        catch (IOException e)
        {
            System.out.println("Eroare la citire");
            return null;
        }
    }
    public void scrie(String fisier)
    {
        FileWriter f = null;
        try
        {
            f = new FileWriter(fisier);
            f.write(buf);
            f.close();
        }
        catch (IOException e)
        {
            System.out.println("Eroare la scriere");
        }
    }
}
