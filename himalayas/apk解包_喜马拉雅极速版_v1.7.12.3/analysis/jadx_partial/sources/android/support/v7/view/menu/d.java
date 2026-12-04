package android.support.v7.view.menu;

import android.content.Context;
import android.view.MenuItem;
import android.view.SubMenu;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
abstract class d<T> extends e<T> {
    private Map<android.support.v4.b.a.b, MenuItem> aaM;
    private Map<android.support.v4.b.a.c, SubMenu> aaN;
    final Context mContext;

    d(Context context, T t) {
        super(t);
        this.mContext = context;
    }

    final MenuItem f(MenuItem menuItem) {
        if (!(menuItem instanceof android.support.v4.b.a.b)) {
            return menuItem;
        }
        android.support.v4.b.a.b bVar = (android.support.v4.b.a.b) menuItem;
        if (this.aaM == null) {
            this.aaM = new android.support.v4.f.a();
        }
        MenuItem menuItem2 = this.aaM.get(menuItem);
        if (menuItem2 != null) {
            return menuItem2;
        }
        MenuItem menuItemA = t.a(this.mContext, bVar);
        this.aaM.put(bVar, menuItemA);
        return menuItemA;
    }

    final SubMenu a(SubMenu subMenu) {
        if (!(subMenu instanceof android.support.v4.b.a.c)) {
            return subMenu;
        }
        android.support.v4.b.a.c cVar = (android.support.v4.b.a.c) subMenu;
        if (this.aaN == null) {
            this.aaN = new android.support.v4.f.a();
        }
        SubMenu subMenu2 = this.aaN.get(cVar);
        if (subMenu2 != null) {
            return subMenu2;
        }
        SubMenu subMenuA = t.a(this.mContext, cVar);
        this.aaN.put(cVar, subMenuA);
        return subMenuA;
    }

    final void le() {
        Map<android.support.v4.b.a.b, MenuItem> map = this.aaM;
        if (map != null) {
            map.clear();
        }
        Map<android.support.v4.b.a.c, SubMenu> map2 = this.aaN;
        if (map2 != null) {
            map2.clear();
        }
    }

    final void dd(int i) {
        Map<android.support.v4.b.a.b, MenuItem> map = this.aaM;
        if (map == null) {
            return;
        }
        Iterator<android.support.v4.b.a.b> it = map.keySet().iterator();
        while (it.hasNext()) {
            if (i == it.next().getGroupId()) {
                it.remove();
            }
        }
    }

    final void de(int i) {
        Map<android.support.v4.b.a.b, MenuItem> map = this.aaM;
        if (map == null) {
            return;
        }
        Iterator<android.support.v4.b.a.b> it = map.keySet().iterator();
        while (it.hasNext()) {
            if (i == it.next().getItemId()) {
                it.remove();
                return;
            }
        }
    }
}
