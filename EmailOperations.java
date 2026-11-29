
import java.util.Scanner;

public class EmailOperations
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter student email address: ");
        String email = sc.nextLine();

        // 1. Find length
        System.out.println("Length: " + email.length());

        // 2. Extract username
        int at = email.indexOf('@');

        if(at == -1)
        {
            System.out.println("Invalid Email Address!");
        }
        else
        {
            String username = email.substring(0, at);
            System.out.println("Username: " + username);

            // 3. Extract domain
            String domain = email.substring(at + 1);
            System.out.println("Domain: " + domain);

            if(domain.equalsIgnoreCase("bmsce.ac.in"))
                System.out.println("Valid BMSCE Email");
            else
                System.out.println("Not a BMSCE Email");
        }

        // 4. Convert to lowercase
        String lower = email.toLowerCase();
        System.out.println("Lowercase Email: " + lower);

        // 5. Check starting prefix
        System.out.print("Enter registration number prefix: ");
        String prefix = sc.nextLine();

        if(email.startsWith(prefix))
            System.out.println("Email starts with the given prefix");
        else
            System.out.println("Email does not start with the given prefix");

        // 6. Check ending domain
        if(email.toLowerCase().endsWith("bmsce.ac.in"))
            System.out.println("Email ends with valid domain");
        else
            System.out.println("Email does not end with valid domain");

        // 7. Replace domain
        String updated = email.replace("bmsce.ac.in",
                                       "cse.bmsce.ac.in");

        System.out.println("Updated Email: " + updated);

        // 8. Check whether email contains a sequence
        System.out.print("Enter character or sequence to search: ");
        String search = sc.nextLine();

        if(email.contains(search))
            System.out.println("Email contains " + search);
        else
            System.out.println("Email does not contain " + search);

        // 9. Remove leading and trailing spaces
        String trimmed = email.trim();
        System.out.println("Trimmed Email: " + trimmed);

        // 10. Compare two email addresses
        System.out.print("Enter another email address: ");
        String email2 = sc.nextLine();

        if(trimmed.equalsIgnoreCase(email2.trim()))
            System.out.println("Both email addresses are identical");
        else
            System.out.println("Email addresses are different");

        sc.close();
    }
}
