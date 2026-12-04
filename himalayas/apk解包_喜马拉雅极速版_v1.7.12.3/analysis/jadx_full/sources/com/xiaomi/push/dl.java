package com.xiaomi.push;

/* JADX INFO: loaded from: classes.dex */
public class dl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static volatile dl f4592a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private dk f262a;

    public static dl a() {
        if (f4592a == null) {
            synchronized (dl.class) {
                if (f4592a == null) {
                    f4592a = new dl();
                }
            }
        }
        return f4592a;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public dk m195a() {
        return this.f262a;
    }

    public void a(dk dkVar) {
        this.f262a = dkVar;
    }
}
