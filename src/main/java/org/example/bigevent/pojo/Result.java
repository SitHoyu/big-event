package org.example.bigevent.pojo;

import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.Data;

@NoArgsConstructor
@AllArgsConstructor
@Data
public class Result <T>{
    private Integer code;
    private String msg;
    private T data;

    public static <E> Result<E> success(E data){
        return new Result<>(0, "success", data);
    }

    //不需要传入数据
    public static Result success(){
        return new Result(200, "success", null);
    }

    public static Result fail(String msg){
        return new Result(1, msg, null);
    }

    public static Result parameterFail(String msg){
        return new Result(400, msg, null);
    }
}
