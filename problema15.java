import java.io.*;
class problema15{
    public void rezolva(String fisier)
    {
        int c;
        FileReader f;
        try {
            f = new FileReader(fisier);
            String cuvant="";
            String[] v;
            int n=0;
            v=new String[100];
            while ((c = f.read()) != -1) {
                if ((c >= 'a' && c <= 'z') ||(c >= 'A' && c <= 'Z'))
                {
                    cuvant=cuvant + (char)c;
                }
                else
                {
                    if(cuvant.length()>0)
                        v[n++]=cuvant;
                    cuvant="";
                }
            }
            v[n++]=cuvant;
            System.out.print("Vectorul este : ");
            for(int i=0;i<n;i++)
            {
                System.out.print(v[i] + " ");
            }
            String cuv_lungime_maxima="";
            int lg_max=0;
            for(int i=0;i<n;i++)
            {
                if(v[i].length()>lg_max)
                {
                    lg_max=v[i].length();
                    cuv_lungime_maxima=v[i];
                }
            }
            int[] fr;
            fr=new int[27];
            for(int i=0;i<n;i++)
            {
                int poz=0;
                while(v[i].length()>poz)
                {
                    char p=v[i].charAt(poz);
                    if(p>='A'&& p<='Z')
                        fr[p-'A']++;
                    if(p>='a'&& p<='z')
                        fr[p-'a']++;
                    poz++;
                }
            }
            int max=-1;
            for(int i=0;i<26;i++)
                if(max<fr[i])
                    max=fr[i];
            System.out.print("\nVectorul de frecvente este: ");
            for(int i=0;i<26;i++)
                System.out.print(fr[i] + " ");
            System.out.print("\nLitera sau literele care apar cel mai des sunt : ");
            for(int i=0;i<27;i++)
                if(max==fr[i])
                {
                    int litera = fr[i] + 'A' - 1;
                    char lit=(char)litera;
                    System.out.print(lit + " ");
                }
            System.out.println("\nCuvantul cel mai lung din sir este : " + cuv_lungime_maxima);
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
