package com.pancoit.bdlsp.protocol.parser.struct;

/**
 * @Description: TODO
 * @Author HDQ
 * @Date 2020/5/9 17:02
 * @Version 1.0
 */

public class PositionInfoStructV2 {
    //信息类别
    private byte type;
    //时间信息,单位毫秒
    private long timeStamp;

    //拆卸状态	Gps状态	传感器状态
    private byte disassemblyStatus;
    private byte gpsStatus;
    private byte SensorStatus;
    private float externalBatteryCapacity;
    private float internalBatteryCapacity;
    private float sensorX;
    private float sensorY;
    private float sensorZ;
    //位置状态
    private byte positionStatus;
    //东半球：true
    private byte easternHemisphere;
    //北半球
    private byte northernHemisphere;
    private byte validity;
    //经度
    private float longitude;
    //纬度
    private float latitude;
    //速度
    private float speed;
    private short direction;

    public byte getType() {
        return type;
    }

    public void setType(byte type) {
        this.type = type;
    }

    public long getTimeStamp() {
        return timeStamp;
    }

    public void setTimeStamp(long timeStamp) {
        this.timeStamp = timeStamp;
    }

    public byte getDisassemblyStatus() {
        return disassemblyStatus;
    }

    public void setDisassemblyStatus(byte disassemblyStatus) {
        this.disassemblyStatus = disassemblyStatus;
    }

    public byte getGpsStatus() {
        return gpsStatus;
    }

    public void setGpsStatus(byte gpsStatus) {
        this.gpsStatus = gpsStatus;
    }

    public byte getSensorStatus() {
        return SensorStatus;
    }

    public void setSensorStatus(byte sensorStatus) {
        SensorStatus = sensorStatus;
    }

    public float getExternalBatteryCapacity() {
        return externalBatteryCapacity;
    }

    public void setExternalBatteryCapacity(float externalBatteryCapacity) {
        this.externalBatteryCapacity = externalBatteryCapacity;
    }

    public float getInternalBatteryCapacity() {
        return internalBatteryCapacity;
    }

    public void setInternalBatteryCapacity(float internalBatteryCapacity) {
        this.internalBatteryCapacity = internalBatteryCapacity;
    }

    public float getSensorX() {
        return sensorX;
    }

    public void setSensorX(float sensorX) {
        this.sensorX = sensorX;
    }

    public float getSensorY() {
        return sensorY;
    }

    public void setSensorY(float sensorY) {
        this.sensorY = sensorY;
    }

    public float getSensorZ() {
        return sensorZ;
    }

    public void setSensorZ(float sensorZ) {
        this.sensorZ = sensorZ;
    }

    public byte getPositionStatus() {
        return positionStatus;
    }

    public void setPositionStatus(byte positionStatus) {
        this.positionStatus = positionStatus;
    }

    public byte getEasternHemisphere() {
        return easternHemisphere;
    }

    public void setEasternHemisphere(byte easternHemisphere) {
        this.easternHemisphere = easternHemisphere;
    }

    public byte getNorthernHemisphere() {
        return northernHemisphere;
    }

    public void setNorthernHemisphere(byte northernHemisphere) {
        this.northernHemisphere = northernHemisphere;
    }

    public byte getValidity() {
        return validity;
    }

    public void setValidity(byte validity) {
        this.validity = validity;
    }

    public float getLongitude() {
        return longitude;
    }

    public void setLongitude(float longitude) {
        this.longitude = longitude;
    }

    public float getLatitude() {
        return latitude;
    }

    public void setLatitude(float latitude) {
        this.latitude = latitude;
    }

    public float getSpeed() {
        return speed;
    }

    public void setSpeed(float speed) {
        this.speed = speed;
    }

    public short getDirection() {
        return direction;
    }

    public void setDirection(short direction) {
        this.direction = direction;
    }

    @Override
    public String toString() {
        return "PositionInfoStructV2{" +
                "type=" + type +
                ", timeStamp=" + timeStamp +
                ", disassemblyStatus=" + disassemblyStatus +
                ", gpsStatus=" + gpsStatus +
                ", SensorStatus=" + SensorStatus +
                ", externalBatteryCapacity=" + externalBatteryCapacity +
                ", internalBatteryCapacity=" + internalBatteryCapacity +
                ", sensorX=" + sensorX +
                ", sensorY=" + sensorY +
                ", sensorZ=" + sensorZ +
                ", positionStatus=" + positionStatus +
                ", easternHemisphere=" + easternHemisphere +
                ", northernHemisphere=" + northernHemisphere +
                ", validity=" + validity +
                ", longitude=" + longitude +
                ", latitude=" + latitude +
                ", speed=" + speed +
                ", direction=" + direction +
                '}';
    }
}
