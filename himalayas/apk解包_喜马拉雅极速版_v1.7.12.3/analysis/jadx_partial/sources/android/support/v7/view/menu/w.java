package android.support.v7.view.menu;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.os.Parcelable;
import android.support.v7.widget.MenuPopupWindow;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.AdapterView;
import android.widget.FrameLayout;
import android.widget.ListView;
import android.widget.PopupWindow;
import android.widget.TextView;

/* JADX INFO: loaded from: classes.dex */
final class w extends o implements r, View.OnKeyListener, AdapterView.OnItemClickListener, PopupWindow.OnDismissListener {
    private boolean Uo;
    private final int aaQ;
    private final int aaR;
    private final boolean aaS;
    private final ViewTreeObserver.OnGlobalLayoutListener aaW = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: android.support.v7.view.menu.w.1
        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            if (!w.this.isShowing() || w.this.acK.isModal()) {
                return;
            }
            View view = w.this.abb;
            if (view == null || !view.isShown()) {
                w.this.dismiss();
            } else {
                w.this.acK.show();
            }
        }
    };
    private final View.OnAttachStateChangeListener aaX = new View.OnAttachStateChangeListener() { // from class: android.support.v7.view.menu.w.2
        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            if (w.this.abj != null) {
                if (!w.this.abj.isAlive()) {
                    w.this.abj = view.getViewTreeObserver();
                }
                w.this.abj.removeGlobalOnLayoutListener(w.this.aaW);
            }
            view.removeOnAttachStateChangeListener(this);
        }
    };
    private int aba = 0;
    View abb;
    private r.a abi;
    private ViewTreeObserver abj;
    private PopupWindow.OnDismissListener abk;
    private final MenuAdapter acI;
    private final int acJ;
    final MenuPopupWindow acK;
    private boolean acL;
    private boolean acM;
    private int acN;
    private final j kB;
    private final Context mContext;
    private View ps;

    @Override // android.support.v7.view.menu.r
    public boolean bY() {
        return false;
    }

    @Override // android.support.v7.view.menu.o
    public void f(j jVar) {
    }

    @Override // android.support.v7.view.menu.r
    public void onRestoreInstanceState(Parcelable parcelable) {
    }

    @Override // android.support.v7.view.menu.r
    public Parcelable onSaveInstanceState() {
        return null;
    }

    public w(Context context, j jVar, View view, int i, int i2, boolean z) {
        this.mContext = context;
        this.kB = jVar;
        this.aaS = z;
        this.acI = new MenuAdapter(jVar, LayoutInflater.from(context), this.aaS);
        this.aaQ = i;
        this.aaR = i2;
        Resources resources = context.getResources();
        this.acJ = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(android.support.v7.a.a.d.abc_config_prefDialogWidth));
        this.ps = view;
        this.acK = new MenuPopupWindow(this.mContext, null, this.aaQ, this.aaR);
        jVar.a(this, context);
    }

    @Override // android.support.v7.view.menu.o
    public void setForceShowIcon(boolean z) {
        this.acI.setForceShowIcon(z);
    }

    @Override // android.support.v7.view.menu.o
    public void setGravity(int i) {
        this.aba = i;
    }

    private boolean lQ() {
        View view;
        if (isShowing()) {
            return true;
        }
        if (this.acL || (view = this.ps) == null) {
            return false;
        }
        this.abb = view;
        this.acK.setOnDismissListener(this);
        this.acK.setOnItemClickListener(this);
        this.acK.setModal(true);
        View view2 = this.abb;
        boolean z = this.abj == null;
        this.abj = view2.getViewTreeObserver();
        if (z) {
            this.abj.addOnGlobalLayoutListener(this.aaW);
        }
        view2.addOnAttachStateChangeListener(this.aaX);
        this.acK.setAnchorView(view2);
        this.acK.setDropDownGravity(this.aba);
        if (!this.acM) {
            this.acN = a(this.acI, null, this.mContext, this.acJ);
            this.acM = true;
        }
        this.acK.setContentWidth(this.acN);
        this.acK.setInputMethodMode(2);
        this.acK.setEpicenterBounds(getEpicenterBounds());
        this.acK.show();
        ListView listView = this.acK.getListView();
        listView.setOnKeyListener(this);
        if (this.Uo && this.kB.lx() != null) {
            FrameLayout frameLayout = (FrameLayout) LayoutInflater.from(this.mContext).inflate(android.support.v7.a.a.g.abc_popup_menu_header_item_layout, (ViewGroup) listView, false);
            TextView textView = (TextView) frameLayout.findViewById(R.id.title);
            if (textView != null) {
                textView.setText(this.kB.lx());
            }
            frameLayout.setEnabled(false);
            listView.addHeaderView(frameLayout, null, false);
        }
        this.acK.setAdapter(this.acI);
        this.acK.show();
        return true;
    }

    @Override // android.support.v7.view.menu.v
    public void show() {
        if (!lQ()) {
            throw new IllegalStateException("StandardMenuPopup cannot be used without an anchor");
        }
    }

    @Override // android.support.v7.view.menu.v
    public void dismiss() {
        if (isShowing()) {
            this.acK.dismiss();
        }
    }

    @Override // android.support.v7.view.menu.v
    public boolean isShowing() {
        return !this.acL && this.acK.isShowing();
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public void onDismiss() {
        this.acL = true;
        this.kB.close();
        ViewTreeObserver viewTreeObserver = this.abj;
        if (viewTreeObserver != null) {
            if (!viewTreeObserver.isAlive()) {
                this.abj = this.abb.getViewTreeObserver();
            }
            this.abj.removeGlobalOnLayoutListener(this.aaW);
            this.abj = null;
        }
        this.abb.removeOnAttachStateChangeListener(this.aaX);
        PopupWindow.OnDismissListener onDismissListener = this.abk;
        if (onDismissListener != null) {
            onDismissListener.onDismiss();
        }
    }

    @Override // android.support.v7.view.menu.r
    public void o(boolean z) {
        this.acM = false;
        MenuAdapter menuAdapter = this.acI;
        if (menuAdapter != null) {
            menuAdapter.notifyDataSetChanged();
        }
    }

    @Override // android.support.v7.view.menu.r
    public void a(r.a aVar) {
        this.abi = aVar;
    }

    @Override // android.support.v7.view.menu.r
    public boolean a(x xVar) {
        if (xVar.hasVisibleItems()) {
            q qVar = new q(this.mContext, xVar, this.abb, this.aaS, this.aaQ, this.aaR);
            qVar.c(this.abi);
            qVar.setForceShowIcon(o.i(xVar));
            qVar.setGravity(this.aba);
            qVar.setOnDismissListener(this.abk);
            this.abk = null;
            this.kB.ar(false);
            if (qVar.Z(this.acK.getHorizontalOffset(), this.acK.getVerticalOffset())) {
                r.a aVar = this.abi;
                if (aVar == null) {
                    return true;
                }
                aVar.d(xVar);
                return true;
            }
        }
        return false;
    }

    @Override // android.support.v7.view.menu.r
    public void a(j jVar, boolean z) {
        if (jVar != this.kB) {
            return;
        }
        dismiss();
        r.a aVar = this.abi;
        if (aVar != null) {
            aVar.a(jVar, z);
        }
    }

    @Override // android.support.v7.view.menu.o
    public void setAnchorView(View view) {
        this.ps = view;
    }

    @Override // android.view.View.OnKeyListener
    public boolean onKey(View view, int i, KeyEvent keyEvent) {
        if (keyEvent.getAction() != 1 || i != 82) {
            return false;
        }
        dismiss();
        return true;
    }

    @Override // android.support.v7.view.menu.o
    public void setOnDismissListener(PopupWindow.OnDismissListener onDismissListener) {
        this.abk = onDismissListener;
    }

    @Override // android.support.v7.view.menu.v
    public ListView getListView() {
        return this.acK.getListView();
    }

    @Override // android.support.v7.view.menu.o
    public void setHorizontalOffset(int i) {
        this.acK.setHorizontalOffset(i);
    }

    @Override // android.support.v7.view.menu.o
    public void setVerticalOffset(int i) {
        this.acK.setVerticalOffset(i);
    }

    @Override // android.support.v7.view.menu.o
    public void ao(boolean z) {
        this.Uo = z;
    }
}
