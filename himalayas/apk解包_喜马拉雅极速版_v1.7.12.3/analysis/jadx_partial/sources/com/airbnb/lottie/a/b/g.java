package com.airbnb.lottie.a.b;

import android.graphics.Path;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class g {
    private final List<a<com.airbnb.lottie.c.b.l, Path>> awE;
    private final List<a<Integer, Integer>> awF;
    private final List<com.airbnb.lottie.c.b.g> awG;

    public g(List<com.airbnb.lottie.c.b.g> list) {
        this.awG = list;
        this.awE = new ArrayList(list.size());
        this.awF = new ArrayList(list.size());
        for (int i = 0; i < list.size(); i++) {
            this.awE.add(list.get(i).sU().sw());
            this.awF.add(list.get(i).sC().sw());
        }
    }

    public List<com.airbnb.lottie.c.b.g> sg() {
        return this.awG;
    }

    public List<a<com.airbnb.lottie.c.b.l, Path>> sh() {
        return this.awE;
    }

    public List<a<Integer, Integer>> si() {
        return this.awF;
    }
}
