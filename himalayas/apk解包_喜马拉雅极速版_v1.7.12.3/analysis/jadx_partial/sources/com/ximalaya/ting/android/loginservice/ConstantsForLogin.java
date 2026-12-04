package com.ximalaya.ting.android.loginservice;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class ConstantsForLogin {
    public static final String ACCESS_TOKEN = "access_token";
    public static final int ENVIRONMENT_ON_LINE = 1;
    public static final int ENVIRONMENT_TEST = 2;
    public static final int ENVIRONMENT_UAT = 3;
    public static final String EXPIRES_IN = "expires_in";
    public static final String OPEN_ID = "open_id";
    public static final String REFRESH_TOKEN = "refresh_token";
    public static final String TOKEN_TYPE = "token_type";
    public static int environmentId = 1;
    public static final Map<Integer, Integer> LOGIN_FLAG_TO_THIRDID = new HashMap();
    public static String WEIXIN_APP_ID = "wx31f50a50576d5216";
    public static String WEIXIN_SCOPE = "snsapi_userinfo";
    public static String QQ_APP_ID = "100261563";
    public static String QQ_SCOPE = "get_simple_userinfo,get_user_info,add_share,get_fanslist,check_page_fans,add_t,add_pic_t";
    public static String SINA_CONSUMER_KEY = "36370827";
    public static String SINA_REDIRECT_URL = "http://www.ximalaya.com";
    public static String SINA_SCOPE = "email,direct_messages_read,direct_messages_write,friendships_groups_read,friendships_groups_write,statuses_to_me_read,follow_app_official_microblog,invitation_write";
    public static long XIOAMI_APP_ID = 2882303761517131607L;
    public static String XIAOMI_REDIRECT_URL = "";
    public static String MEIZU_GRANT_TYPE = "authorization_code";
    public static String MEIZU_CLIENT_ID = "bKpnutKyiLjo3p6zgHvZ";
    public static String MEIZU_CLIENT_SECRET = "FIr8b0RLNY6IXNjPeEK4Pk6yAOJczf";
    public static String MEIZU_SCOPE = "uc_basic_info";
    public static String MEIZU_TOKEN_URL = "https://open-api.flyme.cn/oauth/token?";
    public static String MEIZU_REDIRECT_URL = "";

    public static void initWeiXinRegisterInfo(String str) {
        WEIXIN_APP_ID = str;
    }

    public static void initQQRegisterInfo(String str) {
        QQ_APP_ID = str;
    }

    public static void initSINARegisterInfo(String str, String str2) {
        SINA_CONSUMER_KEY = str;
        SINA_REDIRECT_URL = str2;
    }

    public static void initXiaoMiRegisterInfo(long j, String str) {
        XIOAMI_APP_ID = j;
        XIAOMI_REDIRECT_URL = str;
    }

    public static void initMeizuRegisterInfo(String str, String str2, String str3) {
        MEIZU_CLIENT_ID = str;
        MEIZU_CLIENT_SECRET = str2;
        MEIZU_REDIRECT_URL = str3;
    }

    public static void initLoginFlagToThirdId(Map<Integer, Integer> map) {
        if (map != null) {
            LOGIN_FLAG_TO_THIRDID.putAll(map);
        }
    }

    public static int getThirdIdByLoginFlag(int i) {
        return LOGIN_FLAG_TO_THIRDID.containsKey(Integer.valueOf(i)) ? LOGIN_FLAG_TO_THIRDID.get(Integer.valueOf(i)).intValue() : i;
    }
}
