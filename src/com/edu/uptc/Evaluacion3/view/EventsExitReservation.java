package com.edu.uptc.Evaluacion3.view;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JOptionPane;

import com.edu.uptc.Evaluacion3.enums.ETypeFileEnum;
import com.edu.uptc.Evaluacion3.persistence.HotelPersistence;

public class EventsExitReservation implements ActionListener{
	public ExitReservation exitReservation;
	public static final String GET_BACK = "GET_BACK";
	public static final String EXIT_RESERVATION = "EXIT_RESERVATION";
	private HotelPersistence hotelPersistence;
	
	public EventsExitReservation(ExitReservation exitReservation) {
		this.exitReservation = exitReservation;
		this.hotelPersistence = new HotelPersistence();
		this.hotelPersistence.loadFile(ETypeFileEnum.JSONRoom);
		this.hotelPersistence.loadFile(ETypeFileEnum.JSONReservation);
	}
	private void flushData() {
		this.hotelPersistence.dumpFile(ETypeFileEnum.JSONReservation);
		this.hotelPersistence.dumpFile(ETypeFileEnum.JSONRoom);
	}
	@Override
	public void actionPerformed(ActionEvent e) {
		switch (e.getActionCommand()) {
		case GET_BACK:{
			this.exitReservation.getPanelMiddleExitReservation().getInputReservationCode().setText("");
			this.exitReservation.setVisible(false);
			
			break;
		}
		case EXIT_RESERVATION : {
			String reservationCode = this.exitReservation.getPanelMiddleExitReservation().getInputReservationCode().getText();
		
			if (this.hotelPersistence.salidaReservacion(reservationCode) == Boolean.TRUE) {
				this.flushData();
				this.exitReservation.setVisible(false);
				JOptionPane.showMessageDialog(null, "Se realizo correctamente la salida de la reservacion");
				
			}else {
				JOptionPane.showMessageDialog(null, "Este reservacion no existe");
			}
			
			break;
		}

		}
	}
	

}
