package com.bytedance.sdk.openadsdk.core.widget;

import android.annotation.SuppressLint;
import android.view.MotionEvent;
import android.view.View;
import com.bytedance.sdk.openadsdk.core.n;
import com.bytedance.sdk.openadsdk.utils.ai;

/* JADX INFO: loaded from: classes.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f1930a;
    private float d;
    private float e;
    private int f;
    private int g;
    private boolean k;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f1931b = false;
    private boolean c = false;
    private boolean h = true;
    private boolean i = false;
    private final View.OnTouchListener j = new View.OnTouchListener() { // from class: com.bytedance.sdk.openadsdk.core.widget.d.1
        @Override // android.view.View.OnTouchListener
        @SuppressLint({"ClickableViewAccessibility"})
        public boolean onTouch(View view, MotionEvent motionEvent) {
            if (d.this.f1930a.m()) {
                return d.this.f1931b || !d.this.c;
            }
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            switch (motionEvent.getAction()) {
                case 0:
                    d dVar = d.this;
                    dVar.k = dVar.a(motionEvent);
                    d.this.d = x;
                    d.this.e = y;
                    d.this.f = (int) x;
                    d.this.g = (int) y;
                    d.this.h = true;
                    if (d.this.f1930a != null && d.this.c && !d.this.f1931b) {
                        d.this.f1930a.a(view, true);
                    }
                    break;
                case 1:
                    if (Math.abs(x - d.this.f) > 20.0f || Math.abs(y - d.this.g) > 20.0f) {
                        d.this.h = false;
                    }
                    if (!d.this.f1931b) {
                        d.this.h = true;
                    }
                    d.this.i = false;
                    d.this.d = 0.0f;
                    d.this.e = 0.0f;
                    d.this.f = 0;
                    if (d.this.f1930a != null) {
                        d.this.f1930a.a(view, d.this.h);
                    }
                    d.this.k = false;
                    break;
                case 2:
                    if (d.this.f1931b && !d.this.k) {
                        float f = x - d.this.d;
                        float f2 = y - d.this.e;
                        float fAbs = Math.abs(f);
                        float fAbs2 = Math.abs(f2);
                        if (!d.this.i) {
                            if (fAbs <= 20.0f && fAbs2 <= 20.0f) {
                                return true;
                            }
                            d.this.i = true;
                        }
                        if (d.this.f1930a != null) {
                            d.this.f1930a.l();
                        }
                        d.this.d = x;
                        d.this.e = y;
                    }
                    break;
                case 3:
                    d.this.k = false;
                    break;
            }
            return d.this.f1931b || !d.this.c;
        }
    };

    public interface a {
        void a(View view, boolean z);

        void l();

        boolean m();
    }

    public d(a aVar) {
        this.f1930a = aVar;
    }

    public void a(View view) {
        if (view != null) {
            view.setOnTouchListener(this.j);
        }
    }

    public void a(boolean z) {
        this.c = z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean a(MotionEvent motionEvent) {
        if (motionEvent.getActionMasked() != 0) {
            return false;
        }
        int iC = ai.c(n.a().getApplicationContext());
        int iD = ai.d(n.a().getApplicationContext());
        float rawX = motionEvent.getRawX();
        float rawY = motionEvent.getRawY();
        float f = iC;
        if (rawX > f * 0.01f && rawX < f * 0.99f) {
            float f2 = iD;
            if (rawY > 0.01f * f2 && rawY < f2 * 0.99f) {
                return false;
            }
        }
        return true;
    }
}
