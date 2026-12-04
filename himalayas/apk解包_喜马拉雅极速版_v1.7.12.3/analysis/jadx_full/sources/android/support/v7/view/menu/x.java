package android.support.v7.view.menu;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.Menu;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import com.xiaomi.mipush.sdk.Constants;

/* JADX INFO: loaded from: classes.dex */
public class x extends j implements SubMenu {
    private j acP;
    private l acQ;

    public x(Context context, j jVar, l lVar) {
        super(context);
        this.acP = jVar;
        this.acQ = lVar;
    }

    @Override // android.support.v7.view.menu.j, android.view.Menu
    public void setQwertyMode(boolean z) {
        this.acP.setQwertyMode(z);
    }

    @Override // android.support.v7.view.menu.j
    public boolean lo() {
        return this.acP.lo();
    }

    @Override // android.support.v7.view.menu.j
    public boolean lp() {
        return this.acP.lp();
    }

    public Menu lS() {
        return this.acP;
    }

    @Override // android.view.SubMenu
    public MenuItem getItem() {
        return this.acQ;
    }

    @Override // android.support.v7.view.menu.j
    public void a(j.a aVar) {
        this.acP.a(aVar);
    }

    @Override // android.support.v7.view.menu.j
    public j lA() {
        return this.acP.lA();
    }

    @Override // android.support.v7.view.menu.j
    boolean d(j jVar, MenuItem menuItem) {
        return super.d(jVar, menuItem) || this.acP.d(jVar, menuItem);
    }

    @Override // android.view.SubMenu
    public SubMenu setIcon(Drawable drawable) {
        this.acQ.setIcon(drawable);
        return this;
    }

    @Override // android.view.SubMenu
    public SubMenu setIcon(int i) {
        this.acQ.setIcon(i);
        return this;
    }

    @Override // android.view.SubMenu
    public SubMenu setHeaderIcon(Drawable drawable) {
        return (SubMenu) super.p(drawable);
    }

    @Override // android.view.SubMenu
    public SubMenu setHeaderIcon(int i) {
        return (SubMenu) super.dm(i);
    }

    @Override // android.view.SubMenu
    public SubMenu setHeaderTitle(CharSequence charSequence) {
        return (SubMenu) super.q(charSequence);
    }

    @Override // android.view.SubMenu
    public SubMenu setHeaderTitle(int i) {
        return (SubMenu) super.dl(i);
    }

    @Override // android.view.SubMenu
    public SubMenu setHeaderView(View view) {
        return (SubMenu) super.by(view);
    }

    @Override // android.support.v7.view.menu.j
    public boolean e(l lVar) {
        return this.acP.e(lVar);
    }

    @Override // android.support.v7.view.menu.j
    public boolean f(l lVar) {
        return this.acP.f(lVar);
    }

    @Override // android.support.v7.view.menu.j
    public String ln() {
        l lVar = this.acQ;
        int itemId = lVar != null ? lVar.getItemId() : 0;
        if (itemId == 0) {
            return null;
        }
        return super.ln() + Constants.COLON_SEPARATOR + itemId;
    }
}
