package com.pancoit.bdlsp.protocol.packager;

import com.pancoit.bdlsp.common.utils.DataConvert;
import com.pancoit.bdlsp.protocol.packager.struct.HeaderRespStruct;
import com.pancoit.bdlsp.protocol.packager.struct.base.AbstractStruct;

/**
 * @Description: TODO
 * @Author HDQ
 * @Date 2020/5/9 23:42
 * @Version 1.0
 */
public class HeaderPackager extends AbstractPackager {
    private byte ADDR_LEN = 16;
    @Override
    public byte[] pack(AbstractStruct body) {
        HeaderRespStruct header = (HeaderRespStruct) body;
        byte[] datas = new byte[]{header.getHeader(),header.getVersion(),header.getConDomain(),header.getDeviceType()};
        if (header.getAddr() != null) {
            byte[] addrs = DataConvert.string2bytes(header.getAddr());
            if(addrs.length > ADDR_LEN){
                addrs = DataConvert.getDataSequence(addrs,addrs.length - ADDR_LEN,ADDR_LEN);
            }
            datas = DataConvert.appendBytes(datas,addrs);
        }
        byte[] lens = DataConvert.short2bytes(header.getTotalLen());
        return DataConvert.appendBytes(datas, lens);
    }
}
