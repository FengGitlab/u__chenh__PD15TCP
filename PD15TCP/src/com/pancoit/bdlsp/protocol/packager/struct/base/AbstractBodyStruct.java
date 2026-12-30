package com.pancoit.bdlsp.protocol.packager.struct.base;

/**
 * @Description: TODO
 * @Author HDQ
 * @Date 2020/5/9 23:40
 * @Version 1.0
 */
public abstract class AbstractBodyStruct extends AbstractStruct{
    //信息类型
    protected byte msgType;
    public void setMsgType(byte msgType) {
        this.msgType = msgType;
    }
    public byte getMsgType() {
        return msgType;
    }
}
