import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

public class IOExceptionTest {
    public static void main(String[] args) {
        // you cannot write directly because this is a 'checked exception'.
        // compiler will catch it
        // # FileReader fileReader = new FileReader("file.txt");
        try{
            FileReader fileReader = new FileReader("file.txt");
        }catch(IOException e){
            System.out.println("Reasons Occurring IOException\n" +
                    "Some common reasons why IOException takes place are:\n" +

                    "File not found.\n" +
                    "False user input.\n" +
                    "Bad URL for downloading files.\n" +
                    "File permission causes.\n" +
                    "Input/Output device issues.");
        }finally{
            System.out.println("This part of the block always gets printed no matter what!");
        }
    }

    // THROWS
//    public static void main(String[] args) throws FileNotFoundException {
//        FileReader fileReader = new FileReader("file.txt");
//    }
}
