package com.ximalaya.ting.android.shareservice;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.os.Bundle;
import android.text.TextUtils;
import com.sina.weibo.sdk.WbSdk;
import com.sina.weibo.sdk.api.ImageObject;
import com.sina.weibo.sdk.api.TextObject;
import com.sina.weibo.sdk.api.WebpageObject;
import com.sina.weibo.sdk.api.WeiboMultiMessage;
import com.sina.weibo.sdk.auth.AuthInfo;
import com.sina.weibo.sdk.b.k;
import com.sina.weibo.sdk.share.WbShareCallback;
import com.sina.weibo.sdk.share.WbShareHandler;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class SinaWBShareActivity extends Activity implements WbShareCallback {
    private WbShareHandler cXQ;
    private d.b cXR;
    private boolean cXS = false;

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.cXR = (d.b) getIntent().getSerializableExtra("wb_model");
        if (this.cXR == null) {
            finish();
            return;
        }
        WbSdk.install(getApplicationContext(), new AuthInfo(getApplicationContext(), com.ximalaya.ting.android.wxcallback.wxsharelogin.a.SINA_CONSUMER_KEY, com.ximalaya.ting.android.wxcallback.wxsharelogin.a.SINA_REDIRECT_URL, com.ximalaya.ting.android.wxcallback.wxsharelogin.a.SINA_SCOPE));
        this.cXQ = new WbShareHandler(this);
        this.cXQ.registerApp();
        OT();
    }

    private void OT() {
        byte[] bArrArz;
        WeiboMultiMessage weiboMultiMessage = new WeiboMultiMessage();
        if (this.cXR.arA() == 1) {
            if (this.cXR.ary() != null) {
                bArrArz = this.cXR.ary();
            } else {
                bArrArz = this.cXR.arz();
            }
            weiboMultiMessage.imageObject = A(bArrArz);
        } else {
            weiboMultiMessage.textObject = arK();
            weiboMultiMessage.mediaObject = arL();
            weiboMultiMessage.imageObject = A(this.cXR.arz());
        }
        if (!fx(getApplicationContext())) {
            weiboMultiMessage.imageObject = null;
        }
        this.cXQ.shareMessage(weiboMultiMessage, false);
    }

    private TextObject arK() {
        TextObject textObject = new TextObject();
        if (!TextUtils.isEmpty(this.cXR.getContent()) && !TextUtils.isEmpty(this.cXR.getShareUrl()) && this.cXR.getContent().contains(this.cXR.getShareUrl())) {
            textObject.text = this.cXR.getContent().replace(this.cXR.getShareUrl(), "");
        } else {
            textObject.text = this.cXR.getContent();
        }
        return textObject;
    }

    private ImageObject A(byte[] bArr) {
        ImageObject imageObject = new ImageObject();
        imageObject.imageData = bArr;
        return imageObject;
    }

    private WebpageObject arL() {
        WebpageObject webpageObject = new WebpageObject();
        webpageObject.identify = k.AQ();
        webpageObject.description = this.cXR.getDescription();
        webpageObject.thumbData = this.cXR.arz() == null ? this.cXR.ary() : this.cXR.arz();
        webpageObject.actionUrl = this.cXR.getShareUrl();
        webpageObject.defaultText = this.cXR.arD();
        return webpageObject;
    }

    @Override // android.app.Activity
    protected void onActivityResult(int i, int i2, Intent intent) {
        WbShareHandler wbShareHandler;
        super.onActivityResult(i, i2, intent);
        if (!this.cXS && (wbShareHandler = this.cXQ) != null) {
            wbShareHandler.doResultIntent(intent, this);
        }
        this.cXS = true;
        if (intent.getExtras() == null) {
            finish();
        }
    }

    @Override // com.sina.weibo.sdk.share.WbShareCallback
    public void onWbShareSuccess() {
        h.a.arJ().na(0);
        finish();
    }

    @Override // com.sina.weibo.sdk.share.WbShareCallback
    public void onWbShareCancel() {
        h.a.arJ().na(2);
        finish();
    }

    @Override // com.sina.weibo.sdk.share.WbShareCallback
    public void onWbShareFail() {
        h.a.arJ().na(1);
        finish();
    }

    public boolean fx(Context context) {
        try {
            List<PackageInfo> installedPackages = context.getPackageManager().getInstalledPackages(0);
            if (installedPackages != null) {
                for (int i = 0; i < installedPackages.size(); i++) {
                    if (installedPackages.get(i).packageName.equals("com.sina.weibo")) {
                        return true;
                    }
                }
            }
        } catch (Exception unused) {
        }
        return false;
    }
}
