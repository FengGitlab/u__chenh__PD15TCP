package com.pancoit.bdlsp.protocol.packager.struct;

import com.pancoit.bdlsp.protocol.MsgType;
import com.pancoit.bdlsp.protocol.packager.struct.base.AbstractBodyStruct;

import java.util.Calendar;

/**
 * @Description: TODO
 * @Author HDQ
 * @Date 2020/5/9 23:26
 * @Version 1.0
 */

public class UpgradeStruct extends AbstractBodyStruct {
    //升级是否有效
    private boolean upgradeValid = false;
    //是否升级
    private boolean upgrade = false;

    private byte respType = MsgType.UPGRADE.getType();
    private Calendar calendar = Calendar.getInstance();

    public UpgradeStruct() {
        this.msgType = MsgType.UPGRADE.getType();
    }

    public boolean isUpgradeValid() {
        return upgradeValid;
    }

    public void setUpgradeValid(boolean upgradeValid) {
        this.upgradeValid = upgradeValid;
    }

    public boolean isUpgrade() {
        return upgrade;
    }

    public void setUpgrade(boolean upgrade) {
        this.upgrade = upgrade;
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
        return "UpgradeStruct{" +
                "upgradeValid=" + upgradeValid +
                ", upgrade=" + upgrade +
                ", respType=" + respType +
                ", calendar=" + calendar +
                ", msgType=" + msgType +
                '}';
    }
}
