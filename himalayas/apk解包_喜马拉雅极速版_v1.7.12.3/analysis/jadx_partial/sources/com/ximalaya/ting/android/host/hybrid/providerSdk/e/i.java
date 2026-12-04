package com.ximalaya.ting.android.host.hybrid.providerSdk.e;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import com.xiaomi.mipush.sdk.Constants;
import com.ximalaya.ting.android.host.manager.request.CommonRequestM;
import com.ximalaya.ting.android.host.model.track.TrackM;
import com.ximalaya.ting.android.hybridview.component.Component;
import com.ximalaya.ting.android.hybridview.p;
import com.ximalaya.ting.android.hybridview.z;
import com.ximalaya.ting.android.opensdk.model.album.SubordinatedAlbum;
import com.ximalaya.ting.android.opensdk.model.track.Track;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class i extends a {
    @Override // com.ximalaya.ting.android.host.hybrid.providerSdk.e.a, com.ximalaya.ting.android.hybridview.e.c
    public boolean PE() {
        return false;
    }

    @Override // com.ximalaya.ting.android.host.hybrid.provider.h.a, com.ximalaya.ting.android.hybridview.e.c
    public void a(p pVar, JSONObject jSONObject, com.ximalaya.ting.android.hybridview.e.d.a aVar, Component component, String str) {
        super.a(pVar, jSONObject, aVar, component, str);
        String strOptString = jSONObject.optString("type");
        String strOptString2 = jSONObject.optString("id");
        if (TextUtils.isEmpty(strOptString2)) {
            aVar.b(z.g(-1L, "参数id错误"));
            return;
        }
        try {
            long j = Long.parseLong(strOptString2);
            if ("soundIds".equals(strOptString)) {
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("data");
                if (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() == 0) {
                    aVar.b(z.g(-1L, "参数data错误"));
                    return;
                } else {
                    a(pVar, aVar, jSONArrayOptJSONArray, strOptString2, j);
                    return;
                }
            }
            if ("album".equals(strOptString)) {
                a(pVar, aVar, jSONObject.optString("data"), j);
            } else {
                aVar.b(z.g(-1L, "type error"));
            }
        } catch (NumberFormatException e) {
            e.printStackTrace();
            aVar.b(z.g(-1L, "id format error"));
        }
    }

    private void a(final p pVar, final com.ximalaya.ting.android.hybridview.e.d.a aVar, String str, long j) {
        String str2;
        if (TextUtils.isEmpty(str)) {
            aVar.b(z.g(-1L, "参数专辑id错误"));
            return;
        }
        try {
            long j2 = Long.parseLong(str);
            if (j <= 0 || j2 <= 0) {
                return;
            }
            final Track track = new Track();
            track.setDataId(j);
            SubordinatedAlbum subordinatedAlbum = new SubordinatedAlbum();
            subordinatedAlbum.setAlbumId(j2);
            track.setAlbum(subordinatedAlbum);
            final com.ximalaya.ting.android.framework.view.dialog.j jVar = new com.ximalaya.ting.android.framework.view.dialog.j(pVar.getActivityContext());
            jVar.setIndeterminate(true);
            jVar.setCancelable(true);
            jVar.setMessage("加载声音详情中...");
            jVar.Lk();
            HashMap map = new HashMap();
            if (track.getAlbum() != null) {
                str2 = track.getAlbum().getAlbumId() + "";
            } else {
                str2 = com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT;
            }
            map.put(com.ximalaya.ting.android.host.xdcs.a.b.ALBUMID, str2);
            map.put(com.ximalaya.ting.android.host.xdcs.a.b.TRACK_ID, track.getDataId() + "");
            map.put("asc", "true");
            CommonRequestM.getPlayHistory(map, new com.ximalaya.ting.android.opensdk.b.c<com.ximalaya.ting.android.host.model.e.b<TrackM>>() { // from class: com.ximalaya.ting.android.host.hybrid.providerSdk.e.i.1
                @Override // com.ximalaya.ting.android.opensdk.b.c
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public void onSuccess(com.ximalaya.ting.android.host.model.e.b<TrackM> bVar) {
                    com.ximalaya.ting.android.framework.view.dialog.j jVar2 = jVar;
                    if (jVar2 != null) {
                        jVar2.dismiss();
                    }
                    if (bVar != null) {
                        if (bVar.getList() != null) {
                            com.ximalaya.ting.android.opensdk.model.track.a commonTrackList = com.ximalaya.ting.android.host.model.e.b.toCommonTrackList(bVar);
                            int iIndexOf = bVar.getList().indexOf(track);
                            if (iIndexOf == -1) {
                                aVar.b(z.g(-1L, "声音不在当前专辑中"));
                                return;
                            }
                            Iterator it = commonTrackList.getTracks().iterator();
                            while (it.hasNext()) {
                                ((Track) it.next()).setPlaySource(18);
                            }
                            com.ximalaya.ting.android.host.util.c.d.b((Context) pVar.getActivityContext(), commonTrackList, iIndexOf, false, (View) null);
                            aVar.b(i.this.d(pVar.getActivityContext(), "playing", track.getDataId()));
                            return;
                        }
                        com.ximalaya.ting.android.framework.g.g.fz(bVar.getMsg());
                        aVar.b(z.g(-1L, "获取专辑信息失败"));
                        return;
                    }
                    com.ximalaya.ting.android.framework.g.g.jt(com.ximalaya.ting.android.host.a.h.host_network_error);
                    aVar.b(z.g(-1L, "获取专辑信息失败"));
                }

                @Override // com.ximalaya.ting.android.opensdk.b.c
                public void onError(int i, String str3) {
                    com.ximalaya.ting.android.framework.view.dialog.j jVar2 = jVar;
                    if (jVar2 != null) {
                        jVar2.dismiss();
                    }
                    aVar.b(z.g(-1L, "获取专辑信息失败"));
                    if (TextUtils.isEmpty(str3)) {
                        com.ximalaya.ting.android.framework.g.g.jt(com.ximalaya.ting.android.host.a.h.host_network_error);
                    } else {
                        com.ximalaya.ting.android.framework.g.g.fz(str3);
                    }
                }
            });
        } catch (NumberFormatException e) {
            e.printStackTrace();
            aVar.b(z.g(-1L, "data format error"));
        }
    }

    private void a(final p pVar, final com.ximalaya.ting.android.hybridview.e.d.a aVar, JSONArray jSONArray, String str, final long j) {
        String strE = e(jSONArray);
        if (TextUtils.isEmpty(strE)) {
            aVar.b(z.g(-1L, "参数错误"));
            return;
        }
        final boolean zContains = strE.contains(str);
        final com.ximalaya.ting.android.framework.view.dialog.j jVar = new com.ximalaya.ting.android.framework.view.dialog.j(pVar.getActivityContext());
        jVar.setIndeterminate(true);
        jVar.setCancelable(true);
        jVar.setMessage("加载声音详情中...");
        jVar.Lk();
        HashMap map = new HashMap();
        map.put("trackIds", strE);
        CommonRequestM.getTrackInfoListDetail(map, new com.ximalaya.ting.android.opensdk.b.c<List<Track>>() { // from class: com.ximalaya.ting.android.host.hybrid.providerSdk.e.i.2
            @Override // com.ximalaya.ting.android.opensdk.b.c
            /* JADX INFO: renamed from: R, reason: merged with bridge method [inline-methods] */
            public void onSuccess(List<Track> list) {
                if (list != null && list.size() > 0) {
                    int i = -1;
                    for (int i2 = 0; i2 < list.size(); i2++) {
                        if (list.get(i2).getDataId() == j) {
                            i = i2;
                        }
                    }
                    if (i != -1) {
                        com.ximalaya.ting.android.host.util.c.d.a((Context) pVar.getActivityContext(), list, i, false, (View) null);
                        aVar.b(i.this.d(pVar.getActivityContext(), "playing", j));
                    } else if (zContains) {
                        aVar.b(z.g(-1L, "没有找到id" + j + "的声音"));
                    } else {
                        aVar.b(z.g(-1L, "id is not in play list"));
                    }
                } else {
                    aVar.b(z.g(-1L, "获取声音详情信息失败"));
                }
                com.ximalaya.ting.android.framework.view.dialog.j jVar2 = jVar;
                if (jVar2 != null) {
                    jVar2.dismiss();
                }
            }

            @Override // com.ximalaya.ting.android.opensdk.b.c
            public void onError(int i, String str2) {
                com.ximalaya.ting.android.framework.view.dialog.j jVar2 = jVar;
                if (jVar2 != null) {
                    jVar2.dismiss();
                }
                aVar.b(z.g(-1L, "获取声音详情信息失败"));
            }
        });
    }

    private String e(JSONArray jSONArray) {
        if (jSONArray == null || jSONArray.length() == 0) {
            return "";
        }
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < jSONArray.length(); i++) {
            arrayList.add(jSONArray.optString(i));
        }
        return TextUtils.join(Constants.ACCEPT_TIME_SEPARATOR_SP, arrayList);
    }
}
