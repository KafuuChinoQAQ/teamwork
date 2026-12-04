package com.sina.util.dnscache.d;

import com.sina.util.dnscache.c.g;
import com.sina.util.dnscache.d.a.e;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

/* JADX INFO: loaded from: classes.dex */
public class c {
    public static float aXA = 30.0f;
    public static float aXB = 60.0f;
    public static float aXC = 10.0f;
    public static float aXD = 10.0f;
    public static float aXE = 10.0f;
    private static volatile c aXz;
    public ArrayList<com.sina.util.dnscache.d.a> aXy = new ArrayList<>();

    public static c AD() {
        if (aXz == null) {
            synchronized (c.class) {
                if (aXz == null) {
                    aXz = new c();
                }
            }
        }
        return aXz;
    }

    public c() {
        this.aXy.add(new com.sina.util.dnscache.d.a.c());
        this.aXy.add(new com.sina.util.dnscache.d.a.b());
        this.aXy.add(new com.sina.util.dnscache.d.a.d());
        this.aXy.add(new com.sina.util.dnscache.d.a.a());
        this.aXy.add(new e());
    }

    public synchronized void g(ArrayList<g> arrayList) {
        if (arrayList != null) {
            if (arrayList.size() != 0) {
                for (int i = 0; i < arrayList.size(); i++) {
                    g gVar = arrayList.get(i);
                    if (gVar != null) {
                        gVar.aXd = 0.0f;
                    } else {
                        arrayList.remove(i);
                    }
                }
                if (arrayList.size() == 1) {
                    return;
                }
                for (int i2 = 0; i2 < this.aXy.size(); i2++) {
                    com.sina.util.dnscache.d.a aVar = this.aXy.get(i2);
                    if (aVar.isActivated()) {
                        aVar.g(arrayList);
                    }
                }
                h(arrayList);
            }
        }
    }

    public void h(ArrayList<g> arrayList) {
        Collections.sort(arrayList, new a());
    }

    class a implements Comparator<g> {
        a() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(g gVar, g gVar2) {
            return (int) (gVar2.aXd - gVar.aXd);
        }
    }
}
