package com.bytedance.sdk.a.e;

import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<String, List<String>> f1304a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f1305b;

    public i(String str) {
        this.f1304a = new LinkedHashMap();
        this.f1305b = str;
    }

    public i() {
        this.f1304a = new LinkedHashMap();
        this.f1305b = null;
    }

    public void a(String str, int i) {
        List<String> linkedList = this.f1304a.get(str);
        if (linkedList == null) {
            linkedList = new LinkedList<>();
        }
        linkedList.add(String.valueOf(i));
        this.f1304a.put(str, linkedList);
    }

    public void a(String str, double d) {
        List<String> linkedList = this.f1304a.get(str);
        if (linkedList == null) {
            linkedList = new LinkedList<>();
        }
        linkedList.add(String.valueOf(d));
        this.f1304a.put(str, linkedList);
    }

    public void a(String str, String str2) {
        List<String> linkedList = this.f1304a.get(str);
        if (linkedList == null) {
            linkedList = new LinkedList<>();
        }
        linkedList.add(String.valueOf(str2));
        this.f1304a.put(str, linkedList);
    }

    public String a() {
        StringBuilder sb;
        String str;
        if (this.f1304a.isEmpty()) {
            return this.f1305b;
        }
        String strC = c(this.f1304a, "UTF-8");
        String str2 = this.f1305b;
        if (str2 == null || str2.length() == 0) {
            return strC;
        }
        if (this.f1305b.indexOf(63) >= 0) {
            sb = new StringBuilder();
            sb.append(this.f1305b);
            str = "&";
        } else {
            sb = new StringBuilder();
            sb.append(this.f1305b);
            str = "?";
        }
        sb.append(str);
        sb.append(strC);
        return sb.toString();
    }

    public String c(Map<String, List<String>> map, String str) {
        StringBuilder sb = new StringBuilder();
        for (Map.Entry<String, List<String>> entry : map.entrySet()) {
            String strB = b(entry.getKey(), str);
            List<String> value = entry.getValue();
            if (value != null && value.size() > 0) {
                Iterator<String> it = value.iterator();
                while (it.hasNext()) {
                    String next = it.next();
                    String strB2 = next != null ? b(next, str) : "";
                    if (sb.length() > 0) {
                        sb.append("&");
                    }
                    sb.append(strB);
                    if (!strB2.isEmpty()) {
                        sb.append("=");
                        sb.append(strB2);
                    }
                }
            }
        }
        return sb.toString();
    }

    private String b(String str, String str2) {
        if (str2 == null) {
            str2 = "ISO-8859-1";
        }
        try {
            return URLEncoder.encode(str, str2);
        } catch (UnsupportedEncodingException e) {
            throw new IllegalArgumentException(e);
        }
    }

    public String toString() {
        return a();
    }
}
