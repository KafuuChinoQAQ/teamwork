package android.support.v7.view;

import android.content.Context;
import android.support.v7.view.menu.j;
import android.support.v7.widget.ActionBarContextView;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
public class e extends b implements j.a {
    private b.a XK;
    private WeakReference<View> XL;
    private ActionBarContextView Xm;
    private boolean Zm;
    private boolean Zn;
    private j kB;
    private Context mContext;

    public e(Context context, ActionBarContextView actionBarContextView, b.a aVar, boolean z) {
        this.mContext = context;
        this.Xm = actionBarContextView;
        this.XK = aVar;
        this.kB = new j(actionBarContextView.getContext()).dh(1);
        this.kB.a(this);
        this.Zn = z;
    }

    @Override // android.support.v7.view.b
    public void setTitle(CharSequence charSequence) {
        this.Xm.setTitle(charSequence);
    }

    @Override // android.support.v7.view.b
    public void setSubtitle(CharSequence charSequence) {
        this.Xm.setSubtitle(charSequence);
    }

    @Override // android.support.v7.view.b
    public void setTitle(int i) {
        setTitle(this.mContext.getString(i));
    }

    @Override // android.support.v7.view.b
    public void setSubtitle(int i) {
        setSubtitle(this.mContext.getString(i));
    }

    @Override // android.support.v7.view.b
    public void setTitleOptionalHint(boolean z) {
        super.setTitleOptionalHint(z);
        this.Xm.setTitleOptional(z);
    }

    @Override // android.support.v7.view.b
    public boolean isTitleOptional() {
        return this.Xm.isTitleOptional();
    }

    @Override // android.support.v7.view.b
    public void setCustomView(View view) {
        this.Xm.setCustomView(view);
        this.XL = view != null ? new WeakReference<>(view) : null;
    }

    @Override // android.support.v7.view.b
    public void invalidate() {
        this.XK.b(this, this.kB);
    }

    @Override // android.support.v7.view.b
    public void finish() {
        if (this.Zm) {
            return;
        }
        this.Zm = true;
        this.Xm.sendAccessibilityEvent(32);
        this.XK.c(this);
    }

    @Override // android.support.v7.view.b
    public Menu getMenu() {
        return this.kB;
    }

    @Override // android.support.v7.view.b
    public CharSequence getTitle() {
        return this.Xm.getTitle();
    }

    @Override // android.support.v7.view.b
    public CharSequence getSubtitle() {
        return this.Xm.getSubtitle();
    }

    @Override // android.support.v7.view.b
    public View getCustomView() {
        WeakReference<View> weakReference = this.XL;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    @Override // android.support.v7.view.b
    public MenuInflater getMenuInflater() {
        return new g(this.Xm.getContext());
    }

    @Override // android.support.v7.view.menu.j.a
    public boolean a(j jVar, MenuItem menuItem) {
        return this.XK.a(this, menuItem);
    }

    @Override // android.support.v7.view.menu.j.a
    public void b(j jVar) {
        invalidate();
        this.Xm.showOverflowMenu();
    }
}
