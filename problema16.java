import java.io.*;
class problema16{
    public void rezolva(String fisier_in,String fisier_out)
    {
        int c;
        FileReader f;
        FileWriter ff;
        try {
            f = new FileReader(fisier_in);
            ff = new FileWriter(fisier_out);
            while ((c = f.read()) != -1) {
                char buf;
                if (c >= 'a' && c <= 'z')
                {
                    buf = (char)(c - 32);
                }
                else if(c >= 'A' && c <= 'Z')
                {
                    buf = (char)(c + 32);
                }
                else
                {
                    buf=(char)c;
                }
                ff.write(buf);
            }

            f.close();
            ff.close();
        }
        catch (FileNotFoundException e)
        {
            System.out.println("Fisierul nu a fost gasit");
        }
        catch (IOException e)
        {
            System.out.println("Eroare la citire sau scriere");

        }
    }
}

