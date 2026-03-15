import java.io.*;
import java.util.*;

/**
 * Grade Processing Program
 * @author Vincent Cavaliere
 */
public class Grades {

    public static void main(String[] args) throws IOException {

        String inFile = getInFile();
        String outFile = getOutFile();

        processFile(inFile, outFile);

        System.out.println("Grade processing completed");
        System.out.println("You can retrieve the output file at: " + outFile);
    }

    public static String getInFile() {

        Scanner keyboard = new Scanner(System.in);
        System.out.print("Enter the name of the input file (ie input.txt): ");
        return keyboard.nextLine();
    }

    public static String getOutFile() {

        Scanner keyboard = new Scanner(System.in);
        System.out.print("Enter the name of the output file (ie output.txt): ");
        return keyboard.nextLine();
    }

    public static void processFile(String inFile, String outFile) throws IOException {

        Scanner fileReader = new Scanner(new File(inFile));
        PrintWriter writer = new PrintWriter(outFile);

        int a=0,b=0,c=0,d=0,f=0;
        int high = Integer.MIN_VALUE;
        int low = Integer.MAX_VALUE;
        int total = 0;
        int count = 0;

        while(fileReader.hasNextInt()) {

            int score = fileReader.nextInt();

            if(score == -1)
                break;

            if(score >= 90) a++;
            else if(score >= 80) b++;
            else if(score >= 70) c++;
            else if(score >= 60) d++;
            else f++;

            if(score > high) high = score;
            if(score < low) low = score;

            total += score;
            count++;
        }

        double avg = (double)total / count;

        writer.println("Number of As: " + a);
        writer.println("Number of Bs: " + b);
        writer.println("Number of Cs: " + c);
        writer.println("Number of Ds: " + d);
        writer.println("Number of Fs: " + f);
        writer.println("The high score was: " + high);
        writer.println("The low score was: " + low);
        writer.println("The avg score is: " + avg);

        fileReader.close();
        writer.close();
    }
}
