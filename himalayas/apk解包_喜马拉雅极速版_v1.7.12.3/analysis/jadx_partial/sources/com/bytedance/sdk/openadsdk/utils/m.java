package com.bytedance.sdk.openadsdk.utils;

import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.TouchDelegate;
import android.view.View;
import android.view.ViewConfiguration;

/* JADX INFO: loaded from: classes.dex */
public class m extends TouchDelegate {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private View f2338a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Rect f2339b;
    private Rect c;
    private boolean d;
    private int e;

    public m(Rect rect, View view) {
        super(rect, view);
        this.f2339b = rect;
        this.e = ViewConfiguration.get(view.getContext()).getScaledTouchSlop();
        this.c = new Rect(rect);
        Rect rect2 = this.c;
        int i = this.e;
        rect2.inset(-i, -i);
        this.f2338a = view;
    }

    @Override // android.view.TouchDelegate
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        int x = (int) motionEvent.getX();
        int y = (int) motionEvent.getY();
        boolean zContains = true;
        switch (motionEvent.getAction()) {
            case 0:
                if (this.f2339b.contains(x, y)) {
                    this.d = true;
                    z = true;
                } else {
                    this.d = false;
                    z = false;
                }
                break;
            case 1:
            case 2:
                z = this.d;
                if (z) {
                    zContains = this.c.contains(x, y);
                }
                break;
            case 3:
                boolean z2 = this.d;
                this.d = false;
                z = z2;
                break;
            default:
                z = false;
                break;
        }
        if (!z) {
            return false;
        }
        View view = this.f2338a;
        if (zContains) {
            motionEvent.setLocation(view.getWidth() / 2, view.getHeight() / 2);
        } else {
            float f = -(this.e * 2);
            motionEvent.setLocation(f, f);
        }
        if (view.getVisibility() == 0) {
            return view.dispatchTouchEvent(motionEvent);
        }
        return false;
    }
}
