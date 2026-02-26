package com.ljcds.demo.entity;

import java.util.List;

public class OnestyleDetailVO {
	private String NAME;
	private String NUMBER;
	private List<OnestyleDescriptionItems> DESCRIPTIONITEMS;
	public String getNAME() {
		return NAME;
	}
	public void setNAME(String nAME) {
		NAME = nAME;
	}
	public String getNUMBER() {
		return NUMBER;
	}
	public void setNUMBER(String nUMBER) {
		NUMBER = nUMBER;
	}
	public List<OnestyleDescriptionItems> getDESCRIPTIONITEMS() {
		return DESCRIPTIONITEMS;
	}
	public void setDESCRIPTIONITEMS(List<OnestyleDescriptionItems> dESCRIPTIONITEMS) {
		DESCRIPTIONITEMS = dESCRIPTIONITEMS;
	}
}