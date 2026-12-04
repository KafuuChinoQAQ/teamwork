package com.ximalaya.ting.android.host.manager.n;

import android.content.Context;
import android.text.TextUtils;
import android.util.Base64;
import com.coloros.mcssdk.mode.Message;
import com.ximalaya.ting.android.host.MainApplication;
import com.ximalaya.ting.android.host.manager.request.CommonRequestM;
import com.ximalaya.ting.android.opensdk.httputil.Config;
import com.ximalaya.ting.android.opensdk.util.m;
import java.net.URLEncoder;
import java.security.KeyFactory;
import java.security.PrivateKey;
import java.security.Signature;
import java.security.spec.PKCS8EncodedKeySpec;
import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;
import java.util.UUID;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class a implements f {
    private static boolean cdE = false;
    private e cdD;
    private Context mContext;

    @Override // com.ximalaya.ting.android.host.manager.n.f
    public Config WF() {
        return null;
    }

    @Override // com.ximalaya.ting.android.host.manager.n.f
    public Map<String, String> a(d dVar) {
        return null;
    }

    public a(Context context, e eVar) {
        this.mContext = context;
        this.cdD = eVar;
    }

    @Override // com.ximalaya.ting.android.host.manager.n.f
    public void hO(String str) {
        if (!cdE || TextUtils.isEmpty(m.fr(this.mContext).getString("cmcc_listener_card_info"))) {
            TreeMap treeMap = new TreeMap();
            treeMap.put(com.ximalaya.ting.android.host.xdcs.a.b.CHANNEL_ID, "C10000004366");
            treeMap.put("msgId", UUID.randomUUID() + "");
            treeMap.put("openType", "1");
            treeMap.put(Message.MESSAGE, "");
            treeMap.put(com.ximalaya.ting.android.host.xdcs.a.b.USER_ID, com.ximalaya.ting.android.host.manager.a.c.getUid() + "");
            treeMap.put("expandParams", "");
            try {
                treeMap.put("sign", URLEncoder.encode(h("MIIBSwIBADCCASsGByqGSM44BAEwggEeAoGBAM0jcRKGfOOAN3NoF2Zhk065s2KrO/y7Zyk8FXa+i6gnMoFG/titJdTP+R5NoaSUP56SZOgoNp0tceYu1Gw+iv+kvoA4zXaA3XhUazKaP6TmxamDNlKig+wezVHwau3DyRpavXYr1kDBLllsRtlwpr7VN21tnoKAkn4rAkrqgqMDAhUA2WOvowZ3+uXOI42vBNl9gzVj16UCgYArpEc0EwlmZ/fVJ8+DKf28lmWisrhUdlwDhh8JwVXUOwQ0yAhboPnX1WtgK+zp8MUd9XjVyArZOS4yFHTG7M2ofsse+/rWfA7+fAukl3X5AIAUwFMbMe7EQXYKDhsO1Yi7aKtBJxmNRebUw/P25/xlbG2Gy51eQXGhyNukVhuk4wQXAhUAj7w7JvanaPsRNtqRUwhc6fIGv9U=", treeMap), "UTF-8"));
            } catch (Exception e) {
                e.printStackTrace();
            }
            e.a("http://wap.cmpassport.com/openapi/wabpGetUseInfo", treeMap, new e.a() { // from class: com.ximalaya.ting.android.host.manager.n.a.1
                @Override // com.ximalaya.ting.android.host.manager.n.e.a
                public void onSuccess(String str2) {
                    com.ximalaya.ting.android.xmutil.d.d("CMCCOperator", "CMCCOperator.onSuccess  " + str2);
                    if (str2 != null) {
                        try {
                            JSONObject jSONObject = new JSONObject(str2);
                            if (com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT.equals(jSONObject.optString("resultcode"))) {
                                String strOptString = jSONObject.optString("pcId");
                                if (TextUtils.isEmpty(strOptString)) {
                                    return;
                                }
                                m.fr(MainApplication.getMyApplicationContext()).av("cmcc_listener_card_info", strOptString);
                                a.this.WG();
                                boolean unused = a.cdE = true;
                            }
                        } catch (JSONException e2) {
                            e2.printStackTrace();
                        }
                    }
                }

                @Override // com.ximalaya.ting.android.host.manager.n.e.a
                public void onError(int i, String str2) {
                    com.ximalaya.ting.android.xmutil.d.d("CMCCOperator", str2);
                }
            });
            return;
        }
        WG();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void WG() {
        String string = m.fr(this.mContext).getString("cmcc_listener_card_info");
        if (TextUtils.isEmpty(string)) {
            return;
        }
        HashMap map = new HashMap();
        map.put("userPseudoCode", string);
        CommonRequestM.getCmccProxyInfo(map, new com.ximalaya.ting.android.opensdk.b.c<b>() { // from class: com.ximalaya.ting.android.host.manager.n.a.2
            @Override // com.ximalaya.ting.android.opensdk.b.c
            public void onError(int i, String str) {
            }

            @Override // com.ximalaya.ting.android.opensdk.b.c
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public void onSuccess(b bVar) {
                int i = 0;
                if (bVar == null) {
                    i = -1;
                } else if (!bVar.WJ()) {
                    c.dH(a.this.mContext).Xb();
                } else {
                    int i2 = 1;
                    if (bVar.WK() != null) {
                        try {
                            int i3 = Integer.parseInt(bVar.WK());
                            i2 = i3 <= 0 ? 0 : 1;
                            c.dH(a.this.mContext).kx(i3);
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                    }
                    c.dH(a.this.mContext).kv(0);
                    i = i2;
                }
                a.this.ku(i);
            }
        });
    }

    private void WH() {
        e eVar = this.cdD;
        if (eVar != null) {
            eVar.Xh();
            this.cdD.ej(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ku(int i) {
        switch (i) {
            case 0:
                e eVar = this.cdD;
                if (eVar != null) {
                    eVar.kw(i);
                }
                break;
            case 1:
            case 2:
                e eVar2 = this.cdD;
                if (eVar2 != null) {
                    eVar2.kv(3);
                    this.cdD.kw(i);
                }
                WH();
                break;
        }
    }

    @Override // com.ximalaya.ting.android.host.manager.n.f
    public void WI() {
        WG();
    }

    public static String h(String str, Map<String, String> map) throws Exception {
        String strZ = z(map);
        com.ximalaya.ting.android.xmutil.d.d("CMCCOperator", "看看参数===" + strZ);
        byte[] bytes = strZ.getBytes("GBK");
        Signature signature = Signature.getInstance("DSA");
        signature.initSign(getPrivateKey(str));
        signature.update(bytes);
        String str2 = new String(Base64.encode(signature.sign(), 0));
        com.ximalaya.ting.android.xmutil.d.d("CMCCOperator", "生成之后的值 === " + URLEncoder.encode(str2, "UTF-8"));
        return str2;
    }

    public static String z(Map<String, String> map) {
        if (map == null || map.isEmpty()) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        for (Map.Entry<String, String> entry : map.entrySet()) {
            if (sb.length() > 0) {
                sb.append("&");
            }
            sb.append(entry.getKey());
            sb.append("=");
            sb.append(entry.getValue());
        }
        return sb.toString();
    }

    private static PrivateKey getPrivateKey(String str) throws Exception {
        return KeyFactory.getInstance("DSA").generatePrivate(new PKCS8EncodedKeySpec(Base64.decode(str.getBytes("GBK"), 0)));
    }
}
