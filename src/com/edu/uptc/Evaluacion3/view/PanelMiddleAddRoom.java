package com.edu.uptc.Evaluacion3.view;

import java.awt.Color;
import java.awt.GridLayout;

import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JPanel;

public class PanelMiddleAddRoom extends JPanel {
    private JLabel lblRoomNumber;
    private JLabel lblTypeRoom;
    private JLabel lblEmployeeName;
    private JLabel p1;
    private JLabel p2;
    
    private StyledTextField inputRoomNumber;
    private JComboBox<String> inputTypeRoom; 
    private StyledTextField inputEmployeeName;
    
    public PanelMiddleAddRoom() {
        setLayout(new GridLayout(10,1));
        this.setBackground(Color.WHITE);
        this.lblRoomNumber = new JLabel("Numero de habitacion");
        this.lblTypeRoom = new JLabel("Tipo de habitacion");
        this.lblEmployeeName = new JLabel("Nombre del empleado");
        this.p1 = new JLabel("");
        this.p2 = new JLabel("");
 
        this.inputRoomNumber = new StyledTextField(Boolean.FALSE);
        
       
        String[] opciones = {"SimpleRoom", "DoubleRoom", "SuiteRoom"};
        this.inputTypeRoom = new JComboBox<>(opciones);
        
        this.inputEmployeeName = new StyledTextField(Boolean.FALSE);

        this.add(this.lblRoomNumber);
        this.add(this.inputRoomNumber);
        this.add(p1);
        this.add(this.lblTypeRoom);
        this.add(this.inputTypeRoom);
        this.add(p2);
        this.add(this.lblEmployeeName);
        this.add(this.inputEmployeeName);
        
        
    }
    
    public String getRoomNumber() {
        return inputRoomNumber.getText();
    }

    public String getTypeRoom() {
        return (String) inputTypeRoom.getSelectedItem();
    }

    public String getEmployeeName() {
        return inputEmployeeName.getText();
    }
    
    public String getSelectedRoomType() {
        return (String) inputTypeRoom.getSelectedItem();
    }

	public JLabel getLblRoomNumber() {
		return lblRoomNumber;
	}

	public void setLblRoomNumber(JLabel lblRoomNumber) {
		this.lblRoomNumber = lblRoomNumber;
	}

	public JLabel getLblTypeRoom() {
		return lblTypeRoom;
	}

	public void setLblTypeRoom(JLabel lblTypeRoom) {
		this.lblTypeRoom = lblTypeRoom;
	}

	public JLabel getLblEmployeeName() {
		return lblEmployeeName;
	}

	public void setLblEmployeeName(JLabel lblEmployeeName) {
		this.lblEmployeeName = lblEmployeeName;
	}

	public StyledTextField getInputRoomNumber() {
		return inputRoomNumber;
	}

	public void setInputRoomNumber(StyledTextField inputRoomNumber) {
		this.inputRoomNumber = inputRoomNumber;
	}

	public JComboBox<String> getInputTypeRoom() {
		return inputTypeRoom;
	}

	public void setInputTypeRoom(JComboBox<String> inputTypeRoom) {
		this.inputTypeRoom = inputTypeRoom;
	}

	public StyledTextField getInputEmployeeName() {
		return inputEmployeeName;
	}

	public void setInputEmployeeName(StyledTextField inputEmployeeName) {
		this.inputEmployeeName = inputEmployeeName;
	}


	
	
}
