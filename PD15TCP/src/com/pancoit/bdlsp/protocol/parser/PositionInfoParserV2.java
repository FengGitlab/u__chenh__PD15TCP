package com.pancoit.bdlsp.protocol.parser;

import com.pancoit.bdlsp.common.utils.DataConvert;
import com.pancoit.bdlsp.protocol.parser.struct.PositionInfoStructV2;

/**
 * @Description: 位置信息解析
 * @Author HDQ
 * @Date 2020/5/9 16:22
 * @Version 1.0
 */
public class PositionInfoParserV2 extends AbstractParser {
    private byte MIN_LEN = 25;
    //信息类别长度
    private byte TYPE_LEN =1;
    //状态信息长度
    private byte STATUS_LEN =1;
    //时间长度
    private byte TIME_LEN = 4;
    //外部电池量长度
    private byte EXT_BAT_CAP_Len = 2;
    //	内部电池信息长度
    private byte INT_BAT_CAP_Len = 2;
    //传感器xyz各自长度信息长度
    private byte SENSOR_XYZPER_LEN = 2;
    //位置状态长度
    private byte POS_STATUS_LEN = 1;
    //经度长度
    private byte LNG_LEN=4;
    //纬度长度
    private byte LAT_LEN = 4;
    //速度长度
    private byte SPEED_LEN = 2;
    //方向长度
    private byte DIR_LEN =2;


    @Override
    public Object parseData(byte[] data) {
        if(validateData(data, MIN_LEN)){
            PositionInfoStructV2 positionInfo = new PositionInfoStructV2();
            int index  = 0;
            positionInfo.setType(data[index++]);

            byte status = data[index++];
            if((0x80 & status) == 0x80){
                positionInfo.setDisassemblyStatus((byte) 1);
            }
            if ((0x40 & status) == 0x40) {
                positionInfo.setGpsStatus((byte) 1);
            }
            if ((0x20 & status) == 0x20) {
                positionInfo.setSensorStatus((byte) 1);
            }
            byte[] times = DataConvert.getDataSequence(data,index,TIME_LEN);
            positionInfo.setTimeStamp(DataConvert.bytes2long(times)*1000);
            index+= TIME_LEN;

            byte[] ebcs = DataConvert.getDataSequence(data, index, EXT_BAT_CAP_Len);
            positionInfo.setExternalBatteryCapacity((float) (DataConvert.bytes2short(ebcs)*0.01));
            index += EXT_BAT_CAP_Len;

            byte[] ibcs = DataConvert.getDataSequence(data, index, INT_BAT_CAP_Len);
            positionInfo.setInternalBatteryCapacity((float) (DataConvert.bytes2short(ibcs)*0.01));
            index += INT_BAT_CAP_Len;

            byte[] sensorXs = DataConvert.getDataSequence(data, index, SENSOR_XYZPER_LEN);
            positionInfo.setSensorX(DataConvert.bytes2short(sensorXs));
            index += SENSOR_XYZPER_LEN;

            byte[] sensorYs = DataConvert.getDataSequence(data, index, SENSOR_XYZPER_LEN);
            positionInfo.setSensorY(DataConvert.bytes2short(sensorYs));
            index += SENSOR_XYZPER_LEN;

            byte[] sensorZs = DataConvert.getDataSequence(data, index, SENSOR_XYZPER_LEN);
            positionInfo.setSensorZ(DataConvert.bytes2short(sensorZs));
            index += SENSOR_XYZPER_LEN;

            byte positionStatus = data[index++];
            if((0x4 & positionStatus) == 0x4){
                positionInfo.setEasternHemisphere((byte) 1);
            }
            if ((0x2 & positionStatus) == 0x2) {
                positionInfo.setNorthernHemisphere((byte) 1);
            }
            if ((0x1 & positionStatus) == 0x1) {
                positionInfo.setValidity((byte) 1);
            }

            byte[] longitudes = DataConvert.getDataSequence(data, index, LNG_LEN);
            positionInfo.setLongitude((float) (DataConvert.bytes2int(longitudes)/1000000.0));
            index += LNG_LEN;

            byte[] latitudes = DataConvert.getDataSequence(data, index, LAT_LEN);
            positionInfo.setLatitude((float) (DataConvert.bytes2int(latitudes)/1000000.0));
            index += LAT_LEN;

            byte[] speeds = DataConvert.getDataSequence(data, index, SPEED_LEN);
            positionInfo.setSpeed(DataConvert.bytes2short(speeds));
            index += SPEED_LEN;

            byte[] directions = DataConvert.getDataSequence(data, index, DIR_LEN);
            positionInfo.setDirection(DataConvert.bytes2short(directions));
            index += DIR_LEN;
            return positionInfo;
        }
        return null;
    }

}
