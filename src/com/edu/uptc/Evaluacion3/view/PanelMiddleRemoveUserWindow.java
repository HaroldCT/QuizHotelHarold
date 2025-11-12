package com.edu.uptc.Evaluacion3.view;

import java.awt.Color;
import java.awt.GridLayout;

import javax.swing.JLabel;
import javax.swing.JPanel;

public class PanelMiddleRemoveUserWindow extends JPanel{
	private static final long serialVersionUID = 1L;
	private JLabel lblReservationCode;
	
	private StyledTextField inputReservationCode;
	
	public PanelMiddleRemoveUserWindow() {
		setLayout(new GridLayout(5,1));
		this.setBackground(Color.WHITE);
		this.lblReservationCode = new JLabel("Codigo de la reservacion");
		
		this.inputReservationCode = new StyledTextField(Boolean.FALSE);
		
		
		this.add(this.lblReservationCode);
		this.add(this.inputReservationCode);
	
		
	}

	public JLabel getLblReservationCode() {
		return lblReservationCode;
	}

	public void setLblReservationCode(JLabel lblReservationCode) {
		this.lblReservationCode = lblReservationCode;
	}

	public StyledTextField getInputReservationCode() {
		return inputReservationCode;
	}

	public void setInputReservationCode(StyledTextField inputReservationCode) {
		this.inputReservationCode = inputReservationCode;
	}
	
}
