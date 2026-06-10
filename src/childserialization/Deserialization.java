package childserialization;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.ObjectInputStream;

public class Deserialization {

    public void deserializable(){
        FileInputStream fis = null;
        try {
            fis = new FileInputStream("D:\\3.1 end exam java practicals\\Serialization\\employee.ser");
            ObjectInputStream ois = new ObjectInputStream(fis);
            Uemployee uemployee = (Uemployee) ois.readObject();
            System.out.println(uemployee);
            ois.close();
            fis.close();
        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        } catch (IOException e) {
            throw new RuntimeException(e);
        } catch (ClassNotFoundException e) {
            throw new RuntimeException(e);
        }


    }
}
