package com.ximalaya.ting.android.opensdk.player.b;

import android.app.Notification;
import android.content.Context;
import android.graphics.Color;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.support.v4.app.w;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RemoteViews;
import android.widget.TextView;
import com.tencent.smtt.sdk.WebView;
import java.util.concurrent.CountDownLatch;

/* JADX INFO: loaded from: classes2.dex */
public class b {
    public static String cMn = "ximalaya_title";
    public static String cMo = "ximalaya_content";
    public static int cMp = 987654321;
    private static a cMv;
    public static int cMq = Color.parseColor("#de000000");
    public static int cMr = Color.parseColor("#8a000000");
    public static int cMs = -1;
    public static int cMt = Color.parseColor("#b3ffffff");
    private static TextView bPm = null;
    private static TextView cMu = null;
    public static boolean cMw = false;

    public static void a(Context context, RemoteViews remoteViews, int i) {
        if (cMv == null) {
            eY(context);
        }
        if (cMv.getTitleColor() == cMp && Build.VERSION.SDK_INT >= 21) {
            if (cMv.amw()) {
                cMv.setTitleColor(cMs);
            } else {
                cMv.setTitleColor(cMq);
            }
        }
        if (remoteViews != null) {
            try {
                remoteViews.setTextColor(i, cMv.getTitleColor());
            } catch (ArrayIndexOutOfBoundsException e) {
                e.printStackTrace();
            }
        }
    }

    public static void b(Context context, RemoteViews remoteViews, int i) {
        if (cMv == null) {
            eY(context);
        }
        if (cMv.amv() == cMp && Build.VERSION.SDK_INT >= 21) {
            if (cMv.amw()) {
                cMv.mk(cMt);
            } else {
                cMv.mk(cMr);
            }
        }
        if (remoteViews != null) {
            remoteViews.setTextColor(i, cMv.amv());
        }
    }

    public static synchronized boolean eY(final Context context) {
        if (cMv == null) {
            cMv = new a();
            boolean z = Looper.myLooper() == Looper.getMainLooper();
            final CountDownLatch countDownLatch = z ? null : new CountDownLatch(1);
            Runnable runnable = new Runnable() { // from class: com.ximalaya.ting.android.opensdk.player.b.b.1
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        int iEZ = b.eZ(context);
                        if (iEZ == b.cMp) {
                            b.cMv.setTitleColor(b.cMp);
                            b.cMv.mk(b.cMp);
                            b.cMv.ff(true);
                        } else {
                            b.cMv.ff(!b.cq(WebView.NIGHT_MODE_COLOR, iEZ));
                        }
                    } catch (Exception unused) {
                        b.cMv.setTitleColor(b.cMp);
                        b.cMv.mk(b.cMp);
                        b.cMv.ff(true);
                    }
                    if (b.cMv.getTitleColor() == b.cMp && Build.VERSION.SDK_INT >= 21) {
                        if (b.cMv.amw()) {
                            b.cMv.setTitleColor(b.cMs);
                        } else {
                            b.cMv.setTitleColor(b.cMq);
                        }
                    }
                    if (b.cMv.amv() == b.cMp && Build.VERSION.SDK_INT >= 21) {
                        if (b.cMv.amw()) {
                            b.cMv.mk(b.cMt);
                        } else {
                            b.cMv.mk(b.cMr);
                        }
                    }
                    CountDownLatch countDownLatch2 = countDownLatch;
                    if (countDownLatch2 != null) {
                        countDownLatch2.countDown();
                    }
                }
            };
            if (z) {
                runnable.run();
            } else {
                new Handler(Looper.getMainLooper()).post(runnable);
                if (countDownLatch != null) {
                    try {
                        countDownLatch.await();
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }
                }
            }
        }
        return cMv.amw();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int eZ(Context context) {
        int i = 0;
        if (Build.VERSION.SDK_INT >= 24 && cMw) {
            return 0;
        }
        try {
            i = com.ximalaya.ting.android.opensdk.a.C0274a.notify_default;
        } catch (Exception e) {
            e.printStackTrace();
        }
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
        ViewGroup viewGroup = null;
        if (Build.VERSION.SDK_INT >= 24) {
            Notification.Builder contentText = new Notification.Builder(context).setSmallIcon(i).setContentTitle(cMn).setContentText(cMo);
            contentText.build();
            RemoteViews remoteViewsCreateContentView = contentText.createContentView();
            if (remoteViewsCreateContentView != null) {
                viewGroup = (ViewGroup) remoteViewsCreateContentView.apply(context, linearLayout);
            }
        } else {
            viewGroup = (ViewGroup) new w.c(context).bl(i).e(cMn).f(cMo).build().contentView.apply(context, linearLayout);
        }
        d(viewGroup, cMn, cMo);
        TextView textView = bPm;
        if (textView == null) {
            return cMp;
        }
        int currentTextColor = textView.getCurrentTextColor();
        cMv.setTitleColor(currentTextColor);
        TextView textView2 = cMu;
        if (textView2 != null) {
            cMv.mk(textView2.getCurrentTextColor());
        }
        return currentTextColor;
    }

    private static TextView d(ViewGroup viewGroup, String str, String str2) {
        if (viewGroup == null) {
            return null;
        }
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = viewGroup.getChildAt(i);
            if (childAt instanceof TextView) {
                TextView textView = (TextView) childAt;
                if (textView.getText().equals(cMn)) {
                    bPm = textView;
                }
                if (textView.getText().equals(cMo)) {
                    cMu = textView;
                }
            } else if (childAt instanceof ViewGroup) {
                d((ViewGroup) childAt, str, str2);
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean cq(int i, int i2) {
        int i3 = i | WebView.NIGHT_MODE_COLOR;
        int i4 = i2 | WebView.NIGHT_MODE_COLOR;
        int iRed = Color.red(i3) - Color.red(i4);
        int iGreen = Color.green(i3) - Color.green(i4);
        int iBlue = Color.blue(i3) - Color.blue(i4);
        return Math.sqrt((double) (((iRed * iRed) + (iGreen * iGreen)) + (iBlue * iBlue))) < 180.0d;
    }

    static class a {
        private int cMy = b.cMp;
        private int cMz = b.cMp;
        private boolean cMA = true;

        a() {
        }

        public int getTitleColor() {
            return this.cMy;
        }

        public void setTitleColor(int i) {
            this.cMy = i;
        }

        public int amv() {
            return this.cMz;
        }

        public void mk(int i) {
            this.cMz = i;
        }

        public boolean amw() {
            return this.cMA;
        }

        public void ff(boolean z) {
            this.cMA = z;
        }
    }
}
