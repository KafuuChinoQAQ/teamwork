package com.ximalaya.ting.android.wxcallback.wxsharelogin;

/* JADX INFO: loaded from: classes2.dex */
public class a {
    public static String APP_SECRET = "f84ef3719ebd3d164cded5c7b324ade9";
    public static String MEIZU_CLIENT_ID = "bKpnutKyiLjo3p6zgHvZ";
    public static String MEIZU_CLIENT_SECRET = "FIr8b0RLNY6IXNjPeEK4Pk6yAOJczf";
    public static String MEIZU_GRANT_TYPE = "authorization_code";
    public static String MEIZU_REDIRECT_URL = "";
    public static String MEIZU_SCOPE = "uc_basic_info";
    public static String MEIZU_TOKEN_URL = "https://open-api.flyme.cn/oauth/token?";
    public static String QQ_APP_ID = "100261563";
    public static String QQ_SCOPE = "get_simple_userinfo,get_user_info,add_share,get_fanslist,check_page_fans,add_t,add_pic_t";
    public static String SINA_CONSUMER_KEY = "36370827";
    public static String SINA_REDIRECT_URL = "http://www.ximalaya.com";
    public static String SINA_SCOPE = "email,direct_messages_read,direct_messages_write,friendships_groups_read,friendships_groups_write,statuses_to_me_read,follow_app_official_microblog,invitation_write";
    public static String WEIXIN_APP_ID = "wxb9371ecb5f0f05b1";
    public static String WEIXIN_SCOPE = "snsapi_userinfo";
    public static String XIAOMI_REDIRECT_URL = "";
    public static long XIOAMI_APP_ID = 2882303761517131607L;
    public static String cYu = "https://api.weixin.qq.com/sns/oauth2/access_token?grant_type=authorization_code";

    public static void be(String str, String str2) {
        WEIXIN_APP_ID = str;
        APP_SECRET = str2;
    }

    public static void initQQRegisterInfo(String str) {
        QQ_APP_ID = str;
    }

    public static void initSINARegisterInfo(String str, String str2) {
        SINA_CONSUMER_KEY = str;
        SINA_REDIRECT_URL = str2;
    }
}
