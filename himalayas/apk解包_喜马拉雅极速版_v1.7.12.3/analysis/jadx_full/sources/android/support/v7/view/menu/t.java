package android.support.v7.view.menu;

import android.content.Context;
import android.os.Build;
import android.view.Menu;
import android.view.MenuItem;
import android.view.SubMenu;

/* JADX INFO: loaded from: classes.dex */
public final class t {
    public static Menu a(Context context, android.support.v4.b.a.a aVar) {
        return new u(context, aVar);
    }

    public static MenuItem a(Context context, android.support.v4.b.a.b bVar) {
        if (Build.VERSION.SDK_INT >= 16) {
            return new n(context, bVar);
        }
        return new m(context, bVar);
    }

    public static SubMenu a(Context context, android.support.v4.b.a.c cVar) {
        return new y(context, cVar);
    }
}
