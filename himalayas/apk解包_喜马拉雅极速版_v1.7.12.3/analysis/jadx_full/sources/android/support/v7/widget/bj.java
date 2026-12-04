package android.support.v7.widget;

import android.text.TextUtils;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.accessibility.AccessibilityManager;

/* JADX INFO: loaded from: classes.dex */
class bj implements View.OnAttachStateChangeListener, View.OnHoverListener, View.OnLongClickListener {
    private static bj asW;
    private static bj asX;
    private final CharSequence aav;
    private final View asQ;
    private int asS;
    private int asT;
    private bk asU;
    private boolean asV;
    private final Runnable asR = new Runnable() { // from class: android.support.v7.widget.bj.1
        @Override // java.lang.Runnable
        public void run() {
            bj.this.show(false);
        }
    };
    private final Runnable ajf = new Runnable() { // from class: android.support.v7.widget.bj.2
        @Override // java.lang.Runnable
        public void run() {
            bj.this.hide();
        }
    };

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View view) {
    }

    public static void a(View view, CharSequence charSequence) {
        bj bjVar = asW;
        if (bjVar != null && bjVar.asQ == view) {
            a(null);
        }
        if (TextUtils.isEmpty(charSequence)) {
            bj bjVar2 = asX;
            if (bjVar2 != null && bjVar2.asQ == view) {
                bjVar2.hide();
            }
            view.setOnLongClickListener(null);
            view.setLongClickable(false);
            view.setOnHoverListener(null);
            return;
        }
        new bj(view, charSequence);
    }

    private bj(View view, CharSequence charSequence) {
        this.asQ = view;
        this.aav = charSequence;
        this.asQ.setOnLongClickListener(this);
        this.asQ.setOnHoverListener(this);
    }

    @Override // android.view.View.OnLongClickListener
    public boolean onLongClick(View view) {
        this.asS = view.getWidth() / 2;
        this.asT = view.getHeight() / 2;
        show(true);
        return true;
    }

    @Override // android.view.View.OnHoverListener
    public boolean onHover(View view, MotionEvent motionEvent) {
        if (this.asU != null && this.asV) {
            return false;
        }
        AccessibilityManager accessibilityManager = (AccessibilityManager) this.asQ.getContext().getSystemService("accessibility");
        if (accessibilityManager.isEnabled() && accessibilityManager.isTouchExplorationEnabled()) {
            return false;
        }
        int action = motionEvent.getAction();
        if (action != 7) {
            if (action == 10) {
                hide();
            }
        } else if (this.asQ.isEnabled() && this.asU == null) {
            this.asS = (int) motionEvent.getX();
            this.asT = (int) motionEvent.getY();
            a(this);
        }
        return false;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View view) {
        hide();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void show(boolean z) {
        long longPressTimeout;
        if (android.support.v4.view.t.aH(this.asQ)) {
            a(null);
            bj bjVar = asX;
            if (bjVar != null) {
                bjVar.hide();
            }
            asX = this;
            this.asV = z;
            this.asU = new bk(this.asQ.getContext());
            this.asU.a(this.asQ, this.asS, this.asT, this.asV, this.aav);
            this.asQ.addOnAttachStateChangeListener(this);
            if (this.asV) {
                longPressTimeout = 2500;
            } else if ((android.support.v4.view.t.av(this.asQ) & 1) == 1) {
                longPressTimeout = 3000 - ((long) ViewConfiguration.getLongPressTimeout());
            } else {
                longPressTimeout = 15000 - ((long) ViewConfiguration.getLongPressTimeout());
            }
            this.asQ.removeCallbacks(this.ajf);
            this.asQ.postDelayed(this.ajf, longPressTimeout);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void hide() {
        if (asX == this) {
            asX = null;
            bk bkVar = this.asU;
            if (bkVar != null) {
                bkVar.hide();
                this.asU = null;
                this.asQ.removeOnAttachStateChangeListener(this);
            } else {
                Log.e("TooltipCompatHandler", "sActiveHandler.mPopup == null");
            }
        }
        if (asW == this) {
            a(null);
        }
        this.asQ.removeCallbacks(this.ajf);
    }

    private static void a(bj bjVar) {
        bj bjVar2 = asW;
        if (bjVar2 != null) {
            bjVar2.rd();
        }
        asW = bjVar;
        bj bjVar3 = asW;
        if (bjVar3 != null) {
            bjVar3.rc();
        }
    }

    private void rc() {
        this.asQ.postDelayed(this.asR, ViewConfiguration.getLongPressTimeout());
    }

    private void rd() {
        this.asQ.removeCallbacks(this.asR);
    }
}
