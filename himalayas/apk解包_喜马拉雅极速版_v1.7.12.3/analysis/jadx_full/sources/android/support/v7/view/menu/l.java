package android.support.v7.view.menu;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.Log;
import android.view.ActionProvider;
import android.view.ContextMenu;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import android.view.ViewDebug;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.coloros.mcssdk.mode.Message;

/* JADX INFO: loaded from: classes.dex */
public final class l implements android.support.v4.b.a.b {
    private static String act;
    private static String acu;
    private static String acv;
    private static String acw;
    private Intent Ji;
    private final int aak;
    private final int aal;
    private CharSequence aam;
    private char aan;
    private char aap;
    private Drawable aar;
    private MenuItem.OnMenuItemClickListener aat;
    private CharSequence aau;
    private CharSequence aav;
    private x ack;
    private Runnable acl;
    private int acn;
    private View aco;
    private android.support.v4.view.b acp;
    private MenuItem.OnActionExpandListener acq;
    private ContextMenu.ContextMenuInfo acs;
    j kB;
    private final int kF;
    private final int mGroup;
    private CharSequence mTitle;
    private int aao = Message.MESSAGE_BASE;
    private int aaq = Message.MESSAGE_BASE;
    private int aas = 0;
    private ColorStateList kS = null;
    private PorterDuff.Mode aaw = null;
    private boolean aax = false;
    private boolean aay = false;
    private boolean acm = false;
    private int mFlags = 16;
    private boolean acr = false;

    l(j jVar, int i, int i2, int i3, int i4, CharSequence charSequence, int i5) {
        this.acn = 0;
        this.kB = jVar;
        this.kF = i2;
        this.mGroup = i;
        this.aak = i3;
        this.aal = i4;
        this.mTitle = charSequence;
        this.acn = i5;
    }

    public boolean lD() {
        MenuItem.OnMenuItemClickListener onMenuItemClickListener = this.aat;
        if (onMenuItemClickListener != null && onMenuItemClickListener.onMenuItemClick(this)) {
            return true;
        }
        j jVar = this.kB;
        if (jVar.d(jVar, this)) {
            return true;
        }
        Runnable runnable = this.acl;
        if (runnable != null) {
            runnable.run();
            return true;
        }
        if (this.Ji != null) {
            try {
                this.kB.getContext().startActivity(this.Ji);
                return true;
            } catch (ActivityNotFoundException e) {
                Log.e("MenuItemImpl", "Can't find activity to handle intent; ignoring", e);
            }
        }
        android.support.v4.view.b bVar = this.acp;
        return bVar != null && bVar.onPerformDefaultAction();
    }

    @Override // android.view.MenuItem
    public boolean isEnabled() {
        return (this.mFlags & 16) != 0;
    }

    @Override // android.view.MenuItem
    public MenuItem setEnabled(boolean z) {
        if (z) {
            this.mFlags |= 16;
        } else {
            this.mFlags &= -17;
        }
        this.kB.q(false);
        return this;
    }

    @Override // android.view.MenuItem
    public int getGroupId() {
        return this.mGroup;
    }

    @Override // android.view.MenuItem
    @ViewDebug.CapturedViewProperty
    public int getItemId() {
        return this.kF;
    }

    @Override // android.view.MenuItem
    public int getOrder() {
        return this.aak;
    }

    public int getOrdering() {
        return this.aal;
    }

    @Override // android.view.MenuItem
    public Intent getIntent() {
        return this.Ji;
    }

    @Override // android.view.MenuItem
    public MenuItem setIntent(Intent intent) {
        this.Ji = intent;
        return this;
    }

    @Override // android.view.MenuItem
    public char getAlphabeticShortcut() {
        return this.aap;
    }

    @Override // android.view.MenuItem
    public MenuItem setAlphabeticShortcut(char c) {
        if (this.aap == c) {
            return this;
        }
        this.aap = Character.toLowerCase(c);
        this.kB.q(false);
        return this;
    }

    @Override // android.support.v4.b.a.b, android.view.MenuItem
    public MenuItem setAlphabeticShortcut(char c, int i) {
        if (this.aap == c && this.aaq == i) {
            return this;
        }
        this.aap = Character.toLowerCase(c);
        this.aaq = KeyEvent.normalizeMetaState(i);
        this.kB.q(false);
        return this;
    }

    @Override // android.support.v4.b.a.b, android.view.MenuItem
    public int getAlphabeticModifiers() {
        return this.aaq;
    }

    @Override // android.view.MenuItem
    public char getNumericShortcut() {
        return this.aan;
    }

    @Override // android.support.v4.b.a.b, android.view.MenuItem
    public int getNumericModifiers() {
        return this.aao;
    }

    @Override // android.view.MenuItem
    public MenuItem setNumericShortcut(char c) {
        if (this.aan == c) {
            return this;
        }
        this.aan = c;
        this.kB.q(false);
        return this;
    }

    @Override // android.support.v4.b.a.b, android.view.MenuItem
    public MenuItem setNumericShortcut(char c, int i) {
        if (this.aan == c && this.aao == i) {
            return this;
        }
        this.aan = c;
        this.aao = KeyEvent.normalizeMetaState(i);
        this.kB.q(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setShortcut(char c, char c2) {
        this.aan = c;
        this.aap = Character.toLowerCase(c2);
        this.kB.q(false);
        return this;
    }

    @Override // android.support.v4.b.a.b, android.view.MenuItem
    public MenuItem setShortcut(char c, char c2, int i, int i2) {
        this.aan = c;
        this.aao = KeyEvent.normalizeMetaState(i);
        this.aap = Character.toLowerCase(c2);
        this.aaq = KeyEvent.normalizeMetaState(i2);
        this.kB.q(false);
        return this;
    }

    char lE() {
        return this.kB.lo() ? this.aap : this.aan;
    }

    String lF() {
        char cLE = lE();
        if (cLE == 0) {
            return "";
        }
        StringBuilder sb = new StringBuilder(act);
        if (cLE == '\b') {
            sb.append(acv);
        } else if (cLE == '\n') {
            sb.append(acu);
        } else if (cLE == ' ') {
            sb.append(acw);
        } else {
            sb.append(cLE);
        }
        return sb.toString();
    }

    boolean lG() {
        return this.kB.lp() && lE() != 0;
    }

    @Override // android.view.MenuItem
    public SubMenu getSubMenu() {
        return this.ack;
    }

    @Override // android.view.MenuItem
    public boolean hasSubMenu() {
        return this.ack != null;
    }

    public void b(x xVar) {
        this.ack = xVar;
        xVar.setHeaderTitle(getTitle());
    }

    @Override // android.view.MenuItem
    @ViewDebug.CapturedViewProperty
    public CharSequence getTitle() {
        return this.mTitle;
    }

    CharSequence a(s.a aVar) {
        if (aVar != null && aVar.bV()) {
            return getTitleCondensed();
        }
        return getTitle();
    }

    @Override // android.view.MenuItem
    public MenuItem setTitle(CharSequence charSequence) {
        this.mTitle = charSequence;
        this.kB.q(false);
        x xVar = this.ack;
        if (xVar != null) {
            xVar.setHeaderTitle(charSequence);
        }
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTitle(int i) {
        return setTitle(this.kB.getContext().getString(i));
    }

    @Override // android.view.MenuItem
    public CharSequence getTitleCondensed() {
        CharSequence charSequence = this.aam;
        if (charSequence == null) {
            charSequence = this.mTitle;
        }
        return (Build.VERSION.SDK_INT >= 18 || charSequence == null || (charSequence instanceof String)) ? charSequence : charSequence.toString();
    }

    @Override // android.view.MenuItem
    public MenuItem setTitleCondensed(CharSequence charSequence) {
        this.aam = charSequence;
        if (charSequence == null) {
            CharSequence charSequence2 = this.mTitle;
        }
        this.kB.q(false);
        return this;
    }

    @Override // android.view.MenuItem
    public Drawable getIcon() {
        Drawable drawable = this.aar;
        if (drawable != null) {
            return q(drawable);
        }
        if (this.aas == 0) {
            return null;
        }
        Drawable drawableK = android.support.v7.c.a.b.k(this.kB.getContext(), this.aas);
        this.aas = 0;
        this.aar = drawableK;
        return q(drawableK);
    }

    @Override // android.view.MenuItem
    public MenuItem setIcon(Drawable drawable) {
        this.aas = 0;
        this.aar = drawable;
        this.acm = true;
        this.kB.q(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIcon(int i) {
        this.aar = null;
        this.aas = i;
        this.acm = true;
        this.kB.q(false);
        return this;
    }

    @Override // android.support.v4.b.a.b, android.view.MenuItem
    public MenuItem setIconTintList(ColorStateList colorStateList) {
        this.kS = colorStateList;
        this.aax = true;
        this.acm = true;
        this.kB.q(false);
        return this;
    }

    @Override // android.support.v4.b.a.b, android.view.MenuItem
    public ColorStateList getIconTintList() {
        return this.kS;
    }

    @Override // android.support.v4.b.a.b, android.view.MenuItem
    public MenuItem setIconTintMode(PorterDuff.Mode mode) {
        this.aaw = mode;
        this.aay = true;
        this.acm = true;
        this.kB.q(false);
        return this;
    }

    @Override // android.support.v4.b.a.b, android.view.MenuItem
    public PorterDuff.Mode getIconTintMode() {
        return this.aaw;
    }

    private Drawable q(Drawable drawable) {
        if (drawable != null && this.acm && (this.aax || this.aay)) {
            drawable = android.support.v4.a.a.a.k(drawable).mutate();
            if (this.aax) {
                android.support.v4.a.a.a.a(drawable, this.kS);
            }
            if (this.aay) {
                android.support.v4.a.a.a.a(drawable, this.aaw);
            }
            this.acm = false;
        }
        return drawable;
    }

    @Override // android.view.MenuItem
    public boolean isCheckable() {
        return (this.mFlags & 1) == 1;
    }

    @Override // android.view.MenuItem
    public MenuItem setCheckable(boolean z) {
        int i = this.mFlags;
        this.mFlags = (z ? 1 : 0) | (i & (-2));
        if (i != this.mFlags) {
            this.kB.q(false);
        }
        return this;
    }

    public void at(boolean z) {
        this.mFlags = (z ? 4 : 0) | (this.mFlags & (-5));
    }

    public boolean lH() {
        return (this.mFlags & 4) != 0;
    }

    @Override // android.view.MenuItem
    public boolean isChecked() {
        return (this.mFlags & 2) == 2;
    }

    @Override // android.view.MenuItem
    public MenuItem setChecked(boolean z) {
        if ((this.mFlags & 4) != 0) {
            this.kB.g(this);
        } else {
            au(z);
        }
        return this;
    }

    void au(boolean z) {
        int i = this.mFlags;
        this.mFlags = (z ? 2 : 0) | (i & (-3));
        if (i != this.mFlags) {
            this.kB.q(false);
        }
    }

    @Override // android.view.MenuItem
    public boolean isVisible() {
        android.support.v4.view.b bVar = this.acp;
        if (bVar == null || !bVar.overridesItemVisibility()) {
            return (this.mFlags & 8) == 0;
        }
        return (this.mFlags & 8) == 0 && this.acp.isVisible();
    }

    boolean av(boolean z) {
        int i = this.mFlags;
        this.mFlags = (z ? 0 : 8) | (i & (-9));
        return i != this.mFlags;
    }

    @Override // android.view.MenuItem
    public MenuItem setVisible(boolean z) {
        if (av(z)) {
            this.kB.c(this);
        }
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setOnMenuItemClickListener(MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
        this.aat = onMenuItemClickListener;
        return this;
    }

    public String toString() {
        CharSequence charSequence = this.mTitle;
        if (charSequence != null) {
            return charSequence.toString();
        }
        return null;
    }

    void a(ContextMenu.ContextMenuInfo contextMenuInfo) {
        this.acs = contextMenuInfo;
    }

    @Override // android.view.MenuItem
    public ContextMenu.ContextMenuInfo getMenuInfo() {
        return this.acs;
    }

    public void lI() {
        this.kB.d(this);
    }

    public boolean shouldShowIcon() {
        return this.kB.lB();
    }

    public boolean lJ() {
        return (this.mFlags & 32) == 32;
    }

    public boolean lK() {
        return (this.acn & 1) == 1;
    }

    public boolean lL() {
        return (this.acn & 2) == 2;
    }

    public void aw(boolean z) {
        if (z) {
            this.mFlags |= 32;
        } else {
            this.mFlags &= -33;
        }
    }

    public boolean lM() {
        return (this.acn & 4) == 4;
    }

    @Override // android.support.v4.b.a.b, android.view.MenuItem
    public void setShowAsAction(int i) {
        switch (i & 3) {
            case 0:
            case 1:
            case 2:
                this.acn = i;
                this.kB.d(this);
                return;
            default:
                throw new IllegalArgumentException("SHOW_AS_ACTION_ALWAYS, SHOW_AS_ACTION_IF_ROOM, and SHOW_AS_ACTION_NEVER are mutually exclusive.");
        }
    }

    @Override // android.support.v4.b.a.b, android.view.MenuItem
    /* JADX INFO: renamed from: bx, reason: merged with bridge method [inline-methods] */
    public android.support.v4.b.a.b setActionView(View view) {
        int i;
        this.aco = view;
        this.acp = null;
        if (view != null && view.getId() == -1 && (i = this.kF) > 0) {
            view.setId(i);
        }
        this.kB.d(this);
        return this;
    }

    @Override // android.support.v4.b.a.b, android.view.MenuItem
    /* JADX INFO: renamed from: db, reason: merged with bridge method [inline-methods] */
    public android.support.v4.b.a.b setActionView(int i) {
        Context context = this.kB.getContext();
        setActionView(LayoutInflater.from(context).inflate(i, (ViewGroup) new LinearLayout(context), false));
        return this;
    }

    @Override // android.support.v4.b.a.b, android.view.MenuItem
    public View getActionView() {
        View view = this.aco;
        if (view != null) {
            return view;
        }
        android.support.v4.view.b bVar = this.acp;
        if (bVar == null) {
            return null;
        }
        this.aco = bVar.onCreateActionView(this);
        return this.aco;
    }

    @Override // android.view.MenuItem
    public MenuItem setActionProvider(ActionProvider actionProvider) {
        throw new UnsupportedOperationException("This is not supported, use MenuItemCompat.setActionProvider()");
    }

    @Override // android.view.MenuItem
    public ActionProvider getActionProvider() {
        throw new UnsupportedOperationException("This is not supported, use MenuItemCompat.getActionProvider()");
    }

    @Override // android.support.v4.b.a.b
    public android.support.v4.view.b gI() {
        return this.acp;
    }

    @Override // android.support.v4.b.a.b
    public android.support.v4.b.a.b a(android.support.v4.view.b bVar) {
        android.support.v4.view.b bVar2 = this.acp;
        if (bVar2 != null) {
            bVar2.reset();
        }
        this.aco = null;
        this.acp = bVar;
        this.kB.q(true);
        android.support.v4.view.b bVar3 = this.acp;
        if (bVar3 != null) {
            bVar3.a(new android.support.v4.view.b.InterfaceC0026b() { // from class: android.support.v7.view.menu.l.1
                @Override // android.support.v4.view.b.InterfaceC0026b
                public void onActionProviderVisibilityChanged(boolean z) {
                    l.this.kB.c(l.this);
                }
            });
        }
        return this;
    }

    @Override // android.support.v4.b.a.b, android.view.MenuItem
    /* JADX INFO: renamed from: dc, reason: merged with bridge method [inline-methods] */
    public android.support.v4.b.a.b setShowAsActionFlags(int i) {
        setShowAsAction(i);
        return this;
    }

    @Override // android.support.v4.b.a.b, android.view.MenuItem
    public boolean expandActionView() {
        if (!lN()) {
            return false;
        }
        MenuItem.OnActionExpandListener onActionExpandListener = this.acq;
        if (onActionExpandListener == null || onActionExpandListener.onMenuItemActionExpand(this)) {
            return this.kB.e(this);
        }
        return false;
    }

    @Override // android.support.v4.b.a.b, android.view.MenuItem
    public boolean collapseActionView() {
        if ((this.acn & 8) == 0) {
            return false;
        }
        if (this.aco == null) {
            return true;
        }
        MenuItem.OnActionExpandListener onActionExpandListener = this.acq;
        if (onActionExpandListener == null || onActionExpandListener.onMenuItemActionCollapse(this)) {
            return this.kB.f(this);
        }
        return false;
    }

    public boolean lN() {
        android.support.v4.view.b bVar;
        if ((this.acn & 8) == 0) {
            return false;
        }
        if (this.aco == null && (bVar = this.acp) != null) {
            this.aco = bVar.onCreateActionView(this);
        }
        return this.aco != null;
    }

    public void ax(boolean z) {
        this.acr = z;
        this.kB.q(false);
    }

    @Override // android.support.v4.b.a.b, android.view.MenuItem
    public boolean isActionViewExpanded() {
        return this.acr;
    }

    @Override // android.view.MenuItem
    public MenuItem setOnActionExpandListener(MenuItem.OnActionExpandListener onActionExpandListener) {
        this.acq = onActionExpandListener;
        return this;
    }

    @Override // android.view.MenuItem
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public android.support.v4.b.a.b setContentDescription(CharSequence charSequence) {
        this.aau = charSequence;
        this.kB.q(false);
        return this;
    }

    @Override // android.support.v4.b.a.b, android.view.MenuItem
    public CharSequence getContentDescription() {
        return this.aau;
    }

    @Override // android.view.MenuItem
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public android.support.v4.b.a.b setTooltipText(CharSequence charSequence) {
        this.aav = charSequence;
        this.kB.q(false);
        return this;
    }

    @Override // android.support.v4.b.a.b, android.view.MenuItem
    public CharSequence getTooltipText() {
        return this.aav;
    }
}
