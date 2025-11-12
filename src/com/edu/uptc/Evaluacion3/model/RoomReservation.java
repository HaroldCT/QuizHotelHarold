package com.edu.uptc.Evaluacion3.model;


public class RoomReservation {
	public String reservationCode;
	public String entryDate;
	public String departureDate;
	public String customerName;
	public int roomNumber;
	
	private int valido;

	public RoomReservation(String reservationCode, String entryDate, String departureDate, String customerName,
			int roomNumber) {
		super();
		this.reservationCode = reservationCode;
		this.entryDate = entryDate;
		this.departureDate = departureDate;
		this.customerName = customerName;
		this.roomNumber = roomNumber;
		this.valido = 0;
	}

	public RoomReservation() {
		super();
	}

	public String getReservationCode() {
		return reservationCode;
	}

	public void setReservationCode(String reservationCode) {
		this.reservationCode = reservationCode;
	}

	/*public LocalDate getEntryDate() {
		return entryDate;
	}

	public void setEntryDate(LocalDate entryDate) {
		this.entryDate = entryDate;
	}

	public LocalDate getDepartureDate() {
		return departureDate;
	}

	public void setDepartureDate(LocalDate departureDate) {
		this.departureDate = departureDate;
	}*/
	
	

	public String getCustomerName() {
		return customerName;
	}

	public String getEntryDate() {
		return entryDate;
	}

	public void setEntryDate(String entryDate) {
		this.entryDate = entryDate;
	}

	public String getDepartureDate() {
		return departureDate;
	}

	public void setDepartureDate(String departureDate) {
		this.departureDate = departureDate;
	}

	public void setCustomerName(String customerName) {
		this.customerName = customerName;
	}

	public int getRoomNumber() {
		return roomNumber;
	}

	public void setRoomNumber(int roomNumber) {
		this.roomNumber = roomNumber;
	}

	public int getValido() {
		return valido;
	}

	public void setValido(int valido) {
		this.valido = valido;
	}

	@Override
	public String toString() {
		return "RoomReservation [reservationCode=" + reservationCode + ", entryDate=" + entryDate + ", departureDate="
				+ departureDate + ", customerName=" + customerName + ", roomNumber=" + roomNumber + ", valido=" + valido
				+ "]";
	}
	
	
	
	
}
