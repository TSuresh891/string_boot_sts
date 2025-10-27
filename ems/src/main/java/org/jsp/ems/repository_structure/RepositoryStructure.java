package org.jsp.ems.repository_structure;

import java.util.Objects;

public class RepositoryStructure {
	private  int status;
	private String message;
	private Object obj;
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
	public Object getObj() {
		return obj;
	}
	public void setObj(Object obj) {
		this.obj = obj;
	}
	public RepositoryStructure(int status, String message, Object obj) {
		super();
		this.status = status;
		this.message = message;
		this.obj = obj;
	}
	public RepositoryStructure() {
		super();
		// TODO Auto-generated constructor stub
	}
	@Override
	public String toString() {
		return "RepositoryStructure [status=" + status + ", message=" + message + ", obj=" + obj + "]";
	}
	@Override
	public int hashCode() {
		return Objects.hash(message, obj, status);
	}
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		RepositoryStructure other = (RepositoryStructure) obj;
		return Objects.equals(message, other.message) && Objects.equals(this.obj, other.obj) && status == other.status;
	}
	

}
