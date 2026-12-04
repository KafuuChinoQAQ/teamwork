package com.ximalaya.ting.android.patch.e;

import android.text.TextUtils;
import com.google.gson.Gson;
import com.ximalaya.ting.android.patch.j;
import com.ximalaya.ting.android.patch.model.PluginInfoModel;
import com.ximalaya.ting.httpclient.c;
import com.ximalaya.ting.httpclient.d;
import com.ximalaya.ting.httpclient.k;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class a {

    /* JADX INFO: renamed from: com.ximalaya.ting.android.patch.e.a$a, reason: collision with other inner class name */
    public interface InterfaceC0282a<T> {
        void onError(int i, String str);

        void onSuccess(T t);
    }

    public static void P(Map<String, String> map) {
        d.atu().mU(b.apT()).T(map).S(j.apL().apM().TU()).a(k.atA()).a(new c() { // from class: com.ximalaya.ting.android.patch.e.a.1
            @Override // com.ximalaya.ting.httpclient.c
            protected void d(int i, Object obj) {
            }

            @Override // com.ximalaya.ting.httpclient.c
            protected void e(int i, Object obj) {
            }

            @Override // com.ximalaya.ting.httpclient.c
            protected void i(Exception exc) {
            }
        });
    }

    public static void a(final InterfaceC0282a<List<PluginInfoModel>> interfaceC0282a) {
        com.ximalaya.ting.android.patch.b bVarApM = j.apL().apM();
        HashMap map = new HashMap();
        map.put("packageName", j.apL().getAppContext().getPackageName());
        map.put("appVersion", bVarApM.getAppVersion());
        com.ximalaya.ting.android.patch.b.a.d(map, true);
        d.atu().mU(b.apS()).S(bVarApM.TU()).T(map).a(k.atA()).a(new c() { // from class: com.ximalaya.ting.android.patch.e.a.2
            @Override // com.ximalaya.ting.httpclient.c
            protected void d(int i, Object obj) {
                if (!(obj instanceof String)) {
                    InterfaceC0282a interfaceC0282a2 = interfaceC0282a;
                    if (interfaceC0282a2 != null) {
                        interfaceC0282a2.onError(605, "网络错误");
                        return;
                    }
                    return;
                }
                String str = (String) obj;
                List list = null;
                if (!TextUtils.isEmpty(str)) {
                    try {
                        JSONObject jSONObject = new JSONObject(str);
                        String strOptString = jSONObject.optString(com.ximalaya.ting.android.hybridview.e.a.a.cIe);
                        String str2 = (String) jSONObject.opt("data");
                        TreeMap treeMap = new TreeMap();
                        treeMap.put("data", str2);
                        if (com.ximalaya.ting.android.patch.b.a.d(treeMap, false).equals(strOptString)) {
                            String strReplace = str2.replace("\\", "");
                            if (new JSONArray(strReplace).length() > 0) {
                                list = (List) new Gson().fromJson(strReplace, new com.google.gson.c.a<List<PluginInfoModel>>() { // from class: com.ximalaya.ting.android.patch.e.a.2.1
                                }.getType());
                            }
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
                InterfaceC0282a interfaceC0282a3 = interfaceC0282a;
                if (interfaceC0282a3 != null) {
                    interfaceC0282a3.onSuccess(list);
                }
            }

            @Override // com.ximalaya.ting.httpclient.c
            protected void e(int i, Object obj) {
                InterfaceC0282a interfaceC0282a2 = interfaceC0282a;
                if (interfaceC0282a2 != null) {
                    interfaceC0282a2.onError(i, obj == null ? "网络错误" : obj.toString());
                }
            }

            @Override // com.ximalaya.ting.httpclient.c
            protected void i(Exception exc) {
                InterfaceC0282a interfaceC0282a2 = interfaceC0282a;
                if (interfaceC0282a2 != null) {
                    interfaceC0282a2.onError(604, exc.getMessage());
                }
            }
        });
    }
}
