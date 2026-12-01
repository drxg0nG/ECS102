import java.io.*;
import java.util.*;

public class ReadFile {
    String[] students;
    int[] days;
    public ReadFile(String fname, String[] students, int[] days) throws FileNotFoundException {
        File f = new File(fname);
        Scanner input = new Scanner(f);
        int i=0;
        while(input.hasNextLine()) {
            String line = input.nextLine();
            int space = line.indexOf(" ");
            students[i] = line.substring(0, space);
            days[i] = Integer.parseInt(line.substring(space+1));
            i++;
        }
        input.close();
    }

    public static void main(String[] args) {
        try{
            ReadFile r = new ReadFile("names.txt");
        } catch (FileNotFoundException e) {

        }
    }
}
