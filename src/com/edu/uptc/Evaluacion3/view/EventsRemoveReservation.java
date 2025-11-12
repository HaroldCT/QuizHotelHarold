package com.edu.uptc.Evaluacion3.view;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JOptionPane;

import com.edu.uptc.Evaluacion3.enums.ETypeFileEnum;
import com.edu.uptc.Evaluacion3.persistence.HotelPersistence;

public class EventsRemoveReservation implements ActionListener{
	public RemoveReservation removeReservation;
	public static final String GET_BACK = "GET_BACK";
	public static final String REMOVE_RESERVATION = "REMOVE_RESERVATION";
	private HotelPersistence hotelPersistence;
	
	public EventsRemoveReservation(RemoveReservation removeReservation) {
		this.removeReservation = removeReservation;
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
			this.removeReservation.getPanelMiddleRemoveUserWindow().getInputReservationCode().setText("");
			this.removeReservation.setVisible(false);
			
			break;
		}
		case REMOVE_RESERVATION : {
			String reservationCode = this.removeReservation.getPanelMiddleRemoveUserWindow().getInputReservationCode().getText();
			
			if (this.hotelPersistence.deleteReservation(reservationCode) == Boolean.TRUE) {
				this.flushData();
				this.removeReservation.setVisible(false);
				JOptionPane.showMessageDialog(null, "Se elimino correctamente la reservacion con el codigo " + reservationCode);
				
			}else {
				JOptionPane.showMessageDialog(null, "Esta reservacion no existe");
			}
			
			break;
		}

		}
	}
	

}
