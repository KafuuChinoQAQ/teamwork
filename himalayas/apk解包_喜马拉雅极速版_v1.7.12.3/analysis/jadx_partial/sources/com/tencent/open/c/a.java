package com.tencent.open.c;

import android.app.Activity;
import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import android.widget.RelativeLayout;

/* JADX INFO: loaded from: classes.dex */
public class a extends RelativeLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f3556a = "com.tencent.open.c.a";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Rect f3557b;
    private InterfaceC0164a bku;
    private boolean c;

    /* JADX INFO: renamed from: com.tencent.open.c.a$a, reason: collision with other inner class name */
    public interface InterfaceC0164a {
        void a();

        void a(int i);
    }

    public a(Context context) {
        super(context);
        this.f3557b = null;
        this.c = false;
        this.bku = null;
        if (this.f3557b == null) {
            this.f3557b = new Rect();
        }
    }

    @Override // android.widget.RelativeLayout, android.view.View
    protected void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i2);
        Activity activity = (Activity) getContext();
        activity.getWindow().getDecorView().getWindowVisibleDisplayFrame(this.f3557b);
        int height = (activity.getWindowManager().getDefaultDisplay().getHeight() - this.f3557b.top) - size;
        InterfaceC0164a interfaceC0164a = this.bku;
        if (interfaceC0164a != null && size != 0) {
            if (height > 100) {
                interfaceC0164a.a((Math.abs(this.f3557b.height()) - getPaddingBottom()) - getPaddingTop());
            } else {
                interfaceC0164a.a();
            }
        }
        super.onMeasure(i, i2);
    }
}
