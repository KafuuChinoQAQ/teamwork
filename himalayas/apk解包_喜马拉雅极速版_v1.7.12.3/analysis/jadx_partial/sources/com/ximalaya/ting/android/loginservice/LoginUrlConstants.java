package com.ximalaya.ting.android.loginservice;

import android.net.Uri;
import android.text.TextUtils;

/* JADX INFO: loaded from: classes2.dex */
public class LoginUrlConstants {
    private static String SERVER_NET_ADDRESS_S = "https://www.ximalaya.com/";
    private static String SERVER_PASSPORT_ADDRESS_S = "https://passport.ximalaya.com/";
    private static volatile LoginUrlConstants singleton;

    public static LoginUrlConstants getInstanse() {
        if (singleton == null) {
            synchronized (LoginUrlConstants.class) {
                if (singleton == null) {
                    singleton = new LoginUrlConstants();
                }
            }
        }
        return singleton;
    }

    public static void setPassportAddressHost(String str) {
        SERVER_PASSPORT_ADDRESS_S = str;
    }

    public static void setNetAddressHost(String str) {
        SERVER_NET_ADDRESS_S = str;
    }

    public String getServerNetSAddressHost() {
        return chooseEnvironmentUrl(SERVER_NET_ADDRESS_S);
    }

    public String getPassportNetAddressHost() {
        return chooseEnvironmentUrl(SERVER_PASSPORT_ADDRESS_S);
    }

    public static String chooseEnvironmentUrl(String str) {
        String host;
        if (1 == ConstantsForLogin.environmentId || TextUtils.isEmpty(str)) {
            return str;
        }
        String[] strArrSplit = null;
        try {
            host = Uri.parse(str).getHost();
            try {
                strArrSplit = host.split("\\.");
            } catch (Exception e) {
                e = e;
                e.printStackTrace();
            }
        } catch (Exception e2) {
            e = e2;
            host = null;
        }
        if (strArrSplit != null) {
            if (strArrSplit.length == 2) {
                return str.replaceFirst(host, getCurrEnvironName() + "." + host);
            }
            if (strArrSplit.length >= 3) {
                String str2 = strArrSplit[strArrSplit.length - 2];
                return str.replaceFirst(host, host.replace(str2, getCurrEnvironName() + "." + str2));
            }
        }
        return str;
    }

    public static String chooseEnvironmentUrl(String str, String str2, String str3) {
        if (1 == ConstantsForLogin.environmentId) {
            return str;
        }
        if (2 == ConstantsForLogin.environmentId) {
            return str2;
        }
        return 3 == ConstantsForLogin.environmentId ? str3 : str;
    }

    private static String getCurrEnvironName() {
        if (1 == ConstantsForLogin.environmentId) {
            return "";
        }
        if (2 == ConstantsForLogin.environmentId) {
            return "test";
        }
        return 3 == ConstantsForLogin.environmentId ? "uat" : "";
    }

    public String getAccessTokenByCode(int i) {
        return getPassportNetAddressHost() + "thirdparty-mobile/v1/auth/" + i + "/accessByCode";
    }

    public String thirdPartyLogin() {
        return getPassportNetAddressHost() + "mobile/login/thirdparty/v1";
    }

    public String accessByToken(int i) {
        return getPassportNetAddressHost() + "thirdparty-mobile/v1/auth/" + i + "/accessByToken";
    }

    public String loginByPsw() {
        return getPassportNetAddressHost() + "mobile/login/pwd/v2";
    }

    public String getLoginNone() {
        return getPassportNetAddressHost() + "mobile/nonce/" + System.currentTimeMillis();
    }

    public String getBitmapCaptcha() {
        return getServerNetSAddressHost() + "xmcaptcha-service/getCaptcha";
    }

    public String checkCaptcha() {
        return getServerNetSAddressHost() + "xmcaptcha-service/checkCaptcha";
    }

    public String quickLogin() {
        return getPassportNetAddressHost() + "mobile/login/quick/v1";
    }

    public String getBindStatus() {
        return getPassportNetAddressHost() + "mobile/v1/thirdparty/getBindStatus";
    }

    public String getBindThirdToken(int i) {
        return getPassportNetAddressHost() + "mobile/v1/thirdparty/" + i + "/token";
    }

    public String bindThird() {
        return getPassportNetAddressHost() + "mobile/v1/thirdparty/bind";
    }

    public String getUnBindThird(int i) {
        return getPassportNetAddressHost() + "mobile/v1/thirdparty/" + i + "/unbind";
    }

    public String sendSms() {
        return getPassportNetAddressHost() + "mobile/sms/v2/send";
    }

    public String verifySms() {
        return getPassportNetAddressHost() + "mobile/sms/verify";
    }

    public String bindPhone() {
        return getPassportNetAddressHost() + "mobile/login/mobile/bind/v1";
    }

    public String loginValidateMobile() {
        return getPassportNetAddressHost() + "mobile/login/mobile/validate/v1";
    }

    public String setPwd() {
        return getPassportNetAddressHost() + "mobile/password/set";
    }

    public String updatePwd() {
        return getPassportNetAddressHost() + "mobile/password/modify";
    }

    public String checkIsLogin() {
        return getPassportNetAddressHost() + "mobile/login/check";
    }

    public String authenticationLogin() {
        return getPassportNetAddressHost() + "mobile/authentication/mobile";
    }

    public String changeBindCheckPhone() {
        return getPassportNetAddressHost() + "mobile/mobile/bind/check";
    }

    public String changeBind() {
        return getPassportNetAddressHost() + "mobile/mobile/bind/change";
    }

    public String oneKeyGetPhoneNumAndKey() {
        return getPassportNetAddressHost() + "authentication-server/mobile/get/p1/v1";
    }

    public String oneKeyGetPhoneNumNonce() {
        return getPassportNetAddressHost() + "authentication-server/nonce/" + System.currentTimeMillis();
    }

    public String oneKeyLogin() {
        return getPassportNetAddressHost() + "mobile/login/lightning/v1";
    }
}
