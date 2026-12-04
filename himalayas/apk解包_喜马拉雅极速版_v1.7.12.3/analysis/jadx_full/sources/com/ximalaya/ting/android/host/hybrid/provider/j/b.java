package com.ximalaya.ting.android.host.hybrid.provider.j;

import android.content.Context;
import android.support.v4.app.j;
import android.text.TextUtils;
import com.coloros.mcssdk.mode.CommandMessage;
import com.ximalaya.ting.android.host.fragment.BaseFragment2;
import com.ximalaya.ting.android.host.fragment.other.BaseDialogFragment;
import com.ximalaya.ting.android.host.fragment.web.a.e;
import com.ximalaya.ting.android.host.manager.bundleframework.route.a.i;
import com.ximalaya.ting.android.host.manager.request.CommonRequestM;
import com.ximalaya.ting.android.hybridview.component.Component;
import com.ximalaya.ting.android.hybridview.e.c;
import com.ximalaya.ting.android.hybridview.e.d;
import com.ximalaya.ting.android.hybridview.p;
import com.ximalaya.ting.android.hybridview.z;
import com.ximalaya.ting.android.xmtrace.PluginAgent;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.util.HashMap;
import java.util.Map;
import java.util.WeakHashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class b extends c {
    private static final String TAG;
    private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;
    private static final org.a.a.a.InterfaceC0333a ajc$tjp_1 = null;
    private WeakHashMap<p, a> bOa = new WeakHashMap<>();

    /* JADX INFO: Access modifiers changed from: private */
    public void af(String str, String str2) {
    }

    private static void ajc$preClinit() {
        org.a.b.b.b bVar = new org.a.b.b.b("PaymentAction.java", b.class);
        ajc$tjp_0 = bVar.a("method-call", bVar.b("1", com.ximalaya.ting.android.host.model.ad.c.TYPE_TOUTIAO_SHOW, "com.ximalaya.ting.android.host.fragment.other.BaseDialogFragment", "android.support.v4.app.FragmentManager:java.lang.String", "manager:tag", "", "void"), 376);
        ajc$tjp_1 = bVar.a("method-call", bVar.b("1", com.ximalaya.ting.android.host.model.ad.c.TYPE_TOUTIAO_SHOW, "com.ximalaya.ting.android.host.fragment.other.BaseDialogFragment", "android.support.v4.app.FragmentManager:java.lang.String", "manager:tag", "", "void"), 388);
    }

    @Override // com.ximalaya.ting.android.hybridview.e.c
    public boolean PE() {
        return false;
    }

    static {
        ajc$preClinit();
        TAG = "hybrid" + b.class.getSimpleName();
    }

    private static class a {
        private BaseDialogFragment bKO;
        private com.ximalaya.ting.android.host.manager.s.a.InterfaceC0247a bKP;
        private BaseDialogFragment bPi;
        private BaseDialogFragment bPj;

        private a() {
        }
    }

    @Override // com.ximalaya.ting.android.hybridview.e.c
    public void a(p pVar, JSONObject jSONObject, d.a aVar, Component component, String str) {
        super.a(pVar, jSONObject, aVar, component, str);
        com.ximalaya.ting.android.host.hybrid.provider.j.a aVar2 = new com.ximalaya.ting.android.host.hybrid.provider.j.a(pVar.getActivityContext());
        String strOptString = jSONObject.optString("type");
        try {
            if ("alipay".equals(strOptString)) {
                a(aVar2, pVar, jSONObject, aVar);
            } else if ("wxpay".equals(strOptString)) {
                b(aVar2, pVar, jSONObject, aVar);
            } else if ("xmpay".equals(strOptString)) {
                g(pVar, jSONObject, aVar);
            } else {
                aVar.b(z.g(-1L, "type参数错误"));
                af(str, com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT);
            }
        } catch (JSONException e) {
            aVar.b(z.g(-1L, "参数错误"));
            af(str, com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT);
            e.printStackTrace();
        }
    }

    private a l(p pVar) {
        a aVar = this.bOa.get(pVar);
        if (aVar != null) {
            return aVar;
        }
        a aVar2 = new a();
        this.bOa.put(pVar, aVar2);
        return aVar2;
    }

    @Override // com.ximalaya.ting.android.hybridview.e.c
    public void a(p pVar) {
        super.a(pVar);
        e(pVar);
    }

    @Override // com.ximalaya.ting.android.hybridview.e.c
    public void b(p pVar) {
        super.b(pVar);
        e(pVar);
    }

    private void e(p pVar) {
        a aVarRemove = this.bOa.remove(pVar);
        if (aVarRemove == null) {
            return;
        }
        if (aVarRemove.bPi != null) {
            aVarRemove.bPi.dismiss();
        }
        if (aVarRemove.bPj != null) {
            aVarRemove.bPj.dismiss();
        }
        if (aVarRemove.bKO != null) {
            aVarRemove.bKO.dismiss();
            aVarRemove.bKO.clear();
            aVarRemove.bKO = null;
        }
        if (aVarRemove.bKP != null) {
            com.ximalaya.ting.android.host.manager.s.a.XF().b(aVarRemove.bKP);
        }
    }

    public void a(com.ximalaya.ting.android.host.hybrid.provider.j.a aVar, p pVar, JSONObject jSONObject, d.a aVar2) throws JSONException {
        try {
            jSONObject.put(com.ximalaya.ting.android.host.xdcs.a.b.PAY_TYPE, 1);
        } catch (JSONException e) {
            e.printStackTrace();
        }
        aVar.a(jSONObject.toString(), pVar, aVar2);
    }

    public void b(com.ximalaya.ting.android.host.hybrid.provider.j.a aVar, p pVar, JSONObject jSONObject, d.a aVar2) throws JSONException {
        try {
            jSONObject.put(com.ximalaya.ting.android.host.xdcs.a.b.PAY_TYPE, 2);
        } catch (JSONException e) {
            e.printStackTrace();
        }
        aVar.a(jSONObject.toString(), pVar, aVar2);
    }

    public void g(final p pVar, JSONObject jSONObject, final d.a aVar) {
        final a aVarL = l(pVar);
        if (aVarL.bKO == null || pVar.getAttachFragment() == null || !pVar.getAttachFragment().eZ().getFragments().contains(aVarL.bKO)) {
            a(pVar.getActivityContext().getApplicationContext(), jSONObject.optString(CommandMessage.PARAMS), new com.ximalaya.ting.android.opensdk.b.c<Map<String, Object>>() { // from class: com.ximalaya.ting.android.host.hybrid.provider.j.b.1
                private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;

                static {
                    ajc$preClinit();
                }

                private static void ajc$preClinit() {
                    org.a.b.b.b bVar = new org.a.b.b.b("PaymentAction.java", AnonymousClass1.class);
                    ajc$tjp_0 = bVar.a("method-call", bVar.b("1", com.ximalaya.ting.android.host.model.ad.c.TYPE_TOUTIAO_SHOW, "com.ximalaya.ting.android.host.fragment.other.BaseDialogFragment", "android.support.v4.app.FragmentManager:java.lang.String", "manager:tag", "", "void"), 183);
                }

                @Override // com.ximalaya.ting.android.opensdk.b.c
                /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
                public void onSuccess(Map<String, Object> map) {
                    Object obj = map.get("callback");
                    Object obj2 = map.get("info");
                    Object obj3 = map.get(com.ximalaya.ting.android.host.xdcs.a.b.PRICE);
                    Object obj4 = map.get("difference");
                    e.a aVar2 = (obj == null || !(obj instanceof e.a)) ? null : (e.a) obj;
                    String str = (obj2 == null || !(obj2 instanceof String)) ? "" : (String) obj2;
                    double dDoubleValue = (obj3 == null || !(obj3 instanceof Double)) ? 0.0d : ((Double) obj3).doubleValue();
                    double dDoubleValue2 = (obj4 == null || !(obj4 instanceof Double)) ? 0.0d : ((Double) obj4).doubleValue();
                    if (aVarL.bKO != null && !aVarL.bKO.isVisible()) {
                        aVarL.bKO.clear();
                        aVarL.bKO = null;
                    }
                    try {
                        aVarL.bKO = i.UU().UE().a(str, dDoubleValue, dDoubleValue2, aVar2);
                        BaseDialogFragment baseDialogFragment = aVarL.bKO;
                        j jVarEZ = pVar.getAttachFragment().eZ();
                        String str2 = aVarL.bKO.tag;
                        org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, baseDialogFragment, jVarEZ, str2);
                        try {
                            baseDialogFragment.a(jVarEZ, str2);
                            PluginAgent.aspectOf().afterDFShow(aVarA);
                            if (aVarL.bKP == null) {
                                aVarL.bKP = new com.ximalaya.ting.android.host.fragment.web.b((BaseFragment2) pVar.getAttachFragment());
                            }
                            com.ximalaya.ting.android.host.manager.s.a.XF().a(aVarL.bKP);
                        } catch (Throwable th) {
                            PluginAgent.aspectOf().afterDFShow(aVarA);
                            throw th;
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }

                @Override // com.ximalaya.ting.android.opensdk.b.c
                public void onError(int i, String str) {
                    JSONObject jSONObject2 = new JSONObject();
                    try {
                        jSONObject2.put("ret", -1);
                        jSONObject2.put("msg", "获取账户余额异常");
                        aVar.b(new z(-1L, "获取账户余额异常"));
                        b.this.af(pVar.getCompPage(), com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT);
                    } catch (JSONException unused) {
                    }
                }
            }, new com.ximalaya.ting.android.opensdk.b.c<JSONObject>() { // from class: com.ximalaya.ting.android.host.hybrid.provider.j.b.2
                @Override // com.ximalaya.ting.android.opensdk.b.c
                /* JADX INFO: renamed from: E, reason: merged with bridge method [inline-methods] */
                public void onSuccess(JSONObject jSONObject2) {
                    if (pVar.aiU()) {
                        if (aVarL.bKO != null) {
                            aVarL.bKO.dismissAllowingStateLoss();
                        }
                        int iOptInt = -1;
                        String strOptString = "";
                        try {
                            if (jSONObject2 == null) {
                                b.this.n(pVar);
                            } else {
                                iOptInt = jSONObject2.optInt("ret");
                                strOptString = jSONObject2.optString("msg");
                                if (iOptInt == 0) {
                                    b.this.m(pVar);
                                } else {
                                    b.this.n(pVar);
                                }
                            }
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                        if (iOptInt == 0) {
                            String str = "支付成功";
                            if (!TextUtils.isEmpty(strOptString) && !"null".equals(strOptString)) {
                                str = strOptString;
                            }
                            aVar.b(new z(0L, str));
                            b.this.af(pVar.getCompPage(), "1");
                            return;
                        }
                        String str2 = "支付异常";
                        if (!TextUtils.isEmpty(strOptString) && !"null".equals(strOptString)) {
                            str2 = strOptString;
                        }
                        aVar.b(new z(-1L, str2));
                        b.this.af(pVar.getCompPage(), com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT);
                    }
                }

                @Override // com.ximalaya.ting.android.opensdk.b.c
                public void onError(int i, String str) {
                    if (pVar.aiU()) {
                        if (aVarL.bKO != null) {
                            aVarL.bKO.dismissAllowingStateLoss();
                        }
                        try {
                            b.this.n(pVar);
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                        d.a aVar2 = aVar;
                        if (TextUtils.isEmpty(str)) {
                            str = "服务端异常";
                        }
                        aVar2.b(new z(-1L, str));
                        b.this.af(pVar.getCompPage(), com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT);
                    }
                }
            });
        }
    }

    public static void a(final Context context, final String str, final com.ximalaya.ting.android.opensdk.b.c<Map<String, Object>> cVar, final com.ximalaya.ting.android.opensdk.b.c<JSONObject> cVar2) {
        CommonRequestM.getDifference(new HashMap(), new com.ximalaya.ting.android.opensdk.b.c<String>() { // from class: com.ximalaya.ting.android.host.hybrid.provider.j.b.3
            @Override // com.ximalaya.ting.android.opensdk.b.c
            public void onSuccess(String str2) {
                double dDoubleValue = !TextUtils.isEmpty(str2) ? Double.valueOf(str2).doubleValue() : 0.0d;
                if (TextUtils.isEmpty(str)) {
                    return;
                }
                try {
                    final JSONObject jSONObject = new JSONObject(str);
                    String strOptString = new JSONObject(URLDecoder.decode(jSONObject.optString("body"), "utf-8")).optString("orderDesc");
                    double dOptDouble = jSONObject.optDouble("total_amount");
                    if (dOptDouble != Double.NaN && dOptDouble > 0.0d) {
                        e.a aVar = new e.a() { // from class: com.ximalaya.ting.android.host.hybrid.provider.j.b.3.1
                        };
                        HashMap map = new HashMap();
                        map.put("callback", aVar);
                        map.put("info", strOptString);
                        map.put(com.ximalaya.ting.android.host.xdcs.a.b.PRICE, Double.valueOf(dOptDouble));
                        map.put("difference", Double.valueOf(dDoubleValue));
                        if (cVar != null) {
                            cVar.onSuccess(map);
                        }
                    }
                } catch (UnsupportedEncodingException e) {
                    cVar.onError(-1, "解析错误");
                    e.printStackTrace();
                } catch (JSONException e2) {
                    cVar.onError(-1, "参数错误");
                    e2.printStackTrace();
                }
            }

            @Override // com.ximalaya.ting.android.opensdk.b.c
            public void onError(int i, String str2) {
                cVar.onError(-1, "获取用户余额异常");
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void m(p pVar) throws Exception {
        a aVarL = l(pVar);
        if (aVarL.bPi == null) {
            aVarL.bPi = i.UU().UE().ec(true);
        }
        if (aVarL.bPi.isAdded() || aVarL.bPi.isVisible()) {
            return;
        }
        BaseDialogFragment baseDialogFragment = aVarL.bPi;
        j jVarFa = pVar.getAttachFragment().fa();
        String str = aVarL.bPi.tag;
        org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, baseDialogFragment, jVarFa, str);
        try {
            baseDialogFragment.a(jVarFa, str);
        } finally {
            PluginAgent.aspectOf().afterDFShow(aVarA);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void n(p pVar) throws Exception {
        a aVarL = l(pVar);
        if (aVarL.bPj == null) {
            aVarL.bPj = i.UU().UE().ec(false);
        }
        if (aVarL.bPj.isAdded() || aVarL.bPj.isVisible()) {
            return;
        }
        BaseDialogFragment baseDialogFragment = aVarL.bPj;
        j jVarFa = pVar.getAttachFragment().fa();
        String str = aVarL.bPj.tag;
        org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_1, this, baseDialogFragment, jVarFa, str);
        try {
            baseDialogFragment.a(jVarFa, str);
        } finally {
            PluginAgent.aspectOf().afterDFShow(aVarA);
        }
    }
}
