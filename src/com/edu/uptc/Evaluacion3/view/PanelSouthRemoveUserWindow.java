package com.edu.uptc.Evaluacion3.view;

import java.awt.FlowLayout;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JPanel;

public class PanelSouthRemoveUserWindow extends JPanel{
	private static final long serialVersionUID = 1L;
	private JButton btnBack;
	private JButton btnAccept;
	private EventsRemoveReservation eventsRemoveReservation;
	public PanelSouthRemoveUserWindow (RemoveReservation removeReservation) {
		setLayout(new FlowLayout());
		eventsRemoveReservation = new EventsRemoveReservation(removeReservation);
		this.btnBack = new JButton("Volver");
		this.btnBack.setIcon(new ImageIcon("resources/img/icons/back.png"));
		this.btnBack.setActionCommand(EventsRemoveReservation.GET_BACK);
		this.btnBack.addActionListener(eventsRemoveReservation);
		
		this.btnAccept = new JButton("Aceptar");
		this.btnAccept.setIcon(new ImageIcon("resources/img/icons/ok.png"));
		this.btnAccept.setActionCommand(EventsRemoveReservation.REMOVE_RESERVATION);
		this.btnAccept.addActionListener(eventsRemoveReservation);
		
		this.add(btnBack);
		this.add(btnAccept);
	}
	
}
