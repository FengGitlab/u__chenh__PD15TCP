package com.pancoit.bdlsp.protocol.parser;

import com.pancoit.bdlsp.common.utils.DataConvert;
import com.pancoit.bdlsp.protocol.parser.struct.HeaderReqStruct;

/**
 * @Description: 头部解析类
 * @Author HDQ
 * @Date 2020/5/10 15:05
 * @Version 1.0
 */
public class HeaderParser extends AbstractParser {
    //最小长度
    private byte MIN_LEN = 22;
    //地址长度
    private byte ADDR_LEN = 16;
    //帧长度
    private byte FRAME_LEN = 2;

    @Override
    public Object parseData(byte[] body) {
        if (validateData(body, MIN_LEN)) {
            HeaderReqStruct header = new HeaderReqStruct();
            int index = 0;
            header.setHeader(body[index++]);
            header.setVersion(body[index++]);
            header.setContDomain(body[index++]);
            header.setDeviceType(body[index++]);

            byte[] addrs = DataConvert.getDataSequence(body, index, ADDR_LEN);
            header.setAddr(DataConvert.bytes2string(addrs));
            index += ADDR_LEN;

            byte[] lens = DataConvert.getDataSequence(body, index, FRAME_LEN);
            short len = DataConvert.bytes2short(lens);
            index += FRAME_LEN;

            //减去最少长度以及校验和长度
            len = (short) (len - MIN_LEN - 1);

            header.setData(DataConvert.getDataSequence(body, index, len));
            index += len;

            header.setCs(body[index++]);
            return header;
        }
        return null;
    }
}
