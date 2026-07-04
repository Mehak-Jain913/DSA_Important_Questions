//Write a program to demonstrate File Handling using FileWriter class in Java.
// import java.io.File; this import is not necessary for FileWriter class operations 

import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

//A FileWriter is a wrapper class , if the file is not present it creates a new file

class Student {
    private String name;
    private int age;
    public Student(String name, int age){
        this.name=name;
        this.age=age;
    }

    public String getName(){
        return name;
    }

    public int getAge(){
        return age;
    }
}
public class FileHandling {
    public static void main(String[] args) {
        System.out.println("File handling operations can be performed here.");
        Scanner sc = new Scanner(System.in);
        String name= sc.next();
        int age= sc.nextInt();
        Student student = new Student (name, age);
        try {
            FileWriter writer =new FileWriter("filehandle.txt" , true);
            writer.write("A Name: "+ student.getName() + " Age: " + student.getAge());
            writer.close();
            System.out.println("Successfully written to the file.");
        }catch (IOException e){
            System.out.println("An error occured.");
            e.printStackTrace();
        }
        sc.close();
    }
}

// A IOException is thrown when there is any failure during reading, writing operations.
// A ArrayIndexOutOfBoundsException is thrown to indicate that an array has been accessed with an illegal index.
// A NullPointerException is thrown when an application attempts to use null in a case where an object is required.
// A FileNotFoundException is thrown when an attempt to open the file denoted by a specified pathname has failed.
// A ClassNotFoundException is thrown when an application tries to load a class through its string name but no definition for the class with the specified name could be found.
//printStackTrace(); method is used to print the exception details.     

//Wrapper classes are used to convert primitive data types into objects.
//  FileWriter writer =new FileWriter("filehandle.txt");