package android.support.design.widget;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.os.Build;
import android.os.Bundle;
import android.support.v4.view.t;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import com.tencent.smtt.sdk.TbsListener;
import com.ximalaya.ting.android.xmtrace.PluginAgent;

/* JADX INFO: loaded from: classes.dex */
public class c extends android.support.v7.app.k {
    private BottomSheetBehavior<FrameLayout> mX;
    boolean mY;
    private boolean mZ;
    private boolean na;
    private BottomSheetBehavior.a nb;

    public c(Context context, int i) {
        super(context, j(context, i));
        this.mY = true;
        this.mZ = true;
        this.nb = new BottomSheetBehavior.a() { // from class: android.support.design.widget.c.4
            @Override // android.support.design.widget.BottomSheetBehavior.a
            public void b(View view, float f) {
            }

            @Override // android.support.design.widget.BottomSheetBehavior.a
            public void g(View view, int i2) {
                if (i2 == 5) {
                    c.this.cancel();
                }
            }
        };
        cR(1);
    }

    @Override // android.support.v7.app.k, android.app.Dialog
    public void setContentView(int i) {
        super.setContentView(a(i, null, null));
    }

    @Override // android.support.v7.app.k, android.app.Dialog
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Window window = getWindow();
        if (window != null) {
            if (Build.VERSION.SDK_INT >= 21) {
                window.clearFlags(67108864);
                window.addFlags(Integer.MIN_VALUE);
            }
            window.setLayout(-1, -1);
        }
    }

    @Override // android.support.v7.app.k, android.app.Dialog
    public void setContentView(View view) {
        super.setContentView(a(0, view, null));
    }

    @Override // android.support.v7.app.k, android.app.Dialog
    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        super.setContentView(a(0, view, layoutParams));
    }

    @Override // android.app.Dialog
    public void setCancelable(boolean z) {
        super.setCancelable(z);
        if (this.mY != z) {
            this.mY = z;
            BottomSheetBehavior<FrameLayout> bottomSheetBehavior = this.mX;
            if (bottomSheetBehavior != null) {
                bottomSheetBehavior.t(z);
            }
        }
    }

    @Override // android.app.Dialog
    protected void onStart() {
        super.onStart();
        BottomSheetBehavior<FrameLayout> bottomSheetBehavior = this.mX;
        if (bottomSheetBehavior != null) {
            bottomSheetBehavior.setState(4);
        }
    }

    @Override // android.app.Dialog
    public void setCanceledOnTouchOutside(boolean z) {
        super.setCanceledOnTouchOutside(z);
        if (z && !this.mY) {
            this.mY = true;
        }
        this.mZ = z;
        this.na = true;
    }

    private View a(int i, View view, ViewGroup.LayoutParams layoutParams) {
        FrameLayout frameLayout = (FrameLayout) View.inflate(getContext(), android.support.design.a.h.design_bottom_sheet_dialog, null);
        CoordinatorLayout coordinatorLayout = (CoordinatorLayout) frameLayout.findViewById(android.support.design.a.f.coordinator);
        if (i != 0 && view == null) {
            view = getLayoutInflater().inflate(i, (ViewGroup) coordinatorLayout, false);
        }
        FrameLayout frameLayout2 = (FrameLayout) coordinatorLayout.findViewById(android.support.design.a.f.design_bottom_sheet);
        this.mX = BottomSheetBehavior.o(frameLayout2);
        this.mX.a(this.nb);
        this.mX.t(this.mY);
        if (layoutParams == null) {
            frameLayout2.addView(view);
        } else {
            frameLayout2.addView(view, layoutParams);
        }
        coordinatorLayout.findViewById(android.support.design.a.f.touch_outside).setOnClickListener(new AnonymousClass1());
        t.a(frameLayout2, new android.support.v4.view.a() { // from class: android.support.design.widget.c.2
            @Override // android.support.v4.view.a
            public void a(View view2, android.support.v4.view.a.b bVar) {
                super.a(view2, bVar);
                if (c.this.mY) {
                    bVar.addAction(1048576);
                    bVar.setDismissable(true);
                } else {
                    bVar.setDismissable(false);
                }
            }

            @Override // android.support.v4.view.a
            public boolean performAccessibilityAction(View view2, int i2, Bundle bundle) {
                if (i2 == 1048576 && c.this.mY) {
                    c.this.cancel();
                    return true;
                }
                return super.performAccessibilityAction(view2, i2, bundle);
            }
        });
        frameLayout2.setOnTouchListener(new View.OnTouchListener() { // from class: android.support.design.widget.c.3
            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View view2, MotionEvent motionEvent) {
                return true;
            }
        });
        return frameLayout;
    }

    /* JADX INFO: renamed from: android.support.design.widget.c$1, reason: invalid class name */
    class AnonymousClass1 implements View.OnClickListener {
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;

        static {
            ajc$preClinit();
        }

        private static void ajc$preClinit() {
            org.a.b.b.b bVar = new org.a.b.b.b("BottomSheetDialog.java", AnonymousClass1.class);
            ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "android.support.design.widget.BottomSheetDialog$1", "android.view.View", "view", "", "void"), TbsListener.ErrorCode.NEEDDOWNLOAD_8);
        }

        AnonymousClass1() {
        }

        static final void a(AnonymousClass1 anonymousClass1, View view, org.a.a.a aVar) {
            if (c.this.mY && c.this.isShowing() && c.this.cw()) {
                c.this.cancel();
            }
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws Throwable {
            org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
            PluginAgent.aspectOf().onClick(aVarA);
            com.ximalaya.a.f.Hn().b(new d(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
        }
    }

    boolean cw() {
        if (!this.na) {
            if (Build.VERSION.SDK_INT < 11) {
                this.mZ = true;
            } else {
                TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(new int[]{R.attr.windowCloseOnTouchOutside});
                this.mZ = typedArrayObtainStyledAttributes.getBoolean(0, true);
                typedArrayObtainStyledAttributes.recycle();
            }
            this.na = true;
        }
        return this.mZ;
    }

    private static int j(Context context, int i) {
        if (i != 0) {
            return i;
        }
        TypedValue typedValue = new TypedValue();
        if (context.getTheme().resolveAttribute(android.support.design.a.b.bottomSheetDialogTheme, typedValue, true)) {
            return typedValue.resourceId;
        }
        return android.support.design.a.j.Theme_Design_Light_BottomSheetDialog;
    }
}
