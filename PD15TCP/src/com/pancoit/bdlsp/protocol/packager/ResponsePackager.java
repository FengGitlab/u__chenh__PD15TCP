package com.pancoit.bdlsp.protocol.packager;

import com.pancoit.bdlsp.common.utils.DataConvert;
import com.pancoit.bdlsp.protocol.packager.struct.ResponseStruct;
import com.pancoit.bdlsp.protocol.packager.struct.base.AbstractStruct;

/**
 * @Description: TODO
 * @Author HDQ
 * @Date 2020/5/9 23:41
 * @Version 1.0
 */
public class ResponsePackager extends AbstractPackager {
    @Override
    public byte[] pack(AbstractStruct body) {
        ResponseStruct response = (ResponseStruct) body;
        byte[] datas = new byte[]{response.getMsgType(), response.getConDomain(), response.getRespType()};
        return DataConvert.appendBytes(datas, dateFormatConversion(response.getCalendar()));
    }
}
