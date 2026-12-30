import java.util.Scanner;
import java.lang.Character;
import java.lang.Integer;

class Microwave{
    public static void main(String[] args){
        // Variable Init //
        String currentReading = "0";
        int counter = 0;
        String buttonPressed = "";
        int[] command;
        Scanner scanner = new Scanner(System.in);

        do{
            System.out.print("Microwave Reading: ["+currentReading+"]\nPress A Button: ");
            buttonPressed = scanner.next();
            command = parseString(buttonPressed);

            if (command[0] == 0){
                System.out.println("Please Press A Valid Button");
            } else {
                //System.out.println(command[1]);
                currentReading = switch (command[1]){
                    case 0 -> appendValue(currentReading, command[2]);
                    case 1 -> multiplyBy(currentReading, command[2]);
                    case 2 -> divideBy(currentReading, command[2]);
                    case 3 -> replaceInstances(currentReading, command[2], command[3]);
                    case 4 -> convertToOctal(currentReading);
                    case 5 -> backspace(currentReading);
                    default -> "error";
                };
                counter++;
            }
        } while (counter < 3);
        System.out.println("Microwave Reading: ["+currentReading+"]");

        scanner.close();
    }

    public static int[] parseString(String buttonString){
        // Variable Init //
        Command[] commands = new Command[6];
        commands[0] = new Command("[A]", 0);
        commands[1] = new Command("[*A]", 1);
        commands[2] = new Command("[/A]", 2);
        commands[3] = new Command("[A->B]", 3);
        commands[4] = new Command("[oct]", 4);
        commands[5] = new Command("[bksp]", 5);

        Command buttonCommand = new Command(buttonString, -1);

        int[] operands;
        int[] command = {0,0,0,0}; // {Valid?, ID, num1, num2}

        for (Command c : commands){
            if (c.equals(buttonCommand)){
                operands = buttonCommand.extractOperands();
                command[0] = 1;
                command[1] = c.getID();
                command[2] = operands[0];
                command[3] = operands[1];
            }
        }
        return command;
    }

    public static String appendValue(String currentValue, int value){
        String returnValue = "";
        //System.out.println("current: "+currentValue+ "    value: "+value);

        if (currentValue.equals("0")){
            returnValue = Integer.toString(value);
            //System.out.println(1+" "+returnValue);
        }
        else {
            returnValue = currentValue + value;
            //System.out.println(2);
        }

        return returnValue;
    }

    public static String multiplyBy(String currentValue, int value){
        String returnValue = "";
        int multipliedValue = Integer.parseInt(currentValue) * value;

        returnValue += multipliedValue;

        return returnValue;
    }

    public static String divideBy(String currentValue, int value){
        String returnValue = "";
        int dividedValue = (int) (Integer.parseInt(currentValue) / value);

        returnValue += dividedValue;

        return returnValue;
    }
    
    public static String replaceInstances(String currentValue, int num1, int num2){
        String returnValue = currentValue;
        char char1 = Character.forDigit(num1, 10);
        char char2 = Character.forDigit(num2, 10);


        for (int i=0; i<currentValue.length(); i++){
            if (currentValue.charAt(i) == char1){
                returnValue = returnValue.substring(0,i) + char2 + returnValue.substring(i+1,returnValue.length()); 
            }
        }
        
        return returnValue;
    }
    
    public static String convertToOctal(String currentValue){
        String returnValue = "";

        int currentValueInt = Integer.parseInt(currentValue);
        returnValue = Integer.toOctalString(currentValueInt);

        return returnValue;
    }
    
    public static String backspace(String currentValue){
        String returnValue = "";

        if (currentValue.length() == 1){
            returnValue = "0";
        }
        else {
            returnValue = currentValue.substring(0,currentValue.length()-1);
        }

        return returnValue;
    }

}

class Command{

    private String commandString;
    private int commandID;

    public Command(String command, int id){
        this.commandString = command;
        this.commandID = id;
    }

    public String String(){
        return this.commandString;
    }

    public int getID(){
        return this.commandID;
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
                //System.out.println("hmm:" + currentChar);
                topPointer++;
            }
        }
        //System.out.println("hmmmmmm" + operands[0] + " " + operands[1]);
        return operands;
    }
}