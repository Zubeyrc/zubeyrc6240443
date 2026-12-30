
import java.util.Scanner;

public class BinarySearch {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        int[] ports = {
                21, 22, 25, 53, 80, 110, 143, 443, 3306
        };

        System.out.print("Enter port number: ");
        int search = input.nextInt();

        int first = 0;
        int last = ports.length - 1;

        boolean found = false;

        while (first <= last) {

            int middle = (first + last) / 2;

            if (ports[middle] == search) {

                System.out.println("Port found!");
                System.out.println("Port Number: " + search);
                System.out.println("Position: " + (middle + 1));

                found = true;
                break;

            } else if (ports[middle] < search) {

                first = middle + 1;

            } else {

                last = middle - 1;
            }
        }

        if (found == false) {
            System.out.println("Port not found");
        }

        input.close();
    }
}
