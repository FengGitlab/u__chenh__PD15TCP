package com.pancoit.bdlsp.protocol.parser.struct;

import java.util.ArrayList;
import java.util.List;

/**
 * @Description: TODO
 * @Author HDQ
 * @Date 2020/5/9 17:02
 * @Version 1.0
 */

public class PositionStructV2 {
    //北斗卡号
    private int cardNum;
    //数量
    private byte total;
    //位置信息
    private List<PositionInfoStructV2> positionInfos =new ArrayList<>();
    public void put(PositionInfoStructV2 positionInfoStructV2) {
        positionInfos.add(positionInfoStructV2);
    }

    public int getCardNum() {
        return cardNum;
    }

    public void setCardNum(int cardNum) {
        this.cardNum = cardNum;
    }

    public byte getTotal() {
        return total;
    }

    public void setTotal(byte total) {
        this.total = total;
    }

    public List<PositionInfoStructV2> getPositionInfos() {
        return positionInfos;
    }

    public void setPositionInfos(List<PositionInfoStructV2> positionInfos) {
        this.positionInfos = positionInfos;
    }

    @Override
    public String toString() {
        return "PositionStructV2{" +
                "cardNum=" + cardNum +
                ", total=" + total +
                ", positionInfos=" + positionInfos +
                '}';
    }
}
