package com.pancoit.bdlsp.protocol.parser.struct;

/**
 * @Description: TODO
 * @Author HDQ
 * @Date 2020/5/10 15:05
 * @Version 1.0
 */
public class HeaderReqStruct {
    private byte header;
    private byte version;
    private byte contDomain;
    private byte deviceType;
    private String addr;
    private byte[] data;
    private byte cs;
    //解析后的data内容
    private Object body;

    public byte[] getData() {
        return data;
    }

    public void setData(byte[] data) {
        this.data = data;
    }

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

    public byte getContDomain() {
        return contDomain;
    }

    public void setContDomain(byte contDomain) {
        this.contDomain = contDomain;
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

    public byte getCs() {
        return cs;
    }

    public void setCs(byte cs) {
        this.cs = cs;
    }

    public Object getBody() {
        return body;
    }

    public void setBody(Object body) {
        this.body = body;
    }

    @Override
    public String toString() {
        return "HeaderReqStruct{" +
                "header=" + header +
                ", version=" + version +
                ", contDomain=" + contDomain +
                ", deviceType=" + deviceType +
                ", addr='" + addr + '\'' +
                ", cs=" + cs +
                ", body=" + body +
                '}';
    }
}
