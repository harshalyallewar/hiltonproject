package com.gl.app.client;

import com.gl.app.dao.GuestDAO;
import com.gl.app.dao.HotelDAO;
import com.gl.app.dao.ReservationDAO;
import com.gl.app.dao.RoomDAO;
import com.gl.app.dao.impl.GuestDAOImpl;
import com.gl.app.dao.impl.HotelDAOImpl;
import com.gl.app.dao.impl.ReservationDAOImpl;
import com.gl.app.dao.impl.RoomDAOimpl;
import com.gl.app.entity.Guest;
import com.gl.app.entity.Hotel;
import com.gl.app.entity.Reservation;
import com.gl.app.entity.Room;
import com.gl.app.service.GuestService;
import com.gl.app.service.HotelService;
import com.gl.app.service.ReservationService;
import com.gl.app.service.RoomService;
import com.gl.app.service.impl.GuestServiceImpl;
import com.gl.app.service.impl.HotelServiceImpl;
import com.gl.app.service.impl.ReservationServiceImpl;
import com.gl.app.service.impl.RoomServiceImpl;

import java.sql.SQLException;
import java.time.LocalDate;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;

public class HiltonHotelChainApp {




    public static void main(String []args) throws Exception {
        Scanner scanner =new Scanner(System.in);
        GuestDAO guestDAO =new GuestDAOImpl();
        HotelDAO hotelDAO =new HotelDAOImpl();
        ReservationDAO reservationDAO =new ReservationDAOImpl();
        RoomDAO roomDAO =new RoomDAOimpl();

        GuestService guestService=new GuestServiceImpl(guestDAO);
        HotelService hotelService =new HotelServiceImpl(hotelDAO);
        ReservationService reservationService =new ReservationServiceImpl(reservationDAO);
        RoomService roomService =new RoomServiceImpl(roomDAO);
        int choice;

        do{
        System.out.println("""
                1. Add Hotel Details
                2. Get Hotel Details
                3. Add Room Details 
                4. Get all Room Details of Hotel
                5. Get Room Details
                6. Add Guest Details
                7. Make Reservations for Room
                8. Cancel Room Reservation
                9. Get all Reservations for Hotel
                10. Exit
                Enter Your choice:""");

            choice = scanner.nextInt();
        switch(choice){
            case 1:
                System.out.println("Enter name of hotel:");
                scanner.nextLine();
                String name= scanner.nextLine();
                System.out.println("Enter location of hotel:");
                String location =scanner.nextLine();
                hotelService.addHotel(new Hotel(name,location));

                break;
            case 2:
                System.out.println("Enter hotel_id:");
                scanner.nextLine();
                int hotel_id= scanner.nextInt();
                System.out.println(hotelService.getHotel(hotel_id));
                break;
            case 3:
                Room room=null;
                System.out.println("Enter hotel_id: ");
                scanner.nextLine();
                int hot_id =scanner.nextInt();
                boolean r=true;
                String type;
                do
            {
                System.out.print("Types[");
                 for(Room.type types:Room.type.values()){
                     System.out.print(types+" ");

            }
                System.out.println("]\nEnter type:");
                 scanner.nextLine();
                type = scanner.nextLine();
                for(Room.type types:Room.type.values()){
                    if(type.equalsIgnoreCase(types.name())){
                        r=false;
                        break;
                    }
                }
                if(r)System.out.println("Invalid type. Re-enter again");
            }while(r);


                roomService.addRoom(new Room(type.toLowerCase(),true,hot_id));
                break;
            case 4:
                scanner.nextLine();
                System.out.println("Enter hotel_id:");
                int hotel_id_room=scanner.nextInt();
                List<Room> rooms = roomService.getRoomsForHotel(hotel_id_room);

                rooms.forEach(room1->{
                    System.out.println("--------------------------------------");
                    System.out.println("Room number: "+room1.getRoomNumber());
                    System.out.println("Room Type: "+room1.getType());
                    System.out.println("Room availability: "+(room1.isAvailable()?"Yes":"No"));
                    System.out.println("Hotel Id: "+room1.getHotelId());
                    System.out.println("--------------------------------------");
                });

                break;
            case 5:


                scanner.nextLine();
                System.out.println("Enter room number:");
                int room_id=scanner.nextInt();
                Room roomOne = roomService.getRoom(room_id);
                System.out.println("--------------------------------------");
                System.out.println("Room number: "+roomOne.getRoomNumber());
                System.out.println("Room Type: "+roomOne.getType());
                System.out.println("Room availability: "+(roomOne.isAvailable()?"Yes":"No"));
                System.out.println("Hotel Id: "+roomOne.getHotelId());
                System.out.println("--------------------------------------");

                break;
            case 6:
                System.out.println("Enter hotel_id:");
                scanner.nextLine();
                String guest_hotel= scanner.nextLine();
                System.out.println("Enter Guest Name:");

                String guest_name= scanner.nextLine();
                System.out.println("Enter Guest Email:");

                String guest_email =scanner.nextLine();
                System.out.println("Enter phone number:");

                String guest_phone_no= scanner.nextLine();

                guestService.addGuest(new Guest(guest_name,guest_email,guest_phone_no,guest_hotel));

                break;
            case 7:
                System.out.println("Enter guest_id");
                scanner.nextLine();
                int guest_id=scanner.nextInt();
                System.out.println("Enter hotel_id");
                scanner.nextLine();
                int hotel_id_res =scanner.nextInt();
                System.out.println("Enter room_id");
                int room_id_res =scanner.nextInt();
                System.out.println("Enter Check In Date (yyyy-mm-dd):");
                scanner.nextLine();
                LocalDate checkIn =LocalDate.parse(scanner.nextLine());

                System.out.println("Enter Check Out Date (yyyy-mm-dd):");
                LocalDate checkOut=LocalDate.parse(scanner.nextLine());

                System.out.println("Enter Reservation Date (yyyy-mm-dd):");
                LocalDate reservDate =LocalDate.parse(scanner.next());

                System.out.println( reservationService.makeReservationsForRoom(new Reservation(guest_id,hotel_id_res,checkIn,checkOut,reservDate)));

                break;
            case 8:

                System.out.println("Enter reservation_id:");


                break;
            case 9:
                break;
            case 10:
                System.out.println("Exiting....");
                break;
            default:
                System.out.println("Please enter a valid number between 1 to 10.");
                break;
        }}while(choice!=10);
    }
}
