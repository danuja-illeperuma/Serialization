package childserialization;

public class rundemo {

    static void main() {
        Uemployee uemployee = new Uemployee("danuja","illeperuma",800000,1421);
        Serialization serialization = new Serialization();
        serialization.myserializable(uemployee);
        Deserialization deserialization = new Deserialization();
        deserialization.deserializable();
    }
}
