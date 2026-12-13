import java.util.*;

class Student
{
    String USN, Name, Branch;
    double CGPA;

    Student(String u, String n, String b, double c)
    {
        USN = u;
        Name = n;
        Branch = b;
        CGPA = c;
    }

    public String toString()
    {
        return USN + " " + Name + " " + Branch + " " + CGPA;
    }
}

class CollegePlacement
{
    public static void main(String args[])
    {
        ArrayList<Student> list = new ArrayList<>();
        HashMap<String, Student> map = new HashMap<>();
        Scanner sc = new Scanner(System.in);

        int ch;
        String usn;

        do
        {
            System.out.println("\n1. Register Student");
            System.out.println("2. Search by USN");
            System.out.println("3. Remove Student");
            System.out.println("4. Display All Students");
            System.out.println("5. Exit");

            System.out.print("Enter choice: ");
            ch = sc.nextInt();
            sc.nextLine();

            switch(ch)
            {
                case 1:
                    System.out.print("Enter USN: ");
                    usn = sc.nextLine();

                    if(map.containsKey(usn))
                    {
                        System.out.println("Student already registered.");
                        break;
                    }

                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Branch: ");
                    String branch = sc.nextLine();

                    System.out.print("Enter CGPA: ");
                    double cgpa = sc.nextDouble();

                    Student s = new Student(usn, name, branch, cgpa);
                    list.add(s);
                    map.put(usn, s);

                    System.out.println("Student registered successfully.");
                    break;

                case 2:
                    System.out.print("Enter USN: ");
                    usn = sc.nextLine();

                    if(map.containsKey(usn))
                        System.out.println(map.get(usn));
                    else
                        System.out.println("Student not found.");
                    break;

                case 3:
                    System.out.print("Enter USN: ");
                    usn = sc.nextLine();

                    Student temp = map.remove(usn);

                    if(temp != null)
                    {
                        list.remove(temp);
                        System.out.println("Student removed successfully.");
                    }
                    else
                        System.out.println("Student not found.");
                    break;

                case 4:
                    Iterator<Student> it = list.iterator();

                    while(it.hasNext())
                        System.out.println(it.next());

                    break;

                case 5:
                    System.out.println("Exiting...");
                    break;

                default:
                    System.out.println("Invalid choice.");
            }

        } while(ch != 5);

        sc.close();
         System.out.println("MOHAMMED_NABEEL_1WN25CS138");
    }
}
