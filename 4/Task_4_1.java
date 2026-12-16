// Import Libraries //
import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

class Task_4_1{

    public static void main(String[] args){
        //File myFile = new File("4.txt");
        int totalInstructions = 0;
        //System.out.println(calculateMinInstructionSize("oryoryory"));
        Pattern p1 = new Pattern("ben");
        Pattern p2 = new Pattern("benn");

        System.out.println(p1.equals(p2));
        /*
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
        }*/
    }

    private static int calculateMinInstructionSize(String data){
        // Variable Init //
        int dataLength = data.length();
        int minInstructionSize = dataLength; // If No Pattern, Then This Is True
        int patternLength = 1;
        boolean foundFlag = false;

        while (!foundFlag){
            String patternCode = data.substring(0,patternLength);
            String nextPattern = data.substring(patternLength,patternLength*2);
            int lower = patternLength; // The value at the start of the next pattern
            //System.out.println(patternCode + " " + nextPattern);
            while ( (patternCode.equals(nextPattern)) && (lower < dataLength) ){
                System.out.println(patternCode + " " + patternLength);

                lower += patternLength;
                if (lower >= dataLength){
                    foundFlag = true;
                }
                else{
                    nextPattern = data.substring(lower, lower+patternLength);
                }
            }

            if (!foundFlag){
                patternLength++;
            }

        }
        return minInstructionSize;
    }
}

class Pattern{

    private String data;
    private int length;

    public Pattern(String data){
        this.data = data;
        this.length = data.length();
    }

    public boolean equals(Pattern otherPattern){
        // Pad Patterns To Be The Same Length //
        while (this.length > otherPattern.length()){
            otherPattern.pad();
        }

        while (this.length < otherPattern.length()){
            this.pad();
        }

        // Compare Each Character In Turn //
        for (int i = 0; i < this.length; i++){
            if ( !( (this.data.charAt(i) == otherPattern.data().charAt(i)) || (this.data.charAt(i) == '?' || otherPattern.data().charAt(i) == '?') ) ){
                return false;
            }
        }

        return true;
        
    }

    public void pad(){
        this.data = this.data + "?";
        this.length++;
    }

    public String data(){
        return this.data;
    }

    public int length(){
        return this.length;
    }
}