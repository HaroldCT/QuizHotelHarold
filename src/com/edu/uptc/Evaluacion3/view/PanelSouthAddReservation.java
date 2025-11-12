package com.edu.uptc.Evaluacion3.view;

import java.awt.Color;
import java.awt.FlowLayout;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

public class PanelSouthAddReservation extends JPanel {
    private static final long serialVersionUID = 1L;
    private JButton btnBack;
    private JButton btnAccept;
    private EventsAddReservation eventsAddReservation;
    
    public PanelSouthAddReservation(AddReservation addReservation) {
        setLayout(new FlowLayout());
        eventsAddReservation = new EventsAddReservation(addReservation);
        this.setBorder(new EmptyBorder(0,0,50,0));
        this.setBackground(Color.WHITE);
        
        this.btnBack = new JButton("Volver");
        this.btnBack.setIcon(new ImageIcon("resources/img/icons/back.png"));
        this.btnBack.setActionCommand(EventsAddReservation.GET_BACK);
        this.btnBack.addActionListener(eventsAddReservation);
        
        this.btnAccept = new JButton("Aceptar");
        this.btnAccept.setIcon(new ImageIcon("resources/img/icons/ok.png"));
        this.btnAccept.setActionCommand(EventsAddReservation.ADD_RESERVATION); 
        this.btnAccept.addActionListener(eventsAddReservation);
        
        this.add(btnBack);
        this.add(btnAccept);
    }
}
