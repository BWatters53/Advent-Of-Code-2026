import java.lang.Character;
import java.lang.Integer;
import java.util.Set;
import java.util.HashSet;
import java.util.Scanner;
import java.io.File;
import java.io.FileNotFoundException;

class Task_5_1{
    
    public static void main(String[] args){
        // Variable Init //
        Microwave microwave = new Microwave();
        int result = microwave.simulateThreeCommands();

        System.out.println("Number Of Possiblilities With Three Commands: "+result);
    }

}

class Microwave{
    private Command[] COMMANDS = new Command[6];

    private String[] AVAILABLECOMMANDS;

    private int availableCommandLength = 0;

    private Set<String> valuesFound = new HashSet<>();

    public Microwave(){
        // Define Command "Types" //
        COMMANDS[0] = new Command("[A]", 0, 1);
        COMMANDS[1] = new Command("[*A]", 1, 1);
        COMMANDS[2] = new Command("[/A]", 2, 1);
        COMMANDS[3] = new Command("[A->B]", 3, 2);
        COMMANDS[4] = new Command("[oct]", 4, 0);
        COMMANDS[5] = new Command("[bksp]", 5, 0);

        // Get The Commands We Have Available //
        String[] data = readFile("5.txt");
        System.out.println(data[0]);
        String currentCommand = "";
        String commandList = data[0];
        for (int character = 0; character < data[0].length(); character++){
            char c = commandList.charAt(character);
            if (c == '['){
                currentCommand = "[";
            } else {
                currentCommand += c;

            } 
            if (c == ']'){
                availableCommandLength++;
            }
        }
    }

    public int simulateThreeCommands(){
        int total = 0;

        for (int i=0; i<6; i++){
            for (int j=0; j<6; j++){
                for (int k=0; k<6; k++){
                    int[] commands = {i,j,k};
                    runCommands(commands);
                }
            }
        }
        
        for (String element : valuesFound){
            //System.out.println(element);
            total += Integer.parseInt(element);
        }

        return total;
    }

    public void runCommands(int[] commands){
        String currentReading = "0";

        for (int i=0; i < Math.pow(10,COMMANDS[commands[0]].getNumParams()); i++){
            //System.out.println(commands[0] + "," + i);
            for (int j=0; j < Math.pow(10,COMMANDS[commands[1]].getNumParams()); j++){
                //System.out.println(commands[1] + "," + j);
                for (int k=0; k < Math.pow(10,COMMANDS[commands[2]].getNumParams()); k++){
                    //System.out.println(commands[2] + "," + k);
                    currentReading = findOutput(i, commands[0], "0");
                    currentReading = findOutput(j, commands[1], currentReading);
                    currentReading = findOutput(k, commands[2], currentReading);
                    valuesFound.add(currentReading);
                }
            }
        }
    }

    public String findOutput(int n, int commandNum, String currentReading){
        int num1 = n%10;
        int num2 = (int) n/10;
        String outputReading = switch (commandNum){
                    case 0 -> appendValue(currentReading, num1);
                    case 1 -> multiplyBy(currentReading, num1);
                    case 2 -> divideBy(currentReading, num1);
                    case 3 -> replaceInstances(currentReading, num1, num2);
                    case 4 -> convertToOctal(currentReading);
                    case 5 -> backspace(currentReading);
                    default -> "error";
                };
        return outputReading;
    }

    public String appendValue(String currentValue, int value){
        String returnValue = "";
        if (currentValue.equals("0")){
            returnValue = Integer.toString(value);
        }
        else {
            returnValue = currentValue + value;
        }

        return returnValue;
    }

    public String multiplyBy(String currentValue, int value){
        String returnValue = "";
        int multipliedValue = Integer.parseInt(currentValue) * value;

        returnValue += multipliedValue;

        return returnValue;
    }

    public String divideBy(String currentValue, int value){
        String returnValue = "";
        if (value == 0){
            value = 1; // Ignore Division By Zero
        }

        int dividedValue = (int) (Integer.parseInt(currentValue) / value);

        returnValue += dividedValue;

        return returnValue;
    }
    
    public String replaceInstances(String currentValue, int num1, int num2){
        String returnValue = currentValue;
        char char1 = (char) num1;
        char char2 = (char) num2;

        for (int i=0; i<currentValue.length(); i++){
            if (currentValue.charAt(i) == char1){
                returnValue = returnValue.substring(0,i) + char2 + returnValue.substring(i+1,returnValue.length()); 
            }
        }
        
        return returnValue;
    }
    
    public String convertToOctal(String currentValue){
        String returnValue = "";

        int currentValueInt = Integer.parseInt(currentValue);
        returnValue = Integer.toOctalString(currentValueInt);

        return returnValue;
    }
    
    public String backspace(String currentValue){
        String returnValue = "";

        if (currentValue.length() == 1){
            returnValue = "0";
        }
        else {
            returnValue = currentValue.substring(0,currentValue.length()-1);
        }

        return returnValue;
    }

    public String[] readFile(String path){
        File myFile = new File(path);
        String[] data = new String[(int) myFile.length()];

        try{
            Scanner scanner = new Scanner(myFile);
            int i = 0;
            while (scanner.hasNextLine()){
                String item = scanner.nextLine();
                data[i] = item;
                i++;
            }

            scanner.close();
            return data;
        } catch (FileNotFoundException e){
            System.err.println("The File, "+path+" was not found.");
            String[] errorReturn = {"error"};
            return errorReturn;
        }
    }
}

class Command{

    private String commandString;
    private int commandID;
    private int numParams;

    public Command(String command, int id, int numParams){
        this.commandString = command;
        this.commandID = id;
        this.numParams = numParams;
    }

    public String String(){
        return this.commandString;
    }

    public int getID(){
        return this.commandID;
    }

    public int getNumParams(){
        return this.numParams;
    }

    public boolean equals(Command otherCommand){
        if (this.commandString.length() != otherCommand.String().length()){
            return false;
        }
        else{
            for (int i=0; i<otherCommand.String().length(); i++){
                char commandChar = this.commandString.charAt(i);
                char checkChar = otherCommand.String().charAt(i);

                if ( ((commandChar == 'A') || (commandChar == 'B')) && Character.isDigit(checkChar) ){
                    continue;
                } else if (commandChar == checkChar){
                    continue;
                } else {
                    return false;
                }
            }
            return true;
        }
    }

    public int[] extractOperands(){
        // Variable Init //
        int[] operands = {0,0};
        int topPointer = 0;

        for (int i=0; i < this.commandString.length(); i++){
            char currentChar = this.commandString.charAt(i);
            if (Character.isDigit(currentChar)){
                operands[topPointer] = Integer.parseInt(String.valueOf(currentChar));
                topPointer++;
            }
        }
        return operands;
    }
}