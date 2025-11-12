package com.edu.uptc.Evaluacion3.view;

import java.awt.BorderLayout;

import javax.swing.JFrame;

import com.edu.uptc.Evaluacion3.persistence.HotelPersistence;


public class LoginWindow extends JFrame{
	private static final long serialVersionUID = 1L;
	
	private PanelLeftLoginWindow panelLeftLoginWindow;
	private PanelRightLoginWindow panelRightLoginWindow;
	private EventsLoginWindow eventsLoginWindow;
	private JFrame parentWindow;
	private HotelPersistence hotelPersistence;
	
	
	public LoginWindow() {
		this(null);
	}

	public LoginWindow(JFrame parent) {
		this.parentWindow = parent;

		setSize(800,400);
		setLocationRelativeTo(null);
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		setLayout(new BorderLayout());
		setResizable(false);

		this.hotelPersistence = new HotelPersistence();
		this.eventsLoginWindow = new EventsLoginWindow(this);
		this.panelLeftLoginWindow = new PanelLeftLoginWindow(this, eventsLoginWindow);
		this.panelRightLoginWindow = new PanelRightLoginWindow(this, eventsLoginWindow);

		this.add(panelLeftLoginWindow, BorderLayout.WEST);
		this.add(panelRightLoginWindow, BorderLayout.EAST);
	}

	public PanelLeftLoginWindow getPanelLeftLoginWindow() {
		return panelLeftLoginWindow;
	}
	public void setPanelLeftLoginWindow(PanelLeftLoginWindow panelLeftLoginWindow) {
		this.panelLeftLoginWindow = panelLeftLoginWindow;
	}
	public PanelRightLoginWindow getPanelRightLoginWindow() {
		return panelRightLoginWindow;
	}
	public void setPanelRightLoginWindow(PanelRightLoginWindow panelRightLoginWindow) {
		this.panelRightLoginWindow = panelRightLoginWindow;
	}
	
	public EventsLoginWindow getEventsLoginWindow() {
		return eventsLoginWindow;
	}

	public void setEventsLoginWindow(EventsLoginWindow eventsLoginWindow) {
		this.eventsLoginWindow = eventsLoginWindow;
	}
	
	public HotelPersistence getHotelPersistence() {
		return hotelPersistence;
	}

	public void setHotelPersistence(HotelPersistence hotelPersistence) {
		this.hotelPersistence = hotelPersistence;
	}

	public JFrame getParentWindow() {
		return parentWindow;
	}

	public static void main(String[] args) {
		LoginWindow loginWindow = new LoginWindow();
		loginWindow.setVisible(true);
	}
}
