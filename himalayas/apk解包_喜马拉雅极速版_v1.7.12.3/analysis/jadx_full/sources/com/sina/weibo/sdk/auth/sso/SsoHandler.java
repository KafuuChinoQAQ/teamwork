package com.sina.weibo.sdk.auth.sso;

import android.app.Activity;
import android.content.Intent;
import com.sina.weibo.sdk.auth.BaseSsoHandler;

/* JADX INFO: loaded from: classes.dex */
public class SsoHandler extends BaseSsoHandler {
    private static final String EXTRA_REQUEST_CODE = "com.sina.weibo.intent.extra.REQUEST_CODE";
    private static final int REQUEST_CODE_GET_USER_INFO = 32974;

    public SsoHandler(Activity activity) {
        super(activity);
    }

    @Override // com.sina.weibo.sdk.auth.BaseSsoHandler
    protected void fillExtraIntent(Intent intent, int i) {
        super.fillExtraIntent(intent, i);
        if (i == REQUEST_CODE_GET_USER_INFO) {
            intent.putExtra(EXTRA_REQUEST_CODE, i);
        }
    }

    @Override // com.sina.weibo.sdk.auth.BaseSsoHandler
    protected void resetIntentFillData() {
        super.resetIntentFillData();
    }
}
