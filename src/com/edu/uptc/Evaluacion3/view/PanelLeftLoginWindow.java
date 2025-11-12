package com.edu.uptc.Evaluacion3.view;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.event.ActionListener;
import javax.swing.JPanel;

public class PanelLeftLoginWindow extends JPanel{
	private static final long serialVersionUID = 1L;

	public PanelLeftLoginWindow(LoginWindow loginWindow, ActionListener listener) {
		setLayout(new BorderLayout());
		setPreferredSize(new Dimension(300, getHeight()));
		setBackground(GUIUtils.getPrincipalColor());
		
	}
}
