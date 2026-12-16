// Import Libraries //
import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

class Task_4_1{

    public static void main(String[] args){
        //System.out.print("Hello World");
        File myFile = new File("4.txt");
        int totalInstructions = 0;

        try{
            Scanner scanner = new Scanner(myFile);
            while (scanner.hasNextLine()){
                String data = scanner.nextLine();
                totalInstructions += calculateMinInstructionSize(data);
            }
            scanner.close();
            System.out.println("The Minimum Number Of Instructions To Reprint All Barcodes Is: "+totalInstructions);
        }
        catch (FileNotFoundException e){
            System.out.println("This File could not be found.");
        }
    }

    private static int calculateMinInstructionSize(String data){
        System.out.println(data);
        return 0;
    }
}