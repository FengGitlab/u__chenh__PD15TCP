package com.pancoit.bdlsp.protocol.packager.struct;

import com.pancoit.bdlsp.protocol.packager.struct.base.AbstractStruct;

/**
 * @Description: TODO
 * @Author HDQ
 * @Date 2020/5/9 23:25
 * @Version 1.0
 */
public class HeaderRespStruct extends AbstractStruct {
    //不用设置
    private byte header = 0x24;
    //不用设置
    private byte version = 1;
    //不用设置
    private byte conDomain = 'D';
    //不用设置
    private byte deviceType = 0;
    //地址域
    private String addr;
    //不用设置
    private short totalLen;

    public byte getHeader() {
        return header;
    }

    public void setHeader(byte header) {
        this.header = header;
    }

    public byte getVersion() {
        return version;
    }

    public void setVersion(byte version) {
        this.version = version;
    }

    public byte getConDomain() {
        return conDomain;
    }

    public void setConDomain(byte conDomain) {
        this.conDomain = conDomain;
    }

    public byte getDeviceType() {
        return deviceType;
    }

    public void setDeviceType(byte deviceType) {
        this.deviceType = deviceType;
    }

    public String getAddr() {
        return addr;
    }

    public void setAddr(String addr) {
        this.addr = addr;
    }

    public short getTotalLen() {
        return totalLen;
    }

    public void setTotalLen(short totalLen) {
        this.totalLen = totalLen;
    }

    @Override
    public String toString() {
        return "HeaderRespStruct{" +
                "header=" + header +
                ", version=" + version +
                ", conDomain=" + conDomain +
                ", deviceType=" + deviceType +
                ", addr='" + addr + '\'' +
                ", totalLen=" + totalLen +
                '}';
    }
}
