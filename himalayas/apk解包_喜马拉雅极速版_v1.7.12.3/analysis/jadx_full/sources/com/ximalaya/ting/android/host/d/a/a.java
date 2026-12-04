package com.ximalaya.ting.android.host.d.a;

import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.ximalaya.ting.android.framework.BaseApplication;
import com.ximalaya.ting.android.host.c.e;
import com.ximalaya.ting.android.host.view.AdsorbView;
import com.ximalaya.ting.android.opensdk.util.m;

/* JADX INFO: loaded from: classes2.dex */
public class a {
    public static void a(AdsorbView adsorbView) {
        if (adsorbView == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = adsorbView.getLayoutParams();
        if (layoutParams instanceof RelativeLayout.LayoutParams) {
            m mVarFr = m.fr(BaseApplication.getMyApplicationContext());
            if (mVarFr.contains("global_float_coin_enter_is_right") && mVarFr.contains("global_float_coin_enter_is_right")) {
                int i = mVarFr.getInt("global_float_coin_enter_bottom_margin", 0);
                boolean z = mVarFr.getBoolean("global_float_coin_enter_is_right", true);
                e.log("全局入口=拖动停止=加载位置==bottomMargin：" + i + " isRight=" + z);
                RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) layoutParams;
                if (i < 0) {
                    i = 0;
                }
                layoutParams2.bottomMargin = i;
                if (z) {
                    layoutParams2.addRule(9, 0);
                    layoutParams2.addRule(11);
                } else {
                    layoutParams2.addRule(11, 0);
                    layoutParams2.addRule(9);
                }
                adsorbView.setLayoutParams(layoutParams2);
            }
        }
    }

    public static void a(AdsorbView adsorbView, boolean z) {
        if (adsorbView == null) {
            return;
        }
        int bottomMargin = adsorbView.getBottomMargin();
        m mVarFr = m.fr(BaseApplication.getMyApplicationContext());
        mVarFr.j("global_float_coin_enter_is_right", z);
        mVarFr.m("global_float_coin_enter_bottom_margin", bottomMargin);
    }
}
