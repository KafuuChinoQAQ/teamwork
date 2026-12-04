package com.ximalaya.ting.lite.main.d;

import android.text.TextUtils;
import com.google.gson.Gson;
import com.google.gson.n;
import com.google.gson.t;
import com.sina.weibo.sdk.auth.Oauth2AccessToken;
import com.ximalaya.ting.android.host.manager.request.CommonRequestM;
import com.ximalaya.ting.android.host.model.album.AlbumM;
import com.ximalaya.ting.android.host.model.track.TrackM;
import com.ximalaya.ting.android.host.model.v.d;
import com.ximalaya.ting.android.host.util.a.l;
import com.ximalaya.ting.android.host.util.b.e;
import com.ximalaya.ting.android.opensdk.b.c;
import com.ximalaya.ting.lite.main.model.album.g;
import com.ximalaya.ting.lite.main.model.album.i;
import com.ximalaya.ting.lite.main.model.album.j;
import com.ximalaya.ting.lite.main.model.play.OneKeyMetadatasModel;
import com.ximalaya.ting.lite.main.model.rank.f;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class a extends CommonRequestM {
    public static void h(c<com.ximalaya.ting.android.host.model.g.c> cVar) {
        baseGetRequest(b.azU(), null, cVar, new CommonRequestM.b<com.ximalaya.ting.android.host.model.g.c>() { // from class: com.ximalaya.ting.lite.main.d.a.1
            @Override // com.ximalaya.ting.android.host.manager.request.CommonRequestM.b
            /* JADX INFO: renamed from: nB, reason: merged with bridge method [inline-methods] */
            public com.ximalaya.ting.android.host.model.g.c success(String str) throws Exception {
                return (com.ximalaya.ting.android.host.model.g.c) new Gson().fromJson(str, com.ximalaya.ting.android.host.model.g.c.class);
            }
        });
    }

    public static void g(Map<String, String> map, c<j> cVar) {
        basePostRequest(l.addTsToUrl(b.aAb()), map, cVar, new CommonRequestM.b<j>() { // from class: com.ximalaya.ting.lite.main.d.a.8
            @Override // com.ximalaya.ting.android.host.manager.request.CommonRequestM.b
            /* JADX INFO: renamed from: nE, reason: merged with bridge method [inline-methods] */
            public j success(String str) throws Exception {
                return new j(str);
            }
        });
    }

    public static void h(Map<String, String> map, c<com.ximalaya.ting.lite.main.model.album.b> cVar) {
        String strAAa = b.aAa();
        if (map == null) {
            map = new HashMap<>();
        }
        d dVarVo = com.ximalaya.ting.android.host.manager.h.a.Vj().Vo();
        if (dVarVo != null) {
            map.put("ageRange", dVarVo.ageRange);
            map.put("gender", dVarVo.gender + "");
        }
        baseGetRequest(strAAa, map, cVar, new CommonRequestM.b<com.ximalaya.ting.lite.main.model.album.b>() { // from class: com.ximalaya.ting.lite.main.d.a.14
            @Override // com.ximalaya.ting.android.host.manager.request.CommonRequestM.b
            /* JADX INFO: renamed from: nG, reason: merged with bridge method [inline-methods] */
            public com.ximalaya.ting.lite.main.model.album.b success(String str) throws Exception {
                return new com.ximalaya.ting.lite.main.model.album.b(str, false);
            }
        });
    }

    public static void i(Map<String, String> map, c<com.ximalaya.ting.lite.main.model.album.b> cVar) {
        baseGetRequest(b.aAc(), map, cVar, new CommonRequestM.b<com.ximalaya.ting.lite.main.model.album.b>() { // from class: com.ximalaya.ting.lite.main.d.a.25
            @Override // com.ximalaya.ting.android.host.manager.request.CommonRequestM.b
            /* JADX INFO: renamed from: nG, reason: merged with bridge method [inline-methods] */
            public com.ximalaya.ting.lite.main.model.album.b success(String str) throws Exception {
                return new com.ximalaya.ting.lite.main.model.album.b(str, false);
            }
        });
    }

    public static void j(Map<String, String> map, c<ArrayList<OneKeyMetadatasModel>> cVar) {
        baseGetRequest(b.azV(), map, cVar, new CommonRequestM.b<ArrayList<OneKeyMetadatasModel>>() { // from class: com.ximalaya.ting.lite.main.d.a.27
            @Override // com.ximalaya.ting.android.host.manager.request.CommonRequestM.b
            /* JADX INFO: renamed from: nL, reason: merged with bridge method [inline-methods] */
            public ArrayList<OneKeyMetadatasModel> success(String str) throws Exception {
                return ((com.ximalaya.ting.lite.main.model.play.a) new Gson().fromJson(str, com.ximalaya.ting.lite.main.model.play.a.class)).metadataValues;
            }
        });
    }

    public static void d(Map<String, String> map, c<com.ximalaya.ting.android.host.model.l.c> cVar) {
        baseGetRequest(b.azW() + "/ts-" + System.currentTimeMillis(), map, cVar, new CommonRequestM.b<com.ximalaya.ting.android.host.model.l.c>() { // from class: com.ximalaya.ting.lite.main.d.a.28
            @Override // com.ximalaya.ting.android.host.manager.request.CommonRequestM.b
            /* JADX INFO: renamed from: nM, reason: merged with bridge method [inline-methods] */
            public com.ximalaya.ting.android.host.model.l.c success(String str) throws Exception {
                return (com.ximalaya.ting.android.host.model.l.c) new Gson().fromJson(str, new com.google.gson.c.a<com.ximalaya.ting.android.host.model.l.c>() { // from class: com.ximalaya.ting.lite.main.d.a.28.1
                }.getType());
            }
        });
    }

    public static void k(Map<String, String> map, c<com.ximalaya.ting.lite.main.model.b.a> cVar) {
        baseGetRequest(b.azX(), map, cVar, new CommonRequestM.b<com.ximalaya.ting.lite.main.model.b.a>() { // from class: com.ximalaya.ting.lite.main.d.a.29
            @Override // com.ximalaya.ting.android.host.manager.request.CommonRequestM.b
            /* JADX INFO: renamed from: nN, reason: merged with bridge method [inline-methods] */
            public com.ximalaya.ting.lite.main.model.b.a success(String str) throws Exception {
                com.ximalaya.ting.lite.main.model.b.a aVar = (com.ximalaya.ting.lite.main.model.b.a) new Gson().fromJson(str, com.ximalaya.ting.lite.main.model.b.a.class);
                aVar.setSourceJson(str);
                return aVar;
            }
        });
    }

    public static void l(Map<String, String> map, c<com.ximalaya.ting.android.host.data.model.b.c> cVar) {
        baseGetRequest(b.azY(), map, cVar, new CommonRequestM.b<com.ximalaya.ting.android.host.data.model.b.c>() { // from class: com.ximalaya.ting.lite.main.d.a.30
            @Override // com.ximalaya.ting.android.host.manager.request.CommonRequestM.b
            /* JADX INFO: renamed from: nO, reason: merged with bridge method [inline-methods] */
            public com.ximalaya.ting.android.host.data.model.b.c success(String str) throws Exception {
                return new com.ximalaya.ting.android.host.data.model.b.c(str);
            }
        });
    }

    public static void m(Map<String, String> map, c<List<AlbumM>> cVar) {
        baseGetRequest(b.aAf(), map, cVar, new CommonRequestM.b<List<AlbumM>>() { // from class: com.ximalaya.ting.lite.main.d.a.31
            @Override // com.ximalaya.ting.android.host.manager.request.CommonRequestM.b
            /* JADX INFO: renamed from: hA, reason: merged with bridge method [inline-methods] */
            public List<AlbumM> success(String str) throws Exception {
                com.ximalaya.ting.android.host.model.e.b bVar = new com.ximalaya.ting.android.host.model.e.b(str, AlbumM.class, "albums");
                if (bVar.getList() != null && !bVar.getList().isEmpty()) {
                    return bVar.getList();
                }
                return new ArrayList();
            }
        });
    }

    public static void n(Map<String, String> map, c<List<AlbumM>> cVar) {
        baseGetRequest(b.aAg(), map, cVar, new CommonRequestM.b<List<AlbumM>>() { // from class: com.ximalaya.ting.lite.main.d.a.2
            @Override // com.ximalaya.ting.android.host.manager.request.CommonRequestM.b
            /* JADX INFO: renamed from: hA, reason: merged with bridge method [inline-methods] */
            public List<AlbumM> success(String str) throws Exception {
                com.ximalaya.ting.android.host.model.e.b bVar = new com.ximalaya.ting.android.host.model.e.b(str, AlbumM.class, "albums");
                if (bVar.getList() != null && !bVar.getList().isEmpty()) {
                    return bVar.getList();
                }
                return new ArrayList();
            }
        });
    }

    public static void o(Map<String, String> map, c<g> cVar) {
        baseGetRequest(b.azZ(), map, cVar, new CommonRequestM.b<g>() { // from class: com.ximalaya.ting.lite.main.d.a.3
            @Override // com.ximalaya.ting.android.host.manager.request.CommonRequestM.b
            /* JADX INFO: renamed from: nC, reason: merged with bridge method [inline-methods] */
            public g success(String str) throws Exception {
                return new g(str);
            }
        });
    }

    public static void p(Map<String, String> map, c<List<com.ximalaya.ting.lite.main.model.play.b>> cVar) {
        baseGetRequest(e.aad().afq(), map, cVar, new CommonRequestM.b<List<com.ximalaya.ting.lite.main.model.play.b>>() { // from class: com.ximalaya.ting.lite.main.d.a.4
            @Override // com.ximalaya.ting.android.host.manager.request.CommonRequestM.b
            /* JADX INFO: renamed from: hA, reason: merged with bridge method [inline-methods] */
            public List<com.ximalaya.ting.lite.main.model.play.b> success(String str) throws Exception {
                JSONObject jSONObject = new JSONObject(str);
                com.ximalaya.ting.lite.main.model.album.d dVar = new com.ximalaya.ting.lite.main.model.album.d();
                dVar.channelId = jSONObject.optLong("channel");
                dVar.channelName = jSONObject.optString("channelName");
                dVar.subscribe = jSONObject.optBoolean("subscribe");
                dVar.channelCoverPlay = jSONObject.optString("coverPlay");
                JSONArray jSONArrayOptJSONArray = new JSONObject(str).optJSONArray("itemInfos");
                ArrayList arrayList = new ArrayList();
                for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                    com.ximalaya.ting.lite.main.model.play.b bVar = new com.ximalaya.ting.lite.main.model.play.b();
                    bVar.recSrc = jSONArrayOptJSONArray.optJSONObject(i).optString("recSrc");
                    bVar.recTrack = jSONArrayOptJSONArray.optJSONObject(i).optString("recTrack");
                    bVar.trackResult = new TrackM(jSONArrayOptJSONArray.optJSONObject(i).optString("trackResult"));
                    bVar.belongChannel = dVar;
                    bVar.trackResult.setChannelId(dVar.channelId);
                    bVar.trackResult.setChannelName(dVar.channelName);
                    bVar.trackResult.setChannelCoverPlay(dVar.channelCoverPlay);
                    bVar.trackResult.setPlaySource(31);
                    bVar.trackResult.setRecSrc(bVar.recSrc);
                    bVar.trackResult.setRecTrack(bVar.recTrack);
                    arrayList.add(bVar);
                }
                return arrayList;
            }
        });
    }

    public static void b(Map<String, String> map, c<com.ximalaya.ting.android.host.model.play.c> cVar, String str) {
        if (map == null) {
            map = new HashMap<>();
        }
        if (com.ximalaya.ting.android.host.manager.a.c.SI()) {
            map.put(Oauth2AccessToken.KEY_UID, com.ximalaya.ting.android.host.manager.a.c.getUid() + "");
        }
        baseGetRequest(b.aAe() + str + "/ts-" + System.currentTimeMillis(), map, cVar, new CommonRequestM.b<com.ximalaya.ting.android.host.model.play.c>() { // from class: com.ximalaya.ting.lite.main.d.a.5
            @Override // com.ximalaya.ting.android.host.manager.request.CommonRequestM.b
            /* JADX INFO: renamed from: nD, reason: merged with bridge method [inline-methods] */
            public com.ximalaya.ting.android.host.model.play.c success(String str2) throws Exception {
                com.ximalaya.ting.android.host.model.play.c cVar2;
                try {
                    cVar2 = (com.ximalaya.ting.android.host.model.play.c) new Gson().fromJson(str2, com.ximalaya.ting.android.host.model.play.c.class);
                } catch (t e) {
                    e.printStackTrace();
                    cVar2 = null;
                }
                if (cVar2 != null && cVar2.albumInfo != null && cVar2.noCacheInfo != null && cVar2.noCacheInfo.getCountInfo() != null) {
                    if (cVar2.albumInfo.playsCounts <= 0 && cVar2.noCacheInfo.getCountInfo().albumPlays != null) {
                        Long l = cVar2.noCacheInfo.getCountInfo().albumPlays.get("" + cVar2.albumInfo.albumId);
                        if (l != null) {
                            cVar2.albumInfo.playsCounts = l.longValue();
                        }
                    }
                    if (cVar2.albumInfo.tracks <= 0 && cVar2.noCacheInfo != null && cVar2.noCacheInfo.getCountInfo().albumTracks != null) {
                        Long l2 = cVar2.noCacheInfo.getCountInfo().albumTracks.get("" + cVar2.albumInfo.albumId);
                        if (l2 != null) {
                            cVar2.albumInfo.tracks = l2.longValue();
                        }
                    }
                }
                return cVar2;
            }
        });
    }

    public static void q(Map<String, String> map, c<JSONObject> cVar) {
        baseGetRequest(e.aad().adA() + map.get(com.ximalaya.ting.android.host.xdcs.a.b.ALBUMID) + "/" + map.get("pageId") + "/" + map.get("isAsc") + "/ts-" + System.currentTimeMillis(), map, cVar, new CommonRequestM.b<JSONObject>() { // from class: com.ximalaya.ting.lite.main.d.a.6
            @Override // com.ximalaya.ting.android.host.manager.request.CommonRequestM.b
            /* JADX INFO: renamed from: ih, reason: merged with bridge method [inline-methods] */
            public JSONObject success(String str) throws Exception {
                return new JSONObject(str);
            }
        });
    }

    public static void r(Map<String, String> map, c<JSONObject> cVar) {
        baseGetRequest(e.aad().adz() + (((((("/") + map.get(com.ximalaya.ting.android.host.xdcs.a.b.ALBUMID)) + "/") + map.get("pageId")) + "/") + map.get("isAsc")) + "/ts-" + System.currentTimeMillis(), map, cVar, new CommonRequestM.b<JSONObject>() { // from class: com.ximalaya.ting.lite.main.d.a.7
            @Override // com.ximalaya.ting.android.host.manager.request.CommonRequestM.b
            /* JADX INFO: renamed from: ih, reason: merged with bridge method [inline-methods] */
            public JSONObject success(String str) throws Exception {
                if (TextUtils.isEmpty(str)) {
                    return null;
                }
                return new JSONObject(str);
            }
        });
    }

    public static void s(Map<String, String> map, c<com.ximalaya.ting.lite.main.model.album.l<AlbumM>> cVar) {
        baseGetRequest(b.aAd(), map, cVar, new CommonRequestM.b<com.ximalaya.ting.lite.main.model.album.l<AlbumM>>() { // from class: com.ximalaya.ting.lite.main.d.a.9
            @Override // com.ximalaya.ting.android.host.manager.request.CommonRequestM.b
            /* JADX INFO: renamed from: nF, reason: merged with bridge method [inline-methods] */
            public com.ximalaya.ting.lite.main.model.album.l<AlbumM> success(String str) throws Exception {
                return new com.ximalaya.ting.lite.main.model.album.l<>(str, AlbumM.class, "list");
            }
        });
    }

    public static void t(Map<String, String> map, c<g> cVar) {
        baseGetRequest(b.aAd(), map, cVar, new CommonRequestM.b<g>() { // from class: com.ximalaya.ting.lite.main.d.a.10
            @Override // com.ximalaya.ting.android.host.manager.request.CommonRequestM.b
            /* JADX INFO: renamed from: nC, reason: merged with bridge method [inline-methods] */
            public g success(String str) throws Exception {
                return new g(str);
            }
        });
    }

    public static void u(Map<String, String> map, c<JSONObject> cVar) {
        basePostRequest(b.aAh(), map, cVar, new CommonRequestM.b<JSONObject>() { // from class: com.ximalaya.ting.lite.main.d.a.11
            @Override // com.ximalaya.ting.android.host.manager.request.CommonRequestM.b
            /* JADX INFO: renamed from: ih, reason: merged with bridge method [inline-methods] */
            public JSONObject success(String str) throws Exception {
                return new JSONObject(str);
            }
        });
    }

    public static void v(Map<String, String> map, c<Map<String, Integer>> cVar) {
        basePostRequest(e.aad().adB(), map, cVar, new CommonRequestM.b<Map<String, Integer>>() { // from class: com.ximalaya.ting.lite.main.d.a.12
            @Override // com.ximalaya.ting.android.host.manager.request.CommonRequestM.b
            /* JADX INFO: renamed from: ie, reason: merged with bridge method [inline-methods] */
            public Map<String, Integer> success(String str) throws Exception {
                HashMap map2 = null;
                if (TextUtils.isEmpty(str)) {
                    return null;
                }
                JSONObject jSONObject = new JSONObject(str);
                if (jSONObject.optInt("ret") != 0) {
                    return null;
                }
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
                if (jSONObjectOptJSONObject != null) {
                    map2 = new HashMap();
                    Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        map2.put(next, Integer.valueOf(jSONObjectOptJSONObject.getInt(next)));
                    }
                }
                return map2;
            }
        });
    }

    public static void w(Map<String, String> map, c<com.ximalaya.ting.android.host.model.e.b<AlbumM>> cVar) {
        baseGetRequest(l.addTsToUrl(b.azZ()), map, cVar, new CommonRequestM.b<com.ximalaya.ting.android.host.model.e.b<AlbumM>>() { // from class: com.ximalaya.ting.lite.main.d.a.13
            @Override // com.ximalaya.ting.android.host.manager.request.CommonRequestM.b
            /* JADX INFO: renamed from: ib, reason: merged with bridge method [inline-methods] */
            public com.ximalaya.ting.android.host.model.e.b<AlbumM> success(String str) throws Exception {
                if (new JSONObject(str).optInt("ret") != 0) {
                    return null;
                }
                return new com.ximalaya.ting.android.host.model.e.b<>(str, AlbumM.class, "list");
            }
        });
    }

    public static void a(int i, Map<String, String> map, c<List<com.ximalaya.ting.android.host.model.f.a>> cVar) {
        baseGetRequest(e.aad().acI(), map, cVar, new CommonRequestM.b<List<com.ximalaya.ting.android.host.model.f.a>>() { // from class: com.ximalaya.ting.lite.main.d.a.15
            @Override // com.ximalaya.ting.android.host.manager.request.CommonRequestM.b
            /* JADX INFO: renamed from: hA, reason: merged with bridge method [inline-methods] */
            public List<com.ximalaya.ting.android.host.model.f.a> success(String str) throws Exception {
                JSONObject jSONObject = new JSONObject(str);
                if (jSONObject.optInt("ret") != 0) {
                    return null;
                }
                ArrayList arrayList = new ArrayList();
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("metadatas");
                if (jSONArrayOptJSONArray != null) {
                    for (int i2 = 0; i2 < jSONArrayOptJSONArray.length(); i2++) {
                        arrayList.add(new com.ximalaya.ting.android.host.model.f.a(jSONArrayOptJSONArray.optJSONObject(i2), null));
                    }
                }
                com.ximalaya.ting.android.host.model.f.a.defaultData(arrayList);
                return arrayList;
            }
        });
    }

    public static void x(Map<String, String> map, c<List<com.ximalaya.ting.android.host.model.f.a>> cVar) {
        baseGetRequest(e.aad().afx(), map, cVar, new CommonRequestM.b<List<com.ximalaya.ting.android.host.model.f.a>>() { // from class: com.ximalaya.ting.lite.main.d.a.16
            @Override // com.ximalaya.ting.android.host.manager.request.CommonRequestM.b
            /* JADX INFO: renamed from: hA, reason: merged with bridge method [inline-methods] */
            public List<com.ximalaya.ting.android.host.model.f.a> success(String str) throws Exception {
                JSONObject jSONObject = new JSONObject(str);
                if (jSONObject.optInt("ret") != 0) {
                    return null;
                }
                ArrayList arrayList = new ArrayList();
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("data");
                if (jSONArrayOptJSONArray != null) {
                    for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                        arrayList.add(new com.ximalaya.ting.android.host.model.f.a(jSONArrayOptJSONArray.optJSONObject(i), null));
                    }
                }
                com.ximalaya.ting.android.host.model.f.a.defaultData(arrayList);
                return arrayList;
            }
        });
    }

    public static void y(Map<String, String> map, c<f> cVar) {
        baseGetRequest(e.aad().aeh(), map, cVar, new CommonRequestM.b<f>() { // from class: com.ximalaya.ting.lite.main.d.a.17
            @Override // com.ximalaya.ting.android.host.manager.request.CommonRequestM.b
            /* JADX INFO: renamed from: nH, reason: merged with bridge method [inline-methods] */
            public f success(String str) throws Exception {
                return f.create(str);
            }
        });
    }

    public static void z(Map<String, String> map, c<com.ximalaya.ting.lite.main.model.rank.e> cVar) {
        baseGetRequest(e.aad().aei(), map, cVar, new CommonRequestM.b<com.ximalaya.ting.lite.main.model.rank.e>() { // from class: com.ximalaya.ting.lite.main.d.a.18
            @Override // com.ximalaya.ting.android.host.manager.request.CommonRequestM.b
            /* JADX INFO: renamed from: nI, reason: merged with bridge method [inline-methods] */
            public com.ximalaya.ting.lite.main.model.rank.e success(String str) throws Exception {
                return com.ximalaya.ting.lite.main.model.rank.e.create(str);
            }
        });
    }

    public static void A(Map<String, String> map, c<List<i>> cVar) {
        baseGetRequest(l.addTsToUrl(e.aad().afy()), map, cVar, new CommonRequestM.b<List<i>>() { // from class: com.ximalaya.ting.lite.main.d.a.19
            @Override // com.ximalaya.ting.android.host.manager.request.CommonRequestM.b
            /* JADX INFO: renamed from: hA, reason: merged with bridge method [inline-methods] */
            public List<i> success(String str) throws Exception {
                JSONObject jSONObject = new JSONObject(str);
                if (jSONObject.has("data")) {
                    return i.parseRecommendItemList(jSONObject.optJSONArray("data"));
                }
                return null;
            }
        });
    }

    public static void B(Map<String, String> map, c<JSONObject> cVar) {
        baseGetRequest(e.aad().afw(), map, cVar, new CommonRequestM.b<JSONObject>() { // from class: com.ximalaya.ting.lite.main.d.a.20
            @Override // com.ximalaya.ting.android.host.manager.request.CommonRequestM.b
            /* JADX INFO: renamed from: ih, reason: merged with bridge method [inline-methods] */
            public JSONObject success(String str) throws Exception {
                return new JSONObject(str);
            }
        });
    }

    public static void i(c<String> cVar) {
        baseGetRequest(b.aAi(), new HashMap(), cVar, new CommonRequestM.b<String>() { // from class: com.ximalaya.ting.lite.main.d.a.21
            @Override // com.ximalaya.ting.android.host.manager.request.CommonRequestM.b
            public String success(String str) throws Exception {
                String string = "";
                try {
                    JSONObject jSONObject = new JSONObject(str);
                    if (jSONObject.has("total")) {
                        string = jSONObject.getString("total");
                    }
                } catch (Exception unused) {
                }
                return TextUtils.isEmpty(string) ? com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT : string;
            }
        });
    }

    public static void j(c<String> cVar) {
        baseGetRequest(b.aAj(), new HashMap(), cVar, new CommonRequestM.b<String>() { // from class: com.ximalaya.ting.lite.main.d.a.22
            @Override // com.ximalaya.ting.android.host.manager.request.CommonRequestM.b
            public String success(String str) throws Exception {
                String string = "";
                try {
                    JSONObject jSONObject = new JSONObject(str);
                    if (jSONObject.has("balance")) {
                        string = jSONObject.getString("balance");
                    }
                } catch (Exception unused) {
                }
                if (TextUtils.isEmpty(string)) {
                    string = "0.00";
                }
                try {
                    return new BigDecimal(string).setScale(2, 1).toString();
                } catch (Exception unused2) {
                    return string;
                }
            }
        });
    }

    public static void C(Map<String, String> map, c<com.ximalaya.ting.lite.main.model.a.f> cVar) {
        if (map == null) {
            map = new HashMap<>();
        }
        baseGetRequest(b.aAk(), map, cVar, new CommonRequestM.b<com.ximalaya.ting.lite.main.model.a.f>() { // from class: com.ximalaya.ting.lite.main.d.a.23
            @Override // com.ximalaya.ting.android.host.manager.request.CommonRequestM.b
            /* JADX INFO: renamed from: nJ, reason: merged with bridge method [inline-methods] */
            public com.ximalaya.ting.lite.main.model.a.f success(String str) throws Exception {
                try {
                    return (com.ximalaya.ting.lite.main.model.a.f) new Gson().fromJson(str, com.ximalaya.ting.lite.main.model.a.f.class);
                } catch (Exception unused) {
                    return null;
                }
            }
        });
    }

    public static void D(Map<String, String> map, c<com.ximalaya.ting.lite.main.model.rank.d> cVar) {
        baseGetRequest(e.aad().aej() + "/ts-" + System.currentTimeMillis(), map, cVar, new CommonRequestM.b<com.ximalaya.ting.lite.main.model.rank.d>() { // from class: com.ximalaya.ting.lite.main.d.a.24
            @Override // com.ximalaya.ting.android.host.manager.request.CommonRequestM.b
            /* JADX INFO: renamed from: nK, reason: merged with bridge method [inline-methods] */
            public com.ximalaya.ting.lite.main.model.rank.d success(String str) {
                if (TextUtils.isEmpty(str)) {
                    return null;
                }
                try {
                    Gson gson = new Gson();
                    return (com.ximalaya.ting.lite.main.model.rank.d) gson.fromJson(((n) gson.fromJson(str, n.class)).bU("data"), com.ximalaya.ting.lite.main.model.rank.d.class);
                } catch (Exception e) {
                    e.printStackTrace();
                    return null;
                }
            }
        });
    }

    public static void E(Map<String, String> map, c<com.ximalaya.ting.lite.main.model.rank.e> cVar) {
        baseGetRequest(e.aad().aek(), map, cVar, new CommonRequestM.b<com.ximalaya.ting.lite.main.model.rank.e>() { // from class: com.ximalaya.ting.lite.main.d.a.26
            @Override // com.ximalaya.ting.android.host.manager.request.CommonRequestM.b
            /* JADX INFO: renamed from: nI, reason: merged with bridge method [inline-methods] */
            public com.ximalaya.ting.lite.main.model.rank.e success(String str) throws Exception {
                return com.ximalaya.ting.lite.main.model.rank.e.create(str);
            }
        });
    }
}
