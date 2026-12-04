package com.sina.weibo.sdk.b;

import android.app.AlertDialog;
import android.content.Context;
import com.ximalaya.ting.android.xmtrace.PluginAgent;

/* JADX INFO: loaded from: classes.dex */
public class j {
    private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;

    static {
        ajc$preClinit();
    }

    private static void ajc$preClinit() {
        org.a.b.b.b bVar = new org.a.b.b.b("UIUtils.java", j.class);
        ajc$tjp_0 = bVar.a("method-call", bVar.b("1", com.ximalaya.ting.android.host.model.ad.c.TYPE_TOUTIAO_SHOW, "android.app.AlertDialog", "", "", "", "void"), 50);
    }

    public static int a(int i, Context context) {
        return (int) ((i * context.getResources().getDisplayMetrics().density) + 0.5f);
    }

    public static void h(Context context, String str, String str2) {
        if (context != null) {
            AlertDialog alertDialogCreate = new AlertDialog.Builder(context).setTitle(str).setMessage(str2).create();
            org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, (Object) null, alertDialogCreate);
            try {
                alertDialogCreate.show();
            } finally {
                PluginAgent.aspectOf().afterDialogShow(aVarA);
            }
        }
    }
}
