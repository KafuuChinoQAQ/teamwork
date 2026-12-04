package com.ximalaya.ting.android.host.view.datepicker.a;

import android.content.Context;
import android.graphics.Typeface;
import android.widget.TextView;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class d<T> extends b {
    private List<T> items;

    public d(Context context, List<T> list) {
        super(context);
        this.items = list;
    }

    @Override // com.ximalaya.ting.android.host.view.datepicker.a.b
    public CharSequence ln(int i) {
        if (i < 0 || i >= this.items.size()) {
            return null;
        }
        T t = this.items.get(i);
        if (t instanceof CharSequence) {
            return (CharSequence) t;
        }
        return t.toString();
    }

    @Override // com.ximalaya.ting.android.host.view.datepicker.a.f
    public int ahf() {
        return this.items.size();
    }

    @Override // com.ximalaya.ting.android.host.view.datepicker.a.b
    protected void e(TextView textView) {
        textView.setTextColor(textView.getContext().getResources().getColor(com.ximalaya.ting.android.host.a.b.host_color_666666));
        textView.setGravity(17);
        textView.setTextSize(18.0f);
        textView.setLines(1);
        textView.setTypeface(Typeface.DEFAULT, 0);
    }
}
