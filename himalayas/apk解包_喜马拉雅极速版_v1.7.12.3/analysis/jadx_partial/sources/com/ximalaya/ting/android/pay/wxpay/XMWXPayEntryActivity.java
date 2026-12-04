package com.ximalaya.ting.android.pay.wxpay;

import android.content.Intent;
import android.os.Bundle;
import android.support.v4.app.FragmentActivity;
import com.tencent.mm.opensdk.modelbase.BaseReq;
import com.tencent.mm.opensdk.modelbase.BaseResp;
import com.tencent.mm.opensdk.openapi.IWXAPI;
import com.tencent.mm.opensdk.openapi.IWXAPIEventHandler;
import com.tencent.mm.opensdk.openapi.WXAPIFactory;

/* JADX INFO: loaded from: classes2.dex */
public class XMWXPayEntryActivity extends FragmentActivity implements IWXAPIEventHandler {
    private IWXAPI api;

    @Override // com.tencent.mm.opensdk.openapi.IWXAPIEventHandler
    public void onReq(BaseReq baseReq) {
    }

    @Override // android.support.v4.app.FragmentActivity, android.support.v4.app.SupportActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.api = WXAPIFactory.createWXAPI(this, WeiXinPayTool.sAppId);
        this.api.handleIntent(getIntent(), this);
    }

    @Override // android.support.v4.app.FragmentActivity, android.app.Activity
    protected void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        setIntent(intent);
        this.api.handleIntent(intent, this);
    }

    @Override // android.support.v4.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
    }

    @Override // com.tencent.mm.opensdk.openapi.IWXAPIEventHandler
    public void onResp(BaseResp baseResp) {
        String str;
        int i = -1;
        if (baseResp.getType() != 5) {
            str = "微信支付失败";
        } else if (baseResp.errCode == 0) {
            str = "微信支付成功";
            i = 0;
        } else if (baseResp.errCode == -2) {
            str = "微信支付已取消";
            i = -2;
        } else if (baseResp.errCode == -1) {
            str = "微信支付时遇到错误";
        } else if (baseResp.errCode == -3) {
            str = "微信支付请求发送失败";
            i = -3;
        } else if (baseResp.errCode == -5) {
            str = "微信支付未支持";
            i = -5;
        } else {
            str = "微信支付失败";
        }
        if (WeiXinPayTool.sWeiXinPayCallBack != null) {
            WeiXinPayTool.sWeiXinPayCallBack.onPayFinish(i, str);
            WeiXinPayTool.sWeiXinPayCallBack = null;
        }
        finish();
    }
}
