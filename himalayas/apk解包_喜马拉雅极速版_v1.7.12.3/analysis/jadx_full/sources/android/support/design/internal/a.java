package android.support.design.internal;

import android.content.Context;
import android.support.v7.view.menu.j;
import android.support.v7.view.menu.l;
import android.view.MenuItem;
import android.view.SubMenu;

/* JADX INFO: loaded from: classes.dex */
public final class a extends j {
    public a(Context context) {
        super(context);
    }

    @Override // android.support.v7.view.menu.j, android.view.Menu
    public SubMenu addSubMenu(int i, int i2, int i3, CharSequence charSequence) {
        throw new UnsupportedOperationException("BottomNavigationView does not support submenus");
    }

    @Override // android.support.v7.view.menu.j
    protected MenuItem a(int i, int i2, int i3, CharSequence charSequence) {
        if (size() + 1 > 5) {
            throw new IllegalArgumentException("Maximum number of items supported by BottomNavigationView is 5. Limit can be checked with BottomNavigationView#getMaxItemCount()");
        }
        lr();
        MenuItem menuItemA = super.a(i, i2, i3, charSequence);
        if (menuItemA instanceof l) {
            ((l) menuItemA).at(true);
        }
        ls();
        return menuItemA;
    }
}
