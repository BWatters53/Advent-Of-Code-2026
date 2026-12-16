// Import Libraries //
import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

class Task_4_1{

    public static void main(String[] args){
        //File myFile = new File("4.txt");
        int totalInstructions = 0;
        System.out.println(calculateMinInstructionSize("???????"));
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
        Pattern patternCode;
        Pattern nextPattern;

        while (!foundFlag && (patternLength < dataLength) ){
            //System.out.println(patternLength);
            patternCode = new Pattern(data.substring(0,patternLength));
            if (patternLength * 2 < dataLength){
                nextPattern = new Pattern(data.substring(patternLength, patternLength*2));
            }
            else{
                nextPattern = new Pattern(data.substring(patternLength, dataLength));
            }
            int lower = patternLength; // The value at the start of the next pattern
            //System.out.println(patternCode + " " + nextPattern);

            while ( (patternCode.equals(nextPattern)) && (lower < dataLength) ){
                lower += patternLength;
                if (lower >= dataLength){
                    foundFlag = true;
                }
                else{
                    if (lower+patternLength < dataLength){
                        nextPattern.changePattern(data.substring(lower, lower+patternLength));
                    }
                    else{
                        nextPattern.changePattern(data.substring(lower, dataLength));
                    }
                }
            }

            if (!foundFlag){
                patternLength++;
            }
            else{
                //System.out.println(patternLength);
                minInstructionSize = patternLength;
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
        //System.out.println("    "+this.length+" "+otherPattern.length());
        //System.out.println("    "+this.data+" "+otherPattern.data());
        while (this.length > otherPattern.length()){
            otherPattern.pad();
            //System.out.println(1);
        }

        while (this.length < otherPattern.length()){
            this.pad();
            //System.out.println(2);
        }

        // Compare Each Character In Turn //
        for (int i = 0; i < this.length; i++){
            if ( !( (this.data.charAt(i) == otherPattern.data().charAt(i)) || (this.data.charAt(i) == '?' || otherPattern.data().charAt(i) == '?') ) ){
                return false;
            }
            if (this.data.charAt(i) == '?'){
                this.data = this.data.substring(0,i) + otherPattern.data().charAt(i) + this.data.substring(i+1,this.length);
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

    public void changePattern(String data){
        this.data = data;
        this.length = data.length();
    }
}