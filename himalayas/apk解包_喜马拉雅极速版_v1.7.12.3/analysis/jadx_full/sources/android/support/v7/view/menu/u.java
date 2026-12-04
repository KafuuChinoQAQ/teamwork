package android.support.v7.view.menu;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.SubMenu;

/* JADX INFO: loaded from: classes.dex */
class u extends d<android.support.v4.b.a.a> implements Menu {
    u(Context context, android.support.v4.b.a.a aVar) {
        super(context, aVar);
    }

    @Override // android.view.Menu
    public MenuItem add(CharSequence charSequence) {
        return f(((android.support.v4.b.a.a) this.aaO).add(charSequence));
    }

    @Override // android.view.Menu
    public MenuItem add(int i) {
        return f(((android.support.v4.b.a.a) this.aaO).add(i));
    }

    @Override // android.view.Menu
    public MenuItem add(int i, int i2, int i3, CharSequence charSequence) {
        return f(((android.support.v4.b.a.a) this.aaO).add(i, i2, i3, charSequence));
    }

    @Override // android.view.Menu
    public MenuItem add(int i, int i2, int i3, int i4) {
        return f(((android.support.v4.b.a.a) this.aaO).add(i, i2, i3, i4));
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(CharSequence charSequence) {
        return a(((android.support.v4.b.a.a) this.aaO).addSubMenu(charSequence));
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(int i) {
        return a(((android.support.v4.b.a.a) this.aaO).addSubMenu(i));
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(int i, int i2, int i3, CharSequence charSequence) {
        return a(((android.support.v4.b.a.a) this.aaO).addSubMenu(i, i2, i3, charSequence));
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(int i, int i2, int i3, int i4) {
        return a(((android.support.v4.b.a.a) this.aaO).addSubMenu(i, i2, i3, i4));
    }

    @Override // android.view.Menu
    public int addIntentOptions(int i, int i2, int i3, ComponentName componentName, Intent[] intentArr, Intent intent, int i4, MenuItem[] menuItemArr) {
        MenuItem[] menuItemArr2 = menuItemArr != null ? new MenuItem[menuItemArr.length] : null;
        int iAddIntentOptions = ((android.support.v4.b.a.a) this.aaO).addIntentOptions(i, i2, i3, componentName, intentArr, intent, i4, menuItemArr2);
        if (menuItemArr2 != null) {
            int length = menuItemArr2.length;
            for (int i5 = 0; i5 < length; i5++) {
                menuItemArr[i5] = f(menuItemArr2[i5]);
            }
        }
        return iAddIntentOptions;
    }

    @Override // android.view.Menu
    public void removeItem(int i) {
        de(i);
        ((android.support.v4.b.a.a) this.aaO).removeItem(i);
    }

    @Override // android.view.Menu
    public void removeGroup(int i) {
        dd(i);
        ((android.support.v4.b.a.a) this.aaO).removeGroup(i);
    }

    @Override // android.view.Menu
    public void clear() {
        le();
        ((android.support.v4.b.a.a) this.aaO).clear();
    }

    @Override // android.view.Menu
    public void setGroupCheckable(int i, boolean z, boolean z2) {
        ((android.support.v4.b.a.a) this.aaO).setGroupCheckable(i, z, z2);
    }

    @Override // android.view.Menu
    public void setGroupVisible(int i, boolean z) {
        ((android.support.v4.b.a.a) this.aaO).setGroupVisible(i, z);
    }

    @Override // android.view.Menu
    public void setGroupEnabled(int i, boolean z) {
        ((android.support.v4.b.a.a) this.aaO).setGroupEnabled(i, z);
    }

    @Override // android.view.Menu
    public boolean hasVisibleItems() {
        return ((android.support.v4.b.a.a) this.aaO).hasVisibleItems();
    }

    @Override // android.view.Menu
    public MenuItem findItem(int i) {
        return f(((android.support.v4.b.a.a) this.aaO).findItem(i));
    }

    @Override // android.view.Menu
    public int size() {
        return ((android.support.v4.b.a.a) this.aaO).size();
    }

    @Override // android.view.Menu
    public MenuItem getItem(int i) {
        return f(((android.support.v4.b.a.a) this.aaO).getItem(i));
    }

    @Override // android.view.Menu
    public void close() {
        ((android.support.v4.b.a.a) this.aaO).close();
    }

    @Override // android.view.Menu
    public boolean performShortcut(int i, KeyEvent keyEvent, int i2) {
        return ((android.support.v4.b.a.a) this.aaO).performShortcut(i, keyEvent, i2);
    }

    @Override // android.view.Menu
    public boolean isShortcutKey(int i, KeyEvent keyEvent) {
        return ((android.support.v4.b.a.a) this.aaO).isShortcutKey(i, keyEvent);
    }

    @Override // android.view.Menu
    public boolean performIdentifierAction(int i, int i2) {
        return ((android.support.v4.b.a.a) this.aaO).performIdentifierAction(i, i2);
    }

    @Override // android.view.Menu
    public void setQwertyMode(boolean z) {
        ((android.support.v4.b.a.a) this.aaO).setQwertyMode(z);
    }
}
