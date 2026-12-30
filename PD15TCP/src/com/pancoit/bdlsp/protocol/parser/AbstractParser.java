package com.pancoit.bdlsp.protocol.parser;

/**
 * @Description: 角色父类
 * @Author HDQ
 * @Date 2020/5/9 18:22
 * @Version 1.0
 */
public abstract class AbstractParser{

    public boolean validateData(byte[] datas, int len) {
        if (datas != null && datas.length >= len) {
            return true;
        }
        return false;
    }
    public abstract Object parseData(byte[] body);

}
