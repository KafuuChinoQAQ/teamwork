package com.ximalaya.ting.android.host.hybrid.providerSdk.p.b;

import android.content.Intent;
import com.ximalaya.ting.android.host.fragment.BaseFragment2;
import com.ximalaya.ting.android.host.manager.bundleframework.route.action.main.IMainFunctionAction;
import com.ximalaya.ting.android.hybridview.component.Component;
import com.ximalaya.ting.android.hybridview.p;
import com.ximalaya.ting.android.hybridview.z;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class e extends com.ximalaya.ting.android.hybridview.e.c {
    private WeakHashMap<p, a> bSR = new WeakHashMap<>();

    @Override // com.ximalaya.ting.android.hybridview.e.c
    public boolean PE() {
        return false;
    }

    @Override // com.ximalaya.ting.android.hybridview.e.c
    public void a(final p pVar, JSONObject jSONObject, final com.ximalaya.ting.android.hybridview.e.d.a aVar, Component component, String str) {
        super.a(pVar, jSONObject, aVar, component, str);
        boolean zOptBoolean = jSONObject.optBoolean("multiple", false);
        int iOptInt = jSONObject.optInt("max");
        if (iOptInt > 9) {
            iOptInt = 9;
        } else if (iOptInt < 1) {
            iOptInt = 1;
        }
        final int i = !zOptBoolean ? 1 : iOptInt;
        a aVarRemove = this.bSR.remove(pVar);
        if (aVarRemove != null) {
            aVarRemove.destroy();
        }
        final a aVar2 = new a(pVar.getActivityContext(), pVar.getAttachFragment(), jSONObject);
        aVar2.c(new com.ximalaya.ting.android.opensdk.b.c<String>() { // from class: com.ximalaya.ting.android.host.hybrid.providerSdk.p.b.e.1
            @Override // com.ximalaya.ting.android.opensdk.b.c
            public void onSuccess(String str2) {
                aVar.b(z.bp(str2));
            }

            @Override // com.ximalaya.ting.android.opensdk.b.c
            public void onError(int i2, String str2) {
                aVar.b(z.g(i2, str2));
            }
        });
        if (pVar.getAttachFragment() == null || !(pVar.getAttachFragment() instanceof BaseFragment2)) {
            return;
        }
        ((BaseFragment2) pVar.getAttachFragment()).a(new HashMap<String, Integer>() { // from class: com.ximalaya.ting.android.host.hybrid.providerSdk.p.b.e.2
            {
                put("android.permission.CAMERA", null);
                put("android.permission.WRITE_EXTERNAL_STORAGE", null);
            }
        }, new IMainFunctionAction.b() { // from class: com.ximalaya.ting.android.host.hybrid.providerSdk.p.b.e.3
            @Override // com.ximalaya.ting.android.host.manager.bundleframework.route.action.main.IMainFunctionAction.b
            public void MW() {
                Intent intent = new Intent();
                intent.putExtra("_fragment_name", "selectImage");
                intent.putExtra("_max_select", i);
                pVar.a(intent, new p.a() { // from class: com.ximalaya.ting.android.host.hybrid.providerSdk.p.b.e.3.1
                    @Override // com.ximalaya.ting.android.hybridview.p.a
                    public int a(z zVar) {
                        Object data = zVar.getData();
                        ArrayList arrayList = new ArrayList();
                        if (data != null && (data instanceof List)) {
                            List list = (List) data;
                            if (list != null && list.size() > 0) {
                                Iterator it = list.iterator();
                                while (it.hasNext()) {
                                    arrayList.add(((com.ximalaya.ting.android.host.model.m.b) it.next()).getPath());
                                }
                                aVar2.U(arrayList);
                                return 0;
                            }
                            aVar.b(z.g(-1L, "no picture is selected"));
                            return 0;
                        }
                        aVar.b(z.g(-1L, "no picture is selected"));
                        return 0;
                    }
                });
            }

            @Override // com.ximalaya.ting.android.host.manager.bundleframework.route.action.main.IMainFunctionAction.b
            public void v(Map<String, Integer> map) {
                aVar.b(z.g(-1L, "user reject permission"));
            }
        });
    }

    @Override // com.ximalaya.ting.android.hybridview.e.c
    public void b(p pVar) {
        a aVarRemove = this.bSR.remove(pVar);
        if (aVarRemove != null) {
            aVarRemove.destroy();
        }
        super.b(pVar);
    }

    @Override // com.ximalaya.ting.android.hybridview.e.c
    public void a(p pVar) {
        a aVarRemove = this.bSR.remove(pVar);
        if (aVarRemove != null) {
            aVarRemove.destroy();
        }
        super.a(pVar);
    }
}
