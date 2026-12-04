package android.support.design.internal;

import android.content.Context;
import android.support.v7.view.menu.j;
import android.support.v7.view.menu.l;
import android.view.SubMenu;

/* JADX INFO: loaded from: classes.dex */
public class c extends j {
    public c(Context context) {
        super(context);
    }

    @Override // android.support.v7.view.menu.j, android.view.Menu
    public SubMenu addSubMenu(int i, int i2, int i3, CharSequence charSequence) {
        l lVar = (l) a(i, i2, i3, charSequence);
        f fVar = new f(getContext(), this, lVar);
        lVar.b(fVar);
        return fVar;
    }
}
