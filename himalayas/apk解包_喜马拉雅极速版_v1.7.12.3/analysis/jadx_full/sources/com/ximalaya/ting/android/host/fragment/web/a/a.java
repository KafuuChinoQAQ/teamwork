package com.ximalaya.ting.android.host.fragment.web.a;

import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.provider.MediaStore;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import com.google.gson.Gson;
import com.sina.weibo.sdk.auth.Oauth2AccessToken;
import com.ximalaya.ting.android.framework.g.g;
import com.ximalaya.ting.android.framework.g.k;
import com.ximalaya.ting.android.framework.service.DownloadService;
import com.ximalaya.ting.android.framework.view.dialog.j;
import com.ximalaya.ting.android.host.manager.bundleframework.route.a.i;
import com.ximalaya.ting.android.host.manager.c.ab;
import com.ximalaya.ting.android.host.util.a.h;
import com.ximalaya.ting.android.host.util.a.l;
import com.ximalaya.ting.android.host.util.p;
import com.ximalaya.ting.android.host.util.u;
import com.ximalaya.ting.android.opensdk.util.m;
import com.ximalaya.ting.android.player.n;
import com.ximalaya.ting.android.xmtrace.PluginAgent;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class a extends c {
    private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;
    private static final org.a.a.a.InterfaceC0333a ajc$tjp_1 = null;
    private boolean bKd;

    static {
        ajc$preClinit();
    }

    private static void ajc$preClinit() {
        org.a.b.b.b bVar = new org.a.b.b.b("JSAppModule.java", a.class);
        ajc$tjp_0 = bVar.a("method-call", bVar.b("1", com.ximalaya.ting.android.host.model.ad.c.TYPE_TOUTIAO_SHOW, "com.ximalaya.ting.android.framework.view.dialog.MyProgressDialog", "", "", "", "void"), 549);
        ajc$tjp_1 = bVar.a("method-call", bVar.b("401", com.ximalaya.ting.android.host.model.ad.c.TYPE_TOUTIAO_SHOW, "com.ximalaya.ting.android.host.manager.bundleframework.route.action.live.ILiveFunctionAction$ISendGift", "", "", "", "void"), 749);
    }

    public a(Context context, com.ximalaya.ting.android.host.fragment.web.a.InterfaceC0208a interfaceC0208a) {
        super(context, interfaceC0208a);
        this.bKd = false;
    }

    public String getPhoneInfo() {
        com.ximalaya.ting.android.routeservice.service.b.a aVarAkW = com.ximalaya.ting.android.opensdk.httputil.util.freeflow.a.akW();
        String strXj = aVarAkW != null ? aVarAkW.Xj() : null;
        String subscriberId = "";
        try {
            subscriberId = ((TelephonyManager) this.mContext.getSystemService("phone")).getSubscriberId();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return "{mdn:\"" + strXj + "\" ,imsi:\"" + subscriberId + "\"}";
    }

    public String appReady() {
        String strA = "";
        if (com.ximalaya.ting.android.host.manager.a.c.SI() && this.bIS.getUrl() != null) {
            strA = com.ximalaya.ting.android.host.manager.login.c.a(com.ximalaya.ting.android.host.manager.a.c.SH().SL(), com.ximalaya.ting.android.host.manager.a.c.getUid(), null, !Uri.parse(this.bIS.getUrl()).getHost().contains("ximalaya.com"));
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("platform", "android");
            jSONObject.put(com.ximalaya.ting.android.hybridview.e.a.cHK, com.ximalaya.ting.android.host.util.a.c.getVersion(this.mContext));
            jSONObject.put("platformVersion", l.ZW());
            jSONObject.put("deviceId", com.ximalaya.ting.android.host.util.a.c.getDeviceToken(this.mContext));
            if (com.ximalaya.ting.android.host.manager.a.c.SI()) {
                jSONObject.put(Oauth2AccessToken.KEY_UID, com.ximalaya.ting.android.host.manager.a.c.SH().SL().getUid());
                jSONObject.put("token", strA);
            }
            jSONObject.put("idfa", "");
            return jSONObject.toString();
        } catch (JSONException e) {
            e.printStackTrace();
            return "";
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Z(String str, final String str2) {
        if (!this.bKd) {
            try {
                i.UV().Ut().dv(this.mContext);
                this.bKd = true;
            } catch (Exception e) {
                e.printStackTrace();
                return;
            }
        }
        ab.bYh = false;
        try {
            i.UV().Ut().a(str, this.mContext, new com.ximalaya.ting.android.host.manager.bundleframework.route.action.f.a() { // from class: com.ximalaya.ting.android.host.fragment.web.a.a.1
            });
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public void aliVeriFace(final String str, final String str2) {
        com.ximalaya.ting.android.xmutil.d.i("JSBaseModule", "aliveriface invoked");
        try {
            i.g(new i.a() { // from class: com.ximalaya.ting.android.host.fragment.web.a.a.2
                @Override // com.ximalaya.ting.android.host.manager.bundleframework.route.a.i.a
                public void a(com.ximalaya.ting.android.host.manager.bundleframework.model.a aVar) {
                    com.ximalaya.ting.android.xmutil.d.i("JSBaseModule", "onInstallSuccess invoked");
                    if (com.ximalaya.ting.android.host.manager.bundleframework.a.bZD.bundleName.equals(aVar.bundleName)) {
                        i.a(this);
                        a.this.Z(str, str2);
                    }
                }
            });
        } catch (Exception e) {
            com.ximalaya.ting.android.xmutil.d.i("JSBaseModule", "exception occured");
            e.printStackTrace();
        }
    }

    public void b(String str, String str2, final List<com.ximalaya.ting.android.host.model.v.a> list) {
        List<com.ximalaya.ting.android.host.model.v.a> listFromJsonArray = null;
        if (!TextUtils.isEmpty(str2)) {
            try {
                str2 = URLDecoder.decode(str2, "utf-8");
                listFromJsonArray = com.ximalaya.ting.android.host.model.v.a.fromJsonArray(str2);
                for (com.ximalaya.ting.android.host.model.v.a aVar : listFromJsonArray) {
                    if (aVar.getStatus() == 0 && !TextUtils.isEmpty(aVar.getDownloadUrl())) {
                        list.add(aVar);
                    }
                    P(list);
                }
            } catch (UnsupportedEncodingException e) {
                e.printStackTrace();
                com.ximalaya.ting.android.xmutil.d.e(e);
            }
        }
        if (listFromJsonArray == null) {
            try {
                X(str2, str);
                return;
            } catch (Exception e2) {
                e2.printStackTrace();
                com.ximalaya.ting.android.xmutil.d.e(e2);
                return;
            }
        }
        ArrayList arrayList = new ArrayList();
        Map<String, Integer> map = new HashMap<>();
        try {
            map = com.ximalaya.ting.android.host.manager.k.a.VM().getMap();
        } catch (Exception unused) {
            this.bIS.Os().N(O(list));
        }
        try {
            for (com.ximalaya.ting.android.host.model.v.a aVar2 : list) {
                boolean zAr = h.ar(this.mContext, aVar2.getPackageName());
                boolean zJE = u.jE(aVar2.getTitle() + ".apk");
                int iFu = com.ximalaya.ting.android.host.manager.k.a.VM().fu(aVar2.getDownloadUrl());
                if (iFu == 8 || iFu == 0 || iFu == 2) {
                    aVar2.setStatus(5);
                }
                if (zAr) {
                    aVar2.setStatus(4);
                } else if (zJE) {
                    aVar2.setStatus(3);
                }
                for (Map.Entry<String, Integer> entry : map.entrySet()) {
                    if (aVar2.getDownloadUrl().trim().equals(entry.getKey().trim())) {
                        if (zJE) {
                            if (entry.getValue() != null) {
                                aVar2.setDownloadPrecent(entry.getValue().intValue());
                            }
                            aVar2.setStatus(3);
                        } else {
                            if (entry.getValue() != null) {
                                aVar2.setDownloadPrecent(entry.getValue().intValue());
                            }
                            aVar2.setStatus(2);
                        }
                    }
                }
                if (aVar2.getStatus() != 0) {
                    arrayList.add(aVar2);
                }
            }
            X(URLEncoder.encode(new Gson().toJson(arrayList), "utf-8"), str);
        } catch (Exception e3) {
            try {
                X(new Gson().toJson(arrayList), str);
            } catch (Exception e4) {
                e3.printStackTrace();
                com.ximalaya.ting.android.xmutil.d.e(e4);
            }
            e3.printStackTrace();
            com.ximalaya.ting.android.xmutil.d.e(e3);
        }
        try {
            com.ximalaya.ting.android.host.manager.k.a.VM().b(new com.ximalaya.ting.android.framework.c.e() { // from class: com.ximalaya.ting.android.host.fragment.web.a.a.3
                @Override // com.ximalaya.ting.android.framework.c.e
                public void eT(String str3) {
                    for (com.ximalaya.ting.android.host.model.v.a aVar3 : list) {
                        if (aVar3.getDownloadUrl().trim().equals(str3)) {
                            aVar3.setStatus(1);
                        }
                    }
                }
            });
        } catch (Exception e5) {
            e5.printStackTrace();
            com.ximalaya.ting.android.xmutil.d.e(e5);
        }
    }

    private List<com.ximalaya.ting.android.host.model.v.a> O(List<com.ximalaya.ting.android.host.model.v.a> list) {
        List<DownloadService.a> list2;
        if (list == null || list.size() == 0) {
            return list;
        }
        try {
            list2 = (List) new Gson().fromJson(m.fr(this.mContext).getString("download_task_his"), new com.google.gson.c.a<List<DownloadService.a>>() { // from class: com.ximalaya.ting.android.host.fragment.web.a.a.4
            }.getType());
        } catch (Exception e) {
            e.printStackTrace();
            list2 = null;
        }
        if (list2 == null || list2.size() == 0) {
            return list;
        }
        for (com.ximalaya.ting.android.host.model.v.a aVar : list) {
            for (DownloadService.a aVar2 : list2) {
                if (String.valueOf(aVar.getId()).equals(aVar2.gameId)) {
                    aVar.setStatus(5);
                    aVar.setDownloadPrecent((int) aVar2.bvN);
                }
            }
        }
        return list;
    }

    public void P(List<com.ximalaya.ting.android.host.model.v.a> list) {
        for (int i = 0; i < list.size() - 1; i++) {
            for (int size = list.size() - 1; size > i; size--) {
                if (list.get(size).getId() == list.get(i).getId()) {
                    list.remove(size);
                }
            }
        }
    }

    public void launchApk(String str, String str2) {
        com.ximalaya.ting.android.host.model.v.a aVarFromJsonObj;
        try {
            str2 = URLDecoder.decode(str2, "utf-8");
            aVarFromJsonObj = com.ximalaya.ting.android.host.model.v.a.fromJsonObj(str2);
        } catch (Exception e) {
            e.printStackTrace();
            com.ximalaya.ting.android.xmutil.d.e(e);
            aVarFromJsonObj = null;
        }
        if (aVarFromJsonObj != null) {
            h.g(this.mActivity, aVarFromJsonObj.getPackageName());
            try {
                X(URLEncoder.encode(str2, "UTF-8"), str);
            } catch (UnsupportedEncodingException e2) {
                e2.printStackTrace();
                com.ximalaya.ting.android.xmutil.d.e(e2);
            }
        }
    }

    public void browse(String str) {
        com.ximalaya.ting.android.xmutil.d.d("JSBaseModule", "browse IN:" + str);
        try {
            str = URLDecoder.decode(str, "UTF-8");
        } catch (UnsupportedEncodingException e) {
            e.printStackTrace();
        }
        com.ximalaya.ting.android.xmutil.d.d("JSBaseModule", "url:" + str);
        try {
            if (!TextUtils.isEmpty(str)) {
                Intent intent = new Intent("android.intent.action.VIEW");
                intent.setData(Uri.parse(str));
                this.bIS.startActivity(intent);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
            try {
                Intent intent2 = new Intent("android.intent.action.VIEW");
                intent2.setData(Uri.parse(str));
                intent2.setClassName("com.android.browser", "com.android.browser.BrowserActivity");
                this.bIS.startActivity(intent2);
            } catch (Exception e3) {
                e3.printStackTrace();
            }
        }
        com.ximalaya.ting.android.xmutil.d.d("JSBaseModule", "browse OUT");
    }

    public void passCookie(String str) {
        com.ximalaya.ting.android.xmutil.d.log("WebFragment : 通过js获得到的cookie的值 " + str);
        com.ximalaya.ting.android.routeservice.service.b.a aVarAkW = com.ximalaya.ting.android.opensdk.httputil.util.freeflow.a.akW();
        if (aVarAkW != null) {
            aVarAkW.passCookie(str);
        }
    }

    public void login(final String str) {
        com.ximalaya.ting.android.xmutil.d.d("JSBaseModule", "login IN");
        String url = this.bIS.getUrl();
        final boolean zContains = Uri.parse(url).getHost().contains("ximalaya.com");
        url.contains("hotline");
        if (com.ximalaya.ting.android.host.manager.a.c.SI()) {
            HashMap map = new HashMap();
            map.put("device", "android");
            map.put(Oauth2AccessToken.KEY_UID, com.ximalaya.ting.android.host.manager.a.c.getUid() + "");
            try {
                i.UU().UF().d(map, new com.ximalaya.ting.android.opensdk.b.c<com.ximalaya.ting.android.host.model.l.c>() { // from class: com.ximalaya.ting.android.host.fragment.web.a.a.5
                    @Override // com.ximalaya.ting.android.opensdk.b.c
                    public void onError(int i, String str2) {
                    }

                    @Override // com.ximalaya.ting.android.opensdk.b.c
                    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                    public void onSuccess(final com.ximalaya.ting.android.host.model.l.c cVar) {
                        if (cVar == null) {
                            return;
                        }
                        com.ximalaya.ting.android.host.manager.login.c.a(com.ximalaya.ting.android.host.manager.a.c.SH().SL(), cVar.uid, new com.ximalaya.ting.android.opensdk.b.c<String>() { // from class: com.ximalaya.ting.android.host.fragment.web.a.a.5.1
                            @Override // com.ximalaya.ting.android.opensdk.b.c
                            public void onSuccess(String str2) {
                                JSONObject jSONObject = new JSONObject();
                                try {
                                    jSONObject.put(Oauth2AccessToken.KEY_UID, cVar.uid + "");
                                    if (com.ximalaya.ting.android.host.manager.a.c.SH().SL() != null && !TextUtils.isEmpty(str2)) {
                                        jSONObject.put("token", str2);
                                    }
                                    jSONObject.put("nickName", cVar.nickname + "");
                                    jSONObject.put("imgUrl", cVar.mobileLargeLogo + "");
                                } catch (JSONException e) {
                                    e.printStackTrace();
                                }
                                try {
                                    a.this.X(URLEncoder.encode(jSONObject.toString(), "utf-8"), str);
                                } catch (Exception e2) {
                                    e2.printStackTrace();
                                }
                            }

                            @Override // com.ximalaya.ting.android.opensdk.b.c
                            public void onError(int i, String str2) {
                                JSONObject jSONObject = new JSONObject();
                                try {
                                    jSONObject.put(Oauth2AccessToken.KEY_UID, cVar.uid + "");
                                    jSONObject.put("nickName", cVar.nickname + "");
                                    jSONObject.put("imgUrl", cVar.mobileLargeLogo + "");
                                } catch (JSONException e) {
                                    e.printStackTrace();
                                }
                                try {
                                    a.this.X(URLEncoder.encode(jSONObject.toString(), "utf-8"), str);
                                } catch (Exception e2) {
                                    e2.printStackTrace();
                                }
                            }
                        }, !zContains);
                    }
                });
            } catch (Exception e) {
                e.printStackTrace();
            }
        } else {
            com.ximalaya.ting.android.host.manager.a.c.bWQ = url;
            com.ximalaya.ting.android.host.manager.a.c.H(this.mContext, 1);
        }
        com.ximalaya.ting.android.xmutil.d.d("JSBaseModule", "login OUT");
    }

    public void getNetworkStatus(String str) {
        com.ximalaya.ting.android.xmutil.d.d("JSBaseModule", "getNetworkStatus：获取网络类型");
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("networkType", com.ximalaya.ting.android.host.util.c.c.eE(this.mContext).toLowerCase());
        } catch (JSONException e) {
            e.printStackTrace();
        }
        try {
            X(URLEncoder.encode(jSONObject.toString(), "utf-8"), str);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public void saveImage(String str) {
        final j jVar = new j(this.mActivity);
        jVar.setTitle("保存图片");
        jVar.setMessage("请稍等...");
        org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, jVar);
        try {
            jVar.show();
            PluginAgent.aspectOf().afterDialogShow(aVarA);
            try {
                String strDecode = URLDecoder.decode(str, "utf-8");
                Uri uri = Uri.parse(strDecode);
                if (!"http".equals(uri.getScheme()) && !"https".equals(uri.getScheme())) {
                    File file = new File(strDecode);
                    if (file.exists()) {
                        try {
                            MediaStore.Images.Media.insertImage(this.mContext.getContentResolver(), file.getAbsolutePath(), "喜马拉雅", "");
                        } catch (FileNotFoundException e) {
                            e.printStackTrace();
                        }
                        this.mContext.sendBroadcast(new Intent("android.intent.action.MEDIA_SCANNER_SCAN_FILE", com.ximalaya.ting.android.framework.g.j.fromFile(file)));
                    }
                    jVar.dismiss();
                    return;
                }
                com.ximalaya.ting.android.framework.c.h.bZ(this.mContext).a(strDecode, new com.ximalaya.ting.android.framework.c.h.a() { // from class: com.ximalaya.ting.android.host.fragment.web.a.a.6
                    @Override // com.ximalaya.ting.android.framework.c.h.a
                    public void e(String str2, Bitmap bitmap) throws Throwable {
                        jVar.cancel();
                        int iLastIndexOf = str2.lastIndexOf(46);
                        if (iLastIndexOf == -1) {
                            return;
                        }
                        String str3 = n.jr(str2) + str2.substring(iLastIndexOf);
                        String str4 = p.ZA().JN() + "/" + str3;
                        File fileFD = k.fD(str4);
                        try {
                            com.ximalaya.ting.android.framework.g.c.bvZ = 100;
                            boolean zB = com.ximalaya.ting.android.framework.g.c.b(bitmap, str4, str3);
                            com.ximalaya.ting.android.framework.g.c.bvZ = 70;
                            if (zB) {
                                MediaStore.Images.Media.insertImage(a.this.mContext.getContentResolver(), fileFD.getAbsolutePath(), "喜马拉雅", "");
                                a.this.mContext.sendBroadcast(new Intent("android.intent.action.MEDIA_SCANNER_SCAN_FILE", com.ximalaya.ting.android.framework.g.j.fromFile(fileFD)));
                                g.fA("保存成功");
                            } else {
                                a.this.gp("保存失败");
                            }
                        } catch (IOException e2) {
                            e2.printStackTrace();
                        }
                    }
                });
            } catch (UnsupportedEncodingException e2) {
                jVar.dismiss();
                e2.printStackTrace();
                gp("保存失败");
            }
        } catch (Throwable th) {
            PluginAgent.aspectOf().afterDialogShow(aVarA);
            throw th;
        }
    }

    public void sendGift(final String str, String str2) {
        if (this.bIS == null || !this.bIS.IX()) {
            return;
        }
        try {
            final long j = Long.parseLong(URLDecoder.decode(str2, "utf-8"));
            com.ximalaya.ting.android.host.manager.bundleframework.route.action.e.a.InterfaceC0228a interfaceC0228aA = i.UQ().UC().a(this.mActivity, j, new com.ximalaya.ting.android.host.manager.bundleframework.route.action.e.a.b() { // from class: com.ximalaya.ting.android.host.fragment.web.a.a.7
            });
            try {
                interfaceC0228aA.show();
            } finally {
                if (interfaceC0228aA instanceof Dialog) {
                    PluginAgent.aspectOf().afterDialogShow(org.a.b.b.b.a(ajc$tjp_1, this, interfaceC0228aA));
                }
            }
        } catch (Exception e) {
            if (com.ximalaya.ting.android.opensdk.a.b.isDebug) {
                g.fz("" + e);
            }
            e.printStackTrace();
        }
    }

    public void getUserListenData(final String str) {
        if (this.bIS == null || !this.bIS.IX()) {
            return;
        }
        com.ximalaya.ting.android.host.manager.statistic.j.a(this.bIS.getContext(), new com.ximalaya.ting.android.host.manager.statistic.j.b() { // from class: com.ximalaya.ting.android.host.fragment.web.a.a.8
            @Override // com.ximalaya.ting.android.host.manager.statistic.j.b
            public void gv(String str2) {
                String str3 = "{\"ret\":0,\"msg\":\"\",\"data\":{\"onDayListenTime\":" + str2 + ",\"dailyListeningTask\":" + com.ximalaya.ting.android.host.c.p.RD().cX(a.this.bIS.getContext()) + "}}";
                try {
                    com.ximalaya.ting.android.host.c.e.log("js获取时长=" + str3);
                    a.this.X(URLEncoder.encode(str3, "utf-8"), str);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
    }
}
