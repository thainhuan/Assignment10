package O_Room;

import java.util.Scanner;

public class MeetingRoom extends Room {

    Scanner scanner = new Scanner(System.in);
    private int capacity;

    public MeetingRoom() {
    }

    public MeetingRoom(String id, String name, double baseCost, int capacity) {
        super(id, name, baseCost);
        this.capacity = capacity;
    }

    @Override
    public void addRoom() {
        super.addRoom();
        System.out.print("capacity: ");
        capacity = scanner.nextInt();
    }

    @Override
    public void updateRoom() {
        super.updateRoom();
        System.out.print("capacity: ");
        capacity = scanner.nextInt();
    }

    @Override
    public void displayDetails() {
        super.displayDetails();
        System.out.println(", capacity: " + capacity);
    }
}
