package exception_prac2;

public class Main {
    public static void main(String[] args) {
        MeetingRoom m1 = new MeetingRoom("A01", 2);
        MeetingRoom m2 = new MeetingRoom("A02", 2);
        MeetingRoom m3 = new MeetingRoom("A03", 2);

        try {
            m1.addGuest("A");
            m1.addGuest("B");
            System.out.println("Add guest to the room successfull");
        } catch (IllegalArgumentException | RoomFullException e) {
            System.out.println("Error : " + e.getMessage());
        } finally {
            System.out.println("Operation Success");
        }

        try {
            m2.addGuest("D");
            m2.addGuest("E");
            m2.addGuest("F");
            System.out.println("Add guest to the room successfull");
        } catch (IllegalArgumentException | RoomFullException e) {
            System.out.println("Error : " + e.getMessage());
        } finally {
            System.out.println("Operation Success");
        }

        try {
            m3.addGuest("");
            System.out.println("Add guest to the room successfull");
        } catch (IllegalArgumentException | RoomFullException e) {
            System.out.println("Error : " + e.getMessage());
        } finally {
            System.out.println("Operation Success");
        }

        try {
            MeetingRoom m4 = new MeetingRoom("A03", 0);
            System.out.println("Create room successfull");
        } catch (IllegalArgumentException e) {
            System.out.println("Error : " + e.getMessage());
        } finally {
            System.out.println("Operation Success");
        }


    }
    
}
