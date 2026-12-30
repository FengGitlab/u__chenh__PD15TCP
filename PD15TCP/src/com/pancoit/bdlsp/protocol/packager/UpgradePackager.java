package com.pancoit.bdlsp.protocol.packager;

import com.pancoit.bdlsp.common.utils.DataConvert;
import com.pancoit.bdlsp.protocol.packager.struct.UpgradeStruct;
import com.pancoit.bdlsp.protocol.packager.struct.base.AbstractStruct;

/**
 * @Description: TODO
 * @Author HDQ
 * @Date 2020/5/9 23:42
 * @Version 1.0
 */
public class UpgradePackager extends AbstractPackager {

    @Override
    public byte[] pack(AbstractStruct body) {
        UpgradeStruct upgrade = (UpgradeStruct) body;
        byte type = 0;
        if (upgrade.isUpgrade()) {
            type = 1;
        }
        if (upgrade.isUpgradeValid()) {
            type |= 2;
        }
        byte[] datas = new byte[]{upgrade.getMsgType(), type, upgrade.getRespType()};
        return DataConvert.appendBytes(datas, dateFormatConversion(upgrade.getCalendar()));
    }
}
