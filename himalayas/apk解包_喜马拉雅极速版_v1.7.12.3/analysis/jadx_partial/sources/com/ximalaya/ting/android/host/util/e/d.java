package com.ximalaya.ting.android.host.util.e;

import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.ximalaya.ting.android.host.activity.MainActivity;

/* JADX INFO: loaded from: classes2.dex */
public class d {
    private MainActivity cpP;
    private RelativeLayout cpQ;

    public d(MainActivity mainActivity) {
        this.cpP = mainActivity;
        this.cpQ = (RelativeLayout) mainActivity.findViewById(com.ximalaya.ting.android.host.a.e.host_rl_root);
    }

    public void aga() {
        ImageView imageView = new ImageView(this.cpP);
        int iF = com.ximalaya.ting.android.host.hybrid.b.f.f(this.cpP, 36.0f);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(iF, iF);
        layoutParams.addRule(11);
        layoutParams.addRule(2, com.ximalaya.ting.android.host.a.e.rg_tabs);
        layoutParams.setMargins(0, 0, com.ximalaya.ting.android.host.hybrid.b.f.f(this.cpP, 10.0f), com.ximalaya.ting.android.host.hybrid.b.f.f(this.cpP, 30.0f));
        imageView.setBackground(this.cpP.getResources().getDrawable(com.ximalaya.ting.android.host.a.d.host_icon_top));
        imageView.setId(com.ximalaya.ting.android.host.a.e.host_btn_top);
        this.cpQ.addView(imageView, layoutParams);
    }

    public void agb() {
        FrameLayout frameLayout = new FrameLayout(this.cpP);
        frameLayout.setId(com.ximalaya.ting.android.host.a.e.host_lock_screen);
        this.cpQ.addView(frameLayout, new RelativeLayout.LayoutParams(-1, -1));
    }
}
