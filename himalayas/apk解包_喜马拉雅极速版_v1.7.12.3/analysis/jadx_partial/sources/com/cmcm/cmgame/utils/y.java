package com.cmcm.cmgame.utils;

import com.google.gson.Gson;
import java.lang.reflect.Type;

/* JADX INFO: loaded from: classes.dex */
public class y {
    private static synchronized Object a(Type type, String str) {
        if (str != null) {
            try {
                if (!"".equals(str.trim())) {
                    return new Gson().fromJson(str, type);
                }
            } catch (Exception unused) {
                return null;
            }
        }
        return null;
    }

    public static synchronized Object a(com.google.gson.c.a<?> aVar, String str) {
        return a(aVar.getType(), str);
    }

    public static synchronized String a(Object obj) {
        if (obj != null) {
            try {
                return new Gson().toJson(obj);
            } catch (Exception unused) {
            }
        }
        return "";
    }
}
