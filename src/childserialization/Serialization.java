package childserialization;

import java.io.*;

public class Serialization {
    public void myserializable(Uemployee uemployee) {
        FileOutputStream fos = null;
        try {

            fos = new FileOutputStream("employee.ser");
            ObjectOutputStream oos = new ObjectOutputStream(fos);
            oos.writeObject(uemployee);
            oos.flush();
            oos.close();
            fos.close();


        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

    }


}
