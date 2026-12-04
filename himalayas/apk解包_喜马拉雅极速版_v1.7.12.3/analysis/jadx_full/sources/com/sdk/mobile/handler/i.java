package com.sdk.mobile.handler;

import android.view.View;
import com.sdk.mobile.manager.login.cucc.OauthActivity;

/* JADX INFO: loaded from: classes.dex */
public final class i implements UiHandler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private OauthActivity f3109a;

    public i(OauthActivity oauthActivity) {
        this.f3109a = oauthActivity;
    }

    @Override // com.sdk.mobile.handler.UiHandler
    public final void disMiss() {
        OauthActivity oauthActivity = this.f3109a;
        if (oauthActivity == null) {
            return;
        }
        oauthActivity.disMiss();
    }

    @Override // com.sdk.mobile.handler.UiHandler
    public final View findViewById(int i) {
        OauthActivity oauthActivity = this.f3109a;
        if (oauthActivity == null) {
            return null;
        }
        return oauthActivity.findViewById(i);
    }

    @Override // com.sdk.mobile.handler.UiHandler
    public final void finish() {
        OauthActivity oauthActivity = this.f3109a;
        if (oauthActivity == null) {
            return;
        }
        oauthActivity.finish();
    }

    @Override // com.sdk.mobile.handler.UiHandler
    public final String getMobile() {
        OauthActivity oauthActivity = this.f3109a;
        if (oauthActivity == null) {
            return null;
        }
        return oauthActivity.getMobile();
    }

    @Override // com.sdk.mobile.handler.UiHandler
    public final void login() {
        OauthActivity oauthActivity = this.f3109a;
        if (oauthActivity == null) {
            return;
        }
        oauthActivity.login();
    }
}
