package com.alipay.b.a.a.e.a;

/* JADX INFO: loaded from: classes.dex */
public class c extends a {
    public String h;
    public String i;
    public String j;
    public String k;
    public String l;
    public String m;
    public String n;
    public String o;
    public String p = "";

    public int a() {
        if (this.f1119a) {
            return com.alipay.b.a.a.a.a.a(this.h) ? 2 : 1;
        }
        return "APPKEY_ERROR".equals(this.f1120b) ? 3 : 2;
    }

    public boolean b() {
        return "1".equals(this.j);
    }

    public String c() {
        String str = this.k;
        return str == null ? com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT : str;
    }
}
