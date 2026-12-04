package com.ximalaya.ting.android.loginservice.bindstrategy;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public interface IBindCallBack {
    public static final int BIND_ERROR_AUTHORIZATION_CANCLE = 5;
    public static final int BIND_ERROR_AUTHORIZATION_ERROR = 4;
    public static final int BIND_ERROR_GET_QQ_INFO_ERROR = 2;
    public static final int BIND_ERROR_GET_WEIBO_INFO_FAIL = 7;
    public static final int BIND_ERROR_NO_ACTIVITY = 1;
    public static final int BIND_ERROR_NO_INSTALL_WX = 8;
    public static final int BIND_ERROR_PARSE_QQ_INFO_ERROR = 3;
    public static final int BIND_ERROR_START_QQ_FAIL = 6;
    public static final int BIND_ERROR_WX_VERSION_LOW = 9;
    public static final Map<Integer, String> ERROR_MAPS = new HashMap<Integer, String>() { // from class: com.ximalaya.ting.android.loginservice.bindstrategy.IBindCallBack.1
        {
            put(1, "activity不能为空");
            put(2, "获取QQ信息失败，请稍候再试！");
            put(3, "解析QQ信息失败，请稍候再试！");
            put(4, "授权失败");
            put(5, "取消授权");
            put(6, "启动QQ失败");
            put(7, "获取微博信息失败");
            put(8, "请安装微信");
            put(9, "微信版本过低");
        }
    };

    void onBindError(BindFailMsg bindFailMsg);

    void onBindInfoCallBack(Map<String, String> map);
}
