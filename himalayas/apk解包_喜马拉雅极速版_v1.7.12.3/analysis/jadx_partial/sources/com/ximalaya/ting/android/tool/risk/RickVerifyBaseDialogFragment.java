package com.ximalaya.ting.android.tool.risk;

import android.content.DialogInterface;
import android.content.Intent;
import android.support.v4.app.DialogFragment;
import android.support.v4.app.j;
import android.support.v4.app.o;
import java.lang.reflect.Field;

/* JADX INFO: loaded from: classes2.dex */
public class RickVerifyBaseDialogFragment extends DialogFragment {
    private boolean bsn = false;
    private j cXY;

    public void cQ(boolean z) {
        this.bsn = z;
    }

    public boolean IZ() {
        return this.bsn || isAdded();
    }

    @Override // android.support.v4.app.DialogFragment
    public void a(j jVar, String str) {
        this.cXY = jVar;
        if (IZ()) {
            return;
        }
        cQ(true);
        c(jVar, str);
    }

    public void b(j jVar, String str) {
        this.cXY = jVar;
        if (!IZ()) {
            cQ(true);
        }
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

    public void c(j jVar, String str) {
        this.cXY = jVar;
        if (!IZ()) {
            cQ(true);
        }
        try {
            Field declaredField = DialogFragment.class.getDeclaredField("mDismissed");
            declaredField.setAccessible(true);
            declaredField.setBoolean(this, false);
            Field declaredField2 = DialogFragment.class.getDeclaredField("mShownByMe");
            declaredField2.setAccessible(true);
            declaredField2.setBoolean(this, true);
            o oVarFK = jVar.fK();
            oVarFK.a(this, str);
            oVarFK.commitNowAllowingStateLoss();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // android.support.v4.app.DialogFragment
    public void dismiss() {
        if (isAdded()) {
            if (this.cXY != null) {
                dismissAllowingStateLoss();
            }
            cQ(false);
        }
    }

    @Override // android.support.v4.app.DialogFragment
    public void dismissAllowingStateLoss() {
        if (isAdded()) {
            if (this.cXY != null) {
                super.dismissAllowingStateLoss();
            }
            cQ(false);
        }
    }

    @Override // android.support.v4.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        cQ(false);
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

    @Override // android.support.v4.app.DialogFragment, android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        super.onCancel(dialogInterface);
        cQ(false);
    }
}
