package com.alipay.sdk.widget;

import android.view.View;

/* JADX INFO: loaded from: classes.dex */
class q implements View.OnClickListener {
    final /* synthetic */ WebViewWindow aCK;

    q(WebViewWindow webViewWindow) {
        this.aCK = webViewWindow;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        WebViewWindow.c cVar = this.aCK.aCy;
        if (cVar != null) {
            view.setEnabled(false);
            WebViewWindow.f.postDelayed(new r(this, view), 256L);
            if (view != this.aCK.f1170a) {
                if (view == this.aCK.c) {
                    cVar.h(this.aCK);
                    return;
                }
                return;
            }
            cVar.g(this.aCK);
        }
    }
}
