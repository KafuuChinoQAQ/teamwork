package com.b.a.a;

import java.io.File;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class c {
    public static b p(File file) {
        Map<String, String> mapQ = q(file);
        if (mapQ == null) {
            return null;
        }
        String str = mapQ.get("channel");
        mapQ.remove("channel");
        return new b(str, mapQ);
    }

    public static Map<String, String> q(File file) {
        try {
            String strR = r(file);
            if (strR == null) {
                return null;
            }
            JSONObject jSONObject = new JSONObject(strR);
            Iterator<String> itKeys = jSONObject.keys();
            HashMap map = new HashMap();
            while (itKeys.hasNext()) {
                String string = itKeys.next().toString();
                map.put(string, jSONObject.getString(string));
            }
            return map;
        } catch (JSONException e) {
            e.printStackTrace();
            return null;
        }
    }

    public static String r(File file) {
        return e.b(file, 1903654775);
    }
}
