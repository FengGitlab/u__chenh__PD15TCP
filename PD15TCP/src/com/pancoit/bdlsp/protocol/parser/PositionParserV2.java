package com.pancoit.bdlsp.protocol.parser;


import com.pancoit.bdlsp.common.utils.DataConvert;
import com.pancoit.bdlsp.protocol.parser.struct.PositionInfoStructV2;
import com.pancoit.bdlsp.protocol.parser.struct.PositionStructV2;

/**
 * @Description: 位置解析
 * @Author HDQ
 * @Date 2020/5/9 15:58
 * @Version 1.0
 */
public class PositionParserV2 extends AbstractParser {
    private byte MIN_LEN = 4;
    //北斗卡号长度
    private byte CARD_NUM_LEN = 3;
    //数量
    private byte POS_TOTAL_LEN = 1;
    //一个位置信息长度
    private byte POS_INFO_LEN = 29;
    private PositionInfoParserV2 positionInfoParserV2 = new PositionInfoParserV2();

    @Override
    public Object parseData(byte[] body) {
        if (validateData(body, MIN_LEN)) {
            PositionStructV2 position = new PositionStructV2();
            int index = 0;
            byte[] cardNums = DataConvert.getDataSequence(body, index, CARD_NUM_LEN);
            position.setCardNum(DataConvert.bytes2int(cardNums));
            index += CARD_NUM_LEN;

            //位置总数： POS_TOTAL_LEN
            byte total = body[index++];
            position.setTotal(total);
            for (int i = 0; i < position.getTotal(); i++) {
                if (index + POS_INFO_LEN > body.length) {
                    break;
                }
                Object obj = positionInfoParserV2.parseData(DataConvert.getDataSequence(body, index, POS_INFO_LEN));
                if (obj != null) {
                    position.put((PositionInfoStructV2) obj);
                }
                index += POS_INFO_LEN;
            }
            return position;
        }
        return null;
    }
}
