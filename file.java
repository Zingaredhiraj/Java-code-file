import java.util.*;
import java.io.File;

public class file 
{
    public static void main(String[] args) {
        File obj = new File("C:\\Users\\Student\\Downloads\\227_Atharva Vilas Aradhye_Doubly linked List.pdf");
        if(obj.delete())
        {
            System.out.println("File Is Deleted " + obj.getName());

        } 
        else
        {
            System.out.println("Failed File is not deleted / Not existed this file ");
        }
    }
}