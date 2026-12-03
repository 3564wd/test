package com.zhihao.metest.data;

import lombok.Data;

@Data
public class Result {
    private int code;
    private String msg;
    private Object data;

    public static Result successs(Object objiec){
        Result result = new Result();
        result.code = 1;
        result.data = objiec;
        result.msg = "wu";
        return result;
    }
    public static Result error(){
        Result result = new Result();
        result.code = 0;
        result.msg = "wu";
        return result;
    }


}
