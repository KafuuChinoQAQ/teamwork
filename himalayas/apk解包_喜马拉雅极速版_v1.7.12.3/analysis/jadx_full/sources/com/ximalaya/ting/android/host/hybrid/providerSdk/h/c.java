package com.ximalaya.ting.android.host.hybrid.providerSdk.h;

import android.app.Activity;
import android.util.Log;
import com.ximalaya.ting.android.host.MainApplication;
import com.ximalaya.ting.android.host.manager.bundleframework.route.a.i;
import com.ximalaya.ting.android.host.manager.bundleframework.route.action.main.IMainFunctionAction;
import com.ximalaya.ting.android.hybridview.l;
import com.ximalaya.ting.android.hybridview.q;
import com.ximalaya.ting.android.hybridview.z;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class c {
    private com.ximalaya.ting.android.host.hybrid.providerSdk.h.a.InterfaceC0221a bQT;
    protected WeakHashMap<l, com.ximalaya.ting.android.host.hybrid.providerSdk.h.a> bQV;
    protected WeakHashMap<l, a> bQW;
    private boolean bQX;

    private static class b {
        private static c bRd = new c();
    }

    public static c Qy() {
        return b.bRd;
    }

    private c() {
        this.bQX = true;
        this.bQV = new WeakHashMap<>();
        this.bQW = new WeakHashMap<>();
        this.bQT = new com.ximalaya.ting.android.host.hybrid.providerSdk.h.a.InterfaceC0221a() { // from class: com.ximalaya.ting.android.host.hybrid.providerSdk.h.c.1
            @Override // com.ximalaya.ting.android.host.hybrid.providerSdk.h.a.InterfaceC0221a
            public void ka(int i) {
                if (c.this.bQW != null) {
                    Iterator<l> it = c.this.bQW.keySet().iterator();
                    while (it.hasNext()) {
                        a aVar = c.this.bQW.get(it.next());
                        if (aVar != null && aVar.bOO != null && aVar.aAG.contains("onRecordVolumeChange")) {
                            aVar.bOO.b(z.bp(c.this.c("onRecordVolumeChange", "recording", i)));
                        }
                    }
                }
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public JSONObject c(String str, String str2, int i) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("status", str2);
            jSONObject.put("eventType", str);
            jSONObject.put("volume", i);
        } catch (JSONException e) {
            e.printStackTrace();
        }
        return jSONObject;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public JSONObject ai(String str, String str2) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("eventType", str);
            jSONObject.put("status", str2);
        } catch (JSONException e) {
            e.printStackTrace();
        }
        return jSONObject;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public JSONObject gY(String str) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("status", str);
        } catch (JSONException e) {
            e.printStackTrace();
        }
        return jSONObject;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void a(final long j, final l lVar, final com.ximalaya.ting.android.hybridview.e.d.a aVar) {
        Activity topActivity = MainApplication.getTopActivity();
        if (!(android.support.v4.content.a.o(lVar.getActivityContext(), "android.permission.RECORD_AUDIO") == 0)) {
            if (topActivity instanceof IMainFunctionAction.d) {
                try {
                    i.UU().UF().a(topActivity, (IMainFunctionAction.d) topActivity, new HashMap<String, Integer>() { // from class: com.ximalaya.ting.android.host.hybrid.providerSdk.h.c.2
                        {
                            put("android.permission.RECORD_AUDIO", Integer.valueOf(com.ximalaya.ting.android.host.a.h.host_deny_perm_record));
                        }
                    }, new IMainFunctionAction.b() { // from class: com.ximalaya.ting.android.host.hybrid.providerSdk.h.c.3
                        @Override // com.ximalaya.ting.android.host.manager.bundleframework.route.action.main.IMainFunctionAction.b
                        public void MW() {
                            c.this.b(j, lVar, aVar);
                        }

                        @Override // com.ximalaya.ting.android.host.manager.bundleframework.route.action.main.IMainFunctionAction.b
                        public void v(Map<String, Integer> map) {
                            aVar.b(z.g(-1L, "获取录音权限失败"));
                        }
                    });
                    return;
                } catch (Exception e) {
                    e.printStackTrace();
                    return;
                }
            }
            return;
        }
        b(j, lVar, aVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(long j, final l lVar, final com.ximalaya.ting.android.hybridview.e.d.a aVar) {
        com.ximalaya.ting.android.host.hybrid.providerSdk.h.a aVar2 = this.bQV.get(lVar);
        if (aVar2 == null) {
            aVar2 = new com.ximalaya.ting.android.host.hybrid.providerSdk.h.a(j, this.bQT);
            this.bQV.put(lVar, aVar2);
        }
        if (aVar2.Qx()) {
            aVar.b(z.g(-1L, "正在录音中"));
        } else {
            this.bQX = false;
            aVar2.a(new com.ximalaya.ting.android.opensdk.b.c<Integer>() { // from class: com.ximalaya.ting.android.host.hybrid.providerSdk.h.c.4
                @Override // com.ximalaya.ting.android.opensdk.b.c
                /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
                public void onSuccess(Integer num) {
                    com.ximalaya.ting.android.hybridview.e.d.a aVar3 = aVar;
                    if (aVar3 != null) {
                        aVar3.b(z.bp(c.this.gY("recording")));
                    }
                    a aVar4 = c.this.bQW.get(lVar);
                    if (aVar4 != null && aVar4.bOO != null) {
                        if (aVar4.aAG.contains("onRecordStart")) {
                            aVar4.bOO.b(z.bp(c.this.ai("onRecordStart", "recording")));
                        }
                        if (aVar4.aAG.contains("onRecordStateChange")) {
                            aVar4.bOO.b(z.bp(c.this.ai("onRecordStateChange", "recording")));
                        }
                    }
                    lVar.a(new q.a() { // from class: com.ximalaya.ting.android.host.hybrid.providerSdk.h.c.4.1
                        @Override // com.ximalaya.ting.android.hybridview.q.a, com.ximalaya.ting.android.hybridview.q
                        public void onPause() {
                            if (c.this.bQX) {
                                return;
                            }
                            c.this.f(lVar);
                        }

                        @Override // com.ximalaya.ting.android.hybridview.q.a, com.ximalaya.ting.android.hybridview.q
                        public void onResume() {
                            if (c.this.bQX) {
                                return;
                            }
                            c.this.e(lVar);
                        }
                    });
                }

                @Override // com.ximalaya.ting.android.opensdk.b.c
                public void onError(int i, String str) {
                    com.ximalaya.ting.android.hybridview.e.d.a aVar3 = aVar;
                    if (aVar3 != null) {
                        aVar3.b(z.g(-1L, str));
                    }
                }
            });
        }
    }

    public void e(final l lVar) {
        com.ximalaya.ting.android.host.hybrid.providerSdk.h.a aVar = this.bQV.get(lVar);
        if (aVar == null || aVar.Qx()) {
            return;
        }
        aVar.a(new com.ximalaya.ting.android.opensdk.b.c<Integer>() { // from class: com.ximalaya.ting.android.host.hybrid.providerSdk.h.c.5
            @Override // com.ximalaya.ting.android.opensdk.b.c
            public void onError(int i, String str) {
            }

            @Override // com.ximalaya.ting.android.opensdk.b.c
            /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
            public void onSuccess(Integer num) {
                a aVar2 = c.this.bQW.get(lVar);
                if (aVar2 == null || aVar2.bOO == null) {
                    return;
                }
                if (aVar2.aAG.contains("onRecordStart")) {
                    aVar2.bOO.b(z.bp(c.this.ai("onRecordStart", "recording")));
                }
                if (aVar2.aAG.contains("onRecordStateChange")) {
                    aVar2.bOO.b(z.bp(c.this.ai("onRecordStateChange", "recording")));
                }
            }
        });
    }

    public void f(final l lVar) {
        com.ximalaya.ting.android.host.hybrid.providerSdk.h.a aVar = this.bQV.get(lVar);
        if (aVar != null && aVar.Qx()) {
            aVar.b(new com.ximalaya.ting.android.opensdk.b.c<Integer>() { // from class: com.ximalaya.ting.android.host.hybrid.providerSdk.h.c.6
                @Override // com.ximalaya.ting.android.opensdk.b.c
                public void onError(int i, String str) {
                }

                @Override // com.ximalaya.ting.android.opensdk.b.c
                /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
                public void onSuccess(Integer num) {
                    a aVar2 = c.this.bQW.get(lVar);
                    if (aVar2 == null || aVar2.bOO == null) {
                        return;
                    }
                    if (aVar2.aAG.contains("onRecordEnd")) {
                        aVar2.bOO.b(z.bp(c.this.ai("onRecordEnd", "stopped")));
                    }
                    if (aVar2.aAG.contains("onRecordStateChange")) {
                        aVar2.bOO.b(z.bp(c.this.ai("onRecordStateChange", "stopped")));
                    }
                }
            });
        }
    }

    public void a(final l lVar, final com.ximalaya.ting.android.hybridview.e.d.a aVar) {
        com.ximalaya.ting.android.host.hybrid.providerSdk.h.a aVar2 = this.bQV.get(lVar);
        if (aVar2 == null) {
            aVar.b(z.bp(gY("stopped")));
        } else {
            this.bQX = true;
            aVar2.b(new com.ximalaya.ting.android.opensdk.b.c<Integer>() { // from class: com.ximalaya.ting.android.host.hybrid.providerSdk.h.c.7
                @Override // com.ximalaya.ting.android.opensdk.b.c
                /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
                public void onSuccess(Integer num) {
                    Log.d("MiniGameAudioManager", "stopMonitor onSuccess");
                    aVar.b(z.bp(c.this.gY("stopped")));
                    a aVar3 = c.this.bQW.get(lVar);
                    if (aVar3 == null || aVar3.bOO == null) {
                        return;
                    }
                    if (aVar3.aAG.contains("onRecordEnd")) {
                        aVar3.bOO.b(z.bp(c.this.ai("onRecordEnd", "stopped")));
                    }
                    if (aVar3.aAG.contains("onRecordStateChange")) {
                        aVar3.bOO.b(z.bp(c.this.ai("onRecordStateChange", "stopped")));
                    }
                }

                @Override // com.ximalaya.ting.android.opensdk.b.c
                public void onError(int i, String str) {
                    aVar.b(z.g(-1L, "stop fail"));
                }
            });
        }
    }

    public void a(l lVar, Set<String> set, com.ximalaya.ting.android.hybridview.e.d.a aVar) {
        a aVar2 = this.bQW.get(lVar);
        if (aVar2 != null) {
            aVar2.release();
            this.bQW.remove(lVar);
        }
        this.bQW.put(lVar, new a(set, aVar));
    }

    public void g(final l lVar) {
        com.ximalaya.ting.android.host.hybrid.providerSdk.h.a aVarRemove = this.bQV.remove(lVar);
        if (aVarRemove != null) {
            aVarRemove.b(new com.ximalaya.ting.android.opensdk.b.c<Integer>() { // from class: com.ximalaya.ting.android.host.hybrid.providerSdk.h.c.8
                @Override // com.ximalaya.ting.android.opensdk.b.c
                public void onError(int i, String str) {
                }

                @Override // com.ximalaya.ting.android.opensdk.b.c
                /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
                public void onSuccess(Integer num) {
                    Log.d("MiniGameAudioManager", "stopMonitor onSuccess");
                    a aVar = c.this.bQW.get(lVar);
                    if (aVar == null || aVar.bOO == null) {
                        return;
                    }
                    if (aVar.aAG.contains("onRecordEnd")) {
                        aVar.bOO.b(z.bp(c.this.ai("onRecordEnd", "stopped")));
                    }
                    if (aVar.aAG.contains("onRecordStateChange")) {
                        aVar.bOO.b(z.bp(c.this.ai("onRecordStateChange", "stopped")));
                    }
                }
            });
        }
        a aVarRemove2 = this.bQW.remove(lVar);
        if (aVarRemove2 != null) {
            aVarRemove2.release();
        }
    }

    class a {
        private Set<String> aAG;
        private com.ximalaya.ting.android.hybridview.e.d.a bOO;

        public a(Set<String> set, com.ximalaya.ting.android.hybridview.e.d.a aVar) {
            this.aAG = set;
            this.bOO = aVar;
        }

        public void release() {
            this.bOO = null;
            this.aAG = null;
        }
    }
}
