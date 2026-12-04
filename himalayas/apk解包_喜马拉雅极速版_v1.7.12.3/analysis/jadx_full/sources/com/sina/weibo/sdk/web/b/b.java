package com.sina.weibo.sdk.web.b;

import android.content.Context;
import android.os.Bundle;
import com.sina.weibo.sdk.auth.AuthInfo;
import com.sina.weibo.sdk.web.BaseWebViewRequestData;

/* JADX INFO: loaded from: classes.dex */
public abstract class b {
    private BaseWebViewRequestData aYF;
    protected Context context;
    private String transaction;

    public interface a {
        void cQ(String str);

        void onComplete(String str);
    }

    public boolean Bg() {
        return false;
    }

    public abstract String Bh();

    public void a(a aVar) {
    }

    protected abstract void v(Bundle bundle);

    protected abstract void w(Bundle bundle);

    public b() {
    }

    public b(AuthInfo authInfo, com.sina.weibo.sdk.web.b bVar, String str, String str2, String str3, Context context) {
        this(authInfo, bVar, str, 0, str2, str3, context);
    }

    public b(AuthInfo authInfo, com.sina.weibo.sdk.web.b bVar, String str, int i, String str2, String str3, Context context) {
        this.aYF = new BaseWebViewRequestData(authInfo, bVar, str, i, str2, str3);
        this.context = context;
        this.transaction = String.valueOf(System.currentTimeMillis());
    }

    public void setContext(Context context) {
        this.context = context;
    }

    public Bundle x(Bundle bundle) {
        BaseWebViewRequestData baseWebViewRequestData = this.aYF;
        if (baseWebViewRequestData == null) {
            throw new NullPointerException("构造方法错误，请使用全参数的构造方法构建");
        }
        bundle.putSerializable("base", baseWebViewRequestData);
        switch (this.aYF.AT()) {
            case DEFAULT:
                bundle.putInt("type", 0);
                break;
            case SHARE:
                bundle.putInt("type", 1);
                break;
            case AUTH:
                bundle.putInt("type", 2);
                break;
        }
        bundle.putString("_weibo_transaction", this.transaction);
        v(bundle);
        return bundle;
    }

    public void y(Bundle bundle) {
        this.aYF = (BaseWebViewRequestData) bundle.getSerializable("base");
        this.transaction = bundle.getString("_weibo_transaction");
        w(bundle);
    }

    public BaseWebViewRequestData Bi() {
        return this.aYF;
    }
}
