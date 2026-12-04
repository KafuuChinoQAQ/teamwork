package com.sina.util.dnscache;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class d {
    public String aVD;
    public String aVE;
    public String aVF;
    public String url;

    public static d e(String str, String str2, String str3) {
        return new d(str, g.f(str2, str3, str), str3);
    }

    public static d e(String str, String str2, String str3, String str4) {
        return new d(str, g.f(str2, str3, str), str3, str4);
    }

    public static List<d> a(List<String> list, String str, String str2, String str3) {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < list.size(); i++) {
            arrayList.add(e(list.get(i), str, str2, str3));
        }
        return arrayList;
    }

    public d(String str, String str2, String str3) {
        this.url = null;
        this.aVD = "";
        this.aVE = "";
        this.aVF = null;
        this.url = str2;
        this.aVD = str3;
        this.aVF = str;
        if (g.cn(str)) {
            this.aVE = str3;
        } else {
            this.aVE = str;
        }
    }

    public d(String str, String str2, String str3, String str4) {
        this.url = null;
        this.aVD = "";
        this.aVE = "";
        this.aVF = null;
        this.url = str2;
        this.aVD = str3;
        this.aVF = str;
        this.aVE = str4;
    }
}
