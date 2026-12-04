package com.ximalaya.ting.android.host.manager.t;

import android.content.Context;
import android.text.TextUtils;
import com.google.gson.Gson;
import com.ximalaya.ting.android.host.manager.request.CommonRequestM;
import com.ximalaya.ting.android.host.util.a.l;
import com.ximalaya.ting.android.host.util.g;
import com.ximalaya.ting.android.opensdk.util.j;
import com.ximalaya.ting.android.opensdk.util.m;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class e {
    public static synchronized void l(final Context context, final boolean z) {
        j.execute(new Runnable() { // from class: com.ximalaya.ting.android.host.manager.t.e.1
            @Override // java.lang.Runnable
            public void run() {
                final long j = m.fr(context).getLong("off_line_post_time");
                if (j <= 0 || !z || System.currentTimeMillis() - j >= 600000) {
                    m.fr(context).j("off_line_post_time", System.currentTimeMillis());
                    final com.ximalaya.ting.android.opensdk.util.b bVar = new com.ximalaya.ting.android.opensdk.util.b(context, "off_line_play_statistic");
                    String string = bVar.getString("off_line_play_statistic_upload");
                    bVar.av("off_line_play_statistic_upload", "");
                    if (TextUtils.isEmpty(string)) {
                        return;
                    }
                    final String strAcb = com.ximalaya.ting.android.host.util.b.e.aad().acb();
                    List<com.ximalaya.ting.android.host.model.s.b> list = (List) new com.google.gson.f().yS().yU().fromJson(string, new com.google.gson.c.a<List<com.ximalaya.ting.android.host.model.s.b>>() { // from class: com.ximalaya.ting.android.host.manager.t.e.1.1
                    }.getType());
                    if (l.c(list)) {
                        return;
                    }
                    if (list.size() > 20) {
                        final LinkedList linkedList = new LinkedList();
                        int size = list.size() % 20 == 0 ? list.size() / 20 : (list.size() / 20) + 1;
                        int i = 0;
                        while (i < size) {
                            final com.ximalaya.ting.android.host.model.s.a aVar = new com.ximalaya.ting.android.host.model.s.a();
                            int i2 = i * 20;
                            int size2 = i2 + 20;
                            if (size2 >= list.size()) {
                                size2 = list.size();
                            }
                            final List<com.ximalaya.ting.android.host.model.s.b> listSubList = list.subList(i2, size2);
                            aVar.setEvents(listSubList);
                            if (!l.c(linkedList)) {
                                e.a(context, linkedList, aVar, listSubList, strAcb, j, bVar);
                            } else {
                                CommonRequestM.getNonceRequest(null, new com.ximalaya.ting.android.opensdk.b.c<String>() { // from class: com.ximalaya.ting.android.host.manager.t.e.1.2
                                    @Override // com.ximalaya.ting.android.opensdk.b.c
                                    public void onError(int i3, String str) {
                                    }

                                    @Override // com.ximalaya.ting.android.opensdk.b.c
                                    public void onSuccess(String str) {
                                        JSONArray jSONArrayOptJSONArray;
                                        if (TextUtils.isEmpty(str) || !str.contains(com.ximalaya.ting.android.hybridview.e.a.a.cIg)) {
                                            return;
                                        }
                                        try {
                                            JSONObject jSONObject = new JSONObject(str);
                                            if (!jSONObject.has(com.ximalaya.ting.android.hybridview.e.a.a.cIg) || (jSONArrayOptJSONArray = jSONObject.optJSONArray(com.ximalaya.ting.android.hybridview.e.a.a.cIg)) == null) {
                                                return;
                                            }
                                            for (int i3 = 0; i3 < jSONArrayOptJSONArray.length(); i3++) {
                                                Object obj = jSONArrayOptJSONArray.get(i3);
                                                if (obj instanceof String) {
                                                    linkedList.add((String) obj);
                                                }
                                            }
                                            e.a(context, linkedList, aVar, listSubList, strAcb, j, bVar);
                                        } catch (JSONException e) {
                                            e.printStackTrace();
                                        }
                                    }
                                });
                            }
                            i++;
                            list = list;
                            size = size;
                            bVar = bVar;
                        }
                        return;
                    }
                    com.ximalaya.ting.android.host.model.s.a aVar2 = new com.ximalaya.ting.android.host.model.s.a();
                    aVar2.setEvents(list);
                    e.a(context, string, aVar2, strAcb, j, bVar);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void a(Context context, Queue<String> queue, com.ximalaya.ting.android.host.model.s.a aVar, final List<com.ximalaya.ting.android.host.model.s.b> list, String str, long j, final com.ximalaya.ting.android.opensdk.util.b bVar) {
        if (l.c(queue)) {
            return;
        }
        String strPoll = queue.poll();
        aVar.setNonce(strPoll);
        HashMap map = new HashMap();
        map.put(com.ximalaya.ting.android.hybridview.e.a.a.cIg, strPoll);
        long jCurrentTimeMillis = System.currentTimeMillis();
        map.put("sendTime", "" + jCurrentTimeMillis);
        final String json = new com.google.gson.f().yS().yU().toJson(list, new com.google.gson.c.a<List<com.ximalaya.ting.android.host.model.s.b>>() { // from class: com.ximalaya.ting.android.host.manager.t.e.2
        }.getType());
        map.put(com.umeng.analytics.pro.b.ao, json);
        aVar.setSignature(g.G(map));
        aVar.setSendTime(jCurrentTimeMillis + "");
        String json2 = new com.google.gson.f().yS().yU().toJson(aVar, com.ximalaya.ting.android.host.model.s.a.class);
        if (!com.ximalaya.ting.android.host.util.c.c.eB(context)) {
            m.fr(context).j("off_line_post_time", j);
            String string = bVar.getString("off_line_play_statistic_upload");
            Gson gsonYU = new com.google.gson.f().yS().yU();
            if (TextUtils.isEmpty(string)) {
                bVar.av("off_line_play_statistic_upload", json);
                return;
            }
            List arrayList = (List) gsonYU.fromJson(string, new com.google.gson.c.a<List<com.ximalaya.ting.android.host.model.s.b>>() { // from class: com.ximalaya.ting.android.host.manager.t.e.3
            }.getType());
            if (!l.c(arrayList)) {
                arrayList.addAll(list);
            } else {
                arrayList = new ArrayList();
                arrayList.addAll(list);
            }
            bVar.av("off_line_play_statistic_upload", gsonYU.toJson(arrayList, new com.google.gson.c.a<List<com.ximalaya.ting.android.host.model.s.b>>() { // from class: com.ximalaya.ting.android.host.manager.t.e.4
            }.getType()));
            return;
        }
        if (TextUtils.isEmpty(json2)) {
            return;
        }
        CommonRequestM.basePostRequestWithGzipedStr(str, json2, new com.ximalaya.ting.android.opensdk.b.c<Object>() { // from class: com.ximalaya.ting.android.host.manager.t.e.5
            @Override // com.ximalaya.ting.android.opensdk.b.c
            public void onSuccess(Object obj) {
            }

            @Override // com.ximalaya.ting.android.opensdk.b.c
            public void onError(int i, String str2) {
                String string2 = bVar.getString("off_line_play_statistic_upload");
                Gson gsonYU2 = new com.google.gson.f().yS().yU();
                if (TextUtils.isEmpty(string2)) {
                    bVar.av("off_line_play_statistic_upload", json);
                    return;
                }
                List arrayList2 = (List) gsonYU2.fromJson(string2, new com.google.gson.c.a<List<com.ximalaya.ting.android.host.model.s.b>>() { // from class: com.ximalaya.ting.android.host.manager.t.e.5.1
                }.getType());
                if (!l.c(arrayList2)) {
                    arrayList2.addAll(list);
                } else {
                    arrayList2 = new ArrayList();
                    arrayList2.addAll(list);
                }
                bVar.av("off_line_play_statistic_upload", gsonYU2.toJson(arrayList2, new com.google.gson.c.a<List<com.ximalaya.ting.android.host.model.s.b>>() { // from class: com.ximalaya.ting.android.host.manager.t.e.5.2
                }.getType()));
            }
        }, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void a(Context context, final String str, final com.ximalaya.ting.android.host.model.s.a aVar, final String str2, long j, com.ximalaya.ting.android.opensdk.util.b bVar) {
        if (!com.ximalaya.ting.android.host.util.c.c.eB(context)) {
            m.fr(context).j("off_line_post_time", j);
            bVar.av("off_line_play_statistic_upload", str);
        } else {
            CommonRequestM.getNonceRequest(null, new com.ximalaya.ting.android.opensdk.b.c<String>() { // from class: com.ximalaya.ting.android.host.manager.t.e.6
                @Override // com.ximalaya.ting.android.opensdk.b.c
                public void onError(int i, String str3) {
                }

                @Override // com.ximalaya.ting.android.opensdk.b.c
                public void onSuccess(String str3) {
                    if (TextUtils.isEmpty(str3) || !str3.contains(com.ximalaya.ting.android.hybridview.e.a.a.cIg)) {
                        return;
                    }
                    try {
                        JSONObject jSONObject = new JSONObject(str3);
                        if (jSONObject.has(com.ximalaya.ting.android.hybridview.e.a.a.cIg)) {
                            String str4 = "";
                            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(com.ximalaya.ting.android.hybridview.e.a.a.cIg);
                            if (jSONArrayOptJSONArray != null) {
                                for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                                    Object obj = jSONArrayOptJSONArray.get(i);
                                    if (obj instanceof String) {
                                        str4 = (String) obj;
                                        break;
                                    }
                                }
                                if (TextUtils.isEmpty(str4)) {
                                    return;
                                }
                                aVar.setNonce(str4);
                                HashMap map = new HashMap();
                                map.put(com.ximalaya.ting.android.hybridview.e.a.a.cIg, str4);
                                long jCurrentTimeMillis = System.currentTimeMillis();
                                map.put("sendTime", "" + jCurrentTimeMillis);
                                map.put(com.umeng.analytics.pro.b.ao, str);
                                aVar.setSignature(g.G(map));
                                aVar.setSendTime(jCurrentTimeMillis + "");
                                String json = new com.google.gson.f().yS().yU().toJson(aVar, com.ximalaya.ting.android.host.model.s.a.class);
                                if (TextUtils.isEmpty(json)) {
                                    return;
                                }
                                CommonRequestM.basePostRequestWithGzipedStr(str2, json, null, null);
                            }
                        }
                    } catch (JSONException e) {
                        e.printStackTrace();
                    }
                }
            });
        }
    }
}
