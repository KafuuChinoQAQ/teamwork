package com.ximalaya.ting.lite.main.e;

import android.content.Context;
import android.widget.LinearLayout;
import android.widget.TextView;

/* JADX INFO: loaded from: classes2.dex */
public class f {
    public static TextView aN(Context context, String str) {
        TextView textView = new TextView(context);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.setMargins(0, 0, com.ximalaya.ting.android.framework.g.b.d(context, 9.0f), 0);
        textView.setLayoutParams(layoutParams);
        textView.setBackgroundResource(com.ximalaya.ting.android.a.a.e.main_bg_category_tag);
        textView.setText(str);
        textView.setTextColor(-6710887);
        textView.setTextSize(9.0f);
        textView.setPadding(com.ximalaya.ting.lite.main.a.a.fR(context).dkM, com.ximalaya.ting.lite.main.a.a.fR(context).dkJ, com.ximalaya.ting.lite.main.a.a.fR(context).dkM, com.ximalaya.ting.lite.main.a.a.fR(context).dkJ);
        return textView;
    }
}
