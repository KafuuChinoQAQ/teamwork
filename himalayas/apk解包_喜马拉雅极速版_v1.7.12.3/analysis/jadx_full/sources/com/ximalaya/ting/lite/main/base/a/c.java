package com.ximalaya.ting.lite.main.base.a;

import android.content.Context;
import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.View;
import android.widget.TextView;

/* JADX INFO: loaded from: classes2.dex */
public class c extends RecyclerView.v {
    private Context cpO;
    private SparseArray<View> dkH;

    public static c g(Context context, View view) {
        return new c(context, view);
    }

    private c(Context context, View view) {
        super(view);
        this.dkH = new SparseArray<>();
        this.cpO = context;
    }

    public View avY() {
        return this.itemView;
    }

    public View y(int i) {
        return nE(i);
    }

    public c b(View.OnClickListener onClickListener) {
        avY().setOnClickListener(onClickListener);
        return this;
    }

    public c cB(int i, int i2) {
        nE(i).setBackgroundResource(i2);
        return this;
    }

    public c cC(int i, int i2) {
        nE(i).setBackgroundColor(i2);
        return this;
    }

    public c cD(int i, int i2) {
        nE(i).setVisibility(i2);
        return this;
    }

    public c B(int i, boolean z) {
        nE(i).setVisibility(z ? 0 : 8);
        return this;
    }

    public c O(int i, String str) {
        return g(i, str, "");
    }

    public c g(int i, String str, String str2) {
        TextView textView = (TextView) nE(i);
        if (TextUtils.isEmpty(str)) {
            str = str2;
        }
        textView.setText(str);
        return this;
    }

    public c cE(int i, int i2) {
        ((TextView) nE(i)).setTextColor(i2);
        return this;
    }

    private <T extends View> T nE(int i) {
        T t = (T) this.dkH.get(i);
        if (t != null) {
            return t;
        }
        T t2 = (T) avY().findViewById(i);
        this.dkH.put(i, t2);
        return t2;
    }
}
