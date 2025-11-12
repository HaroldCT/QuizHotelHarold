package com.edu.uptc.Evaluacion3.view;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

public class ExitReservation extends JFrame{
	private static final long serialVersionUID = 1L;
	private JLabel lblTitle;
	private PanelSouthExitReservation panelSouthExitReservation;
	private PanelMiddleExitReservation panelMiddleExitReservation;
	
	public ExitReservation() {
		setSize(600,450);
		setLocationRelativeTo(null);
		setDefaultCloseOperation(DISPOSE_ON_CLOSE);
		setResizable(false);
		setLayout(new BorderLayout());
		setBackground(Color.WHITE);
		
		this.panelSouthExitReservation = new PanelSouthExitReservation(this);
		this.panelMiddleExitReservation = new PanelMiddleExitReservation();
		
		JPanel panelNorth = new JPanel();
		
		this.lblTitle = new JLabel("Salida de reservacion");
		Font fontAux = lblTitle.getFont();
		Font fontTitle = new Font(fontAux.getName(), Font.BOLD, 24);
		this.lblTitle.setFont(fontTitle);
		this.lblTitle.setBorder(new EmptyBorder(15,0,15,0));
		
		panelNorth.add(lblTitle);
		panelNorth.setBackground(Color.WHITE);
		
		this.add(panelNorth, BorderLayout.NORTH);
		this.add(panelMiddleExitReservation,BorderLayout.CENTER);
		this.add(panelSouthExitReservation, BorderLayout.SOUTH);
	}
	public static void main(String[] args) {
		ExitReservation removeReservation = new ExitReservation();
		removeReservation.setVisible(true);
	}
	public JLabel getLblTitle() {
		return lblTitle;
	}
	public void setLblTitle(JLabel lblTitle) {
		this.lblTitle = lblTitle;
	}
	public PanelSouthExitReservation getPanelSouthExitReservation() {
		return panelSouthExitReservation;
	}
	public void setPanelSouthExitReservation(PanelSouthExitReservation panelSouthExitReservation) {
		this.panelSouthExitReservation = panelSouthExitReservation;
	}
	public PanelMiddleExitReservation getPanelMiddleExitReservation() {
		return panelMiddleExitReservation;
	}
	public void setPanelMiddleExitReservation(PanelMiddleExitReservation panelMiddleExitReservation) {
		this.panelMiddleExitReservation = panelMiddleExitReservation;
	}
	
	
}
