package com.edu.obwiki_end.common;

import lombok.Data;
import lombok.ToString;


@ToString
@Data
public class Result<T>{

    /**
     * 返回的状态码
     */
    private Integer code;
    /**
     * 返回的消息
     */
    private String message;
    /**
     * 返回的数据
     */
    private T data;

    /* 构造方法属性赋值 get获取 */
    public Result(ResultStatus resultStatus, T data){
        this.code = resultStatus.getCode();
        this.message = resultStatus.getMessage();
        this.data = data;
    }


    public Result(Integer code, String message, T data) {
        this.code = code;
        this.message = message;
        this.data = data;
    }
    /**
     * 返回成功，还有返回数据
     */
    public static <T> Result success(T data){
        //调用构造方法  进行属性赋值  给到该类的属性  属性就有值了
        return  new Result<>(ResultStatus.SUCCESS,data);
    }


    public static <T> Result<T> success(ResultStatus resultStatus,T data){
        return  new Result<T>(resultStatus,data);
    }

    /* 返回带有消息和数据的成功信息
     * @param message
     * @param data
     * @param <T>
     * @return
     */
    public static <T> Result<T> success(String message, T data) {
        return new Result<>(ResultStatus.SUCCESS.getCode(), message, data);
    }

     /* 返回成功，带有自定义状态码、消息和数据
     * @param code
     * @param message
     * @param data
     * @param <T>
     * @return
     */
    public static <T> Result<T> success(Integer code, String message, T data) {
        return new Result<>(code, message, data);
    }


    //public static Result failure(){
    //    return  new Result(ResultStatus.SERVER_ERROR,null);
    //}
    public static <T> Result<T> failure(){
        return  new Result<T>(ResultStatus.SERVER_ERROR,null);
    }

    /**
     * 返回带有数据的失败信息

     */
    public static <T> Result<T> failure(T data){
        return  new Result<T>(ResultStatus.SERVER_ERROR,data);
    }

     /* 返回失败，带有消息
     */
    public static Result<?> failure(String message) {
        return new Result<>(ResultStatus.SERVER_ERROR.getCode(), message, null);
    }


    /* 返回失败，带有消息和数据
     * @param message
     * @param data
     * @param <T>
     * @return
     */
    public static <T> Result<T> failure(String message, T data) {
        return new Result<>(ResultStatus.SERVER_ERROR.getCode(), message, data);
    }


    public static <T> Result<T> failure(ResultStatus resultStatus) {
        return new Result<>(resultStatus, null);
    }


    public static Result<?> failure(Integer code, String message) {
        return new Result<>(code, message, null);
    }


    public static <T> Result<T> failure(Integer code, String message, T data) {
        return new Result<>(code, message, data);
    }


    public static  <T> Result<T> failure(ResultStatus resultStatus,T data){
        return  new Result<>(resultStatus,data);
    }

    /**
     * 判断操作是否成功
     * @return 如果操作成功返回true，否则返回false
     */
    public boolean isSuccess() {
        return code == ResultStatus.SUCCESS.getCode();
    }

    //public static Result<String> failure(String message){
    //    return new Result<>(ResultStatus.SERVER_ERROR, message);
    //}


}
