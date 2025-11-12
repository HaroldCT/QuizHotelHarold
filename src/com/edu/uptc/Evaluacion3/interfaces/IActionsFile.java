package com.edu.uptc.Evaluacion3.interfaces;

import com.edu.uptc.Evaluacion3.enums.ETypeFileEnum;

public interface IActionsFile {
	public void loadFile(ETypeFileEnum eTypeFileEnum);
	public void dumpFile(ETypeFileEnum eTypeFileEnum);
}
