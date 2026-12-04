package android.support.v7.app;

import android.content.Context;
import android.content.res.Configuration;
import android.support.v4.view.t;
import android.support.v7.view.menu.r;
import android.support.v7.widget.aa;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.Window;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
class n extends ActionBar {
    aa WO;
    Window.Callback WP;
    private boolean WQ;
    private boolean WR;
    private ArrayList<ActionBar.a> WS;
    private final Runnable WT;

    @Override // android.support.v7.app.ActionBar
    public void af(boolean z) {
    }

    @Override // android.support.v7.app.ActionBar
    public void ag(boolean z) {
    }

    @Override // android.support.v7.app.ActionBar
    public void setHomeButtonEnabled(boolean z) {
    }

    @Override // android.support.v7.app.ActionBar
    public void setElevation(float f) {
        t.f(this.WO.nj(), f);
    }

    @Override // android.support.v7.app.ActionBar
    public Context getThemedContext() {
        return this.WO.getContext();
    }

    @Override // android.support.v7.app.ActionBar
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
    }

    @Override // android.support.v7.app.ActionBar
    public void setWindowTitle(CharSequence charSequence) {
        this.WO.setWindowTitle(charSequence);
    }

    @Override // android.support.v7.app.ActionBar
    public int getDisplayOptions() {
        return this.WO.getDisplayOptions();
    }

    @Override // android.support.v7.app.ActionBar
    public boolean ja() {
        return this.WO.showOverflowMenu();
    }

    @Override // android.support.v7.app.ActionBar
    public boolean jb() {
        return this.WO.hideOverflowMenu();
    }

    @Override // android.support.v7.app.ActionBar
    public boolean jc() {
        this.WO.nj().removeCallbacks(this.WT);
        t.postOnAnimation(this.WO.nj(), this.WT);
        return true;
    }

    @Override // android.support.v7.app.ActionBar
    public boolean collapseActionView() {
        if (!this.WO.hasExpandedActionView()) {
            return false;
        }
        this.WO.collapseActionView();
        return true;
    }

    @Override // android.support.v7.app.ActionBar
    public boolean b(KeyEvent keyEvent) {
        if (keyEvent.getAction() == 1) {
            ja();
        }
        return true;
    }

    @Override // android.support.v7.app.ActionBar
    public boolean onKeyShortcut(int i, KeyEvent keyEvent) {
        Menu menu = getMenu();
        if (menu == null) {
            return false;
        }
        menu.setQwertyMode(KeyCharacterMap.load(keyEvent != null ? keyEvent.getDeviceId() : -1).getKeyboardType() != 1);
        return menu.performShortcut(i, keyEvent, 0);
    }

    @Override // android.support.v7.app.ActionBar
    void onDestroy() {
        this.WO.nj().removeCallbacks(this.WT);
    }

    @Override // android.support.v7.app.ActionBar
    public void ah(boolean z) {
        if (z == this.WR) {
            return;
        }
        this.WR = z;
        int size = this.WS.size();
        for (int i = 0; i < size; i++) {
            this.WS.get(i).onMenuVisibilityChanged(z);
        }
    }

    private Menu getMenu() {
        if (!this.WQ) {
            this.WO.setMenuCallbacks(new a(), new b());
            this.WQ = true;
        }
        return this.WO.getMenu();
    }

    private final class a implements r.a {
        private boolean VX;

        a() {
        }

        @Override // android.support.v7.view.menu.r.a
        public boolean d(android.support.v7.view.menu.j jVar) {
            if (n.this.WP == null) {
                return false;
            }
            n.this.WP.onMenuOpened(108, jVar);
            return true;
        }

        @Override // android.support.v7.view.menu.r.a
        public void a(android.support.v7.view.menu.j jVar, boolean z) {
            if (this.VX) {
                return;
            }
            this.VX = true;
            n.this.WO.dismissPopupMenus();
            if (n.this.WP != null) {
                n.this.WP.onPanelClosed(108, jVar);
            }
            this.VX = false;
        }
    }

    private final class b implements android.support.v7.view.menu.j.a {
        @Override // android.support.v7.view.menu.j.a
        public boolean a(android.support.v7.view.menu.j jVar, MenuItem menuItem) {
            return false;
        }

        b() {
        }

        @Override // android.support.v7.view.menu.j.a
        public void b(android.support.v7.view.menu.j jVar) {
            if (n.this.WP != null) {
                if (n.this.WO.isOverflowMenuShowing()) {
                    n.this.WP.onPanelClosed(108, jVar);
                } else if (n.this.WP.onPreparePanel(0, null, jVar)) {
                    n.this.WP.onMenuOpened(108, jVar);
                }
            }
        }
    }
}
