package com.ximalaya.ting.android.host.hybrid.providerSdk.o.a;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.Window;
import android.view.WindowManager;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.ximalaya.ting.android.framework.view.dialog.l;

/* JADX INFO: loaded from: classes2.dex */
public class g extends l {
    private TextView bIr;
    private boolean bSj;
    private ProgressBar bSk;
    private String mTitle;

    public g(Context context) {
        super(context, com.ximalaya.ting.android.host.a.i.host_share_dialog);
    }

    @Override // android.app.Dialog
    protected void onCreate(Bundle bundle) {
        QE();
        initView();
        apply();
    }

    private void apply() {
        if (!TextUtils.isEmpty(this.mTitle)) {
            this.bIr.setText(this.mTitle);
            this.bIr.setVisibility(0);
            this.bSk.setVisibility(this.bSj ? 0 : 8);
            return;
        }
        this.bSk.setVisibility(0);
    }

    public void setTitle(String str) {
        this.mTitle = str;
    }

    public void dM(boolean z) {
        this.bSj = z;
    }

    private void initView() {
        this.bIr = (TextView) findViewById(com.ximalaya.ting.android.host.a.e.tv_progress);
        this.bSk = (ProgressBar) findViewById(com.ximalaya.ting.android.host.a.e.pb_progress);
    }

    private void QE() {
        setContentView(com.ximalaya.ting.android.host.a.f.hybrid_dialog_loading);
        Window window = getWindow();
        window.clearFlags(2);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = -2;
        window.setGravity(17);
        window.setAttributes(attributes);
        setCanceledOnTouchOutside(false);
    }
}
