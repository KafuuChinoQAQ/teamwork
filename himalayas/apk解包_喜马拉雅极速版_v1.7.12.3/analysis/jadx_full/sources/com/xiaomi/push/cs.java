package com.xiaomi.push;

import com.xiaomi.mipush.sdk.Constants;
import java.net.InetSocketAddress;

/* JADX INFO: loaded from: classes.dex */
public final class cs {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f4565a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private String f222a;

    public cs(String str, int i) {
        this.f222a = str;
        this.f4565a = i;
    }

    public static cs a(String str, int i) {
        String strSubstring;
        int iLastIndexOf = str.lastIndexOf(Constants.COLON_SEPARATOR);
        if (iLastIndexOf != -1) {
            strSubstring = str.substring(0, iLastIndexOf);
            try {
                int i2 = Integer.parseInt(str.substring(iLastIndexOf + 1));
                if (i2 > 0) {
                    i = i2;
                }
            } catch (NumberFormatException unused) {
            }
        } else {
            strSubstring = str;
        }
        return new cs(strSubstring, i);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static InetSocketAddress m175a(String str, int i) {
        cs csVarA = a(str, i);
        return new InetSocketAddress(csVarA.m176a(), csVarA.a());
    }

    public int a() {
        return this.f4565a;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public String m176a() {
        return this.f222a;
    }

    public String toString() {
        if (this.f4565a <= 0) {
            return this.f222a;
        }
        return this.f222a + Constants.COLON_SEPARATOR + this.f4565a;
    }
}
