import java.io.*;
import java.util.Scanner;

public class FileStatistics {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the file name (example: test.txt):");
        String fileName = sc.nextLine();

        int characters = 0;
        int words = 0;
        int lines = 0;

        try {
            FileReader fr = new FileReader(fileName);
            BufferedReader br = new BufferedReader(fr);

            String line;

            while ((line = br.readLine()) != null) {
                lines++;

                characters += line.length();

                // count words
                String[] wordArray = line.trim().split("\\s+");
                if (line.trim().length() > 0) {
                    words += wordArray.length;
                }
            }

            br.close();
            fr.close();

            System.out.println("\nNo. of Characters - " + characters);
            System.out.println("No. of Lines - " + lines);
            System.out.println("No. of Words - " + words);

        } catch (IOException e) {
            System.out.println("File not found or error occurred.");
        }

        sc.close();
    }
}
