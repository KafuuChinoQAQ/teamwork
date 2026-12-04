package com.ximalaya.ting.android.configurecenter;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import com.ximalaya.ting.android.configurecenter.base.IConfigureCenter;
import com.ximalaya.ting.android.configurecenter.base.ICreateSignature;
import com.ximalaya.ting.android.configurecenter.base.IVFetch;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class d implements IConfigureCenter {
    private ICreateSignature bpc;
    private c bpd;

    @IConfigureCenter.Environment
    private int bpi;
    private final CopyOnWriteArrayList<IConfigureCenter.ConfigFetchCallback> bpj;
    private final ConcurrentHashMap<IConfigureCenter.AsyncConfigCallback, a> bpk;
    private com.ximalaya.ting.android.configurecenter.c bpl;
    private com.ximalaya.ting.android.configurecenter.a bpm;
    private Handler bpn;
    private AtomicBoolean bpo;
    private ThreadPoolExecutor bpp;

    private static class e {
        public static d bpv = new d();
    }

    private d() {
        this.bpi = 1;
        this.bpn = new Handler(Looper.getMainLooper());
        this.bpo = new AtomicBoolean(false);
        this.bpd = new c() { // from class: com.ximalaya.ting.android.configurecenter.d.2
            @Override // com.ximalaya.ting.android.configurecenter.d.c
            public void Hy() {
                Iterator it = d.this.bpj.iterator();
                while (it.hasNext()) {
                    ((IConfigureCenter.ConfigFetchCallback) it.next()).onUpdateSuccess();
                }
                for (Map.Entry entry : d.this.bpk.entrySet()) {
                    if (entry.getKey() != null) {
                        ((a) entry.getValue()).bps.set(true);
                        d.this.a((a) entry.getValue());
                    }
                }
            }

            @Override // com.ximalaya.ting.android.configurecenter.d.c
            public void Hz() {
                Iterator it = d.this.bpj.iterator();
                while (it.hasNext()) {
                    ((IConfigureCenter.ConfigFetchCallback) it.next()).onRequestError();
                }
                for (Map.Entry entry : d.this.bpk.entrySet()) {
                    if (entry.getKey() != null) {
                        ((a) entry.getValue()).bps.set(true);
                        d.this.a((a) entry.getValue());
                    }
                }
            }
        };
        this.bpj = new CopyOnWriteArrayList<>();
        this.bpk = new ConcurrentHashMap<>();
        this.bpl = new com.ximalaya.ting.android.configurecenter.c(this.bpd);
        this.bpm = new com.ximalaya.ting.android.configurecenter.a(this.bpd);
    }

    public static d Hu() {
        return e.bpv;
    }

    @Override // com.ximalaya.ting.android.configurecenter.base.IRequest
    public long getLastUpdateTime() {
        return Math.min(this.bpl.getLastUpdateTime(), this.bpm.getLastUpdateTime());
    }

    @Override // com.ximalaya.ting.android.configurecenter.base.IConfigureCenter
    public void switchEnvironment(Context context, int i) {
        if (i != this.bpi) {
            this.bpi = i;
            removeConfigSettings(context);
        }
    }

    @Override // com.ximalaya.ting.android.configurecenter.base.IConfigureCenter
    public IConfigureCenter init(Context context, ICreateSignature iCreateSignature) {
        this.bpc = iCreateSignature;
        com.ximalaya.ting.httpclient.d.atu().a(com.ximalaya.ting.httpclient.e.fQ(context));
        this.bpl.a(iCreateSignature);
        this.bpm.a(iCreateSignature);
        return this;
    }

    private synchronized void Hv() {
        if (this.bpp == null) {
            synchronized (Hu()) {
                if (this.bpp == null) {
                    this.bpp = new ThreadPoolExecutor(0, 1, 1L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new ThreadFactory() { // from class: com.ximalaya.ting.android.configurecenter.d.1
                        @Override // java.util.concurrent.ThreadFactory
                        public Thread newThread(Runnable runnable) {
                            return new Thread(runnable, "configure_center_async_query_thread");
                        }
                    });
                }
            }
        }
    }

    @Override // com.ximalaya.ting.android.configurecenter.base.IConfigureCenter
    public void update(Context context, String... strArr) throws com.ximalaya.ting.android.configurecenter.a.c {
        this.bpo.set(false);
        if (strArr == null || strArr.length <= 0) {
            return;
        }
        Hw();
        this.bpm.bv(context);
        this.bpm.bu(context);
        this.bpl.update(context, strArr);
    }

    @Override // com.ximalaya.ting.android.configurecenter.base.IConfigureCenter
    public void handlePushInfo(Context context, String str) throws com.ximalaya.ting.android.configurecenter.a.c {
        boolean z;
        Hw();
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (jSONObject.optBoolean("triggerPickOff", false)) {
                this.bpm.bu(context);
            }
            boolean zOptBoolean = jSONObject.optBoolean("triggerABTestDiff", false);
            if (zOptBoolean) {
                this.bpm.by(context);
            }
            JSONArray jSONArray = jSONObject.getJSONArray("changeGroupNames");
            if (jSONArray == null || jSONArray.length() <= 0) {
                z = false;
            } else {
                String[] strArr = new String[jSONArray.length()];
                for (int i = 0; i < jSONArray.length(); i++) {
                    strArr[i] = jSONArray.getString(i);
                }
                this.bpl.e(context, strArr);
                z = true;
            }
            if (zOptBoolean && z) {
                this.bpo.set(false);
            } else {
                this.bpo.set(true);
            }
        } catch (JSONException e2) {
            e2.printStackTrace();
        } catch (Exception e3) {
            e3.printStackTrace();
        }
    }

    @Override // com.ximalaya.ting.android.configurecenter.base.IConfigureCenter
    public void registerConfigFetchCallback(IConfigureCenter.ConfigFetchCallback configFetchCallback) {
        if (configFetchCallback != null) {
            this.bpj.add(configFetchCallback);
        }
    }

    @Override // com.ximalaya.ting.android.configurecenter.base.IConfigureCenter
    public void unRegisterConfigFetchCallback(IConfigureCenter.ConfigFetchCallback configFetchCallback) {
        if (configFetchCallback != null) {
            this.bpj.remove(configFetchCallback);
        }
    }

    @Override // com.ximalaya.ting.android.configurecenter.base.IConfigureCenter
    public void removeAsyncConfigCallback(IConfigureCenter.AsyncConfigCallback asyncConfigCallback) {
        this.bpk.remove(asyncConfigCallback);
    }

    @Override // com.ximalaya.ting.android.configurecenter.base.IQuery
    public boolean getBool(String str, String str2, boolean z) {
        try {
            return getBool(str, str2);
        } catch (com.ximalaya.ting.android.configurecenter.a.d unused) {
            return z;
        }
    }

    @Override // com.ximalaya.ting.android.configurecenter.base.IQuery
    public int getInt(String str, String str2, int i) {
        try {
            return getInt(str, str2);
        } catch (com.ximalaya.ting.android.configurecenter.a.d unused) {
            return i;
        }
    }

    @Override // com.ximalaya.ting.android.configurecenter.base.IQuery
    public float getFloat(String str, String str2, float f) {
        try {
            return getFloat(str, str2);
        } catch (com.ximalaya.ting.android.configurecenter.a.d unused) {
            return f;
        }
    }

    @Override // com.ximalaya.ting.android.configurecenter.base.IQuery
    public String getString(String str, String str2, String str3) {
        try {
            return getString(str, str2);
        } catch (com.ximalaya.ting.android.configurecenter.a.d unused) {
            return str3;
        }
    }

    @Override // com.ximalaya.ting.android.configurecenter.base.IQuery
    @Deprecated
    public Enum getEnum(String str, String str2) {
        com.ximalaya.ting.android.configurecenter.b.f fVarI = this.bpl.I(str, str2);
        if (fVarI == null) {
            return null;
        }
        try {
            return fVarI.getEnum();
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // com.ximalaya.ting.android.configurecenter.base.IQuery
    public List getList(String str, String str2) {
        com.ximalaya.ting.android.configurecenter.b.f fVarI = this.bpl.I(str, str2);
        if (fVarI == null) {
            return null;
        }
        try {
            return fVarI.getList();
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // com.ximalaya.ting.android.configurecenter.base.IQuery
    public Map getMap(String str, String str2) {
        com.ximalaya.ting.android.configurecenter.b.f fVarI = this.bpl.I(str, str2);
        if (fVarI == null) {
            return null;
        }
        try {
            return fVarI.getMap();
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // com.ximalaya.ting.android.configurecenter.base.IQuery
    public JSONObject getJson(String str, String str2) {
        String strJ = J(str, str2);
        if (strJ != null) {
            try {
                return new JSONObject(strJ);
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
        com.ximalaya.ting.android.configurecenter.b.f fVarI = this.bpl.I(str, str2);
        if (fVarI == null) {
            return null;
        }
        try {
            return new JSONObject(fVarI.getJson());
        } catch (Exception e3) {
            e3.printStackTrace();
            return null;
        }
    }

    @Override // com.ximalaya.ting.android.configurecenter.base.IQuery
    public String getJsonString(String str, String str2, String str3) {
        String strJ = J(str, str2);
        if (strJ != null) {
            return strJ;
        }
        com.ximalaya.ting.android.configurecenter.b.f fVarI = this.bpl.I(str, str2);
        if (fVarI == null) {
            return str3;
        }
        try {
            return fVarI.getJson();
        } catch (Exception e2) {
            e2.printStackTrace();
            return str3;
        }
    }

    @Override // com.ximalaya.ting.android.configurecenter.base.IQuery
    public com.ximalaya.ting.android.configurecenter.b.f getItemSetting(String str, String str2) {
        return this.bpl.I(str, str2);
    }

    @Override // com.ximalaya.ting.android.configurecenter.base.IQuery
    public boolean getBool(String str, String str2) throws com.ximalaya.ting.android.configurecenter.a.d {
        String strJ = J(str, str2);
        try {
            if (!TextUtils.isEmpty(strJ)) {
                return Boolean.valueOf(strJ).booleanValue();
            }
        } catch (Exception unused) {
        }
        com.ximalaya.ting.android.configurecenter.b.f fVarI = this.bpl.I(str, str2);
        if (fVarI != null) {
            try {
                return fVarI.getBool();
            } catch (Exception unused2) {
                throw new com.ximalaya.ting.android.configurecenter.a.d();
            }
        }
        throw new com.ximalaya.ting.android.configurecenter.a.d();
    }

    @Override // com.ximalaya.ting.android.configurecenter.base.IQuery
    public int getInt(String str, String str2) throws com.ximalaya.ting.android.configurecenter.a.d {
        String strJ = J(str, str2);
        try {
            if (!TextUtils.isEmpty(strJ)) {
                return Integer.valueOf(strJ).intValue();
            }
        } catch (Exception unused) {
        }
        com.ximalaya.ting.android.configurecenter.b.f fVarI = this.bpl.I(str, str2);
        if (fVarI != null) {
            try {
                return fVarI.getInt();
            } catch (Exception unused2) {
                throw new com.ximalaya.ting.android.configurecenter.a.d();
            }
        }
        throw new com.ximalaya.ting.android.configurecenter.a.d();
    }

    @Override // com.ximalaya.ting.android.configurecenter.base.IQuery
    public float getFloat(String str, String str2) throws com.ximalaya.ting.android.configurecenter.a.d {
        String strJ = J(str, str2);
        try {
            if (!TextUtils.isEmpty(strJ)) {
                return Float.valueOf(strJ).floatValue();
            }
        } catch (Exception unused) {
        }
        com.ximalaya.ting.android.configurecenter.b.f fVarI = this.bpl.I(str, str2);
        if (fVarI != null) {
            try {
                return fVarI.getFloat();
            } catch (Exception unused2) {
                throw new com.ximalaya.ting.android.configurecenter.a.d();
            }
        }
        throw new com.ximalaya.ting.android.configurecenter.a.d();
    }

    @Override // com.ximalaya.ting.android.configurecenter.base.IQuery
    public String getString(String str, String str2) throws com.ximalaya.ting.android.configurecenter.a.d {
        String strJ = J(str, str2);
        if (strJ != null) {
            return strJ;
        }
        com.ximalaya.ting.android.configurecenter.b.f fVarI = this.bpl.I(str, str2);
        if (fVarI != null) {
            try {
                return fVarI.getString();
            } catch (Exception unused) {
                throw new com.ximalaya.ting.android.configurecenter.a.d();
            }
        }
        throw new com.ximalaya.ting.android.configurecenter.a.d();
    }

    @Override // com.ximalaya.ting.android.configurecenter.base.IQuery
    public void getBoolByAsync(String str, String str2, IConfigureCenter.AsyncConfigCallback asyncConfigCallback) {
        a(new a(str, str2, asyncConfigCallback, 1));
    }

    @Override // com.ximalaya.ting.android.configurecenter.base.IQuery
    public void getIntByAsync(String str, String str2, IConfigureCenter.AsyncConfigCallback asyncConfigCallback) {
        a(new a(str, str2, asyncConfigCallback, 2));
    }

    @Override // com.ximalaya.ting.android.configurecenter.base.IQuery
    public void getFloatByAsync(String str, String str2, IConfigureCenter.AsyncConfigCallback asyncConfigCallback) {
        a(new a(str, str2, asyncConfigCallback, 3));
    }

    @Override // com.ximalaya.ting.android.configurecenter.base.IQuery
    public void getStringByAsync(String str, String str2, IConfigureCenter.AsyncConfigCallback asyncConfigCallback) {
        a(new a(str, str2, asyncConfigCallback, 4));
    }

    @Override // com.ximalaya.ting.android.configurecenter.base.IQuery
    public void getMapByAsync(String str, String str2, IConfigureCenter.AsyncConfigCallback asyncConfigCallback) {
        a(new a(str, str2, asyncConfigCallback, 7));
    }

    @Override // com.ximalaya.ting.android.configurecenter.base.IQuery
    public void getJsonByAsync(String str, String str2, IConfigureCenter.AsyncConfigCallback asyncConfigCallback) {
        a(new a(str, str2, asyncConfigCallback, 10));
    }

    @Override // com.ximalaya.ting.android.configurecenter.base.IQuery
    public void getJsonStringByAsync(String str, String str2, IConfigureCenter.AsyncConfigCallback asyncConfigCallback) {
        a(new a(str, str2, asyncConfigCallback, 4));
    }

    @Override // com.ximalaya.ting.android.configurecenter.base.IQuery
    public void getItemSettingByAsync(String str, String str2, IConfigureCenter.AsyncConfigCallback asyncConfigCallback) {
        a(new a(str, str2, asyncConfigCallback, IVFetch.TYPE_ITEM));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(a aVar) {
        if (this.bpp == null) {
            Hv();
        }
        this.bpp.execute(new RunnableC0186d(aVar));
    }

    @Override // com.ximalaya.ting.android.configurecenter.base.IConfigureCenter
    public void setEnvironment(int i) {
        this.bpi = i;
    }

    @Override // com.ximalaya.ting.android.configurecenter.base.IConfigureCenter
    public int getEnvironment() {
        return this.bpi;
    }

    @Override // com.ximalaya.ting.android.configurecenter.base.IConfigureCenter
    public String getXABTestBucketIds(Context context) {
        return this.bpm.getXABTestBucketIds(context);
    }

    @Override // com.ximalaya.ting.android.configurecenter.base.IConfigureCenter
    public void removeConfigSettings(Context context) {
        this.bpm.clearCache(context);
        this.bpl.clearCache(context);
    }

    @Override // com.ximalaya.ting.android.configurecenter.base.IConfigureCenter
    public String getAbTestCookie(Context context) {
        return this.bpm.getAbTestCookie(context);
    }

    @Override // com.ximalaya.ting.android.configurecenter.base.IConfigureCenter
    public void saveAbTestCookie(Context context, List<String> list) {
        this.bpm.saveAbTestCookie(context, list);
    }

    @Override // com.ximalaya.ting.android.configurecenter.base.IConfigureCenter
    public void saveAbTestCookie(Context context, Map<String, String> map) {
        this.bpm.saveAbTestCookie(context, map);
    }

    private void Hw() throws com.ximalaya.ting.android.configurecenter.a.c {
        if (this.bpc == null) {
            throw new com.ximalaya.ting.android.configurecenter.a.c(1015, com.ximalaya.ting.android.configurecenter.a.b.bpw.get(1015));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String J(String str, String str2) {
        try {
            return this.bpm.H(str, str2);
        } catch (Exception e2) {
            e2.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(a aVar) {
        if (aVar.bpr != null) {
            this.bpk.put(aVar.bpr, aVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Handler Hx() {
        return this.bpn;
    }

    /* JADX INFO: renamed from: com.ximalaya.ting.android.configurecenter.d$d, reason: collision with other inner class name */
    private class RunnableC0186d implements Runnable {
        private a bpu;

        public RunnableC0186d(a aVar) {
            this.bpu = aVar;
        }

        @Override // java.lang.Runnable
        public void run() throws Exception {
            a aVar = this.bpu;
            if (aVar == null) {
                return;
            }
            String strJ = d.this.J(aVar.groupName, this.bpu.itemName);
            Object map = null;
            com.ximalaya.ting.android.configurecenter.b.f itemSetting = strJ == null ? d.this.getItemSetting(this.bpu.groupName, this.bpu.itemName) : null;
            try {
                int i = this.bpu.dataType;
                if (i != 7) {
                    if (i != 10) {
                        if (i != 888) {
                            switch (i) {
                                case 1:
                                    if (itemSetting != null) {
                                        map = Boolean.valueOf(itemSetting.getBool());
                                    } else {
                                        map = Boolean.valueOf(strJ);
                                    }
                                    break;
                                case 2:
                                    if (itemSetting != null) {
                                        map = Integer.valueOf(itemSetting.getInt());
                                    } else {
                                        map = Integer.valueOf(strJ);
                                    }
                                    break;
                                case 3:
                                    if (itemSetting != null) {
                                        map = Float.valueOf(itemSetting.getFloat());
                                    } else {
                                        map = Float.valueOf(strJ);
                                    }
                                    break;
                                case 4:
                                    map = itemSetting == null ? strJ : itemSetting.getString();
                                    break;
                            }
                        } else if (itemSetting != null) {
                            map = itemSetting;
                        }
                    } else if (itemSetting != null) {
                        map = new JSONObject(itemSetting.getJson());
                    }
                } else if (itemSetting != null) {
                    map = itemSetting.getMap();
                }
            } catch (Exception unused) {
            }
            if (map == null && !d.this.bpl.Ht() && !this.bpu.bps.get()) {
                d.this.b(this.bpu);
            } else {
                this.bpu.value = map;
                d.this.Hx().post(d.this.new b(this.bpu));
            }
        }
    }

    private class b implements Runnable {
        private a bpt;

        b(a aVar) {
            this.bpt = aVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            a aVar = this.bpt;
            if (aVar == null || aVar.bpr == null) {
                return;
            }
            d.Hu().removeAsyncConfigCallback(this.bpt.bpr);
            this.bpt.bpr.onData(this.bpt.groupName, this.bpt.itemName, this.bpt.value);
        }
    }

    private static class a {
        public IConfigureCenter.AsyncConfigCallback bpr;
        public AtomicBoolean bps = new AtomicBoolean(false);
        public int dataType;
        public String groupName;
        public String itemName;
        public Object value;

        public a(String str, String str2, IConfigureCenter.AsyncConfigCallback asyncConfigCallback, int i) {
            this.groupName = str;
            this.itemName = str2;
            this.bpr = asyncConfigCallback;
            this.dataType = i;
        }
    }

    abstract class c {
        protected abstract void Hy();

        protected abstract void Hz();

        c() {
        }

        void cC(boolean z) {
            if (!d.this.bpo.get()) {
                d.this.bpo.set(true);
                return;
            }
            d.this.bpo.set(false);
            if (z) {
                Hy();
            } else {
                Hz();
            }
        }
    }
}
