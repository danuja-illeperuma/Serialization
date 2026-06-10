package childserialization;

import java.io.*;

public class Uemployee extends Employee implements Serializable {
    @Serial
    private static final long serialVersionUID = 1L;

    int uniId;



    Uemployee(String firstName, String lastName, double salary, int uniId) {

        super(firstName, lastName, salary);
        this.uniId = uniId;

    }

    public int getUniId() {
        return uniId;
    }

    public void setUniId(int uniId) {
        this.uniId = uniId;
    }

    @Serial
    private void writeObject(ObjectOutputStream out) throws IOException {
        out.defaultWriteObject();
        out.writeObject(getFirstName());
        out.writeObject(getLastName());
        out.writeDouble(getSalary());
        out.writeInt(getUniId());

    }

    @Serial
    private void readObject(ObjectInputStream in) throws IOException, ClassNotFoundException {
        in.defaultReadObject();
        setFirstName((String) in.readObject());
        setLastName((String) in.readObject());
        setSalary(in.readDouble());
        setUniId(in.readInt());

    }

    @Override
    public String toString() {
        return "firstName: " + getFirstName() + ", lastName: " + getLastName() + ", salary: " + getSalary() + ", uniId: " + getUniId();
    }
}
