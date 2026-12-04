package android.support.v7.widget;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.support.v4.view.AbsSavedState;
import android.support.v7.app.ActionBar;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import com.ximalaya.ting.android.xmtrace.PluginAgent;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class Toolbar extends ViewGroup {
    private int HE;
    private int Yz;
    private Context acS;
    private ActionMenuView acT;
    private boolean acX;
    private boolean acY;
    private int aeu;
    private android.support.v7.view.menu.r.a aew;
    private android.support.v7.view.menu.j.a aex;
    private TextView arT;
    private TextView arU;
    private ImageButton arV;
    private ImageView arW;
    private Drawable arX;
    private CharSequence arY;
    ImageButton arZ;
    View asa;
    private int asb;
    private int asc;
    int asd;
    private int ase;
    private int asf;
    private int asg;
    private int ash;
    private int asi;
    private ar asj;
    private int ask;
    private int asl;
    private CharSequence asm;
    private CharSequence asn;
    private int aso;
    private final ArrayList<View> asp;
    private final ArrayList<View> asq;
    private final int[] asr;
    b ass;
    private final ActionMenuView.d ast;
    private bg asu;
    private ActionMenuPresenter asv;
    private a asw;
    private final Runnable asx;
    private boolean lI;

    public interface b {
        boolean onMenuItemClick(MenuItem menuItem);
    }

    public Toolbar(Context context) {
        this(context, null);
    }

    public Toolbar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, android.support.v7.a.a.C0028a.toolbarStyle);
    }

    public Toolbar(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.HE = 8388627;
        this.asp = new ArrayList<>();
        this.asq = new ArrayList<>();
        this.asr = new int[2];
        this.ast = new ActionMenuView.d() { // from class: android.support.v7.widget.Toolbar.1
            @Override // android.support.v7.widget.ActionMenuView.d
            public boolean onMenuItemClick(MenuItem menuItem) {
                if (Toolbar.this.ass != null) {
                    return Toolbar.this.ass.onMenuItemClick(menuItem);
                }
                return false;
            }
        };
        this.asx = new Runnable() { // from class: android.support.v7.widget.Toolbar.2
            @Override // java.lang.Runnable
            public void run() {
                Toolbar.this.showOverflowMenu();
            }
        };
        be beVarA = be.a(getContext(), attributeSet, android.support.v7.a.a.j.Toolbar, i, 0);
        this.asb = beVarA.getResourceId(android.support.v7.a.a.j.Toolbar_titleTextAppearance, 0);
        this.asc = beVarA.getResourceId(android.support.v7.a.a.j.Toolbar_subtitleTextAppearance, 0);
        this.HE = beVarA.getInteger(android.support.v7.a.a.j.Toolbar_android_gravity, this.HE);
        this.asd = beVarA.getInteger(android.support.v7.a.a.j.Toolbar_buttonGravity, 48);
        int dimensionPixelOffset = beVarA.getDimensionPixelOffset(android.support.v7.a.a.j.Toolbar_titleMargin, 0);
        dimensionPixelOffset = beVarA.hasValue(android.support.v7.a.a.j.Toolbar_titleMargins) ? beVarA.getDimensionPixelOffset(android.support.v7.a.a.j.Toolbar_titleMargins, dimensionPixelOffset) : dimensionPixelOffset;
        this.asi = dimensionPixelOffset;
        this.ash = dimensionPixelOffset;
        this.asg = dimensionPixelOffset;
        this.asf = dimensionPixelOffset;
        int dimensionPixelOffset2 = beVarA.getDimensionPixelOffset(android.support.v7.a.a.j.Toolbar_titleMarginStart, -1);
        if (dimensionPixelOffset2 >= 0) {
            this.asf = dimensionPixelOffset2;
        }
        int dimensionPixelOffset3 = beVarA.getDimensionPixelOffset(android.support.v7.a.a.j.Toolbar_titleMarginEnd, -1);
        if (dimensionPixelOffset3 >= 0) {
            this.asg = dimensionPixelOffset3;
        }
        int dimensionPixelOffset4 = beVarA.getDimensionPixelOffset(android.support.v7.a.a.j.Toolbar_titleMarginTop, -1);
        if (dimensionPixelOffset4 >= 0) {
            this.ash = dimensionPixelOffset4;
        }
        int dimensionPixelOffset5 = beVarA.getDimensionPixelOffset(android.support.v7.a.a.j.Toolbar_titleMarginBottom, -1);
        if (dimensionPixelOffset5 >= 0) {
            this.asi = dimensionPixelOffset5;
        }
        this.ase = beVarA.getDimensionPixelSize(android.support.v7.a.a.j.Toolbar_maxButtonHeight, -1);
        int dimensionPixelOffset6 = beVarA.getDimensionPixelOffset(android.support.v7.a.a.j.Toolbar_contentInsetStart, Integer.MIN_VALUE);
        int dimensionPixelOffset7 = beVarA.getDimensionPixelOffset(android.support.v7.a.a.j.Toolbar_contentInsetEnd, Integer.MIN_VALUE);
        int dimensionPixelSize = beVarA.getDimensionPixelSize(android.support.v7.a.a.j.Toolbar_contentInsetLeft, 0);
        int dimensionPixelSize2 = beVarA.getDimensionPixelSize(android.support.v7.a.a.j.Toolbar_contentInsetRight, 0);
        qX();
        this.asj.aR(dimensionPixelSize, dimensionPixelSize2);
        if (dimensionPixelOffset6 != Integer.MIN_VALUE || dimensionPixelOffset7 != Integer.MIN_VALUE) {
            this.asj.aQ(dimensionPixelOffset6, dimensionPixelOffset7);
        }
        this.ask = beVarA.getDimensionPixelOffset(android.support.v7.a.a.j.Toolbar_contentInsetStartWithNavigation, Integer.MIN_VALUE);
        this.asl = beVarA.getDimensionPixelOffset(android.support.v7.a.a.j.Toolbar_contentInsetEndWithActions, Integer.MIN_VALUE);
        this.arX = beVarA.getDrawable(android.support.v7.a.a.j.Toolbar_collapseIcon);
        this.arY = beVarA.getText(android.support.v7.a.a.j.Toolbar_collapseContentDescription);
        CharSequence text = beVarA.getText(android.support.v7.a.a.j.Toolbar_title);
        if (!TextUtils.isEmpty(text)) {
            setTitle(text);
        }
        CharSequence text2 = beVarA.getText(android.support.v7.a.a.j.Toolbar_subtitle);
        if (!TextUtils.isEmpty(text2)) {
            setSubtitle(text2);
        }
        this.acS = getContext();
        setPopupTheme(beVarA.getResourceId(android.support.v7.a.a.j.Toolbar_popupTheme, 0));
        Drawable drawable = beVarA.getDrawable(android.support.v7.a.a.j.Toolbar_navigationIcon);
        if (drawable != null) {
            setNavigationIcon(drawable);
        }
        CharSequence text3 = beVarA.getText(android.support.v7.a.a.j.Toolbar_navigationContentDescription);
        if (!TextUtils.isEmpty(text3)) {
            setNavigationContentDescription(text3);
        }
        Drawable drawable2 = beVarA.getDrawable(android.support.v7.a.a.j.Toolbar_logo);
        if (drawable2 != null) {
            setLogo(drawable2);
        }
        CharSequence text4 = beVarA.getText(android.support.v7.a.a.j.Toolbar_logoDescription);
        if (!TextUtils.isEmpty(text4)) {
            setLogoDescription(text4);
        }
        if (beVarA.hasValue(android.support.v7.a.a.j.Toolbar_titleTextColor)) {
            setTitleTextColor(beVarA.getColor(android.support.v7.a.a.j.Toolbar_titleTextColor, -1));
        }
        if (beVarA.hasValue(android.support.v7.a.a.j.Toolbar_subtitleTextColor)) {
            setSubtitleTextColor(beVarA.getColor(android.support.v7.a.a.j.Toolbar_subtitleTextColor, -1));
        }
        beVarA.recycle();
    }

    public void setPopupTheme(int i) {
        if (this.aeu != i) {
            this.aeu = i;
            if (i == 0) {
                this.acS = getContext();
            } else {
                this.acS = new ContextThemeWrapper(getContext(), i);
            }
        }
    }

    public int getPopupTheme() {
        return this.aeu;
    }

    public void setTitleMargin(int i, int i2, int i3, int i4) {
        this.asf = i;
        this.ash = i2;
        this.asg = i3;
        this.asi = i4;
        requestLayout();
    }

    public int getTitleMarginStart() {
        return this.asf;
    }

    public void setTitleMarginStart(int i) {
        this.asf = i;
        requestLayout();
    }

    public int getTitleMarginTop() {
        return this.ash;
    }

    public void setTitleMarginTop(int i) {
        this.ash = i;
        requestLayout();
    }

    public int getTitleMarginEnd() {
        return this.asg;
    }

    public void setTitleMarginEnd(int i) {
        this.asg = i;
        requestLayout();
    }

    public int getTitleMarginBottom() {
        return this.asi;
    }

    public void setTitleMarginBottom(int i) {
        this.asi = i;
        requestLayout();
    }

    @Override // android.view.View
    public void onRtlPropertiesChanged(int i) {
        if (Build.VERSION.SDK_INT >= 17) {
            super.onRtlPropertiesChanged(i);
        }
        qX();
        this.asj.aI(i == 1);
    }

    public void setLogo(int i) {
        setLogo(android.support.v7.c.a.b.k(getContext(), i));
    }

    public boolean mf() {
        ActionMenuView actionMenuView;
        return getVisibility() == 0 && (actionMenuView = this.acT) != null && actionMenuView.mk();
    }

    public boolean isOverflowMenuShowing() {
        ActionMenuView actionMenuView = this.acT;
        return actionMenuView != null && actionMenuView.isOverflowMenuShowing();
    }

    public boolean mg() {
        ActionMenuView actionMenuView = this.acT;
        return actionMenuView != null && actionMenuView.mg();
    }

    public boolean showOverflowMenu() {
        ActionMenuView actionMenuView = this.acT;
        return actionMenuView != null && actionMenuView.showOverflowMenu();
    }

    public boolean hideOverflowMenu() {
        ActionMenuView actionMenuView = this.acT;
        return actionMenuView != null && actionMenuView.hideOverflowMenu();
    }

    public void setMenu(android.support.v7.view.menu.j jVar, ActionMenuPresenter actionMenuPresenter) {
        if (jVar == null && this.acT == null) {
            return;
        }
        qP();
        android.support.v7.view.menu.j jVarMn = this.acT.mn();
        if (jVarMn == jVar) {
            return;
        }
        if (jVarMn != null) {
            jVarMn.b(this.asv);
            jVarMn.b(this.asw);
        }
        if (this.asw == null) {
            this.asw = new a();
        }
        actionMenuPresenter.setExpandedActionViewsExclusive(true);
        if (jVar != null) {
            jVar.a(actionMenuPresenter, this.acS);
            jVar.a(this.asw, this.acS);
        } else {
            actionMenuPresenter.a(this.acS, (android.support.v7.view.menu.j) null);
            this.asw.a(this.acS, (android.support.v7.view.menu.j) null);
            actionMenuPresenter.o(true);
            this.asw.o(true);
        }
        this.acT.setPopupTheme(this.aeu);
        this.acT.setPresenter(actionMenuPresenter);
        this.asv = actionMenuPresenter;
    }

    public void dismissPopupMenus() {
        ActionMenuView actionMenuView = this.acT;
        if (actionMenuView != null) {
            actionMenuView.dismissPopupMenus();
        }
    }

    public void setLogo(Drawable drawable) {
        if (drawable != null) {
            qN();
            if (!cL(this.arW)) {
                k(this.arW, true);
            }
        } else {
            ImageView imageView = this.arW;
            if (imageView != null && cL(imageView)) {
                removeView(this.arW);
                this.asq.remove(this.arW);
            }
        }
        ImageView imageView2 = this.arW;
        if (imageView2 != null) {
            imageView2.setImageDrawable(drawable);
        }
    }

    public Drawable getLogo() {
        ImageView imageView = this.arW;
        if (imageView != null) {
            return imageView.getDrawable();
        }
        return null;
    }

    public void setLogoDescription(int i) {
        setLogoDescription(getContext().getText(i));
    }

    public void setLogoDescription(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            qN();
        }
        ImageView imageView = this.arW;
        if (imageView != null) {
            imageView.setContentDescription(charSequence);
        }
    }

    public CharSequence getLogoDescription() {
        ImageView imageView = this.arW;
        if (imageView != null) {
            return imageView.getContentDescription();
        }
        return null;
    }

    private void qN() {
        if (this.arW == null) {
            this.arW = new AppCompatImageView(getContext());
        }
    }

    public boolean hasExpandedActionView() {
        a aVar = this.asw;
        return (aVar == null || aVar.asz == null) ? false : true;
    }

    public void collapseActionView() {
        a aVar = this.asw;
        android.support.v7.view.menu.l lVar = aVar == null ? null : aVar.asz;
        if (lVar != null) {
            lVar.collapseActionView();
        }
    }

    public CharSequence getTitle() {
        return this.asm;
    }

    public void setTitle(int i) {
        setTitle(getContext().getText(i));
    }

    public void setTitle(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            if (this.arT == null) {
                Context context = getContext();
                this.arT = new AppCompatTextView(context);
                this.arT.setSingleLine();
                this.arT.setEllipsize(TextUtils.TruncateAt.END);
                int i = this.asb;
                if (i != 0) {
                    this.arT.setTextAppearance(context, i);
                }
                int i2 = this.Yz;
                if (i2 != 0) {
                    this.arT.setTextColor(i2);
                }
            }
            if (!cL(this.arT)) {
                k(this.arT, true);
            }
        } else {
            TextView textView = this.arT;
            if (textView != null && cL(textView)) {
                removeView(this.arT);
                this.asq.remove(this.arT);
            }
        }
        TextView textView2 = this.arT;
        if (textView2 != null) {
            textView2.setText(charSequence);
        }
        this.asm = charSequence;
    }

    public CharSequence getSubtitle() {
        return this.asn;
    }

    public void setSubtitle(int i) {
        setSubtitle(getContext().getText(i));
    }

    public void setSubtitle(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            if (this.arU == null) {
                Context context = getContext();
                this.arU = new AppCompatTextView(context);
                this.arU.setSingleLine();
                this.arU.setEllipsize(TextUtils.TruncateAt.END);
                int i = this.asc;
                if (i != 0) {
                    this.arU.setTextAppearance(context, i);
                }
                int i2 = this.aso;
                if (i2 != 0) {
                    this.arU.setTextColor(i2);
                }
            }
            if (!cL(this.arU)) {
                k(this.arU, true);
            }
        } else {
            TextView textView = this.arU;
            if (textView != null && cL(textView)) {
                removeView(this.arU);
                this.asq.remove(this.arU);
            }
        }
        TextView textView2 = this.arU;
        if (textView2 != null) {
            textView2.setText(charSequence);
        }
        this.asn = charSequence;
    }

    public void setTitleTextAppearance(Context context, int i) {
        this.asb = i;
        TextView textView = this.arT;
        if (textView != null) {
            textView.setTextAppearance(context, i);
        }
    }

    public void setSubtitleTextAppearance(Context context, int i) {
        this.asc = i;
        TextView textView = this.arU;
        if (textView != null) {
            textView.setTextAppearance(context, i);
        }
    }

    public void setTitleTextColor(int i) {
        this.Yz = i;
        TextView textView = this.arT;
        if (textView != null) {
            textView.setTextColor(i);
        }
    }

    public void setSubtitleTextColor(int i) {
        this.aso = i;
        TextView textView = this.arU;
        if (textView != null) {
            textView.setTextColor(i);
        }
    }

    public CharSequence getNavigationContentDescription() {
        ImageButton imageButton = this.arV;
        if (imageButton != null) {
            return imageButton.getContentDescription();
        }
        return null;
    }

    public void setNavigationContentDescription(int i) {
        setNavigationContentDescription(i != 0 ? getContext().getText(i) : null);
    }

    public void setNavigationContentDescription(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            qQ();
        }
        ImageButton imageButton = this.arV;
        if (imageButton != null) {
            imageButton.setContentDescription(charSequence);
        }
    }

    public void setNavigationIcon(int i) {
        setNavigationIcon(android.support.v7.c.a.b.k(getContext(), i));
    }

    public void setNavigationIcon(Drawable drawable) {
        if (drawable != null) {
            qQ();
            if (!cL(this.arV)) {
                k(this.arV, true);
            }
        } else {
            ImageButton imageButton = this.arV;
            if (imageButton != null && cL(imageButton)) {
                removeView(this.arV);
                this.asq.remove(this.arV);
            }
        }
        ImageButton imageButton2 = this.arV;
        if (imageButton2 != null) {
            imageButton2.setImageDrawable(drawable);
        }
    }

    public Drawable getNavigationIcon() {
        ImageButton imageButton = this.arV;
        if (imageButton != null) {
            return imageButton.getDrawable();
        }
        return null;
    }

    public void setNavigationOnClickListener(View.OnClickListener onClickListener) {
        qQ();
        this.arV.setOnClickListener(onClickListener);
    }

    public Menu getMenu() {
        qO();
        return this.acT.getMenu();
    }

    public void setOverflowIcon(Drawable drawable) {
        qO();
        this.acT.setOverflowIcon(drawable);
    }

    public Drawable getOverflowIcon() {
        qO();
        return this.acT.getOverflowIcon();
    }

    private void qO() {
        qP();
        if (this.acT.mn() == null) {
            android.support.v7.view.menu.j jVar = (android.support.v7.view.menu.j) this.acT.getMenu();
            if (this.asw == null) {
                this.asw = new a();
            }
            this.acT.setExpandedActionViewsExclusive(true);
            jVar.a(this.asw, this.acS);
        }
    }

    private void qP() {
        if (this.acT == null) {
            this.acT = new ActionMenuView(getContext());
            this.acT.setPopupTheme(this.aeu);
            this.acT.setOnMenuItemClickListener(this.ast);
            this.acT.setMenuCallbacks(this.aew, this.aex);
            LayoutParams layoutParamsGenerateDefaultLayoutParams = generateDefaultLayoutParams();
            layoutParamsGenerateDefaultLayoutParams.gravity = 8388613 | (this.asd & 112);
            this.acT.setLayoutParams(layoutParamsGenerateDefaultLayoutParams);
            k(this.acT, false);
        }
    }

    private MenuInflater getMenuInflater() {
        return new android.support.v7.view.g(getContext());
    }

    public void setOnMenuItemClickListener(b bVar) {
        this.ass = bVar;
    }

    public void setContentInsetsRelative(int i, int i2) {
        qX();
        this.asj.aQ(i, i2);
    }

    public int getContentInsetStart() {
        ar arVar = this.asj;
        if (arVar != null) {
            return arVar.getStart();
        }
        return 0;
    }

    public int getContentInsetEnd() {
        ar arVar = this.asj;
        if (arVar != null) {
            return arVar.getEnd();
        }
        return 0;
    }

    public void setContentInsetsAbsolute(int i, int i2) {
        qX();
        this.asj.aR(i, i2);
    }

    public int getContentInsetLeft() {
        ar arVar = this.asj;
        if (arVar != null) {
            return arVar.getLeft();
        }
        return 0;
    }

    public int getContentInsetRight() {
        ar arVar = this.asj;
        if (arVar != null) {
            return arVar.getRight();
        }
        return 0;
    }

    public int getContentInsetStartWithNavigation() {
        int i = this.ask;
        return i != Integer.MIN_VALUE ? i : getContentInsetStart();
    }

    public void setContentInsetStartWithNavigation(int i) {
        if (i < 0) {
            i = Integer.MIN_VALUE;
        }
        if (i != this.ask) {
            this.ask = i;
            if (getNavigationIcon() != null) {
                requestLayout();
            }
        }
    }

    public int getContentInsetEndWithActions() {
        int i = this.asl;
        return i != Integer.MIN_VALUE ? i : getContentInsetEnd();
    }

    public void setContentInsetEndWithActions(int i) {
        if (i < 0) {
            i = Integer.MIN_VALUE;
        }
        if (i != this.asl) {
            this.asl = i;
            if (getNavigationIcon() != null) {
                requestLayout();
            }
        }
    }

    public int getCurrentContentInsetStart() {
        if (getNavigationIcon() != null) {
            return Math.max(getContentInsetStart(), Math.max(this.ask, 0));
        }
        return getContentInsetStart();
    }

    public int getCurrentContentInsetEnd() {
        android.support.v7.view.menu.j jVarMn;
        ActionMenuView actionMenuView = this.acT;
        boolean z = (actionMenuView == null || (jVarMn = actionMenuView.mn()) == null || !jVarMn.hasVisibleItems()) ? false : true;
        if (z) {
            return Math.max(getContentInsetEnd(), Math.max(this.asl, 0));
        }
        return getContentInsetEnd();
    }

    public int getCurrentContentInsetLeft() {
        if (android.support.v4.view.t.al(this) == 1) {
            return getCurrentContentInsetEnd();
        }
        return getCurrentContentInsetStart();
    }

    public int getCurrentContentInsetRight() {
        if (android.support.v4.view.t.al(this) == 1) {
            return getCurrentContentInsetStart();
        }
        return getCurrentContentInsetEnd();
    }

    private void qQ() {
        if (this.arV == null) {
            this.arV = new AppCompatImageButton(getContext(), null, android.support.v7.a.a.C0028a.toolbarNavigationButtonStyle);
            LayoutParams layoutParamsGenerateDefaultLayoutParams = generateDefaultLayoutParams();
            layoutParamsGenerateDefaultLayoutParams.gravity = 8388611 | (this.asd & 112);
            this.arV.setLayoutParams(layoutParamsGenerateDefaultLayoutParams);
        }
    }

    void qR() {
        if (this.arZ == null) {
            this.arZ = new AppCompatImageButton(getContext(), null, android.support.v7.a.a.C0028a.toolbarNavigationButtonStyle);
            this.arZ.setImageDrawable(this.arX);
            this.arZ.setContentDescription(this.arY);
            LayoutParams layoutParamsGenerateDefaultLayoutParams = generateDefaultLayoutParams();
            layoutParamsGenerateDefaultLayoutParams.gravity = 8388611 | (this.asd & 112);
            layoutParamsGenerateDefaultLayoutParams.asA = 2;
            this.arZ.setLayoutParams(layoutParamsGenerateDefaultLayoutParams);
            this.arZ.setOnClickListener(new AnonymousClass3());
        }
    }

    /* JADX INFO: renamed from: android.support.v7.widget.Toolbar$3, reason: invalid class name */
    class AnonymousClass3 implements View.OnClickListener {
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;

        static {
            ajc$preClinit();
        }

        private static void ajc$preClinit() {
            org.a.b.b.b bVar = new org.a.b.b.b("Toolbar.java", AnonymousClass3.class);
            ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "android.support.v7.widget.Toolbar$3", "android.view.View", "v", "", "void"), 1382);
        }

        AnonymousClass3() {
        }

        static final void a(AnonymousClass3 anonymousClass3, View view, org.a.a.a aVar) {
            Toolbar.this.collapseActionView();
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws Throwable {
            org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
            PluginAgent.aspectOf().onClick(aVarA);
            com.ximalaya.a.f.Hn().b(new bf(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
        }
    }

    private void k(View view, boolean z) {
        LayoutParams layoutParamsGenerateLayoutParams;
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams == null) {
            layoutParamsGenerateLayoutParams = generateDefaultLayoutParams();
        } else if (!checkLayoutParams(layoutParams)) {
            layoutParamsGenerateLayoutParams = generateLayoutParams(layoutParams);
        } else {
            layoutParamsGenerateLayoutParams = (LayoutParams) layoutParams;
        }
        layoutParamsGenerateLayoutParams.asA = 1;
        if (z && this.asa != null) {
            view.setLayoutParams(layoutParamsGenerateLayoutParams);
            this.asq.add(view);
        } else {
            addView(view, layoutParamsGenerateLayoutParams);
        }
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        a aVar = this.asw;
        if (aVar != null && aVar.asz != null) {
            savedState.asB = this.asw.asz.getItemId();
        }
        savedState.asC = isOverflowMenuShowing();
        return savedState;
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        MenuItem menuItemFindItem;
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        ActionMenuView actionMenuView = this.acT;
        android.support.v7.view.menu.j jVarMn = actionMenuView != null ? actionMenuView.mn() : null;
        if (savedState.asB != 0 && this.asw != null && jVarMn != null && (menuItemFindItem = jVarMn.findItem(savedState.asB)) != null) {
            menuItemFindItem.expandActionView();
        }
        if (savedState.asC) {
            qS();
        }
    }

    private void qS() {
        removeCallbacks(this.asx);
        post(this.asx);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeCallbacks(this.asx);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.acX = false;
        }
        if (!this.acX) {
            boolean zOnTouchEvent = super.onTouchEvent(motionEvent);
            if (actionMasked == 0 && !zOnTouchEvent) {
                this.acX = true;
            }
        }
        if (actionMasked == 1 || actionMasked == 3) {
            this.acX = false;
        }
        return true;
    }

    @Override // android.view.View
    public boolean onHoverEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 9) {
            this.acY = false;
        }
        if (!this.acY) {
            boolean zOnHoverEvent = super.onHoverEvent(motionEvent);
            if (actionMasked == 9 && !zOnHoverEvent) {
                this.acY = true;
            }
        }
        if (actionMasked == 10 || actionMasked == 3) {
            this.acY = false;
        }
        return true;
    }

    private void c(View view, int i, int i2, int i3, int i4, int i5) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        int childMeasureSpec = getChildMeasureSpec(i, getPaddingLeft() + getPaddingRight() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i2, marginLayoutParams.width);
        int childMeasureSpec2 = getChildMeasureSpec(i3, getPaddingTop() + getPaddingBottom() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin + i4, marginLayoutParams.height);
        int mode = View.MeasureSpec.getMode(childMeasureSpec2);
        if (mode != 1073741824 && i5 >= 0) {
            if (mode != 0) {
                i5 = Math.min(View.MeasureSpec.getSize(childMeasureSpec2), i5);
            }
            childMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(i5, 1073741824);
        }
        view.measure(childMeasureSpec, childMeasureSpec2);
    }

    private int a(View view, int i, int i2, int i3, int i4, int[] iArr) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        int i5 = marginLayoutParams.leftMargin - iArr[0];
        int i6 = marginLayoutParams.rightMargin - iArr[1];
        int iMax = Math.max(0, i5) + Math.max(0, i6);
        iArr[0] = Math.max(0, -i5);
        iArr[1] = Math.max(0, -i6);
        view.measure(getChildMeasureSpec(i, getPaddingLeft() + getPaddingRight() + iMax + i2, marginLayoutParams.width), getChildMeasureSpec(i3, getPaddingTop() + getPaddingBottom() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin + i4, marginLayoutParams.height));
        return view.getMeasuredWidth() + iMax;
    }

    private boolean qT() {
        if (!this.lI) {
            return false;
        }
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (cI(childAt) && childAt.getMeasuredWidth() > 0 && childAt.getMeasuredHeight() > 0) {
                return false;
            }
        }
        return true;
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        char c;
        char c2;
        int measuredWidth;
        int iMax;
        int iCombineMeasuredStates;
        int measuredWidth2;
        int iCombineMeasuredStates2;
        int iMax2;
        int measuredHeight;
        int[] iArr = this.asr;
        if (bo.cN(this)) {
            c = 1;
            c2 = 0;
        } else {
            c = 0;
            c2 = 1;
        }
        if (cI(this.arV)) {
            c(this.arV, i, 0, i2, 0, this.ase);
            measuredWidth = this.arV.getMeasuredWidth() + cJ(this.arV);
            iMax = Math.max(0, this.arV.getMeasuredHeight() + cK(this.arV));
            iCombineMeasuredStates = View.combineMeasuredStates(0, this.arV.getMeasuredState());
        } else {
            measuredWidth = 0;
            iMax = 0;
            iCombineMeasuredStates = 0;
        }
        if (cI(this.arZ)) {
            c(this.arZ, i, 0, i2, 0, this.ase);
            measuredWidth = this.arZ.getMeasuredWidth() + cJ(this.arZ);
            iMax = Math.max(iMax, this.arZ.getMeasuredHeight() + cK(this.arZ));
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, this.arZ.getMeasuredState());
        }
        int currentContentInsetStart = getCurrentContentInsetStart();
        int iMax3 = 0 + Math.max(currentContentInsetStart, measuredWidth);
        iArr[c] = Math.max(0, currentContentInsetStart - measuredWidth);
        if (cI(this.acT)) {
            c(this.acT, i, iMax3, i2, 0, this.ase);
            measuredWidth2 = this.acT.getMeasuredWidth() + cJ(this.acT);
            iMax = Math.max(iMax, this.acT.getMeasuredHeight() + cK(this.acT));
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, this.acT.getMeasuredState());
        } else {
            measuredWidth2 = 0;
        }
        int currentContentInsetEnd = getCurrentContentInsetEnd();
        int iMax4 = iMax3 + Math.max(currentContentInsetEnd, measuredWidth2);
        iArr[c2] = Math.max(0, currentContentInsetEnd - measuredWidth2);
        if (cI(this.asa)) {
            iMax4 += a(this.asa, i, iMax4, i2, 0, iArr);
            iMax = Math.max(iMax, this.asa.getMeasuredHeight() + cK(this.asa));
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, this.asa.getMeasuredState());
        }
        if (cI(this.arW)) {
            iMax4 += a(this.arW, i, iMax4, i2, 0, iArr);
            iMax = Math.max(iMax, this.arW.getMeasuredHeight() + cK(this.arW));
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, this.arW.getMeasuredState());
        }
        int childCount = getChildCount();
        int iMax5 = iMax;
        int iA = iMax4;
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = getChildAt(i3);
            if (((LayoutParams) childAt.getLayoutParams()).asA == 0 && cI(childAt)) {
                iA += a(childAt, i, iA, i2, 0, iArr);
                iMax5 = Math.max(iMax5, childAt.getMeasuredHeight() + cK(childAt));
                iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, childAt.getMeasuredState());
            }
        }
        int i4 = this.ash + this.asi;
        int i5 = this.asf + this.asg;
        if (cI(this.arT)) {
            a(this.arT, i, iA + i5, i2, i4, iArr);
            int measuredWidth3 = this.arT.getMeasuredWidth() + cJ(this.arT);
            measuredHeight = this.arT.getMeasuredHeight() + cK(this.arT);
            iCombineMeasuredStates2 = View.combineMeasuredStates(iCombineMeasuredStates, this.arT.getMeasuredState());
            iMax2 = measuredWidth3;
        } else {
            iCombineMeasuredStates2 = iCombineMeasuredStates;
            iMax2 = 0;
            measuredHeight = 0;
        }
        if (cI(this.arU)) {
            iMax2 = Math.max(iMax2, a(this.arU, i, iA + i5, i2, measuredHeight + i4, iArr));
            measuredHeight += this.arU.getMeasuredHeight() + cK(this.arU);
            iCombineMeasuredStates2 = View.combineMeasuredStates(iCombineMeasuredStates2, this.arU.getMeasuredState());
        }
        int iMax6 = Math.max(iMax5, measuredHeight);
        int paddingLeft = iA + iMax2 + getPaddingLeft() + getPaddingRight();
        int paddingTop = iMax6 + getPaddingTop() + getPaddingBottom();
        int iResolveSizeAndState = View.resolveSizeAndState(Math.max(paddingLeft, getSuggestedMinimumWidth()), i, (-16777216) & iCombineMeasuredStates2);
        int iResolveSizeAndState2 = View.resolveSizeAndState(Math.max(paddingTop, getSuggestedMinimumHeight()), i2, iCombineMeasuredStates2 << 16);
        if (qT()) {
            iResolveSizeAndState2 = 0;
        }
        setMeasuredDimension(iResolveSizeAndState, iResolveSizeAndState2);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int iA;
        int iB;
        int measuredHeight;
        int i5;
        int paddingTop;
        int i6;
        int i7;
        int i8;
        char c;
        int i9;
        int i10;
        int i11;
        boolean z2 = android.support.v4.view.t.al(this) == 1;
        int width = getWidth();
        int height = getHeight();
        int paddingLeft = getPaddingLeft();
        int paddingRight = getPaddingRight();
        int paddingTop2 = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        int i12 = width - paddingRight;
        int[] iArr = this.asr;
        iArr[1] = 0;
        iArr[0] = 0;
        int iAq = android.support.v4.view.t.aq(this);
        int iMin = iAq >= 0 ? Math.min(iAq, i4 - i2) : 0;
        if (!cI(this.arV)) {
            iA = paddingLeft;
            iB = i12;
        } else if (z2) {
            iB = b(this.arV, i12, iArr, iMin);
            iA = paddingLeft;
        } else {
            iA = a(this.arV, paddingLeft, iArr, iMin);
            iB = i12;
        }
        if (cI(this.arZ)) {
            if (z2) {
                iB = b(this.arZ, iB, iArr, iMin);
            } else {
                iA = a(this.arZ, iA, iArr, iMin);
            }
        }
        if (cI(this.acT)) {
            if (z2) {
                iA = a(this.acT, iA, iArr, iMin);
            } else {
                iB = b(this.acT, iB, iArr, iMin);
            }
        }
        int currentContentInsetLeft = getCurrentContentInsetLeft();
        int currentContentInsetRight = getCurrentContentInsetRight();
        iArr[0] = Math.max(0, currentContentInsetLeft - iA);
        iArr[1] = Math.max(0, currentContentInsetRight - (i12 - iB));
        int iMax = Math.max(iA, currentContentInsetLeft);
        int iMin2 = Math.min(iB, i12 - currentContentInsetRight);
        if (cI(this.asa)) {
            if (z2) {
                iMin2 = b(this.asa, iMin2, iArr, iMin);
            } else {
                iMax = a(this.asa, iMax, iArr, iMin);
            }
        }
        if (cI(this.arW)) {
            if (z2) {
                iMin2 = b(this.arW, iMin2, iArr, iMin);
            } else {
                iMax = a(this.arW, iMax, iArr, iMin);
            }
        }
        boolean zCI = cI(this.arT);
        boolean zCI2 = cI(this.arU);
        if (zCI) {
            LayoutParams layoutParams = (LayoutParams) this.arT.getLayoutParams();
            measuredHeight = layoutParams.topMargin + this.arT.getMeasuredHeight() + layoutParams.bottomMargin + 0;
        } else {
            measuredHeight = 0;
        }
        if (zCI2) {
            LayoutParams layoutParams2 = (LayoutParams) this.arU.getLayoutParams();
            measuredHeight += layoutParams2.topMargin + this.arU.getMeasuredHeight() + layoutParams2.bottomMargin;
        }
        if (zCI || zCI2) {
            TextView textView = zCI ? this.arT : this.arU;
            TextView textView2 = zCI2 ? this.arU : this.arT;
            LayoutParams layoutParams3 = (LayoutParams) textView.getLayoutParams();
            LayoutParams layoutParams4 = (LayoutParams) textView2.getLayoutParams();
            boolean z3 = (zCI && this.arT.getMeasuredWidth() > 0) || (zCI2 && this.arU.getMeasuredWidth() > 0);
            int i13 = this.HE & 112;
            i5 = iMin;
            if (i13 == 48) {
                paddingTop = getPaddingTop() + layoutParams3.topMargin + this.ash;
            } else if (i13 != 80) {
                int iMax2 = (((height - paddingTop2) - paddingBottom) - measuredHeight) / 2;
                if (iMax2 < layoutParams3.topMargin + this.ash) {
                    iMax2 = layoutParams3.topMargin + this.ash;
                } else {
                    int i14 = (((height - paddingBottom) - measuredHeight) - iMax2) - paddingTop2;
                    if (i14 < layoutParams3.bottomMargin + this.asi) {
                        iMax2 = Math.max(0, iMax2 - ((layoutParams4.bottomMargin + this.asi) - i14));
                    }
                }
                paddingTop = paddingTop2 + iMax2;
            } else {
                paddingTop = (((height - paddingBottom) - layoutParams4.bottomMargin) - this.asi) - measuredHeight;
            }
            if (z2) {
                if (z3) {
                    i9 = this.asf;
                    c = 1;
                } else {
                    c = 1;
                    i9 = 0;
                }
                int i15 = i9 - iArr[c];
                iMin2 -= Math.max(0, i15);
                iArr[c] = Math.max(0, -i15);
                if (zCI) {
                    LayoutParams layoutParams5 = (LayoutParams) this.arT.getLayoutParams();
                    int measuredWidth = iMin2 - this.arT.getMeasuredWidth();
                    int measuredHeight2 = this.arT.getMeasuredHeight() + paddingTop;
                    this.arT.layout(measuredWidth, paddingTop, iMin2, measuredHeight2);
                    i10 = measuredWidth - this.asg;
                    paddingTop = measuredHeight2 + layoutParams5.bottomMargin;
                } else {
                    i10 = iMin2;
                }
                if (zCI2) {
                    LayoutParams layoutParams6 = (LayoutParams) this.arU.getLayoutParams();
                    int i16 = paddingTop + layoutParams6.topMargin;
                    this.arU.layout(iMin2 - this.arU.getMeasuredWidth(), i16, iMin2, this.arU.getMeasuredHeight() + i16);
                    i11 = iMin2 - this.asg;
                    int i17 = layoutParams6.bottomMargin;
                } else {
                    i11 = iMin2;
                }
                if (z3) {
                    iMin2 = Math.min(i10, i11);
                }
                iMax = iMax;
                i6 = 0;
            } else {
                i6 = 0;
                int i18 = (z3 ? this.asf : 0) - iArr[0];
                iMax += Math.max(0, i18);
                iArr[0] = Math.max(0, -i18);
                if (zCI) {
                    LayoutParams layoutParams7 = (LayoutParams) this.arT.getLayoutParams();
                    int measuredWidth2 = this.arT.getMeasuredWidth() + iMax;
                    int measuredHeight3 = this.arT.getMeasuredHeight() + paddingTop;
                    this.arT.layout(iMax, paddingTop, measuredWidth2, measuredHeight3);
                    i7 = measuredWidth2 + this.asg;
                    paddingTop = measuredHeight3 + layoutParams7.bottomMargin;
                } else {
                    i7 = iMax;
                }
                if (zCI2) {
                    LayoutParams layoutParams8 = (LayoutParams) this.arU.getLayoutParams();
                    int i19 = paddingTop + layoutParams8.topMargin;
                    int measuredWidth3 = this.arU.getMeasuredWidth() + iMax;
                    this.arU.layout(iMax, i19, measuredWidth3, this.arU.getMeasuredHeight() + i19);
                    i8 = measuredWidth3 + this.asg;
                    int i20 = layoutParams8.bottomMargin;
                } else {
                    i8 = iMax;
                }
                if (z3) {
                    iMax = Math.max(i7, i8);
                }
            }
        } else {
            paddingLeft = paddingLeft;
            i5 = iMin;
            i6 = 0;
        }
        b(this.asp, 3);
        int size = this.asp.size();
        int iA2 = iMax;
        for (int i21 = 0; i21 < size; i21++) {
            iA2 = a(this.asp.get(i21), iA2, iArr, i5);
        }
        int i22 = i5;
        b(this.asp, 5);
        int size2 = this.asp.size();
        for (int i23 = 0; i23 < size2; i23++) {
            iMin2 = b(this.asp.get(i23), iMin2, iArr, i22);
        }
        b(this.asp, 1);
        int iA3 = a(this.asp, iArr);
        int i24 = (paddingLeft + (((width - paddingLeft) - paddingRight) / 2)) - (iA3 / 2);
        int i25 = iA3 + i24;
        if (i24 >= iA2) {
            iA2 = i25 > iMin2 ? i24 - (i25 - iMin2) : i24;
        }
        int size3 = this.asp.size();
        while (i6 < size3) {
            iA2 = a(this.asp.get(i6), iA2, iArr, i22);
            i6++;
        }
        this.asp.clear();
    }

    private int a(List<View> list, int[] iArr) {
        int i = iArr[0];
        int i2 = iArr[1];
        int size = list.size();
        int i3 = i2;
        int i4 = i;
        int i5 = 0;
        int measuredWidth = 0;
        while (i5 < size) {
            View view = list.get(i5);
            LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
            int i6 = layoutParams.leftMargin - i4;
            int i7 = layoutParams.rightMargin - i3;
            int iMax = Math.max(0, i6);
            int iMax2 = Math.max(0, i7);
            int iMax3 = Math.max(0, -i6);
            int iMax4 = Math.max(0, -i7);
            measuredWidth += iMax + view.getMeasuredWidth() + iMax2;
            i5++;
            i3 = iMax4;
            i4 = iMax3;
        }
        return measuredWidth;
    }

    private int a(View view, int i, int[] iArr, int i2) {
        LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
        int i3 = layoutParams.leftMargin - iArr[0];
        int iMax = i + Math.max(0, i3);
        iArr[0] = Math.max(0, -i3);
        int I = I(view, i2);
        int measuredWidth = view.getMeasuredWidth();
        view.layout(iMax, I, iMax + measuredWidth, view.getMeasuredHeight() + I);
        return iMax + measuredWidth + layoutParams.rightMargin;
    }

    private int b(View view, int i, int[] iArr, int i2) {
        LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
        int i3 = layoutParams.rightMargin - iArr[1];
        int iMax = i - Math.max(0, i3);
        iArr[1] = Math.max(0, -i3);
        int I = I(view, i2);
        int measuredWidth = view.getMeasuredWidth();
        view.layout(iMax - measuredWidth, I, iMax, view.getMeasuredHeight() + I);
        return iMax - (measuredWidth + layoutParams.leftMargin);
    }

    private int I(View view, int i) {
        LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
        int measuredHeight = view.getMeasuredHeight();
        int i2 = i > 0 ? (measuredHeight - i) / 2 : 0;
        int iET = eT(layoutParams.gravity);
        if (iET == 48) {
            return getPaddingTop() - i2;
        }
        if (iET == 80) {
            return (((getHeight() - getPaddingBottom()) - measuredHeight) - layoutParams.bottomMargin) - i2;
        }
        int paddingTop = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        int height = getHeight();
        int iMax = (((height - paddingTop) - paddingBottom) - measuredHeight) / 2;
        if (iMax < layoutParams.topMargin) {
            iMax = layoutParams.topMargin;
        } else {
            int i3 = (((height - paddingBottom) - measuredHeight) - iMax) - paddingTop;
            if (i3 < layoutParams.bottomMargin) {
                iMax = Math.max(0, iMax - (layoutParams.bottomMargin - i3));
            }
        }
        return paddingTop + iMax;
    }

    private int eT(int i) {
        int i2 = i & 112;
        return (i2 == 16 || i2 == 48 || i2 == 80) ? i2 : this.HE & 112;
    }

    private void b(List<View> list, int i) {
        boolean z = android.support.v4.view.t.al(this) == 1;
        int childCount = getChildCount();
        int absoluteGravity = android.support.v4.view.c.getAbsoluteGravity(i, android.support.v4.view.t.al(this));
        list.clear();
        if (!z) {
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = getChildAt(i2);
                LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
                if (layoutParams.asA == 0 && cI(childAt) && eU(layoutParams.gravity) == absoluteGravity) {
                    list.add(childAt);
                }
            }
            return;
        }
        for (int i3 = childCount - 1; i3 >= 0; i3--) {
            View childAt2 = getChildAt(i3);
            LayoutParams layoutParams2 = (LayoutParams) childAt2.getLayoutParams();
            if (layoutParams2.asA == 0 && cI(childAt2) && eU(layoutParams2.gravity) == absoluteGravity) {
                list.add(childAt2);
            }
        }
    }

    private int eU(int i) {
        int iAl = android.support.v4.view.t.al(this);
        int absoluteGravity = android.support.v4.view.c.getAbsoluteGravity(i, iAl) & 7;
        if (absoluteGravity == 1 || absoluteGravity == 3 || absoluteGravity == 5) {
            return absoluteGravity;
        }
        return iAl == 1 ? 5 : 3;
    }

    private boolean cI(View view) {
        return (view == null || view.getParent() != this || view.getVisibility() == 8) ? false : true;
    }

    private int cJ(View view) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        return android.support.v4.view.e.a(marginLayoutParams) + android.support.v4.view.e.b(marginLayoutParams);
    }

    private int cK(View view) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        return marginLayoutParams.topMargin + marginLayoutParams.bottomMargin;
    }

    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new LayoutParams(getContext(), attributeSet);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof LayoutParams) {
            return new LayoutParams((LayoutParams) layoutParams);
        }
        if (layoutParams instanceof ActionBar.LayoutParams) {
            return new LayoutParams((ActionBar.LayoutParams) layoutParams);
        }
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            return new LayoutParams((ViewGroup.MarginLayoutParams) layoutParams);
        }
        return new LayoutParams(layoutParams);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: qU, reason: merged with bridge method [inline-methods] */
    public LayoutParams generateDefaultLayoutParams() {
        return new LayoutParams(-2, -2);
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return super.checkLayoutParams(layoutParams) && (layoutParams instanceof LayoutParams);
    }

    public aa getWrapper() {
        if (this.asu == null) {
            this.asu = new bg(this, true);
        }
        return this.asu;
    }

    void qV() {
        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = getChildAt(childCount);
            if (((LayoutParams) childAt.getLayoutParams()).asA != 2 && childAt != this.acT) {
                removeViewAt(childCount);
                this.asq.add(childAt);
            }
        }
    }

    void qW() {
        for (int size = this.asq.size() - 1; size >= 0; size--) {
            addView(this.asq.get(size));
        }
        this.asq.clear();
    }

    private boolean cL(View view) {
        return view.getParent() == this || this.asq.contains(view);
    }

    public void setCollapsible(boolean z) {
        this.lI = z;
        requestLayout();
    }

    public void setMenuCallbacks(android.support.v7.view.menu.r.a aVar, android.support.v7.view.menu.j.a aVar2) {
        this.aew = aVar;
        this.aex = aVar2;
        ActionMenuView actionMenuView = this.acT;
        if (actionMenuView != null) {
            actionMenuView.setMenuCallbacks(aVar, aVar2);
        }
    }

    private void qX() {
        if (this.asj == null) {
            this.asj = new ar();
        }
    }

    ActionMenuPresenter getOuterActionMenuPresenter() {
        return this.asv;
    }

    Context getPopupContext() {
        return this.acS;
    }

    public static class LayoutParams extends ActionBar.LayoutParams {
        int asA;

        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.asA = 0;
        }

        public LayoutParams(int i, int i2) {
            super(i, i2);
            this.asA = 0;
            this.gravity = 8388627;
        }

        public LayoutParams(LayoutParams layoutParams) {
            super((ActionBar.LayoutParams) layoutParams);
            this.asA = 0;
            this.asA = layoutParams.asA;
        }

        public LayoutParams(ActionBar.LayoutParams layoutParams) {
            super(layoutParams);
            this.asA = 0;
        }

        public LayoutParams(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.asA = 0;
            c(marginLayoutParams);
        }

        public LayoutParams(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.asA = 0;
        }

        void c(ViewGroup.MarginLayoutParams marginLayoutParams) {
            this.leftMargin = marginLayoutParams.leftMargin;
            this.topMargin = marginLayoutParams.topMargin;
            this.rightMargin = marginLayoutParams.rightMargin;
            this.bottomMargin = marginLayoutParams.bottomMargin;
        }
    }

    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new Parcelable.ClassLoaderCreator<SavedState>() { // from class: android.support.v7.widget.Toolbar.SavedState.1
            @Override // android.os.Parcelable.ClassLoaderCreator
            /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new SavedState(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: N, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel, null);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: eV, reason: merged with bridge method [inline-methods] */
            public SavedState[] newArray(int i) {
                return new SavedState[i];
            }
        };
        int asB;
        boolean asC;

        public SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.asB = parcel.readInt();
            this.asC = parcel.readInt() != 0;
        }

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        @Override // android.support.v4.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.asB);
            parcel.writeInt(this.asC ? 1 : 0);
        }
    }

    private class a implements android.support.v7.view.menu.r {
        android.support.v7.view.menu.l asz;
        android.support.v7.view.menu.j kB;

        @Override // android.support.v7.view.menu.r
        public void a(android.support.v7.view.menu.j jVar, boolean z) {
        }

        @Override // android.support.v7.view.menu.r
        public void a(android.support.v7.view.menu.r.a aVar) {
        }

        @Override // android.support.v7.view.menu.r
        public boolean a(android.support.v7.view.menu.x xVar) {
            return false;
        }

        @Override // android.support.v7.view.menu.r
        public boolean bY() {
            return false;
        }

        @Override // android.support.v7.view.menu.r
        public int getId() {
            return 0;
        }

        @Override // android.support.v7.view.menu.r
        public void onRestoreInstanceState(Parcelable parcelable) {
        }

        @Override // android.support.v7.view.menu.r
        public Parcelable onSaveInstanceState() {
            return null;
        }

        a() {
        }

        @Override // android.support.v7.view.menu.r
        public void a(Context context, android.support.v7.view.menu.j jVar) {
            android.support.v7.view.menu.l lVar;
            android.support.v7.view.menu.j jVar2 = this.kB;
            if (jVar2 != null && (lVar = this.asz) != null) {
                jVar2.f(lVar);
            }
            this.kB = jVar;
        }

        @Override // android.support.v7.view.menu.r
        public void o(boolean z) {
            if (this.asz != null) {
                android.support.v7.view.menu.j jVar = this.kB;
                boolean z2 = false;
                if (jVar != null) {
                    int size = jVar.size();
                    for (int i = 0; i < size; i++) {
                        if (this.kB.getItem(i) == this.asz) {
                            z2 = true;
                            break;
                        }
                    }
                }
                if (z2) {
                    return;
                }
                b(this.kB, this.asz);
            }
        }

        @Override // android.support.v7.view.menu.r
        public boolean a(android.support.v7.view.menu.j jVar, android.support.v7.view.menu.l lVar) {
            Toolbar.this.qR();
            ViewParent parent = Toolbar.this.arZ.getParent();
            Toolbar toolbar = Toolbar.this;
            if (parent != toolbar) {
                if (parent instanceof ViewGroup) {
                    ((ViewGroup) parent).removeView(toolbar.arZ);
                }
                Toolbar toolbar2 = Toolbar.this;
                toolbar2.addView(toolbar2.arZ);
            }
            Toolbar.this.asa = lVar.getActionView();
            this.asz = lVar;
            ViewParent parent2 = Toolbar.this.asa.getParent();
            Toolbar toolbar3 = Toolbar.this;
            if (parent2 != toolbar3) {
                if (parent2 instanceof ViewGroup) {
                    ((ViewGroup) parent2).removeView(toolbar3.asa);
                }
                LayoutParams layoutParamsGenerateDefaultLayoutParams = Toolbar.this.generateDefaultLayoutParams();
                layoutParamsGenerateDefaultLayoutParams.gravity = 8388611 | (Toolbar.this.asd & 112);
                layoutParamsGenerateDefaultLayoutParams.asA = 2;
                Toolbar.this.asa.setLayoutParams(layoutParamsGenerateDefaultLayoutParams);
                Toolbar toolbar4 = Toolbar.this;
                toolbar4.addView(toolbar4.asa);
            }
            Toolbar.this.qV();
            Toolbar.this.requestLayout();
            lVar.ax(true);
            if (Toolbar.this.asa instanceof android.support.v7.view.c) {
                ((android.support.v7.view.c) Toolbar.this.asa).onActionViewExpanded();
            }
            return true;
        }

        @Override // android.support.v7.view.menu.r
        public boolean b(android.support.v7.view.menu.j jVar, android.support.v7.view.menu.l lVar) {
            if (Toolbar.this.asa instanceof android.support.v7.view.c) {
                ((android.support.v7.view.c) Toolbar.this.asa).onActionViewCollapsed();
            }
            Toolbar toolbar = Toolbar.this;
            toolbar.removeView(toolbar.asa);
            Toolbar toolbar2 = Toolbar.this;
            toolbar2.removeView(toolbar2.arZ);
            Toolbar toolbar3 = Toolbar.this;
            toolbar3.asa = null;
            toolbar3.qW();
            this.asz = null;
            Toolbar.this.requestLayout();
            lVar.ax(false);
            return true;
        }
    }
}
