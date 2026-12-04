package com.sdk.base.framework.b;

import java.io.File;
import java.io.Serializable;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes.dex */
public class l<T> implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f3014a = "com.sdk.base.framework.b.l";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Boolean f3015b = Boolean.valueOf(com.sdk.base.framework.d.f.f3030b);
    private String d;
    private TreeMap<String, Object> e;
    private ArrayList<File> f;
    private HashMap<String, Object> g;
    private com.sdk.base.framework.c.b<T> i;
    private com.sdk.base.framework.g.h.g j;
    private String c = k.f3012a.toString();
    private int h = 0;

    public static String b(TreeMap<String, Object> treeMap) throws Exception {
        StringBuilder sb;
        if (treeMap != null) {
            try {
                sb = new StringBuilder();
                for (Map.Entry<String, Object> entry : treeMap.entrySet()) {
                    String key = entry.getKey();
                    Object value = entry.getValue();
                    if (value != null && com.sdk.base.framework.b.a.c.b(key).booleanValue()) {
                        String strEncode = URLEncoder.encode(value.toString(), "UTF-8");
                        boolean z = com.sdk.base.framework.d.f.e;
                        sb.append(key);
                        sb.append("=");
                        sb.append(strEncode);
                        sb.append("&");
                    }
                }
                sb.deleteCharAt(sb.length() - 1);
            } catch (Exception e) {
                com.sdk.base.framework.b.a.c.b(f3014a, e.getMessage(), f3015b);
                throw new Exception("http请求参数出错");
            }
        } else {
            sb = null;
        }
        if (sb == null) {
            return null;
        }
        return sb.toString();
    }

    public final String a() {
        return this.c;
    }

    public final void a(int i) {
        this.h = i;
    }

    public final void a(com.sdk.base.framework.c.b<T> bVar) {
        this.i = bVar;
    }

    public final void a(com.sdk.base.framework.g.h.g gVar) {
        this.j = gVar;
    }

    public final void a(String str) {
        if (com.sdk.base.framework.b.a.c.b(str).booleanValue()) {
            this.c = str;
        }
    }

    public final void a(ArrayList<File> arrayList) {
        this.f = arrayList;
    }

    public final void a(HashMap<String, Object> map) {
        this.g = map;
    }

    public final void a(TreeMap<String, Object> treeMap) {
        this.e = treeMap;
    }

    public final com.sdk.base.framework.g.h.g b() {
        return this.j;
    }

    public final void b(String str) {
        this.d = str;
    }

    public final ArrayList<File> c() {
        return this.f;
    }

    public final boolean d() {
        ArrayList<File> arrayList = this.f;
        return (arrayList == null || arrayList.size() == 0) ? false : true;
    }

    public final String e() {
        return this.d;
    }

    public final TreeMap<String, Object> f() {
        return this.e;
    }

    public final int g() {
        return this.h;
    }

    public final com.sdk.base.framework.c.b<T> h() {
        return this.i;
    }

    public final HashMap<String, Object> i() {
        return this.g;
    }
}
