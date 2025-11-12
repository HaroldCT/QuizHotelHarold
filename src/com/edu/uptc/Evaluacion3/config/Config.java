package com.edu.uptc.Evaluacion3.config;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Objects;
import java.util.Properties;

public class Config {

	private static Config config;
	private String pathFile;
	private String nameFilePlain;
	private String nameFileJSONRoom;
	private String nameFileJSONReservation;
	private Properties properties;
	
	public Config() {
		this.properties = new Properties();
		try (FileInputStream entrada = new FileInputStream("resources/config/appConfig.properties")){
			properties.load(entrada);
			this.pathFile = properties.getProperty("app.config.path.files");
			this.nameFilePlain = properties.getProperty("app.config.path.file.name.txt");
			this.nameFileJSONRoom = properties.getProperty("app.config.path.file.name.room.json");
			this.nameFileJSONReservation = properties.getProperty("app.config.path.file.name.reservation.json");
		} catch (IOException ex) {
			System.err.println("Error al cargar el archivo properties de configuracion: "+ ex.getMessage());
			
		}
		
	}
	
	public static Config getInstance() {
		if (Objects.isNull(config)) {
			config = new Config();
		}
		return config;
	}

	public String getPathFile() {
		return pathFile;
	}

	public void setPathFile(String pathFile) {
		this.pathFile = pathFile;
	}

	public String getNameFilePlain() {
		return nameFilePlain;
	}

	public void setNameFilePlain(String nameFilePlain) {
		this.nameFilePlain = nameFilePlain;
	}

	public String getNameFileJSONRoom() {
		return nameFileJSONRoom;
	}

	public void setNameFileJSONRoom(String nameFileJSONRoom) {
		this.nameFileJSONRoom = nameFileJSONRoom;
	}

	public String getNameFileJSONReservation() {
		return nameFileJSONReservation;
	}

	public void setNameFileJSONReservation(String nameFileJSONReservation) {
		this.nameFileJSONReservation = nameFileJSONReservation;
	}

	public Properties getProperties() {
		return properties;
	}

	public void setProperties(Properties properties) {
		this.properties = properties;
	}

	
	
	
	
	
}
