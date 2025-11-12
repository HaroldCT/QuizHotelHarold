package com.edu.uptc.Evaluacion3.view;

import java.awt.Window.Type;
import java.time.LocalDate;
import java.util.Scanner;

import com.edu.uptc.Evaluacion3.enums.ETypeFileEnum;
import com.edu.uptc.Evaluacion3.enums.Estado;
import com.edu.uptc.Evaluacion3.enums.TypeRoom;
import com.edu.uptc.Evaluacion3.model.HotelRoom;
import com.edu.uptc.Evaluacion3.model.RoomReservation;
import com.edu.uptc.Evaluacion3.model.Usuario;
import com.edu.uptc.Evaluacion3.persistence.HotelPersistence;

public class Vista {
	Scanner sc = new Scanner(System.in);
	private HotelPersistence persistence = new HotelPersistence();
	
	public void start() {
		this.persistence.loadFile(ETypeFileEnum.FILE_PLAIN);
		this.persistence.loadFile(ETypeFileEnum.JSONRoom);
		this.persistence.loadFile(ETypeFileEnum.JSONReservation);
		
		System.out.println("Bienvenido al sistema del Hotel");
		
		boolean usuarioValido = false;
		Usuario us = null;
		String opcion = "";
		int tipo = 0;
		
		do {
			System.out.println("Ingrese su nombre de usuario");
			String nombre = sc.nextLine();
			System.out.println("Ingrese su cotraseña");
			String contraseña = sc.nextLine();
			
			us = new Usuario(nombre, contraseña);
			if(persistence.findUser(us) == true) {
				usuarioValido = true;
			}else {
				System.out.println("Este usuario no se encuentra registrado");
			}
			
		} while (usuarioValido == true);
		
		do {
			
			System.out.println("""
					Que desea hacer?
					1. Crear una habitacion
					2. Mostrar habitaciones
					3. Crear una reservacion
					4. Mostrar Revervas
					5. Actualizar salida de reserva
					6. Eliminar un registro
					7. Salir
					""");
			opcion = sc.nextLine();
			
			switch (opcion) {
				case "1": {
					
					System.out.println("Ingrese el numero de la habitacion a crear");
					int roomNumber = sc.nextInt();
					sc.next();
					TypeRoom typeRoom = null;
					
					do {
						System.out.println("Ingrese el tipo de habitacion que sera: (1.SimpleRoom, 2.DoubleRoom, 3.SuiteRoom)");
						int typeRoomn = sc.nextInt();
						sc.next();
						if (typeRoomn == 1) {
							typeRoom = TypeRoom.SimpleRoom;
						}else if (typeRoomn == 2) {
							typeRoom = TypeRoom.DoubleRoom;
						} else if (typeRoomn == 3) {
							typeRoom = TypeRoom.SuiteRoom;
						}
					} while ((tipo == 1) || (tipo == 2) || (tipo == 3) );
					
					HotelRoom room = new HotelRoom(roomNumber, typeRoom, Estado.Available,us.getName());
					System.out.println(this.persistence.agregarRoom(room));
					break;
				}case "2": {
					System.out.println(this.persistence.showRooms());
					break;
				}case "3":{
					System.out.println("Ingrese el codigo de la reservacion");
					String codigo = sc.nextLine();
					System.out.println("Ingrese el numero de la habitacion");
					int numeroHabitacion = sc.nextInt();
					sc.next();
					System.out.println("Ingrese el nombre del cliente");
					String nameCustomer = sc.nextLine();
					String hoy = LocalDate.now().toString();
					RoomReservation reservation = new RoomReservation(codigo, hoy, null, nameCustomer, numeroHabitacion);
					System.out.println(this.persistence.agregarReservation(reservation));
					break;
				}case "4":{
					System.out.println(this.persistence.showReservations());
					break;
				}case "5":{
					System.out.println("Ingrese el codigo de la reserva");
					String codigo = sc.nextLine();
					System.out.println(this.persistence.salidaReservacion(codigo));
					
					break;
				}case "6":{
					System.out.println("Ingrese el codigo de la reserva a eliminar");
					String codigo = sc.nextLine();
					System.out.println(this.persistence.deleteReservation(codigo));
					break;
				}case "7":{
					System.out.println("Gracias por usar nuestro sistemas");
					break;
				}
			}
		} while (opcion == "7");
	}

}
