package com.edu.uptc.Evaluacion3.persistence;

import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.StringTokenizer;

import com.edu.uptc.Evaluacion3.constants.CommonConstants;
import com.edu.uptc.Evaluacion3.enums.ETypeFileEnum;
import com.edu.uptc.Evaluacion3.enums.Estado;
import com.edu.uptc.Evaluacion3.interfaces.IActionsFile;
import com.edu.uptc.Evaluacion3.model.HotelRoom;
import com.edu.uptc.Evaluacion3.model.RoomReservation;
import com.edu.uptc.Evaluacion3.model.Usuario;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;


public class HotelPersistence extends FilePlain implements IActionsFile {
	
	private List<Usuario> listUsers;
	private List<HotelRoom> listHotelRooms;
	private List<RoomReservation> listRoomReservation;
	public static String ENTITY_TABLE = "";
	
	public HotelPersistence() {
		this.listUsers = new ArrayList<>();
		this.listHotelRooms = new ArrayList<>();
		this.listRoomReservation = new ArrayList<>();
	}
	
	
	public boolean findUser(Usuario usuario) {
		for (Usuario us : this.listUsers) {
			if ((us.getName().equals(usuario.getName())) && (us.getContraseña().equals(usuario.getContraseña()))) {
				return true;
			}
		}
		return false;
	}
	
	
	public String agregarRoom(HotelRoom hotelRoom) {
		if (!findRoom(hotelRoom)) {
			this.listHotelRooms.add(hotelRoom);
			this.dumpFile(ETypeFileEnum.JSONRoom);
			return "Se agregó correctamente la habitación";
		} else {
			return "Ya existe una habitación con este número";
		}
	}
	
	public String showRooms() {
		StringBuilder sb = new StringBuilder();
		sb.append("Habitaciones:\n");
		for (HotelRoom hotelRoom : this.listHotelRooms) {
			sb.append(hotelRoom.toString()).append("\n");
		}
		return sb.toString();
	}
	
	public boolean findRoom(HotelRoom room) {
		for (HotelRoom hotelRoom : this.listHotelRooms) {
			if (hotelRoom.getRoomNumber() == room.getRoomNumber()) {
				return true;
			}
		}
		return false;
	}
	public HotelRoom findRoomByNumber (int roomNumber) {
		for(int i=0 ; i <= this.listHotelRooms.size() ; i++) {
			if (listHotelRooms.get(i).getRoomNumber() == roomNumber) {
				return listHotelRooms.get(i);
			}
		}
		return null;
	}
	
	private HotelRoom getRoomByNumber(int roomNumber) {
		for (HotelRoom room : this.listHotelRooms) {
			if (room.getRoomNumber() == roomNumber) {
				return room;
			}
		}
		return null;
	}
	
	
	public String agregarReservation(RoomReservation reservation) {
		
		HotelRoom room = getRoomByNumber(reservation.getRoomNumber());
		if (room == null) {
			return "Esta habitación no existe";
		}
		if (room.getEstado() != Estado.Available) {
			return "Esta habitación está ocupada";
		}
		if (hasActiveReservation(reservation.getRoomNumber())) {
			return "Ya existe una reservación activa para esta habitación";
		}
		this.listRoomReservation.add(reservation);
		room.setEstado(Estado.Busy);
		
		this.dumpFile(ETypeFileEnum.JSONReservation);
		this.dumpFile(ETypeFileEnum.JSONRoom);
		
		return "Se agregó correctamente la reservación";
	}
	
	private boolean hasActiveReservation(int roomNumber) {
		for (RoomReservation reservation : this.listRoomReservation) {
			if (reservation.getRoomNumber() == roomNumber && reservation.getValido() == 0) {
				return true;
			}
		}
		return false;
	}
	
	public String showReservations() {
		StringBuilder sb = new StringBuilder();
		sb.append("Reservaciones:\n");
		for (RoomReservation hotelReservation : this.listRoomReservation) {
			if (hotelReservation.getValido() == 0) {
				sb.append(hotelReservation.toString()).append("\n");
			}
		}
		return sb.toString();
	}
	
	public Boolean updateReservation(RoomReservation roomReservation) {
		for(RoomReservation reservation: this.listRoomReservation) {
			if (reservation.getReservationCode().equals(roomReservation.getReservationCode())) {
				reservation.setEntryDate(roomReservation.getEntryDate());
				reservation.setDepartureDate(roomReservation.getDepartureDate());
				reservation.setCustomerName(roomReservation.getCustomerName());
				reservation.setRoomNumber(roomReservation.getRoomNumber());
				return Boolean.TRUE;
			}
		}
		return Boolean.FALSE;
	}
	
	public Boolean updateRoom(HotelRoom hotelRoom) {
		for(HotelRoom room: this.listHotelRooms) {
			if (room.getRoomNumber() == (hotelRoom.getRoomNumber())) {
				room.setTypeRoom(hotelRoom.getTypeRoom());
				room.setEstado(hotelRoom.getEstado());
				room.setEmployeeName(hotelRoom.getEmployeeName());
				return Boolean.TRUE;
			}
		}
		return Boolean.FALSE;
	}
	public Boolean salidaReservacion(String codigo) {
		for (RoomReservation roomReservation : this.listRoomReservation) {
			if (roomReservation.getReservationCode().equals(codigo)) {
				roomReservation.setDepartureDate(LocalDate.now().toString());
				HotelRoom room = getRoomByNumber(roomReservation.getRoomNumber());
				if (room != null) {
					room.setEstado(Estado.Available);
					this.dumpFile(ETypeFileEnum.JSONReservation);
					this.dumpFile(ETypeFileEnum.JSONRoom);
					return Boolean.TRUE;
				}
			}
		}
		return Boolean.FALSE;
	}
	
	public RoomReservation findReservationByCode(String code) {
		for(int i= 0; i <= this.listRoomReservation.size(); i++) {
			if (this.listRoomReservation.get(i).getReservationCode() == code) {
				return this.listRoomReservation.get(i);
			}
		}
		return null;
	}
	
	public Boolean deleteReservation(String codigo) {
		for (RoomReservation reservation : this.listRoomReservation) {
			if (reservation.getReservationCode().equals(codigo)) {
				reservation.setValido(1);
				
				HotelRoom room = getRoomByNumber(reservation.getRoomNumber());
				if (room != null && room.getEstado() == Estado.Busy) {
					room.setEstado(Estado.Available);
					this.dumpFile(ETypeFileEnum.JSONRoom);
				}
				
				this.dumpFile(ETypeFileEnum.JSONReservation);
				return Boolean.TRUE;
			}
		}
		return Boolean.FALSE;
	}
	
	
	
	@Override
	public void loadFile(ETypeFileEnum eTypeFileEnum) {
		if (ETypeFileEnum.FILE_PLAIN.equals(eTypeFileEnum)) {
			String nameFile = config.getNameFilePlain();
			loadFilePlain(nameFile);
		}
		if (ETypeFileEnum.JSONRoom.equals(eTypeFileEnum)) {
			loadFileJSONRoom();
		}
		if (ETypeFileEnum.JSONReservation.equals(eTypeFileEnum)) {
			loadFileJSONReservation();
		}
	}

	@Override
	public void dumpFile(ETypeFileEnum eTypeFileEnum) {
		if (ETypeFileEnum.FILE_PLAIN.equals(eTypeFileEnum)) {
			String nameFile = config.getNameFilePlain();
			dumpFilePlain(nameFile, null);
		}
		if (ETypeFileEnum.JSONRoom.equals(eTypeFileEnum)) {
			dumpFileJSONRoom();
		}
		if (ETypeFileEnum.JSONReservation.equals(eTypeFileEnum)) {
			dumpFileJSONReservation();
		}
	}
	

	
	public void loadFilePlain(String nameFile) {
		List<String> contentInLine = this.reader(config.getPathFile().concat(nameFile));
		contentInLine.forEach(row -> {
			StringTokenizer tokens = new StringTokenizer(row, CommonConstants.SEMICOLON);
			while (tokens.hasMoreElements()) {
				String nombre = tokens.nextToken();
				String contraseña = tokens.nextToken();
				this.listUsers.add(new Usuario(nombre, contraseña));
			}
		});
	}
	
	public void dumpFilePlain(String nameFile, String fullPath) {
		StringBuilder rutaArchivo = new StringBuilder();
		if (fullPath != null) {
			rutaArchivo.append(fullPath);
		} else {
			rutaArchivo.append(config.getPathFile());
			rutaArchivo.append(nameFile);
		}
		
		List<String> records = new ArrayList<>();
		for (Usuario usuario : this.listUsers) {
			StringBuilder content = new StringBuilder();
			content.append(usuario.getName()).append(CommonConstants.SEMICOLON);
			content.append(usuario.getContraseña());
			records.add(content.toString());
		}
		this.writer(rutaArchivo.toString(), records);
	}
	

	
	public void loadFileJSONRoom() {
		String rutaArchivo = config.getPathFile()
				.concat(config.getNameFileJSONRoom());
		
		System.out.println("Cargando habitaciones desde: " + rutaArchivo);
		try (FileReader reader = new FileReader(rutaArchivo)) {
			Gson gson = new Gson();
			HotelRoom[] roomArray = gson.fromJson(reader, HotelRoom[].class);
			if (roomArray != null) {
				this.listHotelRooms = new ArrayList<>(Arrays.asList(roomArray));
			}
		} catch (IOException e) {
			System.err.println("Error al cargar habitaciones: " + e.getMessage());
			e.printStackTrace();
		}
	}
	
	public void dumpFileJSONRoom() {
		String rutaArchivo = config.getPathFile()
				.concat(config.getNameFileJSONRoom());
		
		try (FileWriter writer = new FileWriter(rutaArchivo)) {
			Gson gson = new GsonBuilder().setPrettyPrinting().create();
			gson.toJson(this.listHotelRooms, writer);
		} catch (IOException e) {
			System.err.println("Error al guardar habitaciones: " + e.getMessage());
			e.printStackTrace();
		}
	}
	
	
	
	public void loadFileJSONReservation() {
		String rutaArchivo = config.getPathFile()
				.concat(config.getNameFileJSONReservation());
		
		System.out.println("Cargando reservaciones desde: " + rutaArchivo);
		try (FileReader reader = new FileReader(rutaArchivo)) {
			Gson gson = new Gson();
			RoomReservation[] reservationArray = gson.fromJson(reader, RoomReservation[].class);
			if (reservationArray != null) {
				this.listRoomReservation = new ArrayList<>(Arrays.asList(reservationArray));
			}
		} catch (IOException e) {
			System.err.println("Error al cargar reservaciones: " + e.getMessage());
			e.printStackTrace();
		}
	}
	
	public void dumpFileJSONReservation() {
		String rutaArchivo = config.getPathFile()
				.concat(config.getNameFileJSONReservation());
		
		try (FileWriter writer = new FileWriter(rutaArchivo)) {
			Gson gson = new GsonBuilder().setPrettyPrinting().create();
			gson.toJson(this.listRoomReservation, writer);
		} catch (IOException e) {
			System.err.println("Error al guardar reservaciones: " + e.getMessage());
			e.printStackTrace();
		}
	}
	
	
	public List<Usuario> getListUsers() {
		return listUsers;
	}

	public void setListUsers(List<Usuario> listUsers) {
		this.listUsers = listUsers;
	}

	public List<HotelRoom> getListHotelRooms() {
		return listHotelRooms;
	}

	public void setListHotelRooms(List<HotelRoom> listHotelRooms) {
		this.listHotelRooms = listHotelRooms;
	}

	public List<RoomReservation> getListRoomReservation() {
		return listRoomReservation;
	}

	public void setListRoomReservation(List<RoomReservation> listRoomReservation) {
		this.listRoomReservation = listRoomReservation;
	}
}