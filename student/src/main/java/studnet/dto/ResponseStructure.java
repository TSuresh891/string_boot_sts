package studnet.dto;

import java.util.List;

import lombok.Data;
import studnet.entity.Student;

@Data
public class ResponseStructure<T> {
	private int StatusCode;
	private String Message;
    private T data;	

}
