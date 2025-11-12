package com.edu.uptc.Evaluacion3.view;

import java.awt.Color;
import java.awt.GridLayout;
import javax.swing.JLabel;
import javax.swing.JPanel;

public class PanelMiddleAddReservation extends JPanel {
	private static final long serialVersionUID = 1L;
	private JLabel lblReservationCode;
    private JLabel lblEntryDate;
    private JLabel lblCustomerName;
    private JLabel lblRoomNumber;
    private JLabel p1;
    private JLabel p2;
    private JLabel p3;
    
    private StyledTextField inputReservationCode;
    private StyledTextField inputEntryDate; 
    private StyledTextField inputCustomerName;
    private StyledTextField inputRoomNumber;
    
    public PanelMiddleAddReservation() {
        setLayout(new GridLayout(12,1));
        this.setBackground(Color.WHITE);
        this.lblReservationCode = new JLabel("Codigo de reservacion");
        this.lblEntryDate = new JLabel("Fecha de ingreso (DD/MM/YYYY)");
        this.lblCustomerName = new JLabel("Nombre del cliente");
        this.lblRoomNumber = new JLabel("Numero de habitacion de la reservacion");
        this.p1 = new JLabel("");
        this.p2 = new JLabel("");
        this.p3 = new JLabel("");
 
        this.inputReservationCode = new StyledTextField(Boolean.FALSE);
        this.inputEntryDate = new StyledTextField(Boolean.FALSE);
        this.inputCustomerName = new StyledTextField(Boolean.FALSE);
        this.inputRoomNumber = new StyledTextField(Boolean.FALSE);

        this.add(this.lblReservationCode);
        this.add(this.inputReservationCode);
        this.add(p1);
        this.add(this.lblEntryDate);
        this.add(this.inputEntryDate);
        this.add(p2);
        this.add(this.lblCustomerName);
        this.add(this.inputCustomerName);
        this.add(p3);
        this.add(this.lblRoomNumber);
        this.add(inputRoomNumber);
    }

	public JLabel getLblReservationCode() {
		return lblReservationCode;
	}

	public void setLblReservationCode(JLabel lblReservationCode) {
		this.lblReservationCode = lblReservationCode;
	}

	public JLabel getLblEntryDate() {
		return lblEntryDate;
	}

	public void setLblEntryDate(JLabel lblEntryDate) {
		this.lblEntryDate = lblEntryDate;
	}

	public JLabel getLblCustomerName() {
		return lblCustomerName;
	}

	public void setLblCustomerName(JLabel lblCustomerName) {
		this.lblCustomerName = lblCustomerName;
	}

	public JLabel getLblRoomNumber() {
		return lblRoomNumber;
	}

	public void setLblRoomNumber(JLabel lblRoomNumber) {
		this.lblRoomNumber = lblRoomNumber;
	}

	public JLabel getP1() {
		return p1;
	}

	public void setP1(JLabel p1) {
		this.p1 = p1;
	}

	public JLabel getP2() {
		return p2;
	}

	public void setP2(JLabel p2) {
		this.p2 = p2;
	}

	public JLabel getP3() {
		return p3;
	}

	public void setP3(JLabel p3) {
		this.p3 = p3;
	}

	public StyledTextField getInputReservationCode() {
		return inputReservationCode;
	}

	public void setInputReservationCode(StyledTextField inputReservationCode) {
		this.inputReservationCode = inputReservationCode;
	}

	public StyledTextField getInputEntryDate() {
		return inputEntryDate;
	}

	public void setInputEntryDate(StyledTextField inputEntryDate) {
		this.inputEntryDate = inputEntryDate;
	}

	public StyledTextField getInputRoomNumber() {
		return inputRoomNumber;
	}

	public void setInputRoomNumber(StyledTextField inputRoomNumber) {
		this.inputRoomNumber = inputRoomNumber;
	}

	public StyledTextField getInputCustomerName() {
		return inputCustomerName;
	}

	public void setInputCustomerName(StyledTextField inputCustomerName) {
		this.inputCustomerName = inputCustomerName;
	}
    
    
	
}
