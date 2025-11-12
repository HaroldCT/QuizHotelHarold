package com.edu.uptc.Evaluacion3.view;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import com.edu.uptc.Evaluacion3.enums.ETypeFileEnum;
import com.edu.uptc.Evaluacion3.model.Usuario;

public class EventsLoginWindow implements ActionListener{

	static final String VALIDATE_LOGIN = "VALIDATE_LOGIN";
	private LoginWindow loginWindow;

	public EventsLoginWindow(LoginWindow loginWindow) {
		this.loginWindow = loginWindow;
		this.loginWindow.getHotelPersistence().loadFile(ETypeFileEnum.FILE_PLAIN);
	}
	
	@Override
	public void actionPerformed(ActionEvent e) {
		switch(e.getActionCommand()) {
		case VALIDATE_LOGIN: {
			String nameUser = this.loginWindow.getPanelRightLoginWindow().getInputUserName().getText();
			String password = loginWindow.getPanelRightLoginWindow().getInputPassword().getText();
			
			if (Boolean.TRUE.equals(loginWindow.getHotelPersistence().findUser(new Usuario(nameUser, password)))) {
				loginWindow.setVisible(false);
				this.loginWindow.getPanelRightLoginWindow().getMainWindow().setVisible(true); 
				this.loginWindow.getPanelRightLoginWindow().getLblMessageError().setVisible(false);
			}else {
				this.loginWindow.getPanelRightLoginWindow().getLblMessageError().setVisible(true);
			}
			break;
			
			}
		}
	}
}
