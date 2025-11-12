package com.edu.uptc.Evaluacion3.view;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

public class AddReservation extends JFrame{
	private static final long serialVersionUID = 1L;
	private JLabel lblTitle;
	private PanelSouthAddReservation panelSouthAddReservation;
	private PanelMiddleAddReservation panelMiddleAddReservation;
	
	public AddReservation() {
		setSize(600,450);
		setLocationRelativeTo(null);
		setDefaultCloseOperation(DISPOSE_ON_CLOSE);
		setResizable(false);
		setLayout(new BorderLayout());
		setBackground(Color.WHITE);
		
		this.panelMiddleAddReservation = new PanelMiddleAddReservation();
		this.panelSouthAddReservation = new PanelSouthAddReservation(this);
		
		JPanel panelNorth = new JPanel();
		
		this.lblTitle = new JLabel("Agregar Reservacion");
		Font fontAux = lblTitle.getFont();
		Font fontTitle = new Font(fontAux.getName(), Font.BOLD, 24);
		this.lblTitle.setFont(fontTitle);
		this.lblTitle.setBorder(new EmptyBorder(15,0,15,0));
		
		panelNorth.add(this.lblTitle);
		panelNorth.setBackground(Color.WHITE);
		
		this.add(panelSouthAddReservation, BorderLayout.SOUTH);
		this.add(panelMiddleAddReservation, BorderLayout.CENTER);
		this.add(panelNorth, BorderLayout.NORTH);
	}
	public static void main(String[] args) {
		AddReservation addRoom = new AddReservation();
		addRoom.setVisible(true);
	}
	public JLabel getLblTitle() {
		return lblTitle;
	}
	public void setLblTitle(JLabel lblTitle) {
		this.lblTitle = lblTitle;
	}
	public PanelSouthAddReservation getPanelSouthAddReservation() {
		return panelSouthAddReservation;
	}
	public void setPanelSouthAddReservation(PanelSouthAddReservation panelSouthAddReservation) {
		this.panelSouthAddReservation = panelSouthAddReservation;
	}
	public PanelMiddleAddReservation getPanelMiddleAddReservation() {
		return panelMiddleAddReservation;
	}
	public void setPanelMiddleAddReservation(PanelMiddleAddReservation panelMiddleAddReservation) {
		this.panelMiddleAddReservation = panelMiddleAddReservation;
	}
	
	
}
