package com.edu.uptc.Evaluacion3.view;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JOptionPane;

import com.edu.uptc.Evaluacion3.enums.ETypeFileEnum;
import com.edu.uptc.Evaluacion3.model.RoomReservation;
import com.edu.uptc.Evaluacion3.persistence.HotelPersistence;

public class EventsAddReservation implements ActionListener {

    private AddReservation addReservation;
    public static final String GET_BACK = "GET_BACK";
    public static final String ADD_RESERVATION = "ADD_RESERVATION";
    private HotelPersistence hotelPersistence;

    public EventsAddReservation(AddReservation addReservation) {
        this.addReservation = addReservation;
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
            case GET_BACK: {
                this.addReservation.getPanelMiddleAddReservation().getInputReservationCode().setText("");
                this.addReservation.getPanelMiddleAddReservation().getInputEntryDate().setText("");
                this.addReservation.getPanelMiddleAddReservation().getInputCustomerName().setText("");
                this.addReservation.getPanelMiddleAddReservation().getInputRoomNumber().setText("");
                this.addReservation.setVisible(false);
                break;
            }
            case ADD_RESERVATION: {

                String reservationCode = this.addReservation.getPanelMiddleAddReservation()
                    .getInputReservationCode().getText().trim();
                
                String entryDate = this.addReservation.getPanelMiddleAddReservation()
                    .getInputEntryDate().getText().trim();
                
                String customerName = this.addReservation.getPanelMiddleAddReservation()
                    .getInputCustomerName().getText().trim();
                
                String roomNumberStr = this.addReservation.getPanelMiddleAddReservation()
                    .getInputRoomNumber().getText().trim();


                if (reservationCode.isEmpty() || entryDate.isEmpty() || 
                    customerName.isEmpty() || roomNumberStr.isEmpty()) {
                    JOptionPane.showMessageDialog(null,
                        "Por favor complete todos los campos",
                        "Error",
                        JOptionPane.ERROR_MESSAGE);
                    break;
                }

                int roomNumber;
                try {
                    roomNumber = Integer.parseInt(roomNumberStr);
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(null,
                        "El número de habitación debe ser un número válido",
                        "Error",
                        JOptionPane.ERROR_MESSAGE);
                    break;
                }

                if (!entryDate.matches("\\d{2}/\\d{2}/\\d{4}")) {
                    JOptionPane.showMessageDialog(null,
                        "El formato de fecha debe ser DD/MM/YYYY",
                        "Error",
                        JOptionPane.ERROR_MESSAGE);
                    break;
                }

                RoomReservation roomReservation = new RoomReservation(
                    reservationCode, 
                    entryDate, 
                    null,
                    customerName, 
                    roomNumber
                );

                String resultado = this.hotelPersistence.agregarReservation(roomReservation);
                
       
                if (resultado.contains("correctamente")) {             
                    this.flushData();
                    
                    
                    this.addReservation.getPanelMiddleAddReservation().getInputReservationCode().setText("");
                    this.addReservation.getPanelMiddleAddReservation().getInputEntryDate().setText("");
                    this.addReservation.getPanelMiddleAddReservation().getInputCustomerName().setText("");
                    this.addReservation.getPanelMiddleAddReservation().getInputRoomNumber().setText("");
                    
                    this.addReservation.setVisible(false);
                    
                    JOptionPane.showMessageDialog(null, 
                        String.format("Reservación creada exitosamente:\n" +
                                     "Código: %s\n" +
                                     "Fecha de entrada: %s\n" +
                                     "Cliente: %s\n" +
                                     "Habitación: %d",
                                     reservationCode, entryDate, customerName, roomNumber),
                        "Éxito", 
                        JOptionPane.INFORMATION_MESSAGE);
                } else {
                    JOptionPane.showMessageDialog(null,
                        resultado,
                        "Error",
                        JOptionPane.ERROR_MESSAGE);
                }
                break;
            }
            default:
                break;
        }
    }
}