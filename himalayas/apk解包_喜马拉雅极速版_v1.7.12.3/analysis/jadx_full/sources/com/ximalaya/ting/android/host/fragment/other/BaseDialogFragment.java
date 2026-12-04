package com.ximalaya.ting.android.host.fragment.other;

import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import com.tencent.bugly.crashreport.CrashReport;
import com.ximalaya.ting.android.firework.dialog.FireworkBaseDialogFragment;
import com.ximalaya.ting.android.framework.g.z;
import com.ximalaya.ting.android.host.fragment.other.BaseDialogFragment;

/* JADX INFO: loaded from: classes2.dex */
public class BaseDialogFragment<T extends BaseDialogFragment> extends FireworkBaseDialogFragment<T> {
    private a bIf;
    protected com.ximalaya.ting.android.framework.a.a bIg;
    public String tag = "";
    protected int bGy = 0;
    private boolean bsn = false;

    public interface a {
        void onDismiss();
    }

    public void clear() {
    }

    public void cQ(boolean z) {
        this.bsn = z;
    }

    public boolean IZ() {
        return this.bsn || isAdded();
    }

    @Override // com.ximalaya.ting.android.firework.dialog.FireworkBaseDialogFragment, android.support.v4.app.DialogFragment
    public void a(android.support.v4.app.j jVar, String str) {
        if (IZ()) {
            return;
        }
        z.cV(true);
        cQ(true);
        super.b(jVar, str);
    }

    @Override // android.support.v4.app.DialogFragment
    public void dismiss() {
        if (isAdded()) {
            if (eZ() != null) {
                dismissAllowingStateLoss();
            }
            cQ(false);
        }
    }

    @Override // com.ximalaya.ting.android.firework.dialog.FireworkBaseDialogFragment, android.support.v4.app.DialogFragment
    public void dismissAllowingStateLoss() {
        if (isAdded()) {
            if (eZ() != null) {
                super.dismissAllowingStateLoss();
            }
            cQ(false);
        }
    }

    @Override // android.support.v4.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        z.cV(false);
        cQ(false);
    }

    public boolean IX() {
        return (!isAdded() || isRemoving() || isDetached()) ? false : true;
    }

    protected View findViewById(int i) {
        if (getView() != null) {
            return getView().findViewById(i);
        }
        return null;
    }

    public final String jm(int i) {
        return eY() == null ? "" : eY().getString(i);
    }

    public Resources Ja() throws NullPointerException {
        return eY().getResources();
    }

    @Override // android.support.v4.app.Fragment
    public void startActivity(Intent intent) {
        if (eY() == null) {
            return;
        }
        eY().startActivity(intent);
    }

    @Override // android.support.v4.app.Fragment
    public void startActivity(Intent intent, Bundle bundle) throws IllegalStateException {
        if (eY() == null) {
            return;
        }
        if (Build.VERSION.SDK_INT >= 16) {
            eY().startActivity(intent, bundle);
        } else {
            super.startActivity(intent, bundle);
        }
    }

    @Override // android.support.v4.app.DialogFragment, android.support.v4.app.Fragment
    public void onStart() {
        try {
            super.onStart();
        } catch (Exception e) {
            e.printStackTrace();
            dismiss();
        }
    }

    @Override // android.support.v4.app.Fragment
    public void startActivityForResult(Intent intent, int i) {
        if (eY() == null) {
            return;
        }
        eY().startActivityForResult(intent, i);
    }

    @Override // com.ximalaya.ting.android.firework.dialog.FireworkBaseDialogFragment, android.support.v4.app.Fragment
    public void onResume() {
        super.onResume();
        CrashReport.setUserSceneTag(eY(), this.bGy);
    }

    @Override // com.ximalaya.ting.android.firework.dialog.FireworkBaseDialogFragment, android.support.v4.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        super.onDismiss(dialogInterface);
        a aVar = this.bIf;
        if (aVar != null) {
            aVar.onDismiss();
        }
    }

    @Override // com.ximalaya.ting.android.firework.dialog.FireworkBaseDialogFragment, android.support.v4.app.DialogFragment, android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        super.onCancel(dialogInterface);
        cQ(false);
    }

    @Override // android.support.v4.app.DialogFragment, android.support.v4.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        com.ximalaya.ting.android.framework.a.a aVar = this.bIg;
        if (aVar != null) {
            aVar.onReady();
        }
    }

    public void c(com.ximalaya.ting.android.framework.a.a aVar) {
        this.bIg = aVar;
    }

    public void a(a aVar) {
        this.bIf = aVar;
    }
}
