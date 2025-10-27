package org.google.linkedin.response_structure;

public class ResponseStructure {
	private int id;
	private String message;
	private Object body;
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getMessage() {
		return message;
	}
	public void setMessage(String message) {
		this.message = message;
	}
	public Object getBody() {
		return body;
	}
	public void setBody(Object body) {
		this.body = body;
	}
	public ResponseStructure(int id, String message, Object body) {
		super();
		this.id = id;
		this.message = message;
		this.body = body;
	}
	public ResponseStructure() {
		super();
		
	}
	
	

}
