package com.ximalaya.a;

import android.view.View;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes.dex */
public class d {
    private static List<a> boZ = new CopyOnWriteArrayList();

    public interface a {
        void b(View view, int i, long j);
    }

    public static void a(View view, int i, long j) {
        Iterator<a> it = boZ.iterator();
        while (it.hasNext()) {
            it.next().b(view, i, j);
        }
    }
}
