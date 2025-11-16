//required classes to perform read,write,delete operations...
import java.io.*;
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        System.out.println("Program to perform read, write, and delete text file operations.");
        String filename = "writtentext.txt";

//Write operation begins here
        try{
            FileWriter filewriter = new FileWriter(filename);
            System.out.println("WRITE OPERATION");
            String shorttext = """
                    Hold fast to dreams
                    For if dreams die
                    Life is a broken-winged bird
                    That cannot fly.
                    Hold fast to dreams
                    For when dreams go
                    Life is a barren field
                    Frozen with snow.
                    """;
            filewriter.write(shorttext);
            System.out.println("Write operation successful...");
            filewriter.close();
        }
//        close the 1st FileWriter here or else  :
//        The text you wrote might not actually be saved.
//        The next operations (read/append) may fail or only show partial data.
//        The file stays in use, causing unexpected behavior.

//catch method to catch input/output exception if any
        catch (IOException e){
            System.out.println("Error has occurred...");
        }

//Read operation begins here...
        try{
            FileReader filereader = new FileReader(filename);
            Scanner reader = new Scanner(filereader);
            while(reader.hasNextLine()){
                String textcontent = reader.nextLine();
                System.out.println(textcontent);
            }
            System.out.println("Read operation succesful...");
            filereader.close();
        }
        catch (IOException e) {
            System.out.println("Error has occured...");
        }


//append method is used here with filewriter
//u can add more text in the desired file...
        try{
            FileWriter writer = new FileWriter(filename, true);
            Scanner sc = new Scanner(System.in);
            System.out.println("\nAPPEND OPERATION : ");
            System.out.println("\nEnter more content to the file : ");
            String moreText = sc.nextLine();
            writer.write(moreText);
            writer.close();
        }
        catch (IOException e){
            System.out.println("An error has occurred...");
        }

//for reading text after appending the file....
        try{
            FileReader filereader = new FileReader(filename);
            Scanner reader = new Scanner(filereader);
            while(reader.hasNextLine()){
                String textcontent = reader.nextLine();
                System.out.println(textcontent);
            }
            System.out.println("Append operation succesful..");
            System.out.println("Read operation succesful...");
            filereader.close();
        }
        catch (IOException e) {
            System.out.println(e);
        }

//DELETE OPERATION :
//text file is included in the path mentioned for easy demonstration
//of the delete() method
//with different output after two executions
        File file = new File("src/text_file_inside/writtentext.txt");
        System.out.println("\nDELETION OPERATION\n");
        try{
            if(file.delete()){
                System.out.println("The file has been deleted...");
            }
            else{
                System.out.println("File not found");
            }
        }
        catch (Exception e){
            e.printStackTrace();
        }
    }
}