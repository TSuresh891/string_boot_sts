package org.jsp.ums.response_structure;

public class ResponseStructure {
	private int status;
	private String message;
	private Object boby;
	public int getStatus() {
		return status;
	}
	public void setStatus(int status) {
		this.status = status;
	}
	public String getMessage() {
		return message;
	}
	public void setMessage(String message) {
		this.message = message;
	}
	public Object getBoby() {
		return boby;
	}
	public void setBoby(Object boby) {
		this.boby = boby;
	}
	public ResponseStructure() {

	}
	public ResponseStructure(int status, String message, Object boby) {
		super();
		this.status = status;
		this.message = message;
		this.boby = boby;
	}
	
	

}
