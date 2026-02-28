import java.io.*;
class problema17{
    public void rezolva(String fisier)
    {
        int c;
        FileReader f;
        try {
            f = new FileReader(fisier);
            int[] fr;
            fr=new int[6];
            while ((c = f.read()) != -1) {
                // a b c d e f g h i j k l m n o p q r s t u v w x y z
                if (c == 'a')
                    fr[0]++;
                else if(c == 'e')
                    fr['e'-'d']++;
                else if(c == 'i')
                    fr['i'-'g']++;
                else if(c == 'o')
                    fr['o'-'l']++;
                else if(c == 'u')
                    fr['u'-'q']++;
                else if (c == 'A')
                    fr[0]++;
                else if(c == 'E')
                    fr['E'-'D']++;
                else if(c == 'I')
                    fr['I'-'G']++;
                else if(c == 'O')
                    fr['O'-'L']++;
                else if(c == 'U')
                    fr['U'-'Q']++;
            }
            int max=-1;
            for(int i=0;i<5;i++)
                if(max<fr[i])
                    max=fr[i];
            System.out.print("Vocala/Vocalele cel mai des intalnite din fisier sunt : ");
            for(int i=0;i<5;i++)
            {
                if(max==fr[i])
                {
                    char litera=' ';
                    if(i==0)
                        litera='A';
                    else if(i==1)
                        litera='E';
                    else if(i==2)
                        litera='I';
                    else if(i==3)
                        litera='O';
                    else if(i==4)
                        litera='U';
                    System.out.print(litera + " ");
                }

            }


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

