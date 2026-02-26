package O_Room;

import java.util.ArrayList;

public class RoomList {

    ArrayList<Room> roomList = new ArrayList<>();

    public void addRoom(Room room) {
        roomList.add(room);
    }

    public void updateRoom(String id) {
        for (Room room : roomList) {
            if (room.getId().equals(id)) {
                room.updateRoom();
                return;
            }
        }
        System.out.println("Not found id: " + id);
    }

    public void deleteRoom(String id) {
        if (roomList.isEmpty()) {
            System.out.println("0 room");
            return;
        }

        for (int i = 0; i < roomList.size(); i++) {
            if (roomList.get(i).getId().equals(id)) {
                roomList.remove(i);
                return;
            }
        }
        System.out.println("Not found id: " + id);
    }

    public void findRoomById(String id) {
        for (Room room : roomList) {
            if (room.getId().equals(id)) {
                room.displayDetails();
                return;
            }
        }
        System.out.println("Not found id: " + id);
    }

    public void displayAllRooms() {
        for (Room room : roomList) {
            room.displayDetails();
        }
    }

    public void countRooms() {
        int meeting = 0;
        int bed = 0;

        for (Room room : roomList) {
            if (room instanceof MeetingRoom) {
                meeting++;
            } else if (room instanceof BedRoom) {
                bed++;
            }
        }

        System.out.println("MeetingRoom: " + meeting + "\tBedRoom: " + bed);
    }
}
