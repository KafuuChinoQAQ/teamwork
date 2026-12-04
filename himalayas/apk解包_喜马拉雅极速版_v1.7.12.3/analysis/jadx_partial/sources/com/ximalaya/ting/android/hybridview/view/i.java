package com.ximalaya.ting.android.hybridview.view;

import android.content.Context;
import android.os.Handler;
import android.os.Message;
import android.view.View;
import android.view.ViewStub;

/* JADX INFO: loaded from: classes2.dex */
public class i {
    private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;
    private ViewStub cJv;
    private View cJw;
    private Handler handler;
    private boolean cJx = false;
    private boolean cEG = true;

    static {
        ajc$preClinit();
    }

    private static void ajc$preClinit() {
        org.a.b.b.b bVar = new org.a.b.b.b("WarnTipViewManager.java", i.class);
        ajc$tjp_0 = bVar.a("method-call", bVar.b("1", "inflate", "android.view.LayoutInflater", "int:android.view.ViewGroup", "resource:root", "", "android.view.View"), 103);
    }

    public i(Context context) {
        akK();
        this.cJv = new ViewStub(context);
        this.handler = new Handler(context.getMainLooper()) { // from class: com.ximalaya.ting.android.hybridview.view.i.1
            @Override // android.os.Handler
            public void dispatchMessage(Message message) {
                if (message.what != 0) {
                    i.this.mb(8);
                } else {
                    i.this.mb(8);
                }
            }
        };
    }

    public void akK() {
        this.cJx = false;
        this.cEG = true;
    }

    public View akL() {
        int iAC = com.ximalaya.ting.android.hybridview.f.aC("component_tip_warn", "layout");
        if (iAC > 0) {
            this.cJv.setLayoutResource(iAC);
        }
        return this.cJv;
    }

    private View akM() {
        ViewStub viewStub;
        if (this.cJw == null && (viewStub = this.cJv) != null) {
            this.cJw = viewStub.inflate().findViewWithTag("component_tip_warn");
        }
        return this.cJw;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mb(int i) {
        View viewAkM = akM();
        if (viewAkM != null) {
            viewAkM.setVisibility(i);
        }
    }

    public void akN() {
        if (this.cJx) {
            this.cJx = false;
            mb(0);
            Handler handler = this.handler;
            if (handler != null) {
                handler.sendEmptyMessageDelayed(0, 2000L);
            }
        }
    }
}
