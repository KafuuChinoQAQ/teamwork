package android.support.v7.widget;

import android.view.Menu;
import android.view.Window;

/* JADX INFO: loaded from: classes.dex */
public interface z {
    void dn(int i);

    boolean hideOverflowMenu();

    boolean isOverflowMenuShowing();

    void jG();

    boolean mf();

    boolean mg();

    void setMenu(Menu menu, android.support.v7.view.menu.r.a aVar);

    void setMenuPrepared();

    void setWindowCallback(Window.Callback callback);

    void setWindowTitle(CharSequence charSequence);

    boolean showOverflowMenu();
}
