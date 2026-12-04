package android.support.v7.app;

import android.app.UiModeManager;
import android.content.Context;
import android.view.ActionMode;
import android.view.Window;

/* JADX INFO: loaded from: classes.dex */
class j extends i {
    private final UiModeManager VH;

    j(Context context, Window window, e eVar) {
        super(context, window, eVar);
        this.VH = (UiModeManager) context.getSystemService("uimode");
    }

    @Override // android.support.v7.app.i, android.support.v7.app.g
    Window.Callback a(Window.Callback callback) {
        return new a(callback);
    }

    @Override // android.support.v7.app.i
    int cL(int i) {
        if (i == 0 && this.VH.getNightMode() == 0) {
            return -1;
        }
        return super.cL(i);
    }

    class a extends i.a {
        @Override // android.support.v7.app.i.a, android.support.v7.view.i, android.view.Window.Callback
        public ActionMode onWindowStartingActionMode(ActionMode.Callback callback) {
            return null;
        }

        a(Window.Callback callback) {
            super(callback);
        }

        @Override // android.support.v7.view.i, android.view.Window.Callback
        public ActionMode onWindowStartingActionMode(ActionMode.Callback callback, int i) {
            if (j.this.js() && i == 0) {
                return a(callback);
            }
            return super.onWindowStartingActionMode(callback, i);
        }
    }
}
