package android.support.v7.view.menu;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Parcelable;
import android.support.v7.widget.ActionMenuView;
import android.support.v7.widget.AppCompatTextView;
import android.support.v7.widget.ah;
import android.support.v7.widget.bi;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.tencent.smtt.sdk.TbsListener;
import com.ximalaya.ting.android.xmtrace.PluginAgent;

/* JADX INFO: loaded from: classes.dex */
public class ActionMenuItemView extends AppCompatTextView implements s.a, ActionMenuView.a, View.OnClickListener {
    private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;
    private ah aaA;
    b aaB;
    private boolean aaC;
    private boolean aaD;
    private int aaE;
    private int aaF;
    j.b aaz;
    private int cB;
    l kk;
    private CharSequence mTitle;
    private Drawable rt;

    public static abstract class b {
        public abstract v lb();
    }

    static {
        ajc$preClinit();
    }

    private static void ajc$preClinit() {
        org.a.b.b.b bVar = new org.a.b.b.b("ActionMenuItemView.java", ActionMenuItemView.class);
        ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "android.support.v7.view.menu.ActionMenuItemView", "android.view.View", "v", "", "void"), TbsListener.ErrorCode.NEEDDOWNLOAD_10);
    }

    @Override // android.support.v7.view.menu.s.a
    public boolean bV() {
        return true;
    }

    public void setCheckable(boolean z) {
    }

    public void setChecked(boolean z) {
    }

    public void setShortcut(boolean z, char c) {
    }

    public ActionMenuItemView(Context context) {
        this(context, null);
    }

    public ActionMenuItemView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ActionMenuItemView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Resources resources = context.getResources();
        this.aaC = kX();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, android.support.v7.a.a.j.ActionMenuItemView, i, 0);
        this.cB = typedArrayObtainStyledAttributes.getDimensionPixelSize(android.support.v7.a.a.j.ActionMenuItemView_android_minWidth, 0);
        typedArrayObtainStyledAttributes.recycle();
        this.aaF = (int) ((resources.getDisplayMetrics().density * 32.0f) + 0.5f);
        setOnClickListener(this);
        this.aaE = -1;
        setSaveEnabled(false);
    }

    @Override // android.widget.TextView, android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.aaC = kX();
        kY();
    }

    private boolean kX() {
        Configuration configuration = getContext().getResources().getConfiguration();
        int i = configuration.screenWidthDp;
        return i >= 480 || (i >= 640 && configuration.screenHeightDp >= 480) || configuration.orientation == 2;
    }

    @Override // android.widget.TextView, android.view.View
    public void setPadding(int i, int i2, int i3, int i4) {
        this.aaE = i;
        super.setPadding(i, i2, i3, i4);
    }

    @Override // android.support.v7.view.menu.s.a
    public l getItemData() {
        return this.kk;
    }

    @Override // android.support.v7.view.menu.s.a
    public void a(l lVar, int i) {
        this.kk = lVar;
        setIcon(lVar.getIcon());
        setTitle(lVar.a(this));
        setId(lVar.getItemId());
        setVisibility(lVar.isVisible() ? 0 : 8);
        setEnabled(lVar.isEnabled());
        if (lVar.hasSubMenu() && this.aaA == null) {
            this.aaA = new a();
        }
    }

    @Override // android.widget.TextView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        ah ahVar;
        if (this.kk.hasSubMenu() && (ahVar = this.aaA) != null && ahVar.onTouch(this, motionEvent)) {
            return true;
        }
        return super.onTouchEvent(motionEvent);
    }

    static final void a(ActionMenuItemView actionMenuItemView, View view, org.a.a.a aVar) {
        j.b bVar = actionMenuItemView.aaz;
        if (bVar != null) {
            bVar.b(actionMenuItemView.kk);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws Throwable {
        org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
        PluginAgent.aspectOf().onClick(aVarA);
        com.ximalaya.a.f.Hn().b(new android.support.v7.view.menu.b(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
    }

    public void setItemInvoker(j.b bVar) {
        this.aaz = bVar;
    }

    public void setPopupCallback(b bVar) {
        this.aaB = bVar;
    }

    public void setExpandedFormat(boolean z) {
        if (this.aaD != z) {
            this.aaD = z;
            l lVar = this.kk;
            if (lVar != null) {
                lVar.lI();
            }
        }
    }

    private void kY() {
        boolean z = true;
        boolean z2 = !TextUtils.isEmpty(this.mTitle);
        if (this.rt != null && (!this.kk.lM() || (!this.aaC && !this.aaD))) {
            z = false;
        }
        boolean z3 = z2 & z;
        setText(z3 ? this.mTitle : null);
        CharSequence contentDescription = this.kk.getContentDescription();
        if (TextUtils.isEmpty(contentDescription)) {
            setContentDescription(z3 ? null : this.kk.getTitle());
        } else {
            setContentDescription(contentDescription);
        }
        CharSequence tooltipText = this.kk.getTooltipText();
        if (TextUtils.isEmpty(tooltipText)) {
            bi.a(this, z3 ? null : this.kk.getTitle());
        } else {
            bi.a(this, tooltipText);
        }
    }

    public void setIcon(Drawable drawable) {
        this.rt = drawable;
        if (drawable != null) {
            int intrinsicWidth = drawable.getIntrinsicWidth();
            int intrinsicHeight = drawable.getIntrinsicHeight();
            int i = this.aaF;
            if (intrinsicWidth > i) {
                intrinsicHeight = (int) (intrinsicHeight * (i / intrinsicWidth));
                intrinsicWidth = i;
            }
            int i2 = this.aaF;
            if (intrinsicHeight > i2) {
                intrinsicWidth = (int) (intrinsicWidth * (i2 / intrinsicHeight));
                intrinsicHeight = i2;
            }
            drawable.setBounds(0, 0, intrinsicWidth, intrinsicHeight);
        }
        setCompoundDrawables(drawable, null, null, null);
        kY();
    }

    public boolean hasText() {
        return !TextUtils.isEmpty(getText());
    }

    public void setTitle(CharSequence charSequence) {
        this.mTitle = charSequence;
        kY();
    }

    @Override // android.support.v7.widget.ActionMenuView.a
    public boolean kZ() {
        return hasText() && this.kk.getIcon() == null;
    }

    @Override // android.support.v7.widget.ActionMenuView.a
    public boolean la() {
        return hasText();
    }

    @Override // android.widget.TextView, android.view.View
    protected void onMeasure(int i, int i2) {
        int i3;
        boolean zHasText = hasText();
        if (zHasText && (i3 = this.aaE) >= 0) {
            super.setPadding(i3, getPaddingTop(), getPaddingRight(), getPaddingBottom());
        }
        super.onMeasure(i, i2);
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        int measuredWidth = getMeasuredWidth();
        int iMin = mode == Integer.MIN_VALUE ? Math.min(size, this.cB) : this.cB;
        if (mode != 1073741824 && this.cB > 0 && measuredWidth < iMin) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(iMin, 1073741824), i2);
        }
        if (zHasText || this.rt == null) {
            return;
        }
        super.setPadding((getMeasuredWidth() - this.rt.getBounds().width()) / 2, getPaddingTop(), getPaddingRight(), getPaddingBottom());
    }

    private class a extends ah {
        public a() {
            super(ActionMenuItemView.this);
        }

        @Override // android.support.v7.widget.ah
        public v lb() {
            if (ActionMenuItemView.this.aaB != null) {
                return ActionMenuItemView.this.aaB.lb();
            }
            return null;
        }

        @Override // android.support.v7.widget.ah
        protected boolean lc() {
            v vVarLb;
            return ActionMenuItemView.this.aaz != null && ActionMenuItemView.this.aaz.b(ActionMenuItemView.this.kk) && (vVarLb = lb()) != null && vVarLb.isShowing();
        }
    }

    @Override // android.widget.TextView, android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        super.onRestoreInstanceState(null);
    }
}
