package com.pancoit.bdlsp.protocol.packager.struct;

import com.pancoit.bdlsp.protocol.MsgType;
import com.pancoit.bdlsp.protocol.packager.struct.base.AbstractBodyStruct;

import java.util.Calendar;

/**
 * @Description: TODO
 * @Author HDQ
 * @Date 2020/5/9 23:25
 * @Version 1.0
 */

public class ResponseStruct extends AbstractBodyStruct {
    private byte conDomain=0;
    private byte respType;
    private Calendar calendar = Calendar.getInstance();

    public ResponseStruct() {
        this.msgType = MsgType.RESPONSE.getType();
    }

    public byte getConDomain() {
        return conDomain;
    }

    public void setConDomain(byte conDomain) {
        this.conDomain = conDomain;
    }

    public byte getRespType() {
        return respType;
    }

    public void setRespType(byte respType) {
        this.respType = respType;
    }

    public Calendar getCalendar() {
        return calendar;
    }

    public void setCalendar(Calendar calendar) {
        this.calendar = calendar;
    }

    @Override
    public String toString() {
        return "ResponseStruct{" +
                "conDomain=" + conDomain +
                ", respType=" + respType +
                ", calendar=" + calendar +
                ", msgType=" + msgType +
                '}';
    }
}
