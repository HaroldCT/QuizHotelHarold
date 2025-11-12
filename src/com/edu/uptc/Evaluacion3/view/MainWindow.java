package com.edu.uptc.Evaluacion3.view;

import java.awt.BorderLayout;
import javax.swing.JFrame;
import com.edu.uptc.Evaluacion3.enums.ETypeFileEnum;
import com.edu.uptc.Evaluacion3.persistence.HotelPersistence;

public class MainWindow extends JFrame{
	private static final long serialVersionUID = 1L;
	private OptionBar optionBar;
	private PanelNorthMainWindow panelNorthMainWindow;
	private PanelMiddleMainWindow panelMiddleMainWindow;
	private PanelRightMainWindow panelRightMainWindow;
	private AddRoom addRoom;
	private AddReservation addReservation;
	private ExitReservation exitReservation;
	private RemoveReservation removeReservation;
	private EventsMainWindow eventsMainWindow;
	private HotelPersistence hotelPersistence;

	public MainWindow() {
		setSize(1041,800);
		setLocationRelativeTo(null);
		setResizable(false);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

		this.eventsMainWindow = new EventsMainWindow(this);
		this.hotelPersistence = new HotelPersistence();
		this.hotelPersistence.loadFile(ETypeFileEnum.JSONRoom);
		this.hotelPersistence.loadFile(ETypeFileEnum.JSONReservation);

		this.optionBar = new OptionBar(this);
		this.panelNorthMainWindow = new PanelNorthMainWindow(this);
		this.panelMiddleMainWindow = new PanelMiddleMainWindow(this);
		this.panelRightMainWindow = new PanelRightMainWindow(this);
		this.setJMenuBar(optionBar);
		this.add(panelNorthMainWindow, BorderLayout.NORTH);
		this.add(panelMiddleMainWindow, BorderLayout.CENTER);
		this.add(panelRightMainWindow, BorderLayout.EAST);
		this.panelRightMainWindow.setVisible(false);
		this.addRoom = new AddRoom();
		this.addReservation = new AddReservation();
		this.exitReservation = new ExitReservation();
		this.removeReservation = new RemoveReservation();

		
	}


	public static void main(String[] args) {
		MainWindow mainWindow = new MainWindow();
		mainWindow.setVisible(true);
	}


	public OptionBar getOptionBar() {
		return optionBar;
	}


	public void setOptionBar(OptionBar optionBar) {
		this.optionBar = optionBar;
	}


	public PanelNorthMainWindow getPanelNorthMainWindow() {
		return panelNorthMainWindow;
	}


	public void setPanelNorthMainWindow(PanelNorthMainWindow panelNorthMainWindow) {
		this.panelNorthMainWindow = panelNorthMainWindow;
	}


	public PanelMiddleMainWindow getPanelMiddleMainWindow() {
		return panelMiddleMainWindow;
	}


	public void setPanelMiddleMainWindow(PanelMiddleMainWindow panelMiddleMainWindow) {
		this.panelMiddleMainWindow = panelMiddleMainWindow;
	}


	public PanelRightMainWindow getPanelRightMainWindow() {
		return panelRightMainWindow;
	}


	public void setPanelRightMainWindow(PanelRightMainWindow panelRightMainWindow) {
		this.panelRightMainWindow = panelRightMainWindow;
	}


	public AddRoom getAddRoom() {
		return addRoom;
	}


	public void setAddRoom(AddRoom addRoom) {
		this.addRoom = addRoom;
	}


	public AddReservation getAddReservation() {
		return addReservation;
	}


	public void setAddReservation(AddReservation addReservation) {
		this.addReservation = addReservation;
	}


	public ExitReservation getExitReservation() {
		return exitReservation;
	}


	public void setExitReservation(ExitReservation exitReservation) {
		this.exitReservation = exitReservation;
	}


	public RemoveReservation getRemoveReservation() {
		return removeReservation;
	}


	public void setRemoveReservation(RemoveReservation removeReservation) {
		this.removeReservation = removeReservation;
	}


	public EventsMainWindow getEventsMainWindow() {
		return eventsMainWindow;
	}


	public void setEventsMainWindow(EventsMainWindow eventsMainWindow) {
		this.eventsMainWindow = eventsMainWindow;
	}


	public HotelPersistence getHotelPersistence() {
		return hotelPersistence;
	}


	public void setHotelPersistence(HotelPersistence hotelPersistence) {
		this.hotelPersistence = hotelPersistence;
	}

	
}