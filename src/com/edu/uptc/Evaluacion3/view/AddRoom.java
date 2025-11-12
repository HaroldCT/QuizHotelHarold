package com.edu.uptc.Evaluacion3.view;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

public class AddRoom extends JFrame{
	private static final long serialVersionUID = 1L;
	private JLabel lblTitle;
	private PanelSouthAddRoom panelSouthAddRoom;
	private PanelMiddleAddRoom panelMiddleAddRoom;
	
	public AddRoom() {
		setSize(600,450);
		setLocationRelativeTo(null);
		setDefaultCloseOperation(DISPOSE_ON_CLOSE);
		setResizable(false);
		setLayout(new BorderLayout());
		setBackground(Color.WHITE);
		
		this.panelMiddleAddRoom = new PanelMiddleAddRoom();
		this.panelSouthAddRoom = new PanelSouthAddRoom(this);
		
		JPanel panelNorth = new JPanel();
		
		this.lblTitle = new JLabel("Agregar Habitacion");
		Font fontAux = lblTitle.getFont();
		Font fontTitle = new Font(fontAux.getName(), Font.BOLD, 24);
		this.lblTitle.setFont(fontTitle);
		this.lblTitle.setBorder(new EmptyBorder(15,0,15,0));
		
		panelNorth.add(this.lblTitle);
		panelNorth.setBackground(Color.WHITE);
		
		this.add(panelSouthAddRoom, BorderLayout.SOUTH);
		this.add(panelMiddleAddRoom, BorderLayout.CENTER);
		this.add(panelNorth, BorderLayout.NORTH);
	}
	public static void main(String[] args) {
		AddRoom addRoom = new AddRoom();
		addRoom.setVisible(true);
	}
	public JLabel getLblTitle() {
		return lblTitle;
	}
	public void setLblTitle(JLabel lblTitle) {
		this.lblTitle = lblTitle;
	}
	public PanelSouthAddRoom getPanelSouthAddRoom() {
		return panelSouthAddRoom;
	}
	public void setPanelSouthAddRoom(PanelSouthAddRoom panelSouthAddRoom) {
		this.panelSouthAddRoom = panelSouthAddRoom;
	}
	public PanelMiddleAddRoom getPanelMiddleAddRoom() {
		return panelMiddleAddRoom;
	}
	public void setPanelMiddleAddRoom(PanelMiddleAddRoom panelMiddleAddRoom) {
		this.panelMiddleAddRoom = panelMiddleAddRoom;
	}
	
	
}
