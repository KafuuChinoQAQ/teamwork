package android.support.v7.app;

import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Build;
import android.os.Bundle;
import android.support.v4.app.FragmentActivity;
import android.support.v4.app.ae;
import android.support.v4.app.u;
import android.support.v7.widget.bl;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;

/* JADX INFO: loaded from: classes.dex */
public class AppCompatActivity extends FragmentActivity implements ae.a, e {
    private Resources PF;
    private f Vc;
    private int Vd = 0;

    @Override // android.support.v7.app.e
    public void a(android.support.v7.view.b bVar) {
    }

    @Override // android.support.v7.app.e
    public android.support.v7.view.b b(android.support.v7.view.b.a aVar) {
        return null;
    }

    public void b(ae aeVar) {
    }

    @Override // android.support.v7.app.e
    public void b(android.support.v7.view.b bVar) {
    }

    @Deprecated
    public void jj() {
    }

    @Override // android.support.v4.app.FragmentActivity, android.support.v4.app.SupportActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        f fVarJk = jk();
        fVarJk.jl();
        fVarJk.onCreate(bundle);
        if (fVarJk.jm() && this.Vd != 0) {
            if (Build.VERSION.SDK_INT >= 23) {
                onApplyThemeResource(getTheme(), this.Vd, false);
            } else {
                setTheme(this.Vd);
            }
        }
        super.onCreate(bundle);
    }

    @Override // android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public void setTheme(int i) {
        super.setTheme(i);
        this.Vd = i;
    }

    @Override // android.app.Activity
    protected void onPostCreate(Bundle bundle) {
        super.onPostCreate(bundle);
        jk().onPostCreate(bundle);
    }

    public ActionBar jh() {
        return jk().jh();
    }

    @Override // android.app.Activity
    public MenuInflater getMenuInflater() {
        return jk().getMenuInflater();
    }

    @Override // android.app.Activity
    public void setContentView(int i) {
        jk().setContentView(i);
    }

    @Override // android.app.Activity
    public void setContentView(View view) {
        jk().setContentView(view);
    }

    @Override // android.app.Activity
    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        jk().setContentView(view, layoutParams);
    }

    @Override // android.app.Activity
    public void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        jk().addContentView(view, layoutParams);
    }

    @Override // android.support.v4.app.FragmentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        jk().onConfigurationChanged(configuration);
        if (this.PF != null) {
            this.PF.updateConfiguration(configuration, super.getResources().getDisplayMetrics());
        }
    }

    @Override // android.support.v4.app.FragmentActivity, android.app.Activity
    protected void onPostResume() {
        super.onPostResume();
        jk().onPostResume();
    }

    @Override // android.support.v4.app.FragmentActivity, android.app.Activity
    protected void onStart() {
        super.onStart();
        jk().onStart();
    }

    @Override // android.support.v4.app.FragmentActivity, android.app.Activity
    protected void onStop() {
        super.onStop();
        jk().onStop();
    }

    @Override // android.app.Activity
    public <T extends View> T findViewById(int i) {
        return (T) jk().findViewById(i);
    }

    @Override // android.support.v4.app.FragmentActivity, android.app.Activity, android.view.Window.Callback
    public final boolean onMenuItemSelected(int i, MenuItem menuItem) {
        if (super.onMenuItemSelected(i, menuItem)) {
            return true;
        }
        ActionBar actionBarJh = jh();
        if (menuItem.getItemId() != 16908332 || actionBarJh == null || (actionBarJh.getDisplayOptions() & 4) == 0) {
            return false;
        }
        return ji();
    }

    @Override // android.support.v4.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        jk().onDestroy();
    }

    @Override // android.app.Activity
    protected void onTitleChanged(CharSequence charSequence, int i) {
        super.onTitleChanged(charSequence, i);
        jk().setTitle(charSequence);
    }

    @Override // android.support.v4.app.FragmentActivity
    public void supportInvalidateOptionsMenu() {
        jk().invalidateOptionsMenu();
    }

    @Override // android.app.Activity
    public void invalidateOptionsMenu() {
        jk().invalidateOptionsMenu();
    }

    public void a(ae aeVar) {
        aeVar.k(this);
    }

    public boolean ji() {
        Intent intentGr = gr();
        if (intentGr == null) {
            return false;
        }
        if (g(intentGr)) {
            ae aeVarL = ae.L(this);
            a(aeVarL);
            b(aeVarL);
            aeVarL.startActivities();
            try {
                android.support.v4.app.a.e(this);
                return true;
            } catch (IllegalStateException unused) {
                finish();
                return true;
            }
        }
        h(intentGr);
        return true;
    }

    @Override // android.support.v4.app.ae.a
    public Intent gr() {
        return u.i(this);
    }

    public boolean g(Intent intent) {
        return u.b(this, intent);
    }

    public void h(Intent intent) {
        u.c(this, intent);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onContentChanged() {
        jj();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean onMenuOpened(int i, Menu menu) {
        return super.onMenuOpened(i, menu);
    }

    @Override // android.support.v4.app.FragmentActivity, android.app.Activity, android.view.Window.Callback
    public void onPanelClosed(int i, Menu menu) {
        super.onPanelClosed(i, menu);
    }

    @Override // android.support.v4.app.FragmentActivity, android.support.v4.app.SupportActivity, android.app.Activity
    protected void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        jk().onSaveInstanceState(bundle);
    }

    public f jk() {
        if (this.Vc == null) {
            this.Vc = f.a(this, this);
        }
        return this.Vc;
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        int keyCode = keyEvent.getKeyCode();
        ActionBar actionBarJh = jh();
        if (keyCode == 82 && actionBarJh != null && actionBarJh.b(keyEvent)) {
            return true;
        }
        return super.dispatchKeyEvent(keyEvent);
    }

    @Override // android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public Resources getResources() {
        if (this.PF == null && bl.re()) {
            this.PF = new bl(this, super.getResources());
        }
        Resources resources = this.PF;
        return resources == null ? super.getResources() : resources;
    }

    private boolean b(int i, KeyEvent keyEvent) {
        Window window;
        return (Build.VERSION.SDK_INT >= 26 || keyEvent.isCtrlPressed() || KeyEvent.metaStateHasNoModifiers(keyEvent.getMetaState()) || keyEvent.getRepeatCount() != 0 || KeyEvent.isModifierKey(keyEvent.getKeyCode()) || (window = getWindow()) == null || window.getDecorView() == null || !window.getDecorView().dispatchKeyShortcutEvent(keyEvent)) ? false : true;
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        if (b(i, keyEvent)) {
            return true;
        }
        return super.onKeyDown(i, keyEvent);
    }

    @Override // android.app.Activity
    public void openOptionsMenu() {
        ActionBar actionBarJh = jh();
        if (getWindow().hasFeature(0)) {
            if (actionBarJh == null || !actionBarJh.ja()) {
                super.openOptionsMenu();
            }
        }
    }

    @Override // android.app.Activity
    public void closeOptionsMenu() {
        ActionBar actionBarJh = jh();
        if (getWindow().hasFeature(0)) {
            if (actionBarJh == null || !actionBarJh.jb()) {
                super.closeOptionsMenu();
            }
        }
    }
}
