package com.pancoit.bdlsp.protocol.parser;

import com.pancoit.bdlsp.common.utils.DataConvert;
import com.pancoit.bdlsp.protocol.MsgType;
import com.pancoit.bdlsp.protocol.parser.struct.HeaderReqStruct;

import java.util.HashMap;
import java.util.Map;

/**
 * @Description: 解析类
 * @Author HDQ
 * @Date 2020/5/9 15:43
 * @Version 1.0
 */
public class DistributeParser extends AbstractParser {
    private HeaderParser headerParser = new HeaderParser();
    private Map<Byte, AbstractParser> parserMap = new HashMap<>();

    {
        parserMap.put(MsgType.POSITION.getType(), new PositionParser());
        parserMap.put(MsgType.POSITIONV2.getType(), new PositionParserV2());
        parserMap.put(MsgType.DEVICE_PARAMS.getType(), new DeviceParamParser());
    }

    @Override
    public Object parseData(byte[] datas) {
        Object o = headerParser.parseData(datas);
        if (o != null) {
            HeaderReqStruct header = (HeaderReqStruct) o;
            int index = 0;
            byte[] bodys = header.getData();
            byte msgType = bodys[index++];
            AbstractParser parser = parserMap.get(msgType);
            if (parser != null) {
                Object body = parser.parseData(DataConvert.getDataSequence(bodys, index, bodys.length - index));
                header.setBody(body);
            }
            return header;
        }
        return null;
    }
}
