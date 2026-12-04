package android.support.v7.app;

import android.content.Context;
import android.view.KeyboardShortcutGroup;
import android.view.Menu;
import android.view.Window;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
class h extends j {
    h(Context context, Window window, e eVar) {
        super(context, window, eVar);
    }

    @Override // android.support.v7.app.j, android.support.v7.app.i, android.support.v7.app.g
    Window.Callback a(Window.Callback callback) {
        return new a(callback);
    }

    class a extends j.a {
        a(Window.Callback callback) {
            super(callback);
        }

        @Override // android.support.v7.view.i, android.view.Window.Callback
        public void onProvideKeyboardShortcuts(List<KeyboardShortcutGroup> list, Menu menu, int i) {
            AppCompatDelegateImplV9.PanelFeatureState panelFeatureStateO = h.this.o(0, true);
            if (panelFeatureStateO != null && panelFeatureStateO.Wo != null) {
                super.onProvideKeyboardShortcuts(list, panelFeatureStateO.Wo, i);
            } else {
                super.onProvideKeyboardShortcuts(list, menu, i);
            }
        }
    }
}
