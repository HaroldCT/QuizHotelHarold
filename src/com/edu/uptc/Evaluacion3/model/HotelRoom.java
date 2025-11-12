package com.edu.uptc.Evaluacion3.model;

import com.edu.uptc.Evaluacion3.enums.Estado;
import com.edu.uptc.Evaluacion3.enums.TypeRoom;

public class HotelRoom {
	public int roomNumber;
	public TypeRoom typeRoom;
	public Estado estado;
	public String employeeName;
	
	public HotelRoom(int roomNumber, TypeRoom typeRoom, Estado estado, String employeeName) {
		this.roomNumber = roomNumber;
		this.typeRoom = typeRoom;
		this.estado = estado;
		this.employeeName = employeeName;
	}

	public HotelRoom() {
		super();
	}

	public int getRoomNumber() {
		return roomNumber;
	}

	public void setRoomNumber(int roomNumber) {
		this.roomNumber = roomNumber;
	}

	public TypeRoom getTypeRoom() {
		return typeRoom;
	}

	public void setTypeRoom(TypeRoom typeRoom) {
		this.typeRoom = typeRoom;
	}

	public Estado getEstado() {
		return estado;
	}

	public void setEstado(Estado estado) {
		this.estado = estado;
	}

	public String getEmployeeName() {
		return employeeName;
	}

	public void setEmployeeName(String employeeName) {
		this.employeeName = employeeName;
	}

	@Override
	public String toString() {
		return "HotelRoom [roomNumber=" + roomNumber + ", typeRoom=" + typeRoom + ", estado=" + estado
				+ ", employeeName=" + employeeName + "]";
	}
	
	
	
	
}
