package com.ximalaya.ting.android.firework.dialog;

import android.app.Dialog;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import com.ximalaya.ting.android.firework.d;
import com.ximalaya.ting.android.firework.model.NativeDialog;

/* JADX INFO: loaded from: classes2.dex */
public class a<T extends Dialog> extends Dialog implements c {
    private boolean brh;
    private Context bri;
    private CharSequence brj;
    private boolean checked;
    private String dialogClass;
    private String pageId;

    public a(Context context) {
        super(context);
        this.bri = context;
        String simpleName = getClass().getSimpleName();
        eK((TextUtils.isEmpty(simpleName) || simpleName.length() <= 3) ? getClass().getName() : simpleName);
    }

    public a(Context context, int i) {
        super(context, i);
        this.bri = context;
        String simpleName = getClass().getSimpleName();
        eK((TextUtils.isEmpty(simpleName) || simpleName.length() <= 3) ? getClass().getName() : simpleName);
    }

    @Override // android.app.Dialog
    public void setContentView(View view) {
        super.setContentView(view);
    }

    @Override // android.app.Dialog
    public void setContentView(int i) {
        super.setContentView(i);
    }

    @Override // android.app.Dialog
    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        super.setContentView(view, layoutParams);
    }

    @Override // android.app.Dialog
    public void setTitle(CharSequence charSequence) {
        this.brj = charSequence;
        super.setTitle(charSequence);
    }

    @Override // android.app.Dialog
    public void show() {
        int iCU;
        super.show();
        if (this.brh) {
            return;
        }
        try {
            Window window = getWindow();
            if (window == null || (iCU = d.cU(window.getDecorView())) == 0) {
                return;
            }
            String resourceEntryName = getContext().getResources().getResourceEntryName(iCU);
            if (TextUtils.isEmpty(resourceEntryName)) {
                return;
            }
            if (this.checked) {
                com.ximalaya.ting.android.firework.b.HU().cF(true);
                return;
            }
            if (this.pageId == null) {
                this.pageId = com.ximalaya.ting.android.firework.b.HU().bK(this.bri);
            }
            NativeDialog nativeDialog = new NativeDialog(d.eI(resourceEntryName), this.pageId, resourceEntryName, getRealTitle(), this.dialogClass);
            if (!com.ximalaya.ting.android.firework.b.HU().a(nativeDialog)) {
                dismiss();
                return;
            }
            com.ximalaya.ting.android.firework.b.HU().cF(true);
            if (nativeDialog.isInFrequency()) {
                com.ximalaya.ting.android.firework.b.HU().ap(com.ximalaya.ting.android.d.a.currentTimeMillis());
            }
            if (this.brh || this.checked) {
                return;
            }
            d.b(this.pageId, resourceEntryName, com.ximalaya.ting.android.d.a.currentTimeMillis());
        } catch (Exception unused) {
        }
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        super.dismiss();
        com.ximalaya.ting.android.firework.b.HU().cF(false);
    }

    public T eK(String str) {
        if (!TextUtils.isEmpty(str)) {
            this.dialogClass = str;
        }
        return this;
    }

    @Override // com.ximalaya.ting.android.firework.dialog.c
    public String getRealTitle() {
        CharSequence charSequence = this.brj;
        if (charSequence != null) {
            return charSequence.toString();
        }
        return null;
    }

    @Override // com.ximalaya.ting.android.firework.dialog.c
    public void setChecked(boolean z) {
        this.checked = z;
    }

    @Override // com.ximalaya.ting.android.firework.dialog.c
    public void cH(boolean z) {
        this.brh = z;
    }

    @Override // com.ximalaya.ting.android.firework.dialog.c
    public void setPageId(String str) {
        this.pageId = str;
    }

    @Override // com.ximalaya.ting.android.firework.dialog.c
    public void eL(String str) {
        this.dialogClass = str;
    }
}
