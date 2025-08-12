package com.acro.util;

public class APIResponse {

	private String message;
	private boolean status;
	private Object data;
	public APIResponse(String message, boolean status, Object data) {
		super();
		this.message = message;
		this.status = status;
		this.data = data;
	}
	public APIResponse() {
		super();
		// TODO Auto-generated constructor stub
	}
	public String getMessage() {
		return message;
	}
	public void setMessage(String message) {
		this.message = message;
	}
	public boolean isStatus() {
		return status;
	}
	public void setStatus(boolean status) {
		this.status = status;
	}
	public Object getData() {
		return data;
	}
	public void setData(Object data) {
		this.data = data;
	}
	@Override
	public String toString() {
		return "APIResponse [message=" + message + ", status=" + status + ", data=" + data + "]";
	}
	
	
}
