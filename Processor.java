package O_Room;

import java.util.Scanner;

public class Processor {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        RoomList roomList = new RoomList();
        int choice;
        int next;

        do {
            System.out.println("0. Exit program");
            System.out.println("1. Add a room");
            System.out.println("2. Update a room");
            System.out.println("3. Find room by id");
            System.out.println("4. Delete a room");
            System.out.println("5. Display all rooms");
            System.out.println("6. Count each room");
            System.out.print("Choose: ");

            choice = sc.nextInt();

            switch (choice) {

                case 0:
                    System.out.println("Exit program");
                    break;

                case 1:
                    System.out.print("Enter MeetingRoom(1) / BedRoom(2): ");
                    int type = sc.nextInt();

                    if (type == 1) {
                        MeetingRoom m = new MeetingRoom() {};
                        m.addRoom();
                        roomList.addRoom(m);
                    } else if (type == 2) {
                        BedRoom b = new BedRoom();
                        b.addRoom();
                        roomList.addRoom(b);
                    }
                    System.out.println("Success");
                    break;

                case 2:
                    sc.nextLine();
                    System.out.print("Enter id to update: ");
                    roomList.updateRoom(sc.nextLine());
                    break;

                case 3:
                    sc.nextLine();
                    System.out.print("Enter id to find: ");
                    roomList.findRoomById(sc.nextLine());
                    break;

                case 4:
                    sc.nextLine();
                    System.out.print("Enter id to delete: ");
                    roomList.deleteRoom(sc.nextLine());
                    System.out.println("Success");
                    break;

                case 5:
                    System.out.println("All rooms:");
                    roomList.displayAllRooms();
                    break;

                case 6:
                    roomList.countRooms();
                    break;

                default:
                    System.out.println("Invalid choice");
            }

            if (choice == 0) {
                break;
            }

            System.out.print("Continue? (1 yes / 0 no): ");
            next = sc.nextInt();

        } while (next != 0);
    }
}
