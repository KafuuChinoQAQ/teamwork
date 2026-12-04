package com.bytedance.sdk.openadsdk.core;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.sdk.openadsdk.utils.ah;
import com.bytedance.sdk.openadsdk.utils.ak;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public class EmptyView extends View implements ak.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f1619a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f1620b;
    private a c;
    private View d;
    private List<View> e;
    private List<View> f;
    private boolean g;
    private int h;
    private final Handler i;
    private final AtomicBoolean j;

    public interface a {
        void a();

        void a(View view);

        void a(boolean z);

        void b();
    }

    public EmptyView(Context context, View view) {
        super(n.a());
        this.i = new ak(Looper.getMainLooper(), this);
        this.j = new AtomicBoolean(true);
        this.d = view;
        setLayoutParams(new ViewGroup.LayoutParams(0, 0));
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        a aVar = this.c;
        if (aVar != null) {
            aVar.a(z);
        }
    }

    @Override // android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        d();
        this.g = false;
        b();
    }

    @Override // android.view.View
    public void onFinishTemporaryDetach() {
        super.onFinishTemporaryDetach();
        b();
    }

    private void b() {
        a aVar;
        if (!this.j.getAndSet(false) || (aVar = this.c) == null) {
            return;
        }
        aVar.a();
    }

    private void c() {
        a aVar;
        if (this.j.getAndSet(true) || (aVar = this.c) == null) {
            return;
        }
        aVar.b();
    }

    @Override // android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        e();
        this.g = true;
        c();
    }

    @Override // android.view.View
    public void onStartTemporaryDetach() {
        super.onStartTemporaryDetach();
        c();
    }

    public void setRefClickViews(List<View> list) {
        this.e = list;
    }

    public void setRefCreativeViews(List<View> list) {
        this.f = list;
    }

    public void a() {
        a(this.e, null);
        a(this.f, null);
    }

    public void a(List<View> list, com.bytedance.sdk.openadsdk.core.a.c cVar) {
        if (com.bytedance.sdk.openadsdk.utils.r.b(list)) {
            for (View view : list) {
                view.setOnClickListener(cVar);
                view.setOnTouchListener(cVar);
            }
        }
    }

    private void d() {
        if (!this.f1620b || this.f1619a) {
            return;
        }
        this.f1619a = true;
        this.i.sendEmptyMessage(1);
    }

    private void e() {
        if (this.f1619a) {
            this.i.removeCallbacksAndMessages(null);
            this.f1619a = false;
        }
    }

    public void setNeedCheckingShow(boolean z) {
        this.f1620b = z;
        if (!z && this.f1619a) {
            e();
        } else {
            if (!z || this.f1619a) {
                return;
            }
            d();
        }
    }

    public void setCallback(a aVar) {
        this.c = aVar;
    }

    public void setAdType(int i) {
        this.h = i;
    }

    @Override // com.bytedance.sdk.openadsdk.utils.ak.a
    public void a(Message message) {
        switch (message.what) {
            case 1:
                if (this.f1619a) {
                    if (x.a(this.d, 20, this.h)) {
                        e();
                        this.i.sendEmptyMessageDelayed(2, 1000L);
                        a aVar = this.c;
                        if (aVar != null) {
                            aVar.a(this.d);
                        }
                    } else {
                        this.i.sendEmptyMessageDelayed(1, 1000L);
                    }
                }
                break;
            case 2:
                boolean zD = ah.d(n.a(), n.a().getPackageName());
                if (x.a(this.d, 20, this.h) || !zD) {
                    this.i.sendEmptyMessageDelayed(2, 1000L);
                } else if (!this.g) {
                    setNeedCheckingShow(true);
                }
                break;
        }
    }
}
