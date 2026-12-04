package com.ximalaya.ting.lite.b;

import android.text.Editable;
import android.text.TextWatcher;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes2.dex */
public class e implements TextWatcher {
    WeakReference<TextWatcher> bOP;

    public e(TextWatcher textWatcher) {
        this.bOP = null;
        this.bOP = new WeakReference<>(textWatcher);
    }

    public TextWatcher aBk() {
        WeakReference<TextWatcher> weakReference = this.bOP;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        TextWatcher textWatcherABk = aBk();
        if (textWatcherABk != null) {
            textWatcherABk.beforeTextChanged(charSequence, i, i2, i3);
        }
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        TextWatcher textWatcherABk = aBk();
        if (textWatcherABk != null) {
            textWatcherABk.beforeTextChanged(charSequence, i, i2, i3);
        }
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        TextWatcher textWatcherABk = aBk();
        if (textWatcherABk != null) {
            textWatcherABk.afterTextChanged(editable);
        }
    }
}
