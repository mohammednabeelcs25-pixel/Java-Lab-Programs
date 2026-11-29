
import java.util.Scanner;

class SeatAlreadyBookedException extends Exception
{
    SeatAlreadyBookedException(String msg)
    {
        super(msg);
    }
}

class Reservation
{
    boolean seats[] = new boolean[6];

    void reserveSeat(int seatNumber)
        throws SeatAlreadyBookedException
    {
        if(seatNumber < 1 || seatNumber > 5)
        {
            throw new IllegalArgumentException("Invalid seat number!");
        }

        if(seats[seatNumber])
        {
            throw new SeatAlreadyBookedException("Seat already booked!");
        }

        seats[seatNumber] = true;

        System.out.println("Seat reserved successfully!");
    }
}

public class RailwayReservation
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        Reservation r = new Reservation();

        try
        {
            for(int i = 1; i <= 2; i++)
            {
                System.out.print("Enter seat number (1-5): ");

                int seat = sc.nextInt();

                r.reserveSeat(seat);
            }
        }

        catch(SeatAlreadyBookedException e)
        {
            System.out.println(e.getMessage());
        }

        catch(IllegalArgumentException e)
        {
            System.out.println(e.getMessage());
        }

        catch(java.util.InputMismatchException e)
        {
            System.out.println("Enter a valid integer!");
        }

        finally
        {
            System.out.println("Transaction completed.");
            sc.close();
        }
    }
}
