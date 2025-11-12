package com.edu.uptc.Evaluacion3.view;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

public class RemoveReservation extends JFrame{
	private static final long serialVersionUID = 1L;
	private JLabel lblTitle;
	private PanelSouthRemoveUserWindow panelSouthRemoveUserWindow;
	private PanelMiddleRemoveUserWindow panelMiddleRemoveUserWindow;
	
	public RemoveReservation() {
		setSize(600,450);
		setLocationRelativeTo(null);
		setDefaultCloseOperation(DISPOSE_ON_CLOSE);
		setResizable(false);
		setLayout(new BorderLayout());
		setBackground(Color.WHITE);
		
		this.panelSouthRemoveUserWindow = new PanelSouthRemoveUserWindow(this);
		this.panelMiddleRemoveUserWindow = new PanelMiddleRemoveUserWindow();
		
		JPanel panelNorth = new JPanel();
		
		this.lblTitle = new JLabel("Eliminar Usuario");
		Font fontAux = lblTitle.getFont();
		Font fontTitle = new Font(fontAux.getName(), Font.BOLD, 24);
		this.lblTitle.setFont(fontTitle);
		this.lblTitle.setBorder(new EmptyBorder(15,0,15,0));
		
		panelNorth.add(lblTitle);
		panelNorth.setBackground(Color.WHITE);
		
		this.add(panelNorth, BorderLayout.NORTH);
		this.add(panelMiddleRemoveUserWindow,BorderLayout.CENTER);
		this.add(panelSouthRemoveUserWindow, BorderLayout.SOUTH);
	}
	public static void main(String[] args) {
		RemoveReservation removeReservation = new RemoveReservation();
		removeReservation.setVisible(true);
	}
	public JLabel getLblTitle() {
		return lblTitle;
	}
	public void setLblTitle(JLabel lblTitle) {
		this.lblTitle = lblTitle;
	}
	public PanelSouthRemoveUserWindow getPanelSouthRemoveUserWindow() {
		return panelSouthRemoveUserWindow;
	}
	public void setPanelSouthRemoveUserWindow(PanelSouthRemoveUserWindow panelSouthRemoveUserWindow) {
		this.panelSouthRemoveUserWindow = panelSouthRemoveUserWindow;
	}
	public PanelMiddleRemoveUserWindow getPanelMiddleRemoveUserWindow() {
		return panelMiddleRemoveUserWindow;
	}
	public void setPanelMiddleRemoveUserWindow(PanelMiddleRemoveUserWindow panelMiddleRemoveUserWindow) {
		this.panelMiddleRemoveUserWindow = panelMiddleRemoveUserWindow;
	}
	
}
