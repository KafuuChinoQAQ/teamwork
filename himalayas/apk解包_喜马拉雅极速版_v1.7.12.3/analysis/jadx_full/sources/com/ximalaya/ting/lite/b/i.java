package com.ximalaya.ting.lite.b;

import android.view.KeyEvent;
import android.widget.TextView;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes2.dex */
public class i implements TextView.OnEditorActionListener {
    WeakReference<TextView.OnEditorActionListener> bOP;

    public i(TextView.OnEditorActionListener onEditorActionListener) {
        this.bOP = new WeakReference<>(onEditorActionListener);
    }

    public TextView.OnEditorActionListener aBl() {
        WeakReference<TextView.OnEditorActionListener> weakReference = this.bOP;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    @Override // android.widget.TextView.OnEditorActionListener
    public boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
        if (aBl() != null) {
            return aBl().onEditorAction(textView, i, keyEvent);
        }
        return false;
    }
}
