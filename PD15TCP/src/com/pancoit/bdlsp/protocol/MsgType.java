package com.pancoit.bdlsp.protocol;

public enum MsgType {
    RESPONSE((byte)5, "应答数据"),
    UPGRADE((byte)8,"升级检测"),
    POSITION((byte)12,"低功耗单发位置上报协议"),
    POSITIONV2((byte)14,"低功耗单发位置上报协议V2"),
    DEVICE_PARAMS((byte)13,"低功耗单发设备参数指令");

    private Byte type;
    private String message;

    MsgType(Byte type, String message) {
        this.type = type;
        this.message = message;
    }

    public Byte getType() {
        return type;
    }

    public void setType(Byte type) {
        this.type = type;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }
}
