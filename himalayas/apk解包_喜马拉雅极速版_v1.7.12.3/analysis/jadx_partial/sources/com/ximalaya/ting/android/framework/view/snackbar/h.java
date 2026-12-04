package com.ximalaya.ting.android.framework.view.snackbar;

import android.annotation.TargetApi;
import android.content.Context;
import android.view.View;
import android.view.ViewParent;

/* JADX INFO: loaded from: classes2.dex */
@TargetApi(16)
class h extends View {
    public h(Context context) {
        super(context);
        setSaveEnabled(false);
        setWillNotDraw(true);
        setVisibility(8);
    }

    @Override // android.view.View
    public void onWindowSystemUiVisibilityChanged(int i) {
        super.onWindowSystemUiVisibilityChanged(i);
        ViewParent parent = getParent();
        if (parent instanceof Snackbar) {
            ((Snackbar) parent).jK(i);
        }
    }
}
