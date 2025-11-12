package com.edu.uptc.Evaluacion3.view;

import javax.swing.ImageIcon;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;

public class OptionBar extends JMenuBar {
    private static long serialVersionUID = 1L;
    private EventsMainWindow eventsMainWindow;
    
    private JMenu optionMenuRoom;
    private JMenu optionMenuReservation;
    private JMenu optionImport;
    
    private JMenuItem optionCreateRoom;
    private JMenuItem optionCreateReservation;
    private JMenuItem optionExitReservation;
    private JMenuItem optionDeleteReservation;
    private JMenuItem optionImportRoom;
    private JMenuItem optionImportReservation;
    
    public OptionBar(MainWindow mainWindow) {
        this.eventsMainWindow = new EventsMainWindow(mainWindow);
        
        this.optionMenuRoom = new JMenu("Habitaciones");
        this.optionMenuReservation = new JMenu("Reservaciones");
        this.optionImport = new JMenu("Importar");
        this.optionImport.setIcon(new ImageIcon("resources/img/icons/load.png"));
        

        this.optionCreateRoom = new JMenuItem("Agregar habitacion");
        this.optionCreateRoom.setActionCommand(EventsMainWindow.ADD_ROOM);
        this.optionCreateRoom.addActionListener(eventsMainWindow);
        
     
        this.optionCreateReservation = new JMenuItem("Agregar reservacion");
        this.optionCreateReservation.setActionCommand(EventsMainWindow.ADD_RESERVATION);
        this.optionCreateReservation.addActionListener(eventsMainWindow);
        
        this.optionExitReservation = new JMenuItem("Salida de reservacion");
        this.optionExitReservation.setActionCommand(EventsMainWindow.EXIT_RESERVATION);
        this.optionExitReservation.addActionListener(eventsMainWindow);
        
        this.optionDeleteReservation = new JMenuItem("Eliminar reservacion");
        this.optionDeleteReservation.setActionCommand(EventsMainWindow.REMOVE_RESERVATION);
        this.optionDeleteReservation.addActionListener(eventsMainWindow);
        

        this.optionImportRoom = new JMenuItem("Importar habitaciones");
        this.optionImportRoom.setActionCommand(EventsMainWindow.LOAD_ROOM_JSON);
        this.optionImportRoom.addActionListener(eventsMainWindow);
        
        this.optionImportReservation = new JMenuItem("Importar reservaciones");
        this.optionImportReservation.setActionCommand(EventsMainWindow.LOAD_RESERVATION_JSON);
        this.optionImportReservation.addActionListener(eventsMainWindow);
        
        // Agregar items a los menús
        this.optionMenuRoom.add(optionCreateRoom);
        this.optionMenuReservation.add(optionCreateReservation);
        this.optionMenuReservation.add(optionExitReservation);
        this.optionMenuReservation.add(optionDeleteReservation);
        this.optionImport.add(optionImportRoom);
        this.optionImport.add(optionImportReservation);
        
        // Agregar menús a la barra
        this.add(optionMenuRoom);
        this.add(optionMenuReservation);
        this.add(optionImport);
    }

	public EventsMainWindow getEventsMainWindow() {
		return eventsMainWindow;
	}

	public void setEventsMainWindow(EventsMainWindow eventsMainWindow) {
		this.eventsMainWindow = eventsMainWindow;
	}

	public JMenu getOptionMenuRoom() {
		return optionMenuRoom;
	}

	public void setOptionMenuRoom(JMenu optionMenuRoom) {
		this.optionMenuRoom = optionMenuRoom;
	}

	public JMenu getOptionMenuReservation() {
		return optionMenuReservation;
	}

	public void setOptionMenuReservation(JMenu optionMenuReservation) {
		this.optionMenuReservation = optionMenuReservation;
	}

	public JMenu getOptionImport() {
		return optionImport;
	}

	public void setOptionImport(JMenu optionImport) {
		this.optionImport = optionImport;
	}

	public JMenuItem getOptionCreateRoom() {
		return optionCreateRoom;
	}

	public void setOptionCreateRoom(JMenuItem optionCreateRoom) {
		this.optionCreateRoom = optionCreateRoom;
	}

	public JMenuItem getOptionCreateReservation() {
		return optionCreateReservation;
	}

	public void setOptionCreateReservation(JMenuItem optionCreateReservation) {
		this.optionCreateReservation = optionCreateReservation;
	}

	public JMenuItem getOptionExitReservation() {
		return optionExitReservation;
	}

	public void setOptionExitReservation(JMenuItem optionExitReservation) {
		this.optionExitReservation = optionExitReservation;
	}

	public JMenuItem getOptionDeleteReservation() {
		return optionDeleteReservation;
	}

	public void setOptionDeleteReservation(JMenuItem optionDeleteReservation) {
		this.optionDeleteReservation = optionDeleteReservation;
	}

	public JMenuItem getOptionImportRoom() {
		return optionImportRoom;
	}

	public void setOptionImportRoom(JMenuItem optionImportRoom) {
		this.optionImportRoom = optionImportRoom;
	}

	public JMenuItem getOptionImportReservation() {
		return optionImportReservation;
	}

	public void setOptionImportReservation(JMenuItem optionImportReservation) {
		this.optionImportReservation = optionImportReservation;
	}

	

}
