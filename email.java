import java.util.Scanner;

class email {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        System.out.print("enter your first name: ");
        String firstname = scan.nextLine().replace(" ", "");

        System.out.print("enter your last name: ");
        String lastname = scan.nextLine().replace(" ", "");
        String department = null;

        System.out.print("enter your department [Sales/Development/Accounting]: ");
        while (true) {
            try {
                System.out.print("enter your department [Sales/Development/Accounting]: ");
                department = scan.nextLine().replace(" ", "");;
                if (department.equalsIgnoreCase("Sales")) {
                    department = "sales";
                } else if (department.equalsIgnoreCase("Development")) {
                    department = "development";
                } else if (department.equalsIgnoreCase("Accounting")) {
                    department = "accounting";
                } else {
                    throw new InvalidinputException("Invalid department. Try again.");
                }
                break; // valid → exit loop

            } catch (InvalidinputException e) {
                System.out.println(e.getMessage());
            }
        }

        email_acc acc = new email_acc(firstname,lastname,department);
        System.out.println(acc.getmail());

        scan.close();

      
    }
}