import java.io.*;
import java.util.*;

class Packer
{
    public static void main(String A[]) throws Exception
    {
        int iRet = 0;
        int i = 0, j = 0;
        byte Buffer[] = new byte[1024];
        byte bHeader[] = new byte[100];
        byte key = 0x11;
        String header = null;

        Scanner sobj = new Scanner(System.in);

        System.out.println("Enter the name of folder: ");
        String FolderName = sobj.nextLine();

        System.out.println("Enter the name of packed file: ");
        String PackName = sobj.nextLine();

        File fobj = new File(FolderName);
        
        if ((fobj.exists()) && (fobj.isDirectory())) 
        {
            File Packobj = new File(PackName);
            
            Packobj.createNewFile();

            FileOutputStream foobj = new FileOutputStream(Packobj);

            FileInputStream fiobj = null;

            File fArr[] = fobj.listFiles();

            System.out.println("Number of files in the folder:"+fArr.length);

            for(i = 0; i<fArr.length; i++)
            {
                fiobj = new FileInputStream(fArr[i]);

                if(fArr[i].getName().endsWith(".txt"))
                {
                    // header formation
                    header = fArr[i].getName()+" "+fArr[i].length();

                    for(j=header.length(); j<100; j++)
                    {
                        header = header + " ";
                    }

                    bHeader = header.getBytes();

                    // write header into packed file
                    foobj.write(bHeader,0,100);

                    // Read the data from input files from folder
                    while ((iRet = fiobj.read(Buffer)) != -1) 
                    {
                        // Encryption logic
                        for (j = 0; j < iRet; j++)
                        {
                            Buffer[j] = (byte)(Buffer[j] ^ key);
                        }
                        // write data of files into packed file
                        foobj.write(Buffer, 0, iRet);
                    }
                }

                fiobj.close();
            }
            foobj.close();

            System.out.println("Successfully packed files into an archive!!");
        }
        else
        {
            System.out.println("There is no such folder");
        }

        sobj.close();

    }
}