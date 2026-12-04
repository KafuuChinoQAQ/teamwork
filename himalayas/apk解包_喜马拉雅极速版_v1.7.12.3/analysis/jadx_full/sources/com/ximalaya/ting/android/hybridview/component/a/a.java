package com.ximalaya.ting.android.hybridview.component.a;

import android.text.TextUtils;
import com.google.gson.k;
import com.google.gson.n;
import com.google.gson.o;

/* JADX INFO: loaded from: classes2.dex */
public class a {
    public static int a(n nVar, String str, int i) {
        k kVarBU;
        if (nVar == null || (kVarBU = nVar.bU(str)) == null) {
            return i;
        }
        try {
            return kVarBU.getAsInt();
        } catch (Exception unused) {
            return i;
        }
    }

    public static String a(n nVar, String str, String str2) {
        k kVarBU;
        if (nVar == null || (kVarBU = nVar.bU(str)) == null) {
            return str2;
        }
        try {
            String strYW = kVarBU.yW();
            return TextUtils.isEmpty(strYW) ? str2 : strYW;
        } catch (Exception unused) {
            return str2;
        }
    }

    public static String b(n nVar, String str) {
        return a(nVar, str, "");
    }

    public static String c(n nVar, String str) throws o {
        if (nVar == null) {
            return "";
        }
        k kVarBU = nVar.bU(str);
        if (kVarBU == null) {
            throw new o(nVar + " don't have string field " + str);
        }
        try {
            String strYW = kVarBU.yW();
            if (strYW != null) {
                return strYW;
            }
            throw new o(nVar + " don't have string field " + str);
        } catch (Exception unused) {
            throw new o(nVar + " don't have string field " + str);
        }
    }
}
