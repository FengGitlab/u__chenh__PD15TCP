package com.pancoit.bdlsp;

import com.pancoit.bdlsp.common.utils.DataConvert;
import com.pancoit.bdlsp.protocol.packager.DistributePackager;
import com.pancoit.bdlsp.protocol.packager.struct.HeaderRespStruct;
import com.pancoit.bdlsp.protocol.packager.struct.ParamSettingStruct;
import com.pancoit.bdlsp.protocol.packager.struct.ResponseStruct;
import com.pancoit.bdlsp.protocol.packager.struct.UpgradeStruct;
import com.pancoit.bdlsp.protocol.packager.struct.base.AbstractBodyStruct;
import com.pancoit.bdlsp.protocol.parser.DistributeParser;

import java.util.Calendar;

/**
 * @Description TODO
 * @Author HDaQ
 * @Date 2020/6/23 15:42
 */
public class ProtocolHandler {
    private static DistributeParser distributeParser = new DistributeParser();
    private static DistributePackager distributePackager = new DistributePackager();

    //解析
    public static Object parse(byte[] datas) {
        return distributeParser.parseData(datas);
    }

    //封装
    public static byte[] pack(HeaderRespStruct header, AbstractBodyStruct body) {
        return distributePackager.pack(header, body);
    }


    public static void main(String[] args) {

        String hex = "240155513034343531303139343131383234393702600e0ef8d51400d55ef1a6d70000017c000ffff3ff090706c309b001615d690003000000005ef1a7140000017c000efff4ff080706c30a3201615d650005000000005ef1a74f0000017c000cfff6feef0706c30a8301615cfb0002000000005ef1a78c0000017c000bfff8ff040706c30b1601615bc6000800bd00bd5ef1a7c80000017c000ffff7ff0a0706c30ad501615c48000900b700b75ef1a8040000017c0009fffbff090706c30a5201615c81000400d900d95ef1a8400000017c0009fffbff080706c30a7301615c650002000000005ef1a87d0000017c0009fffaff080706c30a2201615d690007015800585ef1a8e30000017c000affffff070706c30a7301615ccf0000000000005ef1a8f50000017c000cfff6ff080706c30a6301615c890002000000005ef1a9310000017c000dfff6ff070706c30a0101615caa0002000000005ef1a96d0000017c0013fff5ff080706c30a0101615d100005008300835ef1a9a80000017d0009fffcff070706c30af501615ccb0016015f005f5ef1a9e60000017c0007fff9ff090706c30b4701615ca20001000000005ef1aa220000017c0009fffdff080706c30b2601615d61000a013600365ef1aa5d0000017c0008fffeff090706c30a4201615d1c0001000000005ef1aa990000017c000bfffcff0a0706c30a7301615c240005012300235ef1aad60000017c0009fff9ff090706c30ad501615d690002000000005ef1ab780000017c000afffcff090706c30a6301615cb20000000000005ef1ab8a0000017c0008fff7ff070706c30a4201615d920009000281";
        System.out.println("解析后的位置信息：" + parse(DataConvert.hex2bytes(hex)));

        hex = "240155513034333631303138373034373437343300600d0000000d02000e34372e3130372e3233332e3137342330000c34322e35312e3134352e31382b04000456312e31001438393836303433363130313837303437343734330003065ee0af";
        System.out.println("解析后的设备信息：" + parse(DataConvert.hex2bytes(hex)));

        System.out.println("设置设备参数指令：" + DataConvert.bytes2hex(setParamsCode()));

        System.out.println("升级指令：" + DataConvert.bytes2hex(upgradeCode()));

        System.out.println("响应指令：" + DataConvert.bytes2hex(responseCode()));
    }

    //升级指令
    public static byte[] upgradeCode() {
        HeaderRespStruct headerResp = new HeaderRespStruct();
        headerResp.setAddr("04127463829173");
        UpgradeStruct upgradeStruct = new UpgradeStruct();
        //B0标识执行升级检测位。B0=1表示有新程序需要升级；B0=0表示设备程序为最新版本无需升级。
        upgradeStruct.setUpgrade(true);
        //B1标识有升级信息有效位。B1=1时，表示B0位有效;B1=0时表示B0位无效。
        upgradeStruct.setUpgradeValid(true);
        return pack(headerResp, upgradeStruct);
    }


    //设置参数指令
    public static byte[] setParamsCode() {
        HeaderRespStruct headerResp = new HeaderRespStruct();
        headerResp.setAddr("04127463829173");
        ParamSettingStruct paramSetting = new ParamSettingStruct();
        paramSetting.setDataId(1);
        paramSetting.setCode((byte) 1);
        paramSetting.setCenterAddr("127.0.0.1");
        paramSetting.setCenterPort((short) 9008);
        paramSetting.setUpgradeAddr("127.0.0.1");
        paramSetting.setUpgradePort((short) 9009);
        paramSetting.setVersion("v1");
        paramSetting.setCCID("v2");
        paramSetting.setInterval((short) 60);
        paramSetting.setBdCenterAddr(123456);
        return pack(headerResp, paramSetting);
    }

    //响应指令
    public static byte[] responseCode() {
        HeaderRespStruct headerResp = new HeaderRespStruct();
        headerResp.setAddr("04127463829173");
        ResponseStruct response = new ResponseStruct();
        response.setCalendar(Calendar.getInstance());
        //12	低功耗单发位置上报协议	C->S
        //13	低功耗单发设备参数指令	C->S、S->C
        response.setRespType((byte) 12);
        return pack(headerResp, response);
    }

}
