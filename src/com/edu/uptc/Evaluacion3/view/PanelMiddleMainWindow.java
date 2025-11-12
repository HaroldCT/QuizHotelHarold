package com.edu.uptc.Evaluacion3.view;

import java.awt.GridLayout;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;

public class PanelMiddleMainWindow extends JPanel{
	private static final long serialVersionUID = 1L;
	
	private DefaultTableModel dtm;
	private JTable table;
	private DefaultTableModel dtm1;
	private JTable table1;
	private MainWindow mainWindow;
	
	public PanelMiddleMainWindow(MainWindow mainWindow) {
		setLayout(new GridLayout(1,1));
		setBorder(new EmptyBorder(40,10,10,10));
		this.buildComponents();
		this.addComponents();
		this.mainWindow = mainWindow;
		
	}
	public void buildComponents() {
		Object [] row = {};
		dtm = new DefaultTableModel(row,0);
		table = new JTable(dtm);
	}
	public void setDefaultTableModel(String[] titles) {
		dtm = new DefaultTableModel(titles,0);
		this.table.setModel(dtm);
	}
	public void addComponents() {
		this.add(new JScrollPane(table));
	}
	public void addRow(Object[] row) {
		dtm.addRow(row);
	}
	public DefaultTableModel getDtm() {
		return dtm;
	}
	public void setDtm(DefaultTableModel dtm) {
		this.dtm = dtm;
	}
	public JTable getTable() {
		return table;
	}
	public void setTable(JTable table) {
		this.table = table;
	}
	

}
