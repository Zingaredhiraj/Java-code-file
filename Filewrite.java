import java.io.File;
import java.io.IOException;
public class Filewrite {

    public static void main(String[] args) {
        try{
            File obj = new File("C:\\Users\\Student\\Downloads\\sample.docs");
            if(obj.createNewFile())
            {
                System.out.println("File Is created :" + obj.getName() );

                obj.write("Name Dhiraj Santosh Zingare \n ");
            }else
            {
                System.out.println("File Is allready Existed !");
            }

        }
        catch(IOException e){
            System.out.println("Error Is Occured ");
            e.printStackTrace();


        }
    }
    
}
