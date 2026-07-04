public class Command_Line_Argument {
    public static void main(String[] args){
        if(args.length > 0){
            System.out.println("First argument: "+args[0] );
        }else{
            System.out.println("No arguments provided.");
        }
    }
}

//A Command Line Argument is a parameter that is passed to a program when it is executed from the command line interface (CLI). These arguments allow users to provide input values or options to the program at runtime, enabling dynamic behavior based on the provided inputs. Command line arguments are typically accessed within the program through an array of strings, where each element corresponds to an argument passed during execution.
//For example, in Java, the main method can accept command line arguments through the 'args' parameter, which is an array of strings. Each argument can be accessed using its index in the array.