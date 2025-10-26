public class ContactTest {
    public static void main(String[] args) {
        Contact c1 = new Contact("Rahim", "C001", 20, "01712345678", 'M');
        Contact c2 = new Contact("Sadia", "C002", 21, "01812345678", 'F');

        c1.showDetails();
        c1.showOperator();

        c2.showDetails();
        c2.showOperator();
    }
}
class Contact {
    String personName;
    String personId;
    int age;
    String mobileNumber;
    char gender;

    Contact() {}

    Contact(String name, String id, int a, String number, char g) {
        personName = name;
        personId = id;
        age = a;
        mobileNumber = number;
        gender = g;
    }

    void showDetails() {
        System.out.println("Name: " + personName);
        System.out.println("ID: " + personId);
        System.out.println("Age: " + age);
        System.out.println("Mobile: " + mobileNumber);
        System.out.println("Gender: " + gender);
        System.out.println();
    }

    void showOperator() {
        if (mobileNumber.startsWith("017"))
            System.out.println("Operator: GP");
        else if (mobileNumber.startsWith("018"))
            System.out.println("Operator: Robi");
        else
            System.out.println("Operator: Unknown");
    }
}