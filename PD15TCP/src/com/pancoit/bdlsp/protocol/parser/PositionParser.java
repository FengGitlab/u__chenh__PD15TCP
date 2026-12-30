package com.pancoit.bdlsp.protocol.parser;


import com.pancoit.bdlsp.common.utils.DataConvert;
import com.pancoit.bdlsp.protocol.parser.struct.PositionInfoStruct;
import com.pancoit.bdlsp.protocol.parser.struct.PositionStruct;

/**
 * @Description: 位置解析
 * @Author HDQ
 * @Date 2020/5/9 15:58
 * @Version 1.0
 */
public class PositionParser extends AbstractParser {
    private byte MIN_LEN = 10;
    //北斗卡号长度
    private byte CARD_NUM_LEN = 3;
    //时间信息长度
    private byte TIME_LEN = 4;
    //位置时间隔长度
    private byte INTERVAL_LEN = 2;
    //一个位置信息长度
    private byte POS_INFO_LEN = 25;
    private PositionInfoParser positionInfoParser = new PositionInfoParser();

    @Override
    public Object parseData(byte[] body) {
        if (validateData(body, MIN_LEN)) {
            PositionStruct position = new PositionStruct();
            int index = 0;
            byte[] cardNums = DataConvert.getDataSequence(body, index, CARD_NUM_LEN);
            position.setCardNum(DataConvert.bytes2int(cardNums));
            index += CARD_NUM_LEN;

            byte[] times = DataConvert.getDataSequence(body, index, TIME_LEN);
            position.setTimeStamp(DataConvert.bytes2long(times));
            index += TIME_LEN;

            byte[] intervals = DataConvert.getDataSequence(body, index, INTERVAL_LEN);
            position.setInterval(DataConvert.bytes2short(intervals));
            index += INTERVAL_LEN;

            position.setTotal(body[index++]);
            for (int i = 0; i < position.getTotal(); i++) {
                if (index + POS_INFO_LEN > body.length) {
                    break;
                }
                Object obj = positionInfoParser.parseData(DataConvert.getDataSequence(body, index, POS_INFO_LEN));
                if (obj != null) {
                    position.put((PositionInfoStruct) obj);
                }
                index += POS_INFO_LEN;
            }
            return position;
        }
        return null;
    }
}
