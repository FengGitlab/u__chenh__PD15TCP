package com.pancoit.bdlsp.common.utils;

import java.io.UnsupportedEncodingException;


public class DataConvert {
    private static final String Charset = "UTF-8";


    /**
     * 将byte[]转化成16进制的字符串 byte[]=10,11,12,String=0a0b0c
     *
     * @param bytes
     * @return String hex
     */
    public static String bytes2hex(byte[] bytes) {
        String hex = "";
        for (int i = 0; i < bytes.length; i++) {
            int value = bytes[i] & 0xff;
            String hexVaule = Integer.toHexString(value);
            if (hexVaule.length() < 2) {
                hexVaule = "0" + hexVaule;
            }
            hex += hexVaule;
        }
        return hex;
    }
    /**
     * <p>
     * short转byte[],数组从左到右，高位到低位
     * </p>
     * 由于java没有unsigned类型，所以用int存short的值
     *
     * @param shortData
     * @return byte[]:byteData
     */
    public static byte[] short2bytes(int shortData) {
        int len = 2;
        byte[] byteData = new byte[len];
        for (int i = 0; i < len; i++) {
            int offset = (len - i - 1) * 8;
            byteData[i] = (byte) (shortData >> offset);
        }
        return byteData;
    }

    /**
     * int转byte[],数组从左到右，数组从左到右，高位到低位
     *
     * @param intData
     * @return byte[]:byteData
     */
    public static byte[] int2bytes(int intData) {
        int len = 4;
        byte[] byteData = new byte[len];
        for (int i = 0; i < len; i++) {
            int offset = (len - i - 1) * 8;
            byteData[i] = (byte) (intData >> offset);
        }
        return byteData;
    }



    /**
     * bytes转short,数组从左到右，依次是高位到低位
     *
     * @param bytes
     * @return short
     */
    public static short bytes2short(byte[] bytes) {
        short shortData = 0;
        int len = bytes.length <= 2 ? bytes.length : 2;
        for (int i = 0; i < len; i++) {
            shortData <<= 8;
            shortData |= (bytes[i] & 0xff);
        }
        return shortData;
    }

    /**
     * bytes转int,数组从左到右，依次是高位到低位
     *
     * @param bytes
     * @return int
     */
    public static int bytes2int(byte[] bytes) {
        int intData = 0;
        int len = bytes.length <= 4 ? bytes.length : 4;
        for (int i = 0; i < len; i++) {
            intData <<= 8;
            intData |= (bytes[i] & 0xff);
        }
        return intData;
    }


    /**
     * bytes转long
     *
     * @param bytes 数组从左到右，依次是高位到低位
     * @return long
     */
    public static long bytes2long(byte[] bytes) {
        long longData = 0;
        int len = bytes.length <= 8 ? bytes.length : 8;
        for (int i = 0; i < len; i++) {
            longData <<= 8;
            longData |= (bytes[i] & 0xff);
        }
        return longData;
    }


    /**
     * bytes转String
     *
     * @param bytes
     * @return
     * @throws UnsupportedEncodingException
     */
    public static String bytes2string(byte[] bytes) {
        if (bytes == null) {
            return "";
        }
        String newStr = null;
        try {
            newStr = new String(bytes, Charset).trim();
        } catch (UnsupportedEncodingException e) {
            e.printStackTrace();
        }
        return newStr;
    }



    /**
     * String转bytes
     *
     * @param str
     * @return
     */
    public static byte[] string2bytes(String str) {
        if (str == null) {
            return null;
        }
        try {
            return str.getBytes(Charset);
        } catch (UnsupportedEncodingException e) {
            e.printStackTrace();
        }
        return null;
    }






    /**
     * byte[]=10,11,12,String=0a0b0c 将16进制的字符串转为byte数组，如果hex的长度不是偶数，则首位补0
     *
     * @param hex
     * @return
     */
    public static byte[] hex2bytes(String hex) {
        if (hex == null || hex.length() < 1) {
            return null;
        }

        // 如果长度不是偶数，则前面补0
        if (hex.length() % 2 != 0) {
            hex = "0" + hex;
        }

        byte[] bytes = new byte[(hex.length() + 1) / 2];

        try {
            for (int i = 0, j = 0; i < hex.length(); i += 2) {
                byte hight = (byte) (Character.digit(hex.charAt(i), 16) & 0xff);
                byte low = (byte) (Character.digit(hex.charAt(i + 1), 16) & 0xff);
                bytes[j++] = (byte) (hight << 4 | low);
            }
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }

        return bytes;
    }



    /**
     * <p>
     * 将appendBytes追加到oldBytes后面
     * <ul>
     * <li>1.如果appendBytes为null，则直接返回oldBytes</li>
     * <li>2.如果oldBytes为null，则直接返回appendBytes</li>
     * </ul>
     * </p>
     *
     * @param oldBytes    原数据
     * @param appendBytes 需要追加的数据
     * @return
     */
    public static byte[] appendBytes(byte[] oldBytes, byte[] appendBytes) {
        if (appendBytes == null) {
            return oldBytes;
        }

        if (oldBytes == null) {
            return appendBytes;
        }

        int len = 0;
        // 计算合并后的长度
        len = oldBytes.length + appendBytes.length;
        // 申请合并后的内存空间
        byte[] bytes = new byte[len];
        System.arraycopy(oldBytes, 0, bytes, 0, oldBytes.length);
        System.arraycopy(appendBytes, 0, bytes, oldBytes.length, appendBytes.length);
        return bytes;
    }

    /**
     * 获取子串
     *
     * @param data  要获取子串的原始数据
     * @param start 开始位置，包含改节点
     * @param len   要截取的子串长度
     * @return
     */
    public static byte[] getDataSequence(byte[] data, int start, int len) {
        byte[] returnData = new byte[len];
        System.arraycopy(data, start, returnData, 0, len);
        return returnData;
    }
}
