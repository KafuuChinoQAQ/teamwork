package com.ximalaya.ting.android.host.manager.k;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.text.TextUtils;
import com.google.gson.Gson;
import com.ximalaya.ting.android.framework.c.e;
import com.ximalaya.ting.android.framework.c.g;
import com.ximalaya.ting.android.framework.g.k;
import com.ximalaya.ting.android.framework.service.DownloadService;
import com.ximalaya.ting.android.host.MainApplication;
import com.ximalaya.ting.android.host.manager.bundleframework.route.a.i;
import com.ximalaya.ting.android.host.util.c.c;
import com.ximalaya.ting.android.opensdk.util.m;
import com.ximalaya.ting.android.xmutil.f;
import java.io.File;
import java.io.UnsupportedEncodingException;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.URLDecoder;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes2.dex */
public class a implements g {
    private DownloadService cbL;
    private Context mContext;
    private boolean cbK = false;
    private e bvB = null;
    private ServiceConnection cbM = new ServiceConnection() { // from class: com.ximalaya.ting.android.host.manager.k.a.1
        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            a.this.cbK = false;
            a.this.cbL.b(a.this);
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            a.this.cbK = true;
            a.this.cbL = ((DownloadService.Binder) iBinder).Kr();
            a.this.cbL.a(a.this);
            a.this.VO();
        }
    };
    private List<g> cbN = new CopyOnWriteArrayList();

    @Override // com.ximalaya.ting.android.framework.c.g
    public void Jt() {
    }

    @Override // com.ximalaya.ting.android.framework.c.g
    public void eU(String str) {
    }

    @Override // com.ximalaya.ting.android.framework.c.g
    public void eV(String str) {
    }

    @Override // com.ximalaya.ting.android.framework.c.g
    public void eW(String str) {
    }

    @Override // com.ximalaya.ting.android.framework.c.g
    public void eX(String str) {
    }

    /* JADX INFO: renamed from: com.ximalaya.ting.android.host.manager.k.a$a, reason: collision with other inner class name */
    private static class C0233a {
        private static final a cbS = new a();
    }

    public static a VM() {
        return C0233a.cbS;
    }

    public void init(Context context) {
        if (context == null) {
            return;
        }
        this.mContext = context.getApplicationContext();
        Context context2 = this.mContext;
        context2.bindService(new Intent(context2, (Class<?>) DownloadService.class), this.cbM, 1);
    }

    public Map<String, Integer> getMap() {
        return this.cbL.Kp();
    }

    public void b(e eVar) {
        if (!VN()) {
            this.bvB = eVar;
        } else {
            this.cbL.a(eVar);
        }
    }

    private boolean VN() {
        if (this.cbK && this.cbL != null) {
            return true;
        }
        init(this.mContext);
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void VO() {
        for (int i = 0; i < this.cbN.size(); i++) {
            this.cbL.a(this.cbN.get(i));
            this.cbN.get(i).Jt();
        }
        this.cbN.clear();
        e eVar = this.bvB;
        if (eVar != null) {
            this.cbL.a(eVar);
            this.bvB = null;
        }
    }

    public int fu(String str) {
        if (VN()) {
            return this.cbL.fu(str);
        }
        return 3;
    }

    public void fs(String str) {
        if (VN()) {
            this.cbL.fs(str);
        }
    }

    public void ft(String str) {
        if (!VN()) {
            hM(str);
        } else {
            this.cbL.ft(str);
        }
    }

    public String hL(String str) {
        int iFu = fu(str);
        if (iFu == 8) {
            return "继续下载";
        }
        switch (iFu) {
            case 0:
                return "已下载";
            case 1:
                return "暂停下载";
            case 2:
                return "重试";
            case 3:
                return "立即下载";
            default:
                return "立即下载";
        }
    }

    public void d(final String str, final String str2, final int i) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (c.la(0)) {
            com.ximalaya.ting.android.host.util.c.a.a(new com.ximalaya.ting.android.framework.view.dialog.a.InterfaceC0193a() { // from class: com.ximalaya.ting.android.host.manager.k.a.2
                @Override // com.ximalaya.ting.android.framework.view.dialog.a.InterfaceC0193a
                public void Li() {
                    try {
                        a.this.e(URLDecoder.decode(str, "utf-8"), str2, i);
                    } catch (UnsupportedEncodingException e) {
                        e.printStackTrace();
                    }
                }
            }, (com.ximalaya.ting.android.framework.view.dialog.a.InterfaceC0193a) null);
            return;
        }
        try {
            e(URLDecoder.decode(str, "utf-8"), str2, i);
        } catch (UnsupportedEncodingException e) {
            e.printStackTrace();
        }
    }

    public void hM(String str) {
        d(str, hN(str), 0);
    }

    private String hN(String str) {
        if (TextUtils.isEmpty(str)) {
            return System.currentTimeMillis() + "";
        }
        URL url = null;
        try {
            url = new URL(str);
        } catch (MalformedURLException e) {
            e.printStackTrace();
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        if (url == null) {
            return System.currentTimeMillis() + "";
        }
        String name = new File(url.getPath()).getName();
        if (!TextUtils.isEmpty(name)) {
            return name.length() > 50 ? name.substring(0, 50) : name;
        }
        return System.currentTimeMillis() + "";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e(String str, String str2, int i) {
        Context myApplicationContext = MainApplication.getMyApplicationContext();
        if (myApplicationContext == null || myApplicationContext == null) {
            return;
        }
        Intent intent = new Intent(myApplicationContext, (Class<?>) DownloadService.class);
        intent.putExtra("download_url", str);
        intent.putExtra("isAutoNotifyInstall", true);
        if (!TextUtils.isEmpty(str2)) {
            intent.putExtra("file_name", str2);
        }
        intent.putExtra(DownloadService.bvv, true);
        intent.putExtra(DownloadService.DOWNLOAD_TYPE, i);
        myApplicationContext.startService(intent);
        if (this.cbK) {
            return;
        }
        init(myApplicationContext);
    }

    private void ar(String str, String str2) {
        e(str, str2, 0);
    }

    public void dF(Context context) {
        List<DownloadService.a> list;
        try {
            try {
                list = (List) new Gson().fromJson(m.fr(context).getString("download_task_his"), new com.google.gson.c.a<List<DownloadService.a>>() { // from class: com.ximalaya.ting.android.host.manager.k.a.3
                }.getType());
            } catch (Exception e) {
                e.printStackTrace();
                list = null;
            }
            if (list != null && list.size() != 0) {
                g(context, list);
            }
        } catch (Exception unused) {
        }
    }

    public void g(Context context, final List<DownloadService.a> list) {
        if (list != null && f.fN(context)) {
            if (f.fP(context)) {
                com.ximalaya.ting.android.host.util.c.a.a(new com.ximalaya.ting.android.framework.view.dialog.a.InterfaceC0193a() { // from class: com.ximalaya.ting.android.host.manager.k.a.4
                    @Override // com.ximalaya.ting.android.framework.view.dialog.a.InterfaceC0193a
                    public void Li() {
                        a.this.ae(list);
                    }
                }, (com.ximalaya.ting.android.framework.view.dialog.a.InterfaceC0193a) null);
            } else {
                ae(list);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ae(List<DownloadService.a> list) {
        for (int i = 0; i < list.size(); i++) {
            if (list.get(i) != null) {
                String str = list.get(i).url;
                if (!TextUtils.isEmpty(str)) {
                    ar(str, list.get(i).name);
                }
            }
        }
    }

    public void VP() {
        Map map;
        final m mVarFr = m.fr(this.mContext);
        String string = mVarFr.getString("downloaded_already");
        if (TextUtils.isEmpty(string)) {
            map = null;
        } else {
            try {
                map = (Map) new Gson().fromJson(string, new com.google.gson.c.a<Map<String, String>>() { // from class: com.ximalaya.ting.android.host.manager.k.a.5
                }.getType());
            } catch (Exception e) {
                e.printStackTrace();
                map = null;
            }
        }
        if (map == null || map.entrySet() == null) {
            mVarFr.jW("downloaded_already");
            return;
        }
        Iterator it = map.entrySet().iterator();
        while (it.hasNext()) {
            if (k.fB((String) ((Map.Entry) it.next()).getValue())) {
                it.remove();
            }
        }
        new com.ximalaya.ting.android.opensdk.util.a().a(map, new com.ximalaya.ting.android.opensdk.util.a.InterfaceC0281a<String>() { // from class: com.ximalaya.ting.android.host.manager.k.a.6
            @Override // com.ximalaya.ting.android.opensdk.util.a.InterfaceC0281a
            public void j(Exception exc) {
            }

            @Override // com.ximalaya.ting.android.opensdk.util.a.InterfaceC0281a
            /* JADX INFO: renamed from: fm, reason: merged with bridge method [inline-methods] */
            public void bg(String str) {
                mVarFr.av("downloaded_already", str);
            }
        });
    }

    @Override // com.ximalaya.ting.android.framework.c.g
    public void N(String str, String str2) {
        try {
            i.UU().UF().aq(str, str2);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public DownloadService VQ() {
        return this.cbL;
    }

    public static void release() {
        if (C0233a.cbS == null || C0233a.cbS.cbN == null) {
            return;
        }
        C0233a.cbS.cbN.clear();
    }
}
