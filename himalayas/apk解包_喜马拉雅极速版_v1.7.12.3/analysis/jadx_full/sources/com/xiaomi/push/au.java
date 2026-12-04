package com.xiaomi.push;

import java.util.LinkedList;

/* JADX INFO: loaded from: classes.dex */
public class au {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private LinkedList<a> f4512a = new LinkedList<>();

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final au f4513a = new au();

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        public int f152a;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        public Object f153a;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        public String f154a;

        a(int i, Object obj) {
            this.f152a = i;
            this.f153a = obj;
        }
    }

    public static au a() {
        return a.f4513a;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    private void m107a() {
        if (this.f4512a.size() > 100) {
            this.f4512a.removeFirst();
        }
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public synchronized int m108a() {
        return this.f4512a.size();
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public synchronized LinkedList<a> m109a() {
        LinkedList<a> linkedList;
        linkedList = this.f4512a;
        this.f4512a = new LinkedList<>();
        return linkedList;
    }

    public synchronized void a(Object obj) {
        this.f4512a.add(new a(0, obj));
        m107a();
    }
}
