package com.ssmp.bean;

//将所有的结果统一封装为Result对象，这样，客户端获取到的就是Result对象。

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Result {

    private  Object obj;   //封装的内容

    private  Integer  code ;   //状态码

    private  String errorMsg;

    public static  Result success(){
        Result result = new Result();
        result.setCode(200);
        return result;
    }

    public static  Result success(Object obj){
        Result result = new Result();
        result.setCode(200);
        result.setObj(obj);
        return result;
    }

    public static  Result fail(Integer code ,String errorMsg){
        Result result = new Result();
        result.setCode(code);
        result.setErrorMsg(errorMsg);
        return result;
    }
}
