package org.example;
import org.example.Models.Room;
import org.example.Models.RoomStatus;
import org.example.Models.User;
import org.example.Models.UserRole;
import org.example.utils.LoadInitialInfo;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Scanner;

import static org.example.utils.Constants.SYSTEM_PASSWORD;

public class Main {
    private static List<Room> roomsList = new ArrayList<>();

    public static void main(String[] args) {
        LoadInitialInfo.loadInfo(roomsList);

        Scanner scanner = new Scanner(System.in);
        System.out.print("Por favor, ingresar contraseña ");
        String password = scanner.nextLine();

        System.out.print("Por favor, ingresar nombre ");
        String name = scanner.nextLine();

        System.out.print("Por favor, ingresar numero de rol ");
        String role = scanner.nextLine();

        System.out.print("Por favor, ingresar estado del usuario ");
        Integer state = Integer.parseInt(scanner.nextLine());

        UserRole roleEnum = UserRole.values()[Integer.parseInt(role)];

        User user = new User(name, state, roleEnum);


        if(Objects.isNull(password)){
            return;
        }

        if(password != null){
            if (password == SYSTEM_PASSWORD){
                if (user.getRol().ordinal() == UserRole.USER.ordinal()) {

                    System.out.println("Bienvenido " + user.getFirstName() + ", habitaciones disponibles:");

                    boolean isUnnecessary= true;

                    for (Room room : roomsList) {
                        if (room.getStatus() == RoomStatus.AVAILABLE) {
                            System.out.println("Habitación " + room.getNumber() + " en piso " + room.getFloor());
                        }
                    }

                    for (Room room : roomsList) {
                        if (room.getStatus() == RoomStatus.AVAILABLE) {
                            System.out.println("Habitación " + room.getNumber() + " en piso " + room.getFloor());
                        }
                    }

                } else {
                    System.out.println("Bienvenido admin, puede modificar habitaciones");

                    System.out.print("Ingrese número de habitación a ocupar: ");
                    Long roomNumber = Long.parseLong(scanner.nextLine());

                    for (Room r : roomsList) {
                        if (Objects.equals(r.getNumber(), roomNumber)) {
                            r.setStatus(RoomStatus.OCCUPIED);
                            System.out.println("Habitación " + roomNumber + " ahora está ocupada.");
                        }
                    }

                }

            }else {
                System.out.println("Contraseña de sistema incorrecta");;
            }
        }

    }


//    private String commentedFunction(){
//        String commentedMessage = "Esta es una funcion comentada";
//        return commentedMessage;
//    }
}