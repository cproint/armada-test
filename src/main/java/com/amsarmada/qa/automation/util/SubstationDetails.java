package com.amsarmada.qa.automation.util;

/**
 * @author mtulugu
 *
 */
/*
 * This is to be used in Rest API Testing to return more than 
 * one value by a method using POJO. Another way is Map
 */
public final class SubstationDetails {
	public String substationId;
	public String sublapId;
	public String sublapName;
	public String substationName;
	public String substationBlock;
	
	public SubstationDetails (String substationId, String sublapId, String sublapName, String substationName, String substationBlock) {
		
		this.substationId = substationId;
		this.sublapId = sublapId;
		this.sublapName = sublapName;
		this.substationName = substationName;
		this.substationBlock = substationBlock;
		
	}

}
