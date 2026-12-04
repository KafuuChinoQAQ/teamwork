package com.ximalaya.ting.android.host.hybrid.b;

import android.content.Context;
import android.text.TextUtils;
import com.ximalaya.ting.android.host.util.g;
import com.ximalaya.ting.android.hybridview.component.Component;
import java.util.ArrayList;
import java.util.List;
import java.util.TreeMap;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class a {
    private static final String TAG = "a";

    public static List<Component> ap(Context context, String str) {
        JSONArray jSONArray;
        int length;
        if (!TextUtils.isEmpty(str)) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                String strOptString = jSONObject.optString(com.ximalaya.ting.android.hybridview.e.a.a.cIe);
                String strOptString2 = jSONObject.optString("data");
                TreeMap treeMap = new TreeMap();
                treeMap.put("data", strOptString2);
                if (!g.b(treeMap, false).equals(strOptString) || (length = (jSONArray = new JSONArray(strOptString2.replace("\\", ""))).length()) <= 0) {
                    return null;
                }
                ArrayList arrayList = new ArrayList(length);
                for (int i = 0; i < length; i++) {
                    JSONObject jSONObject2 = jSONArray.getJSONObject(i);
                    String strOptString3 = jSONObject2.optString("patchPropName", null);
                    String strOptString4 = jSONObject2.optString("fileUrl", null);
                    String strOptString5 = jSONObject2.optString("fileMd5", null);
                    String strOptString6 = jSONObject2.optString("compVersion", null);
                    int i2 = jSONObject2.optBoolean("forceUpdate", false) ? 0 : 1;
                    String strOptString7 = jSONObject2.optString("degradeUrl", null);
                    if (!TextUtils.isEmpty(strOptString3) && !TextUtils.isEmpty(strOptString4) && !TextUtils.isEmpty(strOptString5) && !TextUtils.isEmpty(strOptString6)) {
                        arrayList.add(new Component(strOptString3, strOptString4, strOptString5, strOptString6, i2, strOptString7));
                    }
                }
                return arrayList;
            } catch (Exception e) {
                com.ximalaya.ting.android.xmutil.d.e(TAG, e.getMessage());
            }
        }
        return null;
    }
}
