package com.edu.uptc.Evaluacion3.view;

import java.awt.GridLayout;
import javax.swing.JButton;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import com.edu.uptc.Evaluacion3.persistence.HotelPersistence;

public class PanelRightMainWindow extends JPanel {
    private static final long serialVersionUID = 1L;
    private EventsMainWindow eventsMainWindow;
    private JButton btnSeeMore;
    private JButton btnUpdate;
    private JButton btnDelete;
    
    public PanelRightMainWindow(MainWindow mainWindow) {
        this.eventsMainWindow = new EventsMainWindow(mainWindow);
        setBorder(new EmptyBorder(200,15,0,15));
        setLayout(new GridLayout(14,1));
        
        this.btnSeeMore = new JButton("Ver mas");
        this.btnUpdate = new JButton("Actualizar");
        this.btnDelete = new JButton("Eliminar");
        
 
        this.btnSeeMore.addActionListener(e -> {
            if ("room".equals(HotelPersistence.ENTITY_TABLE)) {
                eventsMainWindow.actionPerformed(
                    new java.awt.event.ActionEvent(btnSeeMore, 0, EventsMainWindow.SEE_MORE_ROOM));
            } else if ("reservation".equals(HotelPersistence.ENTITY_TABLE)) {
                eventsMainWindow.actionPerformed(
                    new java.awt.event.ActionEvent(btnSeeMore, 0, EventsMainWindow.SEE_MORE_RESERVATION));
            }
        });
        
        this.btnUpdate.addActionListener(e -> {
            if ("room".equals(HotelPersistence.ENTITY_TABLE)) {
                eventsMainWindow.actionPerformed(
                    new java.awt.event.ActionEvent(btnUpdate, 0, EventsMainWindow.UPDATE_ROOM));
            } else if ("reservation".equals(HotelPersistence.ENTITY_TABLE)) {
                eventsMainWindow.actionPerformed(
                    new java.awt.event.ActionEvent(btnUpdate, 0, EventsMainWindow.UPDATE_RESERVATION));
            }
        });
        
        this.btnDelete.addActionListener(e -> {
            if ("reservation".equals(HotelPersistence.ENTITY_TABLE)) {
                eventsMainWindow.actionPerformed(
                    new java.awt.event.ActionEvent(btnDelete, 0, EventsMainWindow.DELETE_RESERVATION));
            }
        });
        
        this.add(btnSeeMore);
        this.add(btnUpdate);
        this.add(btnDelete);
    }



	public JButton getBtnSeeMore() {
		return btnSeeMore;
	}

	public void setBtnSeeMore(JButton btnSeeMore) {
		this.btnSeeMore = btnSeeMore;
	}

	public JButton getBtnUpdate() {
		return btnUpdate;
	}

	public void setBtnUpdate(JButton btnUpdate) {
		this.btnUpdate = btnUpdate;
	}

	public JButton getBtnDelete() {
		return btnDelete;
	}

	public void setBtnDelete(JButton btnDelete) {
		this.btnDelete = btnDelete;
	}
	
	
}
