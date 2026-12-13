import java.util.*;

class BusRoute1
{
    public static void main(String args[])
    {
        LinkedList<String> stops = new LinkedList<>();
        Scanner sc = new Scanner(System.in);
        int ch, pos;
        String name;

        do
        {
            System.out.println("\n1. Add at Beginning");
            System.out.println("2. Add at End");
            System.out.println("3. Add at Specific Position");
            System.out.println("4. Remove by Name");
            System.out.println("5. Remove by Position");
            System.out.println("6. Search Bus Stop");
            System.out.println("7. Display Bus Stops");
            System.out.println("8. Exit");

            System.out.print("Enter choice: ");
            ch = sc.nextInt();
            sc.nextLine();

            switch(ch)
            {
                case 1:
                    System.out.print("Enter stop name: ");
                    name = sc.nextLine();
                    stops.addFirst(name);
                    System.out.println("Stop added successfully.");
                    break;

                case 2:
                    System.out.print("Enter stop name: ");
                    name = sc.nextLine();
                    stops.addLast(name);
                    System.out.println("Stop added successfully.");
                    break;

                case 3:
                    System.out.print("Enter stop name: ");
                    name = sc.nextLine();
                    System.out.print("Enter position: ");
                    pos = sc.nextInt();

                    if(pos >= 1 && pos <= stops.size()+1)
                    {
                        stops.add(pos-1, name);
                        System.out.println("Stop added successfully.");
                    }
                    else
                        System.out.println("Invalid position.");
                    break;

                case 4:
                    System.out.print("Enter stop name: ");
                    name = sc.nextLine();

                    if(stops.remove(name))
                        System.out.println("Stop removed successfully.");
                    else
                        System.out.println("Stop not found.");
                    break;

                case 5:
                    System.out.print("Enter position: ");
                    pos = sc.nextInt();

                    if(pos >= 1 && pos <= stops.size())
                    {
                        stops.remove(pos-1);
                        System.out.println("Stop removed successfully.");
                    }
                    else
                        System.out.println("Invalid position.");
                    break;

                case 6:
                    System.out.print("Enter stop name: ");
                    name = sc.nextLine();

                    if(stops.contains(name))
                        System.out.println("Stop found.");
                    else
                        System.out.println("Stop not found.");
                    break;

                case 7:
                    System.out.println("Bus Route: " + stops);
                    break;

                case 8:
                    System.out.println("Exiting...");
                    break;

                default:
                    System.out.println("Invalid choice.");
            }

        } while(ch != 8);

        sc.close();
         System.out.println("MOHAMMED_NABEEL_1WN25CS138");
    }
}
