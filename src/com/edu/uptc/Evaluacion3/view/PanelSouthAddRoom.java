package com.edu.uptc.Evaluacion3.view;

import java.awt.Color;
import java.awt.FlowLayout;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

public class PanelSouthAddRoom extends JPanel{
	private static final long serialVersionUID = 1L;
	private JButton btnBack;
	private JButton btnAccept;
	private EventsAddRoom eventsAddRoom;
	
	public PanelSouthAddRoom(AddRoom addRoom) {
		setLayout(new FlowLayout());
		//Le asigno margenes
		eventsAddRoom = new EventsAddRoom(addRoom);
		this.setBorder(new EmptyBorder(0,0,50,0));
		this.setBackground(Color.WHITE);
		this.btnBack = new JButton("Volver");
		this.btnBack.setIcon(new ImageIcon("resources/img/icons/back.png"));
		this.btnBack.setActionCommand(EventsAddRoom.GET_BACK);
		this.btnBack.addActionListener(eventsAddRoom);
		
		this.btnAccept = new JButton("Aceptar");
		this.btnAccept.setIcon(new ImageIcon("resources/img/icons/ok.png"));
		this.btnAccept.setActionCommand(EventsAddRoom.ADD_ROOM);
		this.btnAccept.addActionListener(eventsAddRoom);
		
		this.add(btnBack);
		this.add(btnAccept);
	} 
}
