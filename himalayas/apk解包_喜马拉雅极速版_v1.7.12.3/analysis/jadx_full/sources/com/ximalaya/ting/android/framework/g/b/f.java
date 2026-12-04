package com.ximalaya.ting.android.framework.g.b;

import android.app.Activity;
import android.content.Context;
import android.graphics.Paint;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.support.v4.app.z;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.ximalaya.ting.android.framework.BaseApplication;
import java.lang.ref.WeakReference;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes2.dex */
class f {
    private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;
    private static final Handler bxc;
    private static final CopyOnWriteArrayList<i> bxr;
    private static boolean bxs;
    private static WeakReference<CharSequence> bxt;

    private static void ajc$preClinit() {
        org.a.b.b.b bVar = new org.a.b.b.b("ToastCustomManager.java", f.class);
        ajc$tjp_0 = bVar.a("method-call", bVar.b("1", "inflate", "android.view.LayoutInflater", "int:android.view.ViewGroup", "resource:root", "", "android.view.View"), 183);
    }

    f() {
    }

    static {
        ajc$preClinit();
        bxr = new CopyOnWriteArrayList<>();
        bxs = false;
        bxc = new Handler(Looper.getMainLooper());
    }

    public static void a(int i, CharSequence charSequence, int i2) {
        if (TextUtils.isEmpty(charSequence)) {
            return;
        }
        if (y(charSequence)) {
            com.ximalaya.ting.android.xmutil.d.d("ToastCustomManager", "插入的数据和正在弹出的数据一致，忽略此条数据==" + ((Object) charSequence));
            return;
        }
        if (bxr.size() >= 200) {
            return;
        }
        i iVar = new i();
        iVar.duration = i2;
        iVar.bxA = charSequence;
        iVar.bxz = i;
        bxr.add(iVar);
        com.ximalaya.ting.android.xmutil.d.d("ToastCustomManager", "插入一条Toast" + ((Object) charSequence) + " 记录的格=" + bxr.size());
        KN();
    }

    private static boolean y(CharSequence charSequence) {
        CharSequence charSequence2;
        WeakReference<CharSequence> weakReference = bxt;
        if (weakReference == null || (charSequence2 = weakReference.get()) == null) {
            return false;
        }
        return charSequence2.equals(charSequence);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void KN() {
        if (bxr.size() == 0) {
            return;
        }
        if (bxs) {
            com.ximalaya.ting.android.xmutil.d.d("ToastCustomManager", "Toast正在展示，return,==" + bxr.size());
            return;
        }
        CopyOnWriteArrayList<i> copyOnWriteArrayList = bxr;
        i iVar = copyOnWriteArrayList.get(copyOnWriteArrayList.size() - 1);
        if (iVar == null) {
            bxr.clear();
            return;
        }
        CharSequence charSequence = iVar.bxA;
        if (TextUtils.isEmpty(charSequence)) {
            bxr.clear();
            return;
        }
        int i = iVar.duration;
        long j = i > 0 ? 3500L : 2000L;
        bxr.clear();
        bxs = true;
        bxt = new WeakReference<>(charSequence);
        com.ximalaya.ting.android.xmutil.d.d("ToastCustomManager", "开始展示Toast" + ((Object) charSequence));
        a(charSequence, i);
        bxc.postDelayed(new Runnable() { // from class: com.ximalaya.ting.android.framework.g.b.f.1
            @Override // java.lang.Runnable
            public void run() {
                com.ximalaya.ting.android.xmutil.d.d("ToastCustomManager", "Toast展示结束结束");
                boolean unused = f.bxs = false;
                if (f.bxt != null) {
                    f.bxt.clear();
                }
                WeakReference unused2 = f.bxt = null;
                f.KN();
            }
        }, j);
    }

    private static void a(CharSequence charSequence, int i) {
        Context myApplicationContext;
        synchronized (f.class) {
            if (TextUtils.isEmpty(charSequence)) {
                return;
            }
            com.ximalaya.ting.android.xmutil.d.d("ToastCustomManager", "弹出Toast---" + ((Object) charSequence));
            Activity topActivity = BaseApplication.getTopActivity();
            if (topActivity == null || topActivity.isFinishing()) {
                myApplicationContext = null;
            } else {
                com.ximalaya.ting.android.xmutil.d.d("ToastCustomManager", "使用当前Activity---");
                myApplicationContext = topActivity;
            }
            if (myApplicationContext == null) {
                myApplicationContext = BaseApplication.getMyApplicationContext();
                com.ximalaya.ting.android.xmutil.d.d("ToastCustomManager", "使用Application---");
            }
            if (myApplicationContext == null) {
                return;
            }
            int i2 = i > 0 ? 1 : 0;
            LayoutInflater layoutInflaterFrom = LayoutInflater.from(myApplicationContext);
            int i3 = com.ximalaya.ting.android.framework.c.i.framework_toast_custom;
            View view = (View) com.ximalaya.a.c.Hm().a(new g(new Object[]{layoutInflaterFrom, org.a.b.a.b.pc(i3), null, org.a.b.b.b.a(ajc$tjp_0, null, layoutInflaterFrom, org.a.b.a.b.pc(i3), null)}).linkClosureAndJoinPoint(16));
            TextView textView = (TextView) view.findViewById(com.ximalaya.ting.android.framework.c.g.framework_tv_toast_custom);
            LinearLayout linearLayout = (LinearLayout) view.findViewById(com.ximalaya.ting.android.framework.c.g.framework_ll_toast_custom);
            int iA = a(charSequence, textView.getTextSize());
            if (iA > 0) {
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) linearLayout.getLayoutParams();
                layoutParams.width = iA + (com.ximalaya.ting.android.framework.g.b.d(myApplicationContext, 20.0f) * 2);
                linearLayout.setLayoutParams(layoutParams);
            }
            textView.setText(charSequence);
            if (!cF(myApplicationContext) && topActivity != null) {
                com.ximalaya.ting.android.xmutil.d.d("ToastCustomManager", "Toast--没有系统权限---使用SuperToast");
                a aVar = new a(topActivity);
                aVar.cY(view);
                aVar.v(17, 0, 0);
                aVar.show();
            } else {
                com.ximalaya.ting.android.xmutil.d.d("ToastCustomManager", "Toast--有系统权限---使用系统Toast");
                com.ximalaya.ting.android.framework.g.a.c cVarA = com.ximalaya.ting.android.framework.g.a.c.a(myApplicationContext, charSequence, i2);
                cVarA.setView(view);
                cVarA.setGravity(17, 0, 0);
                cVarA.show();
            }
        }
    }

    static final View inflate_aroundBody0(LayoutInflater layoutInflater, int i, ViewGroup viewGroup, org.a.a.a aVar) {
        return layoutInflater.inflate(i, viewGroup);
    }

    public static boolean cF(Context context) {
        if (Build.VERSION.SDK_INT >= 19) {
            return z.K(context).areNotificationsEnabled();
        }
        return true;
    }

    private static int a(CharSequence charSequence, float f) {
        Paint paint = new Paint();
        paint.setTextSize(f);
        int iMeasureText = (int) paint.measureText("喜马拉雅喜马拉雅喜马拉雅喜马");
        if (((int) paint.measureText(charSequence, 0, charSequence.length())) > iMeasureText) {
            return iMeasureText;
        }
        return 0;
    }
}
