package com.ximalaya.ting.android.host.view.datepicker.a;

import android.content.Context;

/* JADX INFO: loaded from: classes2.dex */
public class e extends b {
    private int cvb;
    private int cvc;
    private String cvd;

    public e(Context context, int i, int i2) {
        this(context, i, i2, null);
    }

    public e(Context context, int i, int i2, String str) {
        super(context);
        this.cvb = i;
        this.cvc = i2;
        this.cvd = str;
    }

    @Override // com.ximalaya.ting.android.host.view.datepicker.a.b
    public CharSequence ln(int i) {
        if (i < 0 || i >= ahf()) {
            return null;
        }
        int i2 = this.cvb + i;
        String str = this.cvd;
        return str != null ? String.format(str, Integer.valueOf(i2)) : Integer.toString(i2);
    }

    @Override // com.ximalaya.ting.android.host.view.datepicker.a.f
    public int ahf() {
        return (this.cvc - this.cvb) + 1;
    }
}
