package com.edu.uptc.Evaluacion3.view;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JOptionPane;

import com.edu.uptc.Evaluacion3.enums.ETypeFileEnum;
import com.edu.uptc.Evaluacion3.enums.Estado;
import com.edu.uptc.Evaluacion3.enums.TypeRoom;
import com.edu.uptc.Evaluacion3.model.HotelRoom;
import com.edu.uptc.Evaluacion3.persistence.HotelPersistence;


public class EventsAddRoom implements ActionListener {

    private AddRoom addRoom;
    public static final String GET_BACK = "GET_BACK";
    public static final String ADD_ROOM = "ADD_ROOM";
    private HotelPersistence hotelPersistence;

    public EventsAddRoom(AddRoom addRoom) {
        this.addRoom = addRoom;
        this.hotelPersistence = new HotelPersistence();
        this.hotelPersistence.loadFile(ETypeFileEnum.JSONRoom);
    }

    private void flushData() {
        this.hotelPersistence.dumpFile(ETypeFileEnum.JSONRoom);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        switch (e.getActionCommand()) {
            case GET_BACK: {
                this.addRoom.getPanelMiddleAddRoom().getInputRoomNumber().setText("");
                this.addRoom.getPanelMiddleAddRoom().getInputTypeRoom().setSelectedIndex(0);
                this.addRoom.getPanelMiddleAddRoom().getInputEmployeeName().setText("");
                this.addRoom.setVisible(false);
                break;
            }
            case ADD_ROOM: {
                String roomNumber = this.addRoom.getPanelMiddleAddRoom().getRoomNumber().trim();
                String roomTypeString = (String) this.addRoom.getPanelMiddleAddRoom()
                    .getInputTypeRoom().getSelectedItem(); 
                String employeeName = this.addRoom.getPanelMiddleAddRoom().getEmployeeName().trim();

                if (roomNumber.isEmpty() || roomTypeString == null || employeeName.isEmpty()) {
                    JOptionPane.showMessageDialog(null,
                        "Por favor complete todos los campos",
                        "Error",
                        JOptionPane.ERROR_MESSAGE);
                    break;
                }
                int roomNum;
                try {
                    roomNum = Integer.parseInt(roomNumber);
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(null,
                        "El número de habitación debe ser un número válido",
                        "Error",
                        JOptionPane.ERROR_MESSAGE);
                    break;
                }

                TypeRoom roomType = TypeRoom.valueOf(roomTypeString);
                
                HotelRoom room = new HotelRoom(roomNum, roomType, Estado.Available, employeeName);

                String resultado = this.hotelPersistence.agregarRoom(room);
                
                if (resultado.contains("correctamente")) {
                    this.flushData();

                    this.addRoom.getPanelMiddleAddRoom().getInputRoomNumber().setText("");
                    this.addRoom.getPanelMiddleAddRoom().getInputTypeRoom().setSelectedIndex(0);
                    this.addRoom.getPanelMiddleAddRoom().getInputEmployeeName().setText("");
                    
                    this.addRoom.setVisible(false);
                    
                    JOptionPane.showMessageDialog(null, resultado, "Éxito", JOptionPane.INFORMATION_MESSAGE);
                } else {
                    JOptionPane.showMessageDialog(null, resultado, "Error", JOptionPane.ERROR_MESSAGE);
                }
                break;
            }
            default:
                break;
        }
    }
}
