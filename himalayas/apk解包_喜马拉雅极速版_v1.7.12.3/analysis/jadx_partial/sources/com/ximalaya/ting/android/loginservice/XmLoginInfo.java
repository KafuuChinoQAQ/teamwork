package com.ximalaya.ting.android.loginservice;

import java.io.Serializable;

/* JADX INFO: loaded from: classes2.dex */
public class XmLoginInfo implements Serializable {
    private static final long serialVersionUID = 7316926330144414404L;
    public AuthInfo authInfo;
    public NormalLoginInfo normalLoginInfo;

    public static class AuthInfo implements Serializable {
        private static final long serialVersionUID = 7316926330144414404L;
        private String access_token;
        private String backCode;
        private String deviceId;
        private String displayName;
        private String errorMsg;
        private String expires_in;
        private String macKey;
        private String msg;
        private String openid;
        private String photoUrl;
        private String refreshToken;
        private String remind_in;
        private int ret;
        private int thirdPartId;
        private String token_type;
        private String uid;

        public String getDisplayName() {
            return this.displayName;
        }

        public void setDisplayName(String str) {
            this.displayName = str;
        }

        public String getPhotoUrl() {
            return this.photoUrl;
        }

        public void setPhotoUrl(String str) {
            this.photoUrl = str;
        }

        public int getThirdPartId() {
            return this.thirdPartId;
        }

        public void setThirdPartId(int i) {
            this.thirdPartId = i;
        }

        public int getRet() {
            return this.ret;
        }

        public void setRet(int i) {
            this.ret = i;
        }

        public String getMsg() {
            return this.msg;
        }

        public void setMsg(String str) {
            this.msg = str;
        }

        public String getAccess_token() {
            return this.access_token;
        }

        public void setAccess_token(String str) {
            this.access_token = str;
        }

        public String getExpires_in() {
            return this.expires_in;
        }

        public void setExpires_in(String str) {
            this.expires_in = str;
        }

        public String getOpenid() {
            return this.openid;
        }

        public void setOpenid(String str) {
            this.openid = str;
        }

        public String getRemind_in() {
            return this.remind_in;
        }

        public void setRemind_in(String str) {
            this.remind_in = str;
        }

        public String getErrorMsg() {
            return this.errorMsg;
        }

        public void setErrorMsg(String str) {
            this.errorMsg = str;
        }

        public String getDeviceId() {
            return this.deviceId;
        }

        public void setDeviceId(String str) {
            this.deviceId = str;
        }

        public String getUid() {
            return this.uid;
        }

        public void setUid(String str) {
            this.uid = str;
        }

        public String getToken_type() {
            return this.token_type;
        }

        public void setToken_type(String str) {
            this.token_type = str;
        }

        public String getMacKey() {
            return this.macKey;
        }

        public void setMacKey(String str) {
            this.macKey = str;
        }

        public String getRefreshToken() {
            return this.refreshToken;
        }

        public void setRefreshToken(String str) {
            this.refreshToken = str;
        }

        public void setBackCode(String str) {
            this.backCode = str;
        }

        public String getBackCode() {
            return this.backCode;
        }
    }

    public static class NormalLoginInfo implements Serializable {
        private static final long serialVersionUID = 7316926330144414404L;
        private String name;
        private String pass;

        public NormalLoginInfo() {
        }

        public NormalLoginInfo(String str, String str2) {
            this.name = str;
            this.pass = str2;
        }

        public String getName() {
            return this.name;
        }

        public void setName(String str) {
            this.name = str;
        }

        public String getPass() {
            return this.pass;
        }

        public void setPass(String str) {
            this.pass = str;
        }
    }

    public static class InputLoginInfo extends NormalLoginInfo {
        public InputLoginInfo() {
        }

        public InputLoginInfo(String str, String str2) {
            setName(str);
            setPass(str2);
        }
    }
}
