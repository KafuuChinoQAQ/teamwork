package android.support.v7.view.menu;

import android.content.Context;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public interface r {

    public interface a {
        void a(j jVar, boolean z);

        boolean d(j jVar);
    }

    void a(Context context, j jVar);

    void a(j jVar, boolean z);

    void a(a aVar);

    boolean a(j jVar, l lVar);

    boolean a(x xVar);

    boolean b(j jVar, l lVar);

    boolean bY();

    int getId();

    void o(boolean z);

    void onRestoreInstanceState(Parcelable parcelable);

    Parcelable onSaveInstanceState();
}
