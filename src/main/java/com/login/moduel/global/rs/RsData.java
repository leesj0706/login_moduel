package com.login.moduel.global.rs;

public record RsData<T>(int statusCode, String msg, T data) {

    //데이터값이 없을때의 rsdata
    public RsData(int statusCode, String msg){
        this(statusCode, msg, null);
    }

}
