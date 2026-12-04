package com.ximalaya.ting.android.host.fragment.web.a;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import com.google.gson.Gson;
import com.ximalaya.ting.android.framework.g.j;
import com.ximalaya.ting.android.framework.service.DownloadService;
import com.ximalaya.ting.android.host.util.a.l;
import com.ximalaya.ting.android.host.util.p;
import com.ximalaya.ting.android.opensdk.util.m;
import java.io.File;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class d extends c {
    public d(Context context, com.ximalaya.ting.android.host.fragment.web.a.InterfaceC0208a interfaceC0208a) {
        super(context, interfaceC0208a);
    }

    public void c(String str, String str2, List<com.ximalaya.ting.android.host.model.v.a> list) {
        try {
            com.ximalaya.ting.android.host.model.v.a aVarFromJsonObj = com.ximalaya.ting.android.host.model.v.a.fromJsonObj(URLDecoder.decode(str2, "utf-8"));
            if (aVarFromJsonObj == null) {
                return;
            }
            if (com.ximalaya.ting.android.host.manager.k.a.VM().fu(aVarFromJsonObj.getDownloadUrl()) == 2) {
                aVarFromJsonObj.setStatus(5);
                return;
            }
            if (com.ximalaya.ting.android.host.manager.k.a.VM().VQ() == null) {
                DownloadService.a aVarGz = gz(aVarFromJsonObj.getDownloadUrl());
                if (aVarGz != null) {
                    aVarFromJsonObj.setDownloadPrecent(gA(aVarFromJsonObj.getDownloadUrl()));
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(aVarGz);
                    com.ximalaya.ting.android.host.manager.k.a.VM().g(this.mActivity, arrayList);
                }
            } else if (com.ximalaya.ting.android.host.manager.k.a.VM().VQ().fv(aVarFromJsonObj.getDownloadUrl()) == null) {
                DownloadService.a aVarGz2 = gz(aVarFromJsonObj.getDownloadUrl());
                aVarFromJsonObj.setDownloadPrecent(gA(aVarFromJsonObj.getDownloadUrl()));
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(aVarGz2);
                com.ximalaya.ting.android.host.manager.k.a.VM().g(this.mActivity, arrayList2);
            } else {
                m.fr(this.mActivity).jW(aVarFromJsonObj.getTitle() + aVarFromJsonObj.getId());
                com.ximalaya.ting.android.host.manager.k.a.VM().ft(aVarFromJsonObj.getDownloadUrl());
            }
            Map<String, Integer> map = new HashMap<>();
            try {
                map = com.ximalaya.ting.android.host.manager.k.a.VM().getMap();
            } catch (Exception e) {
                e.printStackTrace();
                com.ximalaya.ting.android.xmutil.d.e(e);
            }
            for (com.ximalaya.ting.android.host.model.v.a aVar : list) {
                if (aVar.getDownloadUrl().trim().equals(aVarFromJsonObj.getDownloadUrl().trim())) {
                    aVar.setStatus(2);
                    aVarFromJsonObj.setStatus(2);
                }
            }
            for (Map.Entry<String, Integer> entry : map.entrySet()) {
                if (aVarFromJsonObj.getDownloadUrl().trim().equals(entry.getKey().trim())) {
                    aVarFromJsonObj.setStatus(2);
                    if (entry.getValue() != null) {
                        aVarFromJsonObj.setDownloadPrecent(entry.getValue().intValue());
                    }
                }
            }
            X(URLEncoder.encode(new Gson().toJson(aVarFromJsonObj), "utf-8"), str);
        } catch (Exception e2) {
            e2.printStackTrace();
            com.ximalaya.ting.android.xmutil.d.e(e2);
        }
    }

    private DownloadService.a gz(String str) {
        List<DownloadService.a> list;
        try {
            list = (List) new Gson().fromJson(m.fr(this.mContext).getString("download_task_his"), new com.google.gson.c.a<List<DownloadService.a>>() { // from class: com.ximalaya.ting.android.host.fragment.web.a.d.1
            }.getType());
        } catch (Exception e) {
            e.printStackTrace();
            list = null;
        }
        if (list == null || list.size() == 0) {
            return null;
        }
        for (DownloadService.a aVar : list) {
            if (str.equals(aVar.url)) {
                return aVar;
            }
        }
        return null;
    }

    private int gA(String str) {
        long j = m.fr(this.mContext).getLong(str + "fileSize");
        long j2 = m.fr(this.mContext).getLong(str);
        if (j == -1 || j == 0 || j2 == -1) {
            return 0;
        }
        return (int) ((j2 * 100) / j);
    }

    public void d(String str, String str2, List<com.ximalaya.ting.android.host.model.v.a> list) {
        try {
            com.ximalaya.ting.android.host.model.v.a aVarFromJsonObj = com.ximalaya.ting.android.host.model.v.a.fromJsonObj(URLDecoder.decode(str2, "utf-8"));
            if (aVarFromJsonObj != null && !TextUtils.isEmpty(aVarFromJsonObj.getDownloadUrl())) {
                com.ximalaya.ting.android.host.manager.k.a.VM().fs(aVarFromJsonObj.getDownloadUrl());
                for (com.ximalaya.ting.android.host.model.v.a aVar : list) {
                    if (aVar != null && !TextUtils.isEmpty(aVar.getDownloadUrl()) && aVar.getDownloadUrl().trim().equals(aVarFromJsonObj.getDownloadUrl().trim())) {
                        aVar.setStatus(5);
                    }
                }
                aVarFromJsonObj.setStatus(5);
                m.fr(this.mContext).j(aVarFromJsonObj.getTitle() + aVarFromJsonObj.getId(), true);
                X(URLEncoder.encode(new Gson().toJson(aVarFromJsonObj), "utf-8"), str);
            }
        } catch (UnsupportedEncodingException e) {
            e.printStackTrace();
            com.ximalaya.ting.android.xmutil.d.e(e);
        }
    }

    public void e(final String str, String str2, List<com.ximalaya.ting.android.host.model.v.a> list) {
        com.ximalaya.ting.android.host.manager.k.a.VM().init(this.mActivity);
        if (this.mActivity == null || this.mActivity.isFinishing()) {
            return;
        }
        try {
            final com.ximalaya.ting.android.host.model.v.a aVarFromJsonObj = com.ximalaya.ting.android.host.model.v.a.fromJsonObj(URLDecoder.decode(str2, "utf-8"));
            if (aVarFromJsonObj == null) {
                return;
            }
            aVarFromJsonObj.setStatus(2);
            for (com.ximalaya.ting.android.host.model.v.a aVar : list) {
                if (aVar.getDownloadUrl() != null && aVar.getDownloadUrl().trim().equals(aVarFromJsonObj.getDownloadUrl().trim())) {
                    aVar.setStatus(2);
                }
            }
            final String strEncode = URLEncoder.encode(new Gson().toJson(aVarFromJsonObj), "utf-8");
            if (!com.ximalaya.ting.android.xmutil.f.fP(this.mContext)) {
                if ("1".equals(aVarFromJsonObj.getDownloadType())) {
                    al(this.mContext, aVarFromJsonObj.getDownloadUrl());
                    return;
                }
                try {
                    a(aVarFromJsonObj, URLDecoder.decode(strEncode, "utf-8"), str);
                    return;
                } catch (UnsupportedEncodingException e) {
                    e.printStackTrace();
                    com.ximalaya.ting.android.xmutil.d.e(e);
                    return;
                }
            }
            com.ximalaya.ting.android.host.util.c.a.a(new com.ximalaya.ting.android.framework.view.dialog.a.InterfaceC0193a() { // from class: com.ximalaya.ting.android.host.fragment.web.a.d.2
                @Override // com.ximalaya.ting.android.framework.view.dialog.a.InterfaceC0193a
                public void Li() {
                    if (!"1".equals(aVarFromJsonObj.getDownloadType())) {
                        try {
                            d.this.a(aVarFromJsonObj, URLDecoder.decode(strEncode, "utf-8"), str);
                            return;
                        } catch (UnsupportedEncodingException e2) {
                            e2.printStackTrace();
                            com.ximalaya.ting.android.xmutil.d.e(e2);
                            return;
                        }
                    }
                    d.al(d.this.mContext, aVarFromJsonObj.getDownloadUrl());
                }
            }, (com.ximalaya.ting.android.framework.view.dialog.a.InterfaceC0193a) null);
        } catch (Exception e2) {
            e2.printStackTrace();
            com.ximalaya.ting.android.xmutil.d.e(e2);
        }
    }

    public void installApk(String str, String str2) {
        try {
            com.ximalaya.ting.android.host.model.v.a aVarFromJsonObj = com.ximalaya.ting.android.host.model.v.a.fromJsonObj(URLDecoder.decode(str2, "utf-8"));
            if (aVarFromJsonObj == null) {
                return;
            }
            String str3 = null;
            if (p.ZA().JK() != null && p.ZA().JK().size() > 0) {
                str3 = p.ZA().JK().get(0);
            }
            if (f(this.mActivity, new File(str3 + "/files/update", aVarFromJsonObj.getTitle() + ".apk"))) {
                aVarFromJsonObj.setStatus(4);
            } else {
                aVarFromJsonObj.setStatus(3);
            }
            X(URLEncoder.encode(str2, "UTF-8"), str);
        } catch (UnsupportedEncodingException e) {
            e.printStackTrace();
            com.ximalaya.ting.android.xmutil.d.e(e);
        }
    }

    private boolean f(Context context, File file) {
        if (file != null) {
            try {
                if (file.exists()) {
                    Intent intent = new Intent("android.intent.action.VIEW");
                    intent.addFlags(268435456);
                    if (Build.VERSION.SDK_INT >= 24) {
                        intent.setFlags(1);
                    }
                    intent.setDataAndType(j.fromFile(file), "application/vnd.android.package-archive");
                    context.startActivity(intent);
                    return l.j(context, intent);
                }
            } catch (Exception unused) {
                return false;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(com.ximalaya.ting.android.host.model.v.a aVar, String str, String str2) {
        if (aVar == null || this.mActivity == null || this.mActivity.isFinishing()) {
            return;
        }
        Intent intent = new Intent(this.mActivity, (Class<?>) DownloadService.class);
        intent.putExtra("game_id", aVar.getId() + "");
        intent.putExtra("download_url", aVar.getDownloadUrl());
        intent.putExtra("isAutoNotifyInstall", true);
        intent.putExtra("file_name", aVar.getTitle());
        intent.putExtra(DownloadService.bvv, true);
        intent.putExtra(DownloadService.bvx, aVar.getId() + aVar.getTitle() + "");
        this.mActivity.startService(intent);
        try {
            X(URLEncoder.encode(str, "UTF-8"), str2);
        } catch (UnsupportedEncodingException e) {
            e.printStackTrace();
        }
    }

    public static void al(Context context, String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            Intent intent = new Intent();
            intent.setAction("android.intent.action.VIEW");
            intent.setData(Uri.parse(str));
            context.startActivity(intent);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
