package com.ximalaya.ting.android.firework.dialog;

import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.support.v4.app.DialogFragment;
import android.support.v4.app.j;
import android.support.v4.app.o;
import android.text.TextUtils;
import android.view.Window;
import com.ximalaya.ting.android.firework.d;
import com.ximalaya.ting.android.firework.model.NativeDialog;
import java.lang.reflect.Field;

/* JADX INFO: loaded from: classes2.dex */
public abstract class FireworkBaseDialogFragment<T extends DialogFragment> extends DialogFragment {
    private boolean brh;
    private j brk;
    private String dialogClass;
    private boolean inFrequency = false;
    private String pageId;

    @Override // android.support.v4.app.DialogFragment, android.support.v4.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        String simpleName = getClass().getSimpleName();
        if (TextUtils.isEmpty(simpleName) || simpleName.length() <= 3) {
            simpleName = getClass().getName();
        }
        this.inFrequency = false;
        eN(simpleName);
    }

    @Override // android.support.v4.app.DialogFragment
    public void a(j jVar, String str) {
        this.brk = jVar;
        super.a(jVar, str);
    }

    public void b(j jVar, String str) {
        this.brk = jVar;
        try {
            Field declaredField = DialogFragment.class.getDeclaredField("mDismissed");
            declaredField.setAccessible(true);
            declaredField.setBoolean(this, false);
            Field declaredField2 = DialogFragment.class.getDeclaredField("mShownByMe");
            declaredField2.setAccessible(true);
            declaredField2.setBoolean(this, true);
            o oVarFK = jVar.fK();
            oVarFK.a(this, str);
            oVarFK.commitAllowingStateLoss();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.support.v4.app.DialogFragment, android.support.v4.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        Dialog dialog;
        int iCU;
        super.onActivityCreated(bundle);
        if (this.brh || (dialog = getDialog()) == 0) {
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
            if (TextUtils.isEmpty(this.pageId)) {
                this.pageId = com.ximalaya.ting.android.firework.b.HU().bK(getContext());
            }
            if (TextUtils.isEmpty(this.dialogClass)) {
                this.dialogClass = getClass().getCanonicalName();
            }
            NativeDialog nativeDialog = new NativeDialog(d.eI(resourceEntryName), this.pageId, resourceEntryName, realTitle, this.dialogClass);
            if (!com.ximalaya.ting.android.firework.b.HU().a(nativeDialog)) {
                dismissAllowingStateLoss();
                return;
            }
            if (dialog instanceof c) {
                ((c) dialog).setChecked(true);
                c cVar = (c) getDialog();
                cVar.cH(this.brh);
                cVar.setPageId(this.pageId);
                cVar.eL(resourceEntryName);
            }
            com.ximalaya.ting.android.firework.b.HU().cF(true);
            if (this.brh) {
                return;
            }
            if (nativeDialog.isInFrequency()) {
                com.ximalaya.ting.android.firework.b.HU().ap(com.ximalaya.ting.android.d.a.currentTimeMillis());
            }
            d.b(this.pageId, resourceEntryName, com.ximalaya.ting.android.d.a.currentTimeMillis());
        } catch (Exception unused) {
        }
    }

    @Override // android.support.v4.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        super.onDismiss(dialogInterface);
        com.ximalaya.ting.android.firework.b.HU().cF(false);
        if (this.brh) {
            return;
        }
        d.b(this.pageId, this.dialogClass, com.ximalaya.ting.android.d.a.currentTimeMillis());
    }

    @Override // android.support.v4.app.DialogFragment, android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        super.onCancel(dialogInterface);
        com.ximalaya.ting.android.firework.b.HU().cF(false);
    }

    @Override // android.support.v4.app.DialogFragment
    public void dismissAllowingStateLoss() {
        super.dismissAllowingStateLoss();
        com.ximalaya.ting.android.firework.b.HU().cF(false);
        if (this.brh) {
            return;
        }
        d.b(this.pageId, this.dialogClass, com.ximalaya.ting.android.d.a.currentTimeMillis());
    }

    @Override // android.support.v4.app.Fragment
    public void onResume() {
        com.ximalaya.ting.android.firework.b.HU().cF(true);
        super.onResume();
        d.a(this.pageId, this.dialogClass, getDialog());
        if (this.inFrequency) {
            com.ximalaya.ting.android.firework.b.HU().ap(com.ximalaya.ting.android.d.a.currentTimeMillis());
        }
    }

    public T eN(String str) {
        if (!TextUtils.isEmpty(str)) {
            this.dialogClass = str;
        }
        return this;
    }
}
