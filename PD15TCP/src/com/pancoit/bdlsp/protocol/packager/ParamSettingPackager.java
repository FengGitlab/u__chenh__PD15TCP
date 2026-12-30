package com.pancoit.bdlsp.protocol.packager;

import com.pancoit.bdlsp.common.utils.DataConvert;
import com.pancoit.bdlsp.protocol.packager.struct.ParamSettingStruct;
import com.pancoit.bdlsp.protocol.packager.struct.base.AbstractStruct;

/**
 * @Description: TODO
 * @Author HDQ
 * @Date 2020/5/10 0:21
 * @Version 1.0
 */
public class ParamSettingPackager extends AbstractPackager {
    private byte DATA_ID_LEN = 4;
    private byte BD_CENTER_ADDR_LEN = 3;

    @Override
    public byte[] pack(AbstractStruct body) {
        ParamSettingStruct paramSetting = (ParamSettingStruct) body;
        //dataID
        byte[] datas = new byte[]{paramSetting.getMsgType()};
        datas = DataConvert.appendBytes(datas,DataConvert.int2bytes(paramSetting.getDataId()));
        //指令
        datas = DataConvert.appendBytes(datas, new byte[]{paramSetting.getCode()});
        if (paramSetting.getCode() == 0) {
            return datas;
        }
        //中心地址
        datas = fillData(datas, paramSetting.getCenterAddr());
        // 端口号
        datas = DataConvert.appendBytes(datas, DataConvert.short2bytes(paramSetting.getCenterPort()));

        //升级地址
        datas = fillData(datas, paramSetting.getUpgradeAddr());
        //端口号
        datas = DataConvert.appendBytes(datas, DataConvert.short2bytes(paramSetting.getUpgradePort()));
        //版本
        datas = fillData(datas, paramSetting.getVersion());
        //CCID
        datas = fillData(datas, paramSetting.getCCID());
        datas = DataConvert.appendBytes(datas, DataConvert.short2bytes(paramSetting.getInterval()));
        //北斗中心地址
        byte[] bdCenterAddrs = DataConvert.int2bytes(paramSetting.getBdCenterAddr());
        datas = DataConvert.appendBytes(datas, fillOrCut(bdCenterAddrs, BD_CENTER_ADDR_LEN));
        return datas;
    }

    /**
     * datas长度要等于len，过长则截取，过短则填充
     *
     * @param datas
     * @param len
     * @return
     */
    private byte[] fillOrCut(byte[] datas, byte len) {
        if (datas.length > len) {
            datas = DataConvert.getDataSequence(datas, datas.length-len, len);
        }
        if (datas.length < len) {
            datas = DataConvert.appendBytes(new byte[len - datas.length], datas);
        }
        return datas;
    }

    private short getLen(String content) {
        return (short) (content == null ? 0 : content.length());
    }

    private byte[] fillData(byte[] datas, String content) {
        short len = getLen(content);
        datas = DataConvert.appendBytes(datas, DataConvert.short2bytes(len));
        if (len > 0) {
            datas = DataConvert.appendBytes(datas, content.getBytes());
        }
        return datas;
    }
}
