package userManagememt.dto;

import lombok.Data;

@Data
public class ResponseStructure<T> {
	private String message;
	private int statusCode;
	private T data;

}
