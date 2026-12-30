package com.pancoit.bdlsp.protocol.parser;

import com.pancoit.bdlsp.common.utils.DataConvert;
import com.pancoit.bdlsp.protocol.parser.struct.DeviceParamStruct;

/**
 * @Description: 设置参数解析
 * @Author HDQ
 * @Date 2020/5/9 16:03
 * @Version 1.0
 */
public class DeviceParamParser extends AbstractParser {
    private byte ID_LEN = 4;
    //可变内容的长度的长度
    private byte LEN2 = 2;
    private byte PORT_LEN = 2;
    private byte INTERVAL_LEN = 2;
    private byte BD_CENTER_ADDR_LEN = 3;
    @Override
    public Object parseData(byte[] body) {
        DeviceParamStruct deviceParamStruct = new DeviceParamStruct();
        int index = 0;
        //数据id
        byte[] ids = DataConvert.getDataSequence(body, index, ID_LEN);
        deviceParamStruct.setDataId(DataConvert.bytes2int(ids));
        index += ID_LEN;

        //指令
        deviceParamStruct.setCode(body[index++]);

        //中心地址
        int contentLen = getContentLen(body, index);
        index += LEN2;
        deviceParamStruct.setCenterAddr(getContent(body, index, contentLen));
        index += contentLen;

        //端口号
        byte[] ports = DataConvert.getDataSequence(body, index, PORT_LEN);
        deviceParamStruct.setCenterPort(DataConvert.bytes2short(ports));
        index += PORT_LEN;

        //升级地址
        contentLen = getContentLen(body, index);
        index += LEN2;
        deviceParamStruct.setUpgradeAddr(getContent(body, index, contentLen));
        index += contentLen;

        //端口号
        ports = DataConvert.getDataSequence(body, index, PORT_LEN);
        deviceParamStruct.setUpgradePort(DataConvert.bytes2short(ports));
        index += PORT_LEN;

        //版本
        contentLen = getContentLen(body, index);
        index += LEN2;
        deviceParamStruct.setVersion(getContent(body, index, contentLen));
        index += contentLen;

        //CCID
        contentLen = getContentLen(body, index);
        index += LEN2;
        deviceParamStruct.setCCID(getContent(body, index, contentLen));
        index += contentLen;

        //时间间隔
        byte[] intervals = DataConvert.getDataSequence(body, index, INTERVAL_LEN);
        deviceParamStruct.setIntervalTime(DataConvert.bytes2short(intervals));
        index += INTERVAL_LEN;

        //北斗中心地址
        byte[] bdCenterAdds = DataConvert.getDataSequence(body, index, BD_CENTER_ADDR_LEN);
        deviceParamStruct.setBdCenterAddr(DataConvert.bytes2int(bdCenterAdds));

        return deviceParamStruct;
    }

    private int getContentLen(byte[] body, int index) {
        byte[] lens = DataConvert.getDataSequence(body, index, LEN2);
        short len = DataConvert.bytes2short(lens);
        return len;
    }

    private String getContent(byte[] body, int index, int len) {
        byte[] content = DataConvert.getDataSequence(body, index, len);
        return DataConvert.bytes2string(content);
    }
}
