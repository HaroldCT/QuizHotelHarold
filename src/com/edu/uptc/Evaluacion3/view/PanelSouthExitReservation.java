package com.edu.uptc.Evaluacion3.view;

import java.awt.FlowLayout;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JPanel;

public class PanelSouthExitReservation extends JPanel{
	private static final long serialVersionUID = 1L;
	private JButton btnBack;
	private JButton btnAccept;
	private EventsExitReservation eventsExitReservation;
	public PanelSouthExitReservation (ExitReservation exitReservation) {
		setLayout(new FlowLayout());
		eventsExitReservation = new EventsExitReservation(exitReservation);
		this.btnBack = new JButton("Volver");
		this.btnBack.setIcon(new ImageIcon("resources/img/icons/back.png"));
		this.btnBack.setActionCommand(EventsRemoveReservation.GET_BACK);
		this.btnBack.addActionListener(eventsExitReservation);
		
		this.btnAccept = new JButton("Aceptar");
		this.btnAccept.setIcon(new ImageIcon("resources/img/icons/ok.png"));
		this.btnAccept.setActionCommand(EventsExitReservation.EXIT_RESERVATION);
		this.btnAccept.addActionListener(eventsExitReservation);
		
		this.add(btnBack);
		this.add(btnAccept);
	}
	
}
