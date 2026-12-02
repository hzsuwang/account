package com.iterror.account.rcp.common.result;

public enum RespCode {

    SUCCESS(0, "成功"),
    NOT_SUFFICIENT_FUNDS(1001, "余额不足");

    private final int code;
    private final String msg;

    RespCode(int code, String msg) {
        this.code = code;
        this.msg = msg;
    }

    public int getCode() {
        return code;
    }

    public String getMsg() {
        return msg;
    }
}
