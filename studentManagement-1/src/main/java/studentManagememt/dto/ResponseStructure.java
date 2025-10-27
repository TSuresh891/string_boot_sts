package studentManagememt.dto;

import lombok.Data;

@Data
public class ResponseStructure<T> {
	private String message;
	private Integer statusCode;
	private T data;

}
