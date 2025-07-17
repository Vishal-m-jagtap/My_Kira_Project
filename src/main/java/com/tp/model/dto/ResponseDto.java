package com.tp.model.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class ResponseDto<T> {
    private Integer status;
    private String message;
    private T data;
<<<<<<< HEAD
}
=======
}
>>>>>>> 1693689114eceaefc96327e6167d8e8f9cf363a7
