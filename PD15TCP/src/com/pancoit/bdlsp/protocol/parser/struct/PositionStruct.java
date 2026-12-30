package com.pancoit.bdlsp.protocol.parser.struct;

import java.util.ArrayList;
import java.util.List;

/**
 * @Description: TODO
 * @Author HDQ
 * @Date 2020/5/9 17:02
 * @Version 1.0
 */

public class PositionStruct{
    //北斗卡号
    private int cardNum;
    //时间信息
    private long timeStamp;
    //位置时间隔
    private short interval;
    //数量
    private byte total;
    //位置信息
    private List<PositionInfoStruct> positionInfos =new ArrayList<>();
    public void put(PositionInfoStruct positionInfoStruct) {
        positionInfos.add(positionInfoStruct);
    }

    public int getCardNum() {
        return cardNum;
    }

    public void setCardNum(int cardNum) {
        this.cardNum = cardNum;
    }

    public long getTimeStamp() {
        return timeStamp;
    }

    public void setTimeStamp(long timeStamp) {
        this.timeStamp = timeStamp;
    }

    public short getInterval() {
        return interval;
    }

    public void setInterval(short interval) {
        this.interval = interval;
    }

    public byte getTotal() {
        return total;
    }

    public void setTotal(byte total) {
        this.total = total;
    }

    public List<PositionInfoStruct> getPositionInfos() {
        return positionInfos;
    }

    public void setPositionInfos(List<PositionInfoStruct> positionInfos) {
        this.positionInfos = positionInfos;
    }

    @Override
    public String toString() {
        return "PositionStruct{" +
                "cardNum=" + cardNum +
                ", timeStamp=" + timeStamp +
                ", interval=" + interval +
                ", total=" + total +
                ", positionInfos=" + positionInfos +
                '}';
    }
}
