package com.pancoit.bdlsp.protocol.packager;

import com.pancoit.bdlsp.common.utils.DataConvert;
import com.pancoit.bdlsp.protocol.MsgType;
import com.pancoit.bdlsp.protocol.packager.struct.HeaderRespStruct;
import com.pancoit.bdlsp.protocol.packager.struct.base.AbstractBodyStruct;

import java.util.HashMap;
import java.util.Map;

/**
 * @Description: TODO
 * @Author HDQ
 * @Date 2020/5/9 23:28
 * @Version 1.0
 */
public class DistributePackager {
    private Map<Byte, AbstractPackager> packagerMap = new HashMap<>();
    {
        packagerMap.put(MsgType.RESPONSE.getType(), new ResponsePackager());
        packagerMap.put(MsgType.UPGRADE.getType(), new UpgradePackager());
        packagerMap.put(MsgType.DEVICE_PARAMS.getType(), new ParamSettingPackager());
    }
    private HeaderPackager headerPackager = new HeaderPackager();

    public byte[] pack(HeaderRespStruct header, AbstractBodyStruct body) {
        byte[] bodys = null;
        byte msgType = body.getMsgType();
        AbstractPackager packager = packagerMap.get(msgType);
        if (packager != null) {
            bodys = packager.pack(body);
        }
        if (bodys != null) {
            header.setTotalLen((short) bodys.length);
            byte[] headers = headerPackager.pack(header);
            byte[] datas = DataConvert.appendBytes(headers, bodys);
            return checkSum(datas);
        }
        return null;
    }

    private byte[] checkSum(byte[] data) {
        byte cs = data[0];
        for (int i = 1; i < data.length; i++) {
            cs ^= data[i];
        }
        return DataConvert.appendBytes(data, new byte[]{cs});

    }
}
