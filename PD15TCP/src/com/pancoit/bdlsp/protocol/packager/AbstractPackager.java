package com.pancoit.bdlsp.protocol.packager;

import com.pancoit.bdlsp.common.utils.CalendarUtils;
import com.pancoit.bdlsp.common.utils.DataConvert;
import com.pancoit.bdlsp.protocol.packager.struct.base.AbstractStruct;

import java.util.Calendar;

/**
 * @Description: TODO
 * @Author HDQ
 * @Date 2020/5/9 23:19
 * @Version 1.0
 */
public abstract class AbstractPackager{
    public abstract byte[] pack(AbstractStruct body);

    public byte[] dateFormatConversion(Calendar calendar) {
        String date = CalendarUtils.parseTo(calendar, "yyMMddHHmmss");
        return DataConvert.hex2bytes(date);
    }
}
