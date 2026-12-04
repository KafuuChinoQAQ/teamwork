package com.ximalaya.ting.android.firework.dialog;

import android.app.Dialog;
import android.content.Context;
import android.text.TextUtils;
import android.view.Window;
import com.ximalaya.ting.android.firework.d;
import com.ximalaya.ting.android.firework.dialog.b;
import com.ximalaya.ting.android.firework.model.NativeDialog;
import com.ximalaya.ting.android.xmtrace.PluginAgent;

/* JADX INFO: loaded from: classes2.dex */
public abstract class b<T extends b> {
    private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;
    private boolean brh;
    private Context bri;
    private String dialogClass;
    private String pageId;

    static {
        ajc$preClinit();
    }

    private static void ajc$preClinit() {
        org.a.b.b.b bVar = new org.a.b.b.b("BaseDialogBuilder.java", b.class);
        ajc$tjp_0 = bVar.a("method-call", bVar.b("1", com.ximalaya.ting.android.host.model.ad.c.TYPE_TOUTIAO_SHOW, "android.app.Dialog", "", "", "", "void"), 42);
    }

    protected abstract Dialog getDialog();

    public b(Context context) {
        this.bri = context;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void show() {
        int iCU;
        Dialog dialog = getDialog();
        if (dialog != 0) {
            org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, dialog);
            try {
                dialog.show();
                PluginAgent.aspectOf().afterDialogShow(aVarA);
            } catch (Throwable th) {
                PluginAgent.aspectOf().afterDialogShow(aVarA);
                throw th;
            }
        }
        if (dialog == 0 || this.brh) {
            return;
        }
        try {
            Window window = dialog.getWindow();
            if (window == null || (iCU = d.cU(window.getDecorView())) == 0) {
                return;
            }
            String resourceEntryName = dialog.getContext().getResources().getResourceEntryName(iCU);
            if (TextUtils.isEmpty(resourceEntryName)) {
                return;
            }
            String realTitle = dialog instanceof c ? ((c) dialog).getRealTitle() : null;
            if (this.pageId == null) {
                this.pageId = com.ximalaya.ting.android.firework.b.HU().bK(this.bri);
            }
            if (this.dialogClass == null) {
                this.dialogClass = dialog.getClass().getCanonicalName();
            }
            NativeDialog nativeDialog = new NativeDialog(d.eI(resourceEntryName), this.pageId, resourceEntryName, realTitle, this.dialogClass);
            if (!com.ximalaya.ting.android.firework.b.HU().a(nativeDialog)) {
                dialog.dismiss();
                return;
            }
            if (dialog instanceof c) {
                ((c) dialog).setChecked(true);
            }
            if (dialog instanceof c) {
                c cVar = (c) getDialog();
                cVar.cH(this.brh);
                cVar.setPageId(this.pageId);
                cVar.eL(resourceEntryName);
            }
            com.ximalaya.ting.android.firework.b.HU().cF(true);
            if (getDialog() == null || this.brh) {
                return;
            }
            if (nativeDialog.isInFrequency()) {
                com.ximalaya.ting.android.firework.b.HU().ap(com.ximalaya.ting.android.d.a.currentTimeMillis());
            }
            d.b(this.pageId, resourceEntryName, com.ximalaya.ting.android.d.a.currentTimeMillis());
        } catch (Exception unused) {
        }
    }

    public void dismiss() {
        com.ximalaya.ting.android.firework.b.HU().cF(false);
    }

    public T eM(String str) {
        if (!TextUtils.isEmpty(str)) {
            this.dialogClass = str;
        }
        return this;
    }
}
