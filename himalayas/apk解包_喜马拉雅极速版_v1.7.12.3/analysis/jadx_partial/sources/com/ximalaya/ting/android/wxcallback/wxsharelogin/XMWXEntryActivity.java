package com.ximalaya.ting.android.wxcallback.wxsharelogin;

import android.annotation.TargetApi;
import android.app.Activity;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import com.tencent.mm.opensdk.modelbase.BaseReq;
import com.tencent.mm.opensdk.modelbase.BaseResp;
import com.tencent.mm.opensdk.modelmsg.SendAuth;
import com.tencent.mm.opensdk.modelmsg.ShowMessageFromWX;
import com.tencent.mm.opensdk.openapi.IWXAPI;
import com.tencent.mm.opensdk.openapi.IWXAPIEventHandler;
import com.tencent.mm.opensdk.openapi.WXAPIFactory;

/* JADX INFO: loaded from: classes2.dex */
public class XMWXEntryActivity extends Activity implements IWXAPIEventHandler {
    private IWXAPI api;

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.api = WXAPIFactory.createWXAPI(this, a.WEIXIN_APP_ID, false);
        this.api.handleIntent(getIntent(), this);
    }

    @Override // android.app.Activity
    protected void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        setIntent(intent);
        this.api.handleIntent(intent, this);
    }

    @Override // com.tencent.mm.opensdk.openapi.IWXAPIEventHandler
    public void onReq(BaseReq baseReq) {
        if (baseReq instanceof ShowMessageFromWX.Req) {
            ShowMessageFromWX.Req req = (ShowMessageFromWX.Req) baseReq;
            if (req.message != null && "from=weixin_papay".equals(req.message.messageExt)) {
                c.arR().a("7", true, req.message.messageExt, 0);
            }
        }
        c.arR().a(baseReq);
        if (Build.VERSION.SDK_INT >= 16) {
            finishAffinity();
        } else {
            finish();
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:25:0x0047  */
    @Override // com.tencent.mm.opensdk.openapi.IWXAPIEventHandler
    @TargetApi(16)
    public void onResp(BaseResp baseResp) {
        String str = baseResp.transaction;
        byte b2 = 1;
        boolean z = baseResp.errCode == 0;
        if (str != null) {
            switch (str.hashCode()) {
                case 48:
                    if (!str.equals(com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT)) {
                        b2 = -1;
                    } else {
                        b2 = 3;
                    }
                    break;
                case 49:
                    if (!str.equals("1")) {
                        b2 = -1;
                    } else {
                        b2 = 4;
                    }
                    break;
                case 50:
                    if (!str.equals("2")) {
                        b2 = -1;
                    } else {
                        b2 = 2;
                    }
                    break;
                case 51:
                case 52:
                default:
                    b2 = -1;
                    break;
                case 53:
                    if (!str.equals("5")) {
                        b2 = -1;
                    } else {
                        b2 = 0;
                    }
                    break;
                case 54:
                    if (!str.equals("6")) {
                        b2 = -1;
                    }
                    break;
            }
            switch (b2) {
                case 0:
                case 1:
                    c.arR().a(str, z, z ? ((SendAuth.Resp) baseResp).code : baseResp.errStr, baseResp.errCode);
                    break;
                case 2:
                    c.arR().a(str, z, z ? "" : baseResp.errStr, baseResp.errCode);
                    break;
                case 3:
                case 4:
                    c.arR().a(str, z, z ? "" : baseResp.errStr, baseResp.errCode);
                    break;
                default:
                    c.arR().mB(str);
                    break;
            }
        } else if (baseResp.getType() == 19) {
            baseResp.transaction = "8";
        } else if (baseResp.getType() == 18) {
            baseResp.transaction = String.valueOf(18);
        }
        c.arR().a(baseResp);
        if (Build.VERSION.SDK_INT >= 16) {
            finishAffinity();
        } else {
            finish();
        }
    }
}
