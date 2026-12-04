package com.ximalaya.ting.android.hybridview.e.a;

import android.text.TextUtils;
import android.util.Pair;
import com.xiaomi.mipush.sdk.Constants;
import com.ximalaya.ting.android.hybridview.l;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class b {
    private android.support.v4.f.a<l, Map<String, Pair<String, String>>> cIh;
    private Map<l, List<String>> cIi;

    private static class a {
        private static b cIj = new b();
    }

    public static b akm() {
        return a.cIj;
    }

    private b() {
        this.cIi = new HashMap();
        this.cIh = new android.support.v4.f.a<>();
    }

    public void a(l lVar, String str, String str2, String str3) {
        if (lVar == null || TextUtils.isEmpty(str)) {
            return;
        }
        Map<String, Pair<String, String>> map = this.cIh.get(lVar);
        if (map == null) {
            map = new HashMap<>();
        }
        map.put(str, Pair.create(str2, str3));
        this.cIh.put(lVar, map);
        d(lVar, "CONFIG_SUCCESS");
    }

    private void d(l lVar, String str) {
        List<String> arrayList = this.cIi.get(lVar);
        if (arrayList == null) {
            arrayList = new ArrayList<>();
            this.cIi.put(lVar, arrayList);
        }
        arrayList.add(str + " at " + System.currentTimeMillis());
    }

    public void a(l lVar, boolean z) {
        Map<String, Pair<String, String>> map;
        if (this.cIh.containsKey(lVar) && (map = this.cIh.get(lVar)) != null) {
            map.clear();
        }
        d(lVar, z ? "CONFIG_AGAIN" : "CONFIG_RESET");
    }

    public void h(l lVar) {
        Map<String, Pair<String, String>> mapRemove;
        if (this.cIh.containsKey(lVar) && (mapRemove = this.cIh.remove(lVar)) != null) {
            mapRemove.clear();
        }
        this.cIi.remove(lVar);
    }

    public boolean b(l lVar, String str, String str2, String str3) {
        Map<String, Pair<String, String>> map;
        Pair<String, String> pair;
        if ("common".equals(str2)) {
            return true;
        }
        if (TextUtils.isEmpty(str) || (map = this.cIh.get(lVar)) == null || (pair = map.get(str)) == null || pair.second == null) {
            return false;
        }
        return ((String) pair.second).contains(str2 + "." + str3);
    }

    public String e(l lVar, String str) {
        Map<String, Pair<String, String>> map;
        Pair<String, String> pair;
        return (TextUtils.isEmpty(str) || (map = this.cIh.get(lVar)) == null || (pair = map.get(str)) == null || pair.first == null) ? "" : (String) pair.first;
    }

    public boolean f(l lVar, String str) {
        Map<String, Pair<String, String>> map;
        return (TextUtils.isEmpty(str) || (map = this.cIh.get(lVar)) == null || map.get(str) == null) ? false : true;
    }

    public boolean i(l lVar) {
        return this.cIh.get(lVar) != null;
    }

    public String j(l lVar) {
        Map<String, Pair<String, String>> map = this.cIh.get(lVar);
        StringBuilder sb = new StringBuilder();
        if (map != null && map.keySet() != null && map.keySet().size() > 0) {
            Iterator<String> it = map.keySet().iterator();
            while (it.hasNext()) {
                sb.append(it.next());
            }
        } else {
            sb.append("noUrl");
        }
        return sb.toString();
    }

    public String k(l lVar) {
        List<String> list = this.cIi.get(lVar);
        return (list == null || list.size() <= 0) ? "noOptRecord" : TextUtils.join(Constants.ACCEPT_TIME_SEPARATOR_SP, list);
    }
}
