package com.ximalaya.ting.android.framework.g.b;

import android.R;
import android.app.Activity;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.WindowManager;

/* JADX INFO: loaded from: classes2.dex */
public class a {
    private static final Handler bxc = new Handler(Looper.getMainLooper());
    private WindowManager bxe;
    private View bxg;
    private Runnable bxh;
    private Activity mActivity;
    private volatile boolean bxd = false;
    private int mDuration = 0;
    private boolean bxi = false;
    private WindowManager.LayoutParams bxf = new WindowManager.LayoutParams();

    public a(Activity activity) {
        this.mActivity = activity;
        this.bxe = (WindowManager) activity.getSystemService("window");
        WindowManager.LayoutParams layoutParams = this.bxf;
        layoutParams.height = -2;
        layoutParams.width = -2;
        layoutParams.format = -3;
        layoutParams.type = 2;
        layoutParams.windowAnimations = R.style.Animation.Toast;
        layoutParams.flags = 152;
        layoutParams.packageName = activity.getPackageName();
        this.bxf.gravity = 17;
        this.bxh = new Runnable() { // from class: com.ximalaya.ting.android.framework.g.b.a.1
            @Override // java.lang.Runnable
            public void run() {
                if (a.this.bxi) {
                    return;
                }
                a.this.KJ();
            }
        };
    }

    public void show() {
        if (this.bxe == null || this.bxg == null || this.bxf == null) {
            return;
        }
        if (this.bxd) {
            KJ();
        }
        try {
            b.KL().a(this.mActivity, this);
            this.bxe.addView(this.bxg, this.bxf);
            this.bxd = true;
            Ak();
        } catch (Exception unused) {
        }
    }

    public a KJ() {
        if (this.bxe == null) {
            return this;
        }
        try {
            KK();
            if (this.bxd) {
                this.bxe.removeView(this.bxg);
                this.bxd = false;
                b.KL().x(this.mActivity);
            }
        } catch (Exception unused) {
        }
        return this;
    }

    public a cY(View view) {
        KJ();
        this.bxg = view;
        return this;
    }

    public a v(int i, int i2, int i3) {
        WindowManager.LayoutParams layoutParams = this.bxf;
        if (layoutParams == null) {
            return this;
        }
        layoutParams.gravity = i;
        layoutParams.x = i2;
        layoutParams.y = i3;
        return this;
    }

    private void Ak() {
        KK();
        this.bxi = false;
        bxc.postDelayed(this.bxh, this.mDuration > 0 ? 3500L : 2000L);
    }

    private void KK() {
        this.bxi = true;
        bxc.removeCallbacks(this.bxh);
    }
}
