package com.pancoit.bdlsp.protocol.parser.struct;

/**
 * @Description: TODO
 * @Author HDQ
 * @Date 2020/5/9 17:49
 * @Version 1.0
 */

public class DeviceParamStruct {
    private int dataId;
    private byte code;
    private String centerAddr;
    private short centerPort;
    private String upgradeAddr;
    private short upgradePort;
    private String version;
    private String CCID;
    private short intervalTime;
    private int bdCenterAddr;

    public int getDataId() {
        return dataId;
    }

    public void setDataId(int dataId) {
        this.dataId = dataId;
    }

    public byte getCode() {
        return code;
    }

    public void setCode(byte code) {
        this.code = code;
    }

    public String getCenterAddr() {
        return centerAddr;
    }

    public void setCenterAddr(String centerAddr) {
        this.centerAddr = centerAddr;
    }

    public short getCenterPort() {
        return centerPort;
    }

    public void setCenterPort(short centerPort) {
        this.centerPort = centerPort;
    }

    public String getUpgradeAddr() {
        return upgradeAddr;
    }

    public void setUpgradeAddr(String upgradeAddr) {
        this.upgradeAddr = upgradeAddr;
    }

    public short getUpgradePort() {
        return upgradePort;
    }

    public void setUpgradePort(short upgradePort) {
        this.upgradePort = upgradePort;
    }

    public String getVersion() {
        return version;
    }

    public void setVersion(String version) {
        this.version = version;
    }

    public String getCCID() {
        return CCID;
    }

    public void setCCID(String CCID) {
        this.CCID = CCID;
    }

    public short getIntervalTime() {
        return intervalTime;
    }

    public void setIntervalTime(short intervalTime) {
        this.intervalTime = intervalTime;
    }

    public int getBdCenterAddr() {
        return bdCenterAddr;
    }

    public void setBdCenterAddr(int bdCenterAddr) {
        this.bdCenterAddr = bdCenterAddr;
    }

    @Override
    public String toString() {
        return "DeviceParamStruct{" +
                "dataId=" + dataId +
                ", code=" + code +
                ", centerAddr='" + centerAddr + '\'' +
                ", centerPort=" + centerPort +
                ", upgradeAddr='" + upgradeAddr + '\'' +
                ", upgradePort=" + upgradePort +
                ", version='" + version + '\'' +
                ", CCID='" + CCID + '\'' +
                ", intervalTime=" + intervalTime +
                ", bdCenterAddr=" + bdCenterAddr +
                '}';
    }
}
