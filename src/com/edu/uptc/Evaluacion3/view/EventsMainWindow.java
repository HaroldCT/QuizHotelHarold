package com.edu.uptc.Evaluacion3.view;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.beans.PersistenceDelegate;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.swing.JFileChooser;
import javax.swing.JOptionPane;
import javax.swing.ListSelectionModel;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;
import javax.swing.filechooser.FileNameExtensionFilter;

import com.edu.uptc.Evaluacion3.enums.ETypeFileEnum;
import com.edu.uptc.Evaluacion3.enums.Estado;
import com.edu.uptc.Evaluacion3.enums.TypeRoom;
import com.edu.uptc.Evaluacion3.model.HotelRoom;
import com.edu.uptc.Evaluacion3.model.RoomReservation;
import com.edu.uptc.Evaluacion3.persistence.HotelPersistence;

public class EventsMainWindow implements ActionListener {
	public static final String LOAD_ROOM_JSON = "LOAD_BOOK_JSON";
      
	public static final String LOAD_RESERVATION_JSON = "LOAD_RESERVATION_JSON";
     
	public static final String ADD_ROOM = "ADD_ROOM";
	 
	public static final String ADD_RESERVATION = "ADD_RESERVATION";
	public static final String REMOVE_RESERVATION = "REMOVE_RESERVATION";
	public static final String EXIT_RESERVATION = "EXIT_RESERVATION";
     
	public static final String SEE_MORE_ROOM = "SEE_MORE_ROOM";
	public static final String SEE_MORE_RESERVATION = "SEE_MORE_RESERVATION";
	
	public static final String DELETE_RESERVATION = "DELETE_RESERVATION";
	
	public static final String UPDATE_ROOM = "UPDATE_ROOM";
	public static final String UPDATE_RESERVATION = "UPDATE_RESERVATION";

	private MainWindow mainWindow;
	 
	public EventsMainWindow(MainWindow mainWindow) {
		this.mainWindow = mainWindow;
	}
	@Override
	public void actionPerformed(ActionEvent e) {
		switch (e.getActionCommand()) {
			case LOAD_ROOM_JSON:
				this.loadInfoTableRoom(ETypeFileEnum.JSONRoom);
				break;
			case LOAD_RESERVATION_JSON:
				this.loadInfoTableReservation(ETypeFileEnum.JSONReservation);
				break;
			case ADD_ROOM :
				this.mainWindow.getAddRoom().setVisible(true);
				break;
			case ADD_RESERVATION:
				this.mainWindow.getAddReservation().setVisible(true);
				break;
			case REMOVE_RESERVATION :
				this.mainWindow.getRemoveReservation().setVisible(true);
				break;
			case SEE_MORE_ROOM: {
				int selectedRow = this.mainWindow.getPanelMiddleMainWindow().getTable().getSelectedRow();
			    if (selectedRow >= 0) {
			            // Columna 0 es ISBN (ajusta si tu tabla tiene otro orden)
			            String roomNumber = (String) this.mainWindow.getPanelMiddleMainWindow().getTable().getValueAt(selectedRow, 0);
			            HotelRoom roomSeeMore = this.mainWindow.getHotelPersistence().findRoomByNumber(Integer.parseInt(roomNumber));

			            if (roomSeeMore != null) {
			                StringBuilder content = new StringBuilder();
			                content.append("RoomNumber: ").append(roomSeeMore.getRoomNumber()).append("\n");
			                content.append("TypeRoom: ").append(roomSeeMore.getTypeRoom()).append("\n");
			                content.append("Estado: ").append(roomSeeMore.getEstado()).append("\n");
			                content.append("EmployeeName: ").append(roomSeeMore.getEmployeeName()).append("\n");

			                JOptionPane.showMessageDialog(mainWindow, content.toString(),
			                        "Información de la habitacion", JOptionPane.INFORMATION_MESSAGE);
			            }
			    }
				break;
			}
			case SEE_MORE_RESERVATION:{
				int selectedRow = this.mainWindow.getPanelMiddleMainWindow().getTable().getSelectedRow();
				String name = (String) this.mainWindow.getPanelMiddleMainWindow().getTable().getValueAt(selectedRow, 0);
	            RoomReservation reservationSeeMore = this.mainWindow.getHotelPersistence().findReservationByCode(name);

	            if (reservationSeeMore != null) {
	                StringBuilder content = new StringBuilder();
	                content.append("ReservationCode: ").append(reservationSeeMore.getReservationCode()).append("\n");
	                content.append("EntryDate: ").append(reservationSeeMore.getEntryDate()).append("\n");
	                content.append("DepartureDate: ").append(reservationSeeMore.getDepartureDate()).append("\n");
	                content.append("CustomerName: ").append(reservationSeeMore.getCustomerName()).append("\n");
	                content.append("RoomNumber: ").append(reservationSeeMore.getRoomNumber()).append("\n");

	                JOptionPane.showMessageDialog(mainWindow, content.toString(),
	                        "Información de la reservacion", JOptionPane.INFORMATION_MESSAGE);
	            }
				break;
			}
			case UPDATE_ROOM: {
				int fila = this.mainWindow.getPanelMiddleMainWindow().getTable().getSelectedRow();
			    
			    if ("room".equals(HotelPersistence.ENTITY_TABLE)) { 
			        int roomNumber = Integer.parseInt(this.mainWindow.getPanelMiddleMainWindow()
			            .getTable().getValueAt(fila, 0).toString());
			        
			        String typeRoomString = this.mainWindow.getPanelMiddleMainWindow()
			            .getTable().getValueAt(fila, 1).toString();
			        TypeRoom typeRoom = TypeRoom.valueOf(typeRoomString);
			        
			        String estadoString = this.mainWindow.getPanelMiddleMainWindow()
			            .getTable().getValueAt(fila, 2).toString();
			        Estado estadoRoom = Estado.valueOf(estadoString);
			        
			        String employeeName = this.mainWindow.getPanelMiddleMainWindow()
			            .getTable().getValueAt(fila, 3).toString();

			        HotelRoom roomUpdate = new HotelRoom(roomNumber, typeRoom, estadoRoom, employeeName);
			        this.mainWindow.getHotelPersistence().updateRoom(roomUpdate);
			        this.flushData();
			        JOptionPane.showMessageDialog(mainWindow, "Habitación actualizada correctamente");
			    }
			    break;
			}

			case UPDATE_RESERVATION: {
			    int fila = this.mainWindow.getPanelMiddleMainWindow().getTable().getSelectedRow();
			    
			    if ("reservation".equals(HotelPersistence.ENTITY_TABLE)) { 
			        String reservationCode = this.mainWindow.getPanelMiddleMainWindow()
			            .getTable().getValueAt(fila, 0).toString();
			        String entryDate = this.mainWindow.getPanelMiddleMainWindow()
			            .getTable().getValueAt(fila, 1).toString();
			        String departureDate = this.mainWindow.getPanelMiddleMainWindow()
			            .getTable().getValueAt(fila, 2).toString();
			        String customerName = this.mainWindow.getPanelMiddleMainWindow()
			            .getTable().getValueAt(fila, 3).toString();
			        int roomNumber = Integer.parseInt(this.mainWindow.getPanelMiddleMainWindow()
			            .getTable().getValueAt(fila, 4).toString());
			        
			        RoomReservation reservationUpdate = new RoomReservation(
			            reservationCode, entryDate, departureDate, customerName, roomNumber);
			        this.mainWindow.getHotelPersistence().updateReservation(reservationUpdate);
			        this.flushData();
			        JOptionPane.showMessageDialog(mainWindow, "Reservación actualizada correctamente");
			    }
			    break;
			}
			case DELETE_RESERVATION: {
				int selectedRow = this.mainWindow.getPanelMiddleMainWindow().getTable().getSelectedRow();
			    if (selectedRow < 0) {
			        JOptionPane.showMessageDialog(mainWindow,
			                "Por favor selecciona un registro para eliminar",
			                "Aviso", JOptionPane.WARNING_MESSAGE);
			        return;
			    }

			    int option = JOptionPane.showConfirmDialog(mainWindow,
			            "¿Estás seguro de que deseas eliminar el registro?",
			            "Confirmación", JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE);

			    if (option == JOptionPane.YES_OPTION) {
			        boolean deleted = false;
			        String message = "";

			        if ("reservation".equals(HotelPersistence.ENTITY_TABLE)) {
			            
			            String reservationCode = (String) this.mainWindow.getPanelMiddleMainWindow().getTable().getValueAt(selectedRow, 0);
			            deleted = this.mainWindow.getHotelPersistence().deleteReservation(reservationCode);
			            message = "Reservacion eliminada correctamente.";

			        if (deleted) {
			            this.flushData();
			            this.mainWindow.getPanelMiddleMainWindow().getDtm().removeRow(selectedRow);
			            this.mainWindow.getPanelRightMainWindow().setVisible(false);
			            JOptionPane.showMessageDialog(mainWindow, message, "Eliminado", JOptionPane.INFORMATION_MESSAGE);
			        } else {
			            JOptionPane.showMessageDialog(mainWindow,
			                    "No se pudo eliminar el registro (no encontrado)",
			                    "Error", JOptionPane.ERROR_MESSAGE);
			        }
			    }
				break;
			   }
			
			}
			case EXIT_RESERVATION :{
				this.mainWindow.getExitReservation().setVisible(true);
				break;
			}
		
		}
	}
	

	
	private void flushData() {
		this.mainWindow.getHotelPersistence().dumpFile(ETypeFileEnum.JSONReservation);
		this.mainWindow.getHotelPersistence().dumpFile(ETypeFileEnum.JSONRoom);

	}
	
	public void loadInfoTableRoom (ETypeFileEnum eTypeFileEnum) {
		mainWindow.getHotelPersistence().setListHotelRooms(null);
		mainWindow.getHotelPersistence().loadFile(eTypeFileEnum);
		this.clearTable();

		String[] titles = new String[]{"Numero Habitacion", "Tipo Habitacion", "Estado", "Nombre empleado"};
		this.mainWindow.getPanelMiddleMainWindow().setDefaultTableModel(titles);
		
		mainWindow.getHotelPersistence().getListHotelRooms().forEach(room -> {
			Object [] row = {room.getRoomNumber(), room.getTypeRoom(), room.getEstado(), room.getEmployeeName()};
			this.mainWindow.getPanelMiddleMainWindow().addRow(row);
		});
		//Solo deja seleccionar un row
				this.mainWindow.getPanelMiddleMainWindow().getTable().setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
				//Seleccion de Row o fila
				this.mainWindow.getPanelMiddleMainWindow().getTable().getSelectionModel().addListSelectionListener(new ListSelectionListener() {	
					@Override
					public void valueChanged(ListSelectionEvent e) {
						if (!e.getValueIsAdjusting() && mainWindow.getPanelMiddleMainWindow().getTable().getSelectedRow() != -1) {
						//	int fila = mainWindow.getPanelMiddleMainWindow().getTable().getSelectedRow();
							//String isbn = mainWindow.getPanelMiddleMainWindow().getTable().getValueAt(fila, 5).toString();
							HotelPersistence.ENTITY_TABLE = "room";
							mainWindow.getPanelRightMainWindow().setVisible(true);
						}
						
					}
				});
	}
	public void loadInfoTableReservation (ETypeFileEnum eTypeFileEnum) {
		mainWindow.getHotelPersistence().setListRoomReservation(null);
		mainWindow.getHotelPersistence().loadFile(eTypeFileEnum);
		this.clearTable();
		
		// Actualizar la cabecera de la tabla
		String[] titles = new String[]{"Codigo Reservacion", "Fecha ingreso", "Fecha de salida", "Nombre cliente", "Numero Habitacion"};
		this.mainWindow.getPanelMiddleMainWindow().setDefaultTableModel(titles);
		
		mainWindow.getHotelPersistence().getListRoomReservation().forEach(reservation -> {
			Object [] row = {reservation.getReservationCode(), reservation.getEntryDate(), reservation.getDepartureDate(), reservation.getCustomerName(), reservation.getRoomNumber()};
			this.mainWindow.getPanelMiddleMainWindow().addRow(row);
		});
		//Solo deja seleccionar un row
		this.mainWindow.getPanelMiddleMainWindow().getTable().setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
		//Seleccion de Row o fila
		this.mainWindow.getPanelMiddleMainWindow().getTable().getSelectionModel().addListSelectionListener(new ListSelectionListener() {	
			@Override
			public void valueChanged(ListSelectionEvent e) {
				if (!e.getValueIsAdjusting() && mainWindow.getPanelMiddleMainWindow().getTable().getSelectedRow() != -1) {
					//int fila = mainWindow.getPanelMiddleMainWindow().getTable().getSelectedRow();
					//String name = mainWindow.getPanelMiddleMainWindow().getTable().getValueAt(fila, 0).toString();
					HotelPersistence.ENTITY_TABLE = "reservation";
					mainWindow.getPanelRightMainWindow().setVisible(true);
				}
				
			}
		});
	}
	public void clearTable() {
		for (int i= (this.mainWindow.getPanelMiddleMainWindow().getDtm().getRowCount() -1); i >= 0; i--) {
			this.mainWindow.getPanelMiddleMainWindow().getDtm().removeRow(i);
		}
	}

}
