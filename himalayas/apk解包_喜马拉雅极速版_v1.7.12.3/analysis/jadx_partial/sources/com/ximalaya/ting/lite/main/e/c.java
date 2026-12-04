package com.ximalaya.ting.lite.main.e;

import android.app.Activity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;

/* JADX INFO: loaded from: classes2.dex */
public class c {
    private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;
    private static final org.a.a.a.InterfaceC0333a ajc$tjp_1 = null;

    static {
        ajc$preClinit();
    }

    private static void ajc$preClinit() {
        org.a.b.b.b bVar = new org.a.b.b.b("SkeletonUtil.java", c.class);
        ajc$tjp_0 = bVar.a("method-call", bVar.b("1", "inflate", "android.view.LayoutInflater", "int:android.view.ViewGroup:boolean", "resource:root:attachToRoot", "", "android.view.View"), 30);
        ajc$tjp_1 = bVar.a("method-call", bVar.b("1", "inflate", "android.view.LayoutInflater", "int:android.view.ViewGroup:boolean", "resource:root:attachToRoot", "", "android.view.View"), 44);
    }

    public static View c(Activity activity, int i, int i2) {
        int iCeil;
        if (activity == null) {
            return null;
        }
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        linearLayout.setOrientation(1);
        LayoutInflater layoutInflater = activity.getLayoutInflater();
        int i3 = com.ximalaya.ting.android.a.a.h.main_item_recommend_loading;
        ImageView imageView = (ImageView) ((View) com.ximalaya.a.c.Hm().a(new d(new Object[]{layoutInflater, org.a.b.a.b.pc(i3), linearLayout, org.a.b.a.b.gJ(false), org.a.b.b.b.a(ajc$tjp_0, (Object) null, (Object) layoutInflater, new Object[]{org.a.b.a.b.pc(i3), linearLayout, org.a.b.a.b.gJ(false)})}).linkClosureAndJoinPoint(16)));
        if (i > 0) {
            imageView.getLayoutParams().width = i;
        }
        imageView.setImageResource(com.ximalaya.ting.android.a.a.e.main_img_recommend_header_loading);
        linearLayout.addView(imageView);
        int iD = com.ximalaya.ting.android.framework.g.b.d(activity, 478.0f);
        int iD2 = com.ximalaya.ting.android.framework.g.b.d(activity, 129.0f);
        if (i2 > 0) {
            double d = i2 - iD;
            Double.isNaN(d);
            double d2 = iD2;
            Double.isNaN(d2);
            iCeil = (int) Math.ceil((d * 1.0d) / d2);
        } else {
            iCeil = 2;
        }
        for (int i4 = 0; i4 < iCeil; i4++) {
            LayoutInflater layoutInflater2 = activity.getLayoutInflater();
            int i5 = com.ximalaya.ting.android.a.a.h.main_item_recommend_loading;
            ImageView imageView2 = (ImageView) ((View) com.ximalaya.a.c.Hm().a(new e(new Object[]{layoutInflater2, org.a.b.a.b.pc(i5), linearLayout, org.a.b.a.b.gJ(false), org.a.b.b.b.a(ajc$tjp_1, (Object) null, (Object) layoutInflater2, new Object[]{org.a.b.a.b.pc(i5), linearLayout, org.a.b.a.b.gJ(false)})}).linkClosureAndJoinPoint(16)));
            imageView2.getLayoutParams().height = iD2;
            imageView2.setImageResource(com.ximalaya.ting.android.a.a.e.main_img_recommend_item_loading);
            linearLayout.addView(imageView2);
        }
        return linearLayout;
    }

    static final View b(LayoutInflater layoutInflater, int i, ViewGroup viewGroup, boolean z, org.a.a.a aVar) {
        return layoutInflater.inflate(i, viewGroup, z);
    }

    static final View a(LayoutInflater layoutInflater, int i, ViewGroup viewGroup, boolean z, org.a.a.a aVar) {
        return layoutInflater.inflate(i, viewGroup, z);
    }
}
