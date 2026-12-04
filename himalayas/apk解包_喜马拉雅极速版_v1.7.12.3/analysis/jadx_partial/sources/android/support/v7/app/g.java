package android.support.v7.app;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.support.v7.widget.be;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.View;
import android.view.Window;

/* JADX INFO: loaded from: classes.dex */
abstract class g extends f {
    private static boolean Vg;
    private static final boolean Vh;
    private static final int[] Vi;
    final Window TH;
    final Window.Callback Vj;
    final Window.Callback Vk;
    final e Vl;
    ActionBar Vm;
    boolean Vn;
    boolean Vo;
    boolean Vp;
    boolean Vq;
    boolean Vr;
    private boolean Vs;
    private boolean Vt;
    final Context mContext;
    private CharSequence mTitle;
    MenuInflater mr;

    abstract android.support.v7.view.b c(android.support.v7.view.b.a aVar);

    abstract boolean dispatchKeyEvent(KeyEvent keyEvent);

    @Override // android.support.v7.app.f
    public boolean jm() {
        return false;
    }

    abstract void jp();

    public boolean js() {
        return false;
    }

    abstract boolean onKeyShortcut(int i, KeyEvent keyEvent);

    abstract boolean onMenuOpened(int i, Menu menu);

    abstract void onPanelClosed(int i, Menu menu);

    @Override // android.support.v7.app.f
    public void onSaveInstanceState(Bundle bundle) {
    }

    abstract void p(CharSequence charSequence);

    static {
        Vh = Build.VERSION.SDK_INT < 21;
        if (Vh && !Vg) {
            final Thread.UncaughtExceptionHandler defaultUncaughtExceptionHandler = Thread.getDefaultUncaughtExceptionHandler();
            Thread.setDefaultUncaughtExceptionHandler(new Thread.UncaughtExceptionHandler() { // from class: android.support.v7.app.g.1
                @Override // java.lang.Thread.UncaughtExceptionHandler
                public void uncaughtException(Thread thread, Throwable th) {
                    if (c(th)) {
                        Resources.NotFoundException notFoundException = new Resources.NotFoundException(th.getMessage() + ". If the resource you are trying to use is a vector resource, you may be referencing it in an unsupported way. See AppCompatDelegate.setCompatVectorFromResourcesEnabled() for more info.");
                        notFoundException.initCause(th.getCause());
                        notFoundException.setStackTrace(th.getStackTrace());
                        defaultUncaughtExceptionHandler.uncaughtException(thread, notFoundException);
                        return;
                    }
                    defaultUncaughtExceptionHandler.uncaughtException(thread, th);
                }

                private boolean c(Throwable th) {
                    String message;
                    if (!(th instanceof Resources.NotFoundException) || (message = th.getMessage()) == null) {
                        return false;
                    }
                    return message.contains("drawable") || message.contains("Drawable");
                }
            });
            Vg = true;
        }
        Vi = new int[]{R.attr.windowBackground};
    }

    g(Context context, Window window, e eVar) {
        this.mContext = context;
        this.TH = window;
        this.Vl = eVar;
        this.Vj = this.TH.getCallback();
        Window.Callback callback = this.Vj;
        if (callback instanceof a) {
            throw new IllegalStateException("AppCompat has already installed itself into the Window");
        }
        this.Vk = a(callback);
        this.TH.setCallback(this.Vk);
        be beVarA = be.a(context, (AttributeSet) null, Vi);
        Drawable drawableES = beVarA.eS(0);
        if (drawableES != null) {
            this.TH.setBackgroundDrawable(drawableES);
        }
        beVarA.recycle();
    }

    Window.Callback a(Window.Callback callback) {
        return new a(callback);
    }

    @Override // android.support.v7.app.f
    public ActionBar jh() {
        jp();
        return this.Vm;
    }

    final ActionBar jq() {
        return this.Vm;
    }

    @Override // android.support.v7.app.f
    public MenuInflater getMenuInflater() {
        if (this.mr == null) {
            jp();
            ActionBar actionBar = this.Vm;
            this.mr = new android.support.v7.view.g(actionBar != null ? actionBar.getThemedContext() : this.mContext);
        }
        return this.mr;
    }

    final Context jr() {
        ActionBar actionBarJh = jh();
        Context themedContext = actionBarJh != null ? actionBarJh.getThemedContext() : null;
        return themedContext == null ? this.mContext : themedContext;
    }

    @Override // android.support.v7.app.f
    public void onStart() {
        this.Vs = true;
    }

    @Override // android.support.v7.app.f
    public void onStop() {
        this.Vs = false;
    }

    @Override // android.support.v7.app.f
    public void onDestroy() {
        this.Vt = true;
    }

    final boolean isDestroyed() {
        return this.Vt;
    }

    final Window.Callback jt() {
        return this.TH.getCallback();
    }

    @Override // android.support.v7.app.f
    public final void setTitle(CharSequence charSequence) {
        this.mTitle = charSequence;
        p(charSequence);
    }

    final CharSequence getTitle() {
        Window.Callback callback = this.Vj;
        if (callback instanceof Activity) {
            return ((Activity) callback).getTitle();
        }
        return this.mTitle;
    }

    class a extends android.support.v7.view.i {
        @Override // android.support.v7.view.i, android.view.Window.Callback
        public void onContentChanged() {
        }

        a(Window.Callback callback) {
            super(callback);
        }

        @Override // android.support.v7.view.i, android.view.Window.Callback
        public boolean dispatchKeyEvent(KeyEvent keyEvent) {
            return g.this.dispatchKeyEvent(keyEvent) || super.dispatchKeyEvent(keyEvent);
        }

        @Override // android.support.v7.view.i, android.view.Window.Callback
        public boolean dispatchKeyShortcutEvent(KeyEvent keyEvent) {
            return super.dispatchKeyShortcutEvent(keyEvent) || g.this.onKeyShortcut(keyEvent.getKeyCode(), keyEvent);
        }

        @Override // android.support.v7.view.i, android.view.Window.Callback
        public boolean onCreatePanelMenu(int i, Menu menu) {
            if (i != 0 || (menu instanceof android.support.v7.view.menu.j)) {
                return super.onCreatePanelMenu(i, menu);
            }
            return false;
        }

        @Override // android.support.v7.view.i, android.view.Window.Callback
        public boolean onPreparePanel(int i, View view, Menu menu) {
            android.support.v7.view.menu.j jVar = menu instanceof android.support.v7.view.menu.j ? (android.support.v7.view.menu.j) menu : null;
            if (i == 0 && jVar == null) {
                return false;
            }
            if (jVar != null) {
                jVar.as(true);
            }
            boolean zOnPreparePanel = super.onPreparePanel(i, view, menu);
            if (jVar != null) {
                jVar.as(false);
            }
            return zOnPreparePanel;
        }

        @Override // android.support.v7.view.i, android.view.Window.Callback
        public boolean onMenuOpened(int i, Menu menu) {
            super.onMenuOpened(i, menu);
            g.this.onMenuOpened(i, menu);
            return true;
        }

        @Override // android.support.v7.view.i, android.view.Window.Callback
        public void onPanelClosed(int i, Menu menu) {
            super.onPanelClosed(i, menu);
            g.this.onPanelClosed(i, menu);
        }
    }
}
