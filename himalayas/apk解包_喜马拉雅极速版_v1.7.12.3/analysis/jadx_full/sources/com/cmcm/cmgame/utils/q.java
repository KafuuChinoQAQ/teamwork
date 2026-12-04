package com.cmcm.cmgame.utils;

import android.annotation.SuppressLint;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.widget.FrameLayout;

/* JADX INFO: loaded from: classes.dex */
public final class q {
    public static final q aPr = new q();

    private q() {
    }

    public static final void a(View view, View view2, com.cmcm.cmgame.view.a.b bVar) {
        a.b.b.c.i(view, "v");
        a.b.b.c.i(view2, "parentView");
        ViewConfiguration viewConfiguration = ViewConfiguration.get(view.getContext());
        a.b.b.c.h(viewConfiguration, "ViewConfiguration.get(v.context)");
        a aVar = new a(view2, viewConfiguration.getScaledTouchSlop());
        aVar.a(bVar);
        view.setOnTouchListener(aVar);
    }

    private static final class a implements View.OnTouchListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private float f2628a;
        private Integer aPs;
        private Integer aPt;
        private Integer aPu;
        private Integer aPv;
        private com.cmcm.cmgame.view.a.b aPw;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private float f2629b;
        private boolean c;
        private final View i;
        private final int j;

        public a(View view, int i) {
            a.b.b.c.i(view, "parentView");
            this.i = view;
            this.j = i;
        }

        public final void a(com.cmcm.cmgame.view.a.b bVar) {
            this.aPw = bVar;
        }

        @Override // android.view.View.OnTouchListener
        @SuppressLint({"ClickableViewAccessibility"})
        public boolean onTouch(View view, MotionEvent motionEvent) {
            a.b.b.c.i(view, "view");
            a.b.b.c.i(motionEvent, com.ximalaya.ting.android.host.xdcs.a.b.APP_NAME_EVENT);
            switch (motionEvent.getAction()) {
                case 0:
                    this.f2628a = motionEvent.getX();
                    this.f2629b = motionEvent.getY();
                    this.c = false;
                    break;
                case 1:
                    if (this.c) {
                        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                        if (layoutParams == null) {
                            throw new a.c("null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
                        }
                        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
                        Integer num = this.aPs;
                        if (num == null) {
                            a.b.b.c.aBz();
                        }
                        layoutParams2.leftMargin = num.intValue();
                        Integer num2 = this.aPu;
                        if (num2 == null) {
                            a.b.b.c.aBz();
                        }
                        layoutParams2.topMargin = num2.intValue();
                        layoutParams2.gravity = 8388611;
                        layoutParams2.rightMargin = 0;
                        layoutParams2.bottomMargin = 0;
                        view.setLayoutParams(layoutParams2);
                    }
                    break;
                case 2:
                    float x = motionEvent.getX() - this.f2628a;
                    float y = motionEvent.getY() - this.f2629b;
                    if (Math.abs(x) >= this.j || Math.abs(y) >= this.j) {
                        this.aPs = Integer.valueOf((int) (view.getLeft() + x));
                        Integer num3 = this.aPs;
                        if (num3 == null) {
                            a.b.b.c.aBz();
                        }
                        this.aPt = Integer.valueOf(num3.intValue() + view.getWidth());
                        this.aPu = Integer.valueOf((int) (view.getTop() + y));
                        Integer num4 = this.aPu;
                        if (num4 == null) {
                            a.b.b.c.aBz();
                        }
                        this.aPv = Integer.valueOf(num4.intValue() + view.getHeight());
                        int left = this.i.getLeft();
                        int right = this.i.getRight();
                        int top = this.i.getTop();
                        int bottom = this.i.getBottom();
                        Integer num5 = this.aPs;
                        if (num5 == null) {
                            a.b.b.c.aBz();
                        }
                        if (num5.intValue() < left) {
                            this.aPs = Integer.valueOf(left);
                            Integer num6 = this.aPs;
                            if (num6 == null) {
                                a.b.b.c.aBz();
                            }
                            this.aPt = Integer.valueOf(num6.intValue() + view.getWidth());
                        }
                        Integer num7 = this.aPt;
                        if (num7 == null) {
                            a.b.b.c.aBz();
                        }
                        if (num7.intValue() > right) {
                            this.aPt = Integer.valueOf(right);
                            Integer num8 = this.aPt;
                            if (num8 == null) {
                                a.b.b.c.aBz();
                            }
                            this.aPs = Integer.valueOf(num8.intValue() - view.getWidth());
                        }
                        Integer num9 = this.aPu;
                        if (num9 == null) {
                            a.b.b.c.aBz();
                        }
                        if (num9.intValue() < top) {
                            this.aPu = Integer.valueOf(top);
                            Integer num10 = this.aPu;
                            if (num10 == null) {
                                a.b.b.c.aBz();
                            }
                            this.aPv = Integer.valueOf(num10.intValue() + view.getHeight());
                        }
                        Integer num11 = this.aPv;
                        if (num11 == null) {
                            a.b.b.c.aBz();
                        }
                        if (num11.intValue() > bottom) {
                            this.aPv = Integer.valueOf(bottom);
                            Integer num12 = this.aPv;
                            if (num12 == null) {
                                a.b.b.c.aBz();
                            }
                            this.aPu = Integer.valueOf(num12.intValue() - view.getHeight());
                        }
                        Integer num13 = this.aPs;
                        if (num13 == null) {
                            a.b.b.c.aBz();
                        }
                        int iIntValue = num13.intValue();
                        Integer num14 = this.aPu;
                        if (num14 == null) {
                            a.b.b.c.aBz();
                        }
                        int iIntValue2 = num14.intValue();
                        Integer num15 = this.aPt;
                        if (num15 == null) {
                            a.b.b.c.aBz();
                        }
                        int iIntValue3 = num15.intValue();
                        Integer num16 = this.aPv;
                        if (num16 == null) {
                            a.b.b.c.aBz();
                        }
                        view.layout(iIntValue, iIntValue2, iIntValue3, num16.intValue());
                        this.c = true;
                    }
                    break;
            }
            com.cmcm.cmgame.view.a.b bVar = this.aPw;
            if (bVar != null) {
                bVar.r(motionEvent);
            }
            return this.c;
        }
    }
}
