package com.ximalaya.ting.android.pay.basepay;

import android.app.Activity;
import android.support.v4.app.Fragment;
import android.text.TextUtils;
import com.coloros.mcssdk.mode.CommandMessage;
import com.google.gson.Gson;
import com.google.gson.a.c;
import com.tencent.mm.opensdk.modelpay.PayReq;
import com.ximalaya.ting.android.host.xdcs.a.b;
import com.ximalaya.ting.android.pay.wxpay.WeiXinPayTool;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class PayActionHelper {
    private static String cTD = "";

    public interface a {
        void a(com.ximalaya.ting.android.pay.basepay.a aVar);
    }

    public static void lX(String str) {
        cTD = str;
    }

    public static void a(Activity activity, Fragment fragment, String str, final a aVar) {
        String string;
        WeiXinPayTool weiXinPayTool;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (TextUtils.isEmpty(cTD)) {
            throw new RuntimeException("sWxPayAppId is null,Please call PayActionHelper.initWxPay set wxAppId first");
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            int i = jSONObject.getInt(b.PAY_TYPE);
            String strOptString = null;
            if (jSONObject.has(CommandMessage.PARAMS)) {
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(CommandMessage.PARAMS);
                if (jSONObjectOptJSONObject != null && jSONObjectOptJSONObject.has("payInfo")) {
                    strOptString = jSONObjectOptJSONObject.optString("payInfo");
                }
                string = jSONObject.optString(CommandMessage.PARAMS);
            } else {
                strOptString = jSONObject.optString("payInfo");
                string = jSONObject.toString();
            }
            if (i == 2) {
                PayReq payReqLY = lY(string);
                if (fragment != null) {
                    weiXinPayTool = new WeiXinPayTool(fragment, cTD);
                } else {
                    weiXinPayTool = new WeiXinPayTool(activity, cTD);
                }
                weiXinPayTool.startWxPay(payReqLY, new WeiXinPayTool.WeiXinPayCallBack() { // from class: com.ximalaya.ting.android.pay.basepay.PayActionHelper.1
                    @Override // com.ximalaya.ting.android.pay.wxpay.WeiXinPayTool.WeiXinPayCallBack
                    public void onPayFinish(int i2, String str2) {
                        com.ximalaya.ting.android.pay.basepay.a aVar2 = new com.ximalaya.ting.android.pay.basepay.a();
                        aVar2.retCode = i2;
                        aVar2.errorMsg = str2;
                        aVar.a(aVar2);
                    }
                });
                return;
            }
            if (i == 1) {
                new com.ximalaya.ting.android.pay.a.b(activity).a(strOptString, new com.ximalaya.ting.android.pay.a.b.a() { // from class: com.ximalaya.ting.android.pay.basepay.PayActionHelper.2
                    @Override // com.ximalaya.ting.android.pay.a.b.a
                    public void onPayFinish(int i2, String str2) {
                        com.ximalaya.ting.android.pay.basepay.a aVar2 = new com.ximalaya.ting.android.pay.basepay.a();
                        aVar2.retCode = i2;
                        aVar2.errorMsg = str2;
                        aVar.a(aVar2);
                    }
                });
            } else if (aVar != null) {
                com.ximalaya.ting.android.pay.basepay.a aVar2 = new com.ximalaya.ting.android.pay.basepay.a();
                aVar2.retCode = -1;
                aVar2.errorMsg = "支付失败,不支持的支付类型";
                aVar.a(aVar2);
            }
        } catch (Exception e) {
            e.printStackTrace();
            com.ximalaya.ting.android.pay.basepay.a aVar3 = new com.ximalaya.ting.android.pay.basepay.a();
            aVar3.retCode = -1;
            aVar3.errorMsg = "支付失败";
            aVar.a(aVar3);
        }
    }

    private static PayReq lY(String str) throws JSONException {
        WxpayModel wxpayModel;
        JSONObject jSONObject = new JSONObject(str);
        try {
            wxpayModel = (WxpayModel) new Gson().fromJson(str, WxpayModel.class);
        } catch (Exception e) {
            e.printStackTrace();
            wxpayModel = null;
        }
        if (jSONObject.has("package") && wxpayModel != null) {
            wxpayModel.setPackage(jSONObject.optString("package"));
        }
        PayReq payReq = new PayReq();
        payReq.appId = wxpayModel.getAppid();
        payReq.partnerId = wxpayModel.getPartnerid();
        payReq.prepayId = wxpayModel.getPrepayid();
        payReq.nonceStr = wxpayModel.getNoncestr();
        payReq.timeStamp = wxpayModel.getTimestamp();
        payReq.packageValue = wxpayModel.getPackageValue();
        payReq.sign = wxpayModel.getSign();
        return payReq;
    }

    public static class WxpayModel {

        @c("appid")
        private String appid;

        @c("noncestr")
        private String noncestr;

        @c("packageValue")
        private String packageValue;

        @c("partnerid")
        private String partnerid;

        @c("prepayid")
        private String prepayid;

        @c("sign")
        private String sign;

        @c(com.ximalaya.ting.android.hybridview.e.a.a.cIf)
        private String timestamp;

        public String getAppid() {
            return this.appid;
        }

        public void setAppid(String str) {
            this.appid = str;
        }

        public String getPartnerid() {
            return this.partnerid;
        }

        public void setPartnerid(String str) {
            this.partnerid = str;
        }

        public String getPrepayid() {
            return this.prepayid;
        }

        public void setPrepayid(String str) {
            this.prepayid = str;
        }

        public String getNoncestr() {
            return this.noncestr;
        }

        public void setNoncestr(String str) {
            this.noncestr = str;
        }

        public String getTimestamp() {
            return this.timestamp;
        }

        public void setTimestamp(String str) {
            this.timestamp = str;
        }

        public String getPackageValue() {
            return this.packageValue;
        }

        public void setPackageValue(String str) {
            this.packageValue = str;
        }

        public void setPackage(String str) {
            this.packageValue = str;
        }

        public String getSign() {
            return this.sign;
        }

        public void setSign(String str) {
            this.sign = str;
        }

        public String toString() {
            return "WxpayModel{appid='" + this.appid + "', partnerid='" + this.partnerid + "', prepayid='" + this.prepayid + "', noncestr='" + this.noncestr + "', timestamp='" + this.timestamp + "', packageValue='" + this.packageValue + "', sign='" + this.sign + "'}";
        }
    }
}
