import java.util.ArrayList;
import java.util.Scanner;

public class ContactSearch {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ArrayList<String> names = new ArrayList<>();
        ArrayList<String> phoneNumbers = new ArrayList<>();

        names.add("Rahul");
        phoneNumbers.add("9876543210");

        names.add("Amit");
        phoneNumbers.add("9876501234");

        names.add("Priya");
        phoneNumbers.add("9876512345");

        names.add("Neha");
        phoneNumbers.add("9876523456");

        names.add("Raj");
        phoneNumbers.add("9876534567");

        System.out.print("Enter contact name to search: ");
        String searchName = sc.nextLine();

        boolean found = false;

        for (int i = 0; i < names.size(); i++) {

            if (names.get(i).contains(searchName)) {
                System.out.println("Contact Found!");
                System.out.println("Name: " + names.get(i));
                System.out.println("Phone: " + phoneNumbers.get(i));

                found = true;
            }
        }

        if (!found) {
            System.out.println("Contact Not Found.");
        }

        sc.close();
    }
}