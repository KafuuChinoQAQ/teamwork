package com.ximalaya.ting.android.host.hybrid.provider.page.b;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.Build;
import android.text.TextUtils;
import com.coloros.mcssdk.mode.CommandMessage;
import com.coloros.mcssdk.mode.Message;
import com.tencent.smtt.sdk.TbsListener;
import com.ximalaya.ting.android.framework.c.h;
import com.ximalaya.ting.android.framework.fragment.BaseFragment;
import com.ximalaya.ting.android.framework.view.dialog.j;
import com.ximalaya.ting.android.host.manager.f;
import com.ximalaya.ting.android.host.manager.request.CommonRequestM;
import com.ximalaya.ting.android.host.util.r;
import com.ximalaya.ting.android.hybridview.component.Component;
import com.ximalaya.ting.android.hybridview.e.c;
import com.ximalaya.ting.android.hybridview.e.d;
import com.ximalaya.ting.android.hybridview.p;
import com.ximalaya.ting.android.hybridview.z;
import com.ximalaya.ting.android.xmtrace.PluginAgent;
import org.a.b.b.b;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class a extends c {
    private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;

    static {
        ajc$preClinit();
    }

    private static void ajc$preClinit() {
        b bVar = new b("ShareAction.java", a.class);
        ajc$tjp_0 = bVar.a("method-call", bVar.b("1", com.ximalaya.ting.android.host.model.ad.c.TYPE_TOUTIAO_SHOW, "com.ximalaya.ting.android.framework.view.dialog.MyProgressDialog", "", "", "", "void"), TbsListener.ErrorCode.NEEDDOWNLOAD_3);
    }

    @Override // com.ximalaya.ting.android.hybridview.e.c
    public boolean PE() {
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x008f  */
    /* JADX WARN: Code duplicated, block: B:37:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:41:? A[RETURN, SYNTHETIC] */
    @Override // com.ximalaya.ting.android.hybridview.e.c
    public void a(final p pVar, JSONObject jSONObject, final d.a aVar, Component component, String str) {
        com.ximalaya.ting.android.host.model.share.c.a aVar2;
        final String strOptString;
        JSONObject jSONObjectOptJSONObject;
        super.a(pVar, jSONObject, aVar, component, str);
        JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject(CommandMessage.PARAMS);
        if (jSONObjectOptJSONObject2 == null) {
            aVar.b(z.g(-1L, "参数异常"));
            return;
        }
        String strOptString2 = jSONObjectOptJSONObject2.optString(Message.TITLE);
        String strOptString3 = jSONObjectOptJSONObject2.optString("desc");
        String strOptString4 = jSONObjectOptJSONObject2.optString("link");
        String strOptString5 = jSONObjectOptJSONObject2.optString("imgUrl");
        String strOptString6 = jSONObjectOptJSONObject2.optString("type");
        String strOptString7 = jSONObjectOptJSONObject2.optString("dataUrl");
        String strOptString8 = "";
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("channel");
        if (jSONArrayOptJSONArray != null) {
            jSONArrayOptJSONArray.length();
        } else {
            strOptString8 = jSONObject.optString("channel", "");
        }
        if (!jSONObjectOptJSONObject2.has(CommandMessage.PARAMS) || (jSONObjectOptJSONObject = jSONObjectOptJSONObject2.optJSONObject(CommandMessage.PARAMS)) == null) {
            aVar2 = null;
        } else {
            String strOptString9 = jSONObjectOptJSONObject.optString("srcId", "");
            String strOptString10 = jSONObjectOptJSONObject.optString("srcType", "");
            String strOptString11 = jSONObjectOptJSONObject.optString("subType", "");
            if (TextUtils.isEmpty(strOptString9)) {
                aVar2 = null;
            } else {
                aVar2 = new com.ximalaya.ting.android.host.model.share.c.a(strOptString9, strOptString10, strOptString11);
            }
        }
        if (!TextUtils.isEmpty(strOptString6) && "picture".equals(strOptString6)) {
            if (jSONArrayOptJSONArray == null) {
                jSONArrayOptJSONArray = new JSONArray().put(strOptString8);
            }
            a(jSONArrayOptJSONArray, strOptString5, pVar.getActivityContext(), strOptString2);
        } else {
            if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 1) {
                com.ximalaya.ting.android.host.model.share.c cVar = new com.ximalaya.ting.android.host.model.share.c(strOptString4, strOptString5, strOptString2, strOptString3);
                cVar.setParams(aVar2);
                r.a(pVar.getActivityContext(), jSONArrayOptJSONArray, cVar, strOptString6, strOptString7);
            } else {
                try {
                    strOptString = jSONArrayOptJSONArray.optString(0);
                } catch (Exception e) {
                    e.printStackTrace();
                    strOptString = strOptString8;
                }
                r.a(pVar.getActivityContext(), strOptString, strOptString2, strOptString3, strOptString4, strOptString5, strOptString6, strOptString7);
            }
            if (aVar != null) {
                f.Sq().a(new f.b() { // from class: com.ximalaya.ting.android.host.hybrid.provider.page.b.a.1
                    @Override // com.ximalaya.ting.android.host.manager.f.b
                    public void gB(String str2) {
                        if (pVar.getAttachFragment() != null && (pVar.getAttachFragment() instanceof BaseFragment) && ((BaseFragment) pVar.getAttachFragment()).IX()) {
                            a aVar3 = a.this;
                            if (!TextUtils.isEmpty(strOptString)) {
                                str2 = strOptString;
                            }
                            aVar.b(aVar3.a(0, str2, strOptString, pVar.getActivityContext().getApplicationContext()));
                            f.Sq().Sr();
                        }
                    }

                    @Override // com.ximalaya.ting.android.host.manager.f.b
                    public void gC(String str2) {
                        if (pVar.getAttachFragment() != null && (pVar.getAttachFragment() instanceof BaseFragment) && ((BaseFragment) pVar.getAttachFragment()).IX()) {
                            a aVar3 = a.this;
                            if (!TextUtils.isEmpty(strOptString)) {
                                str2 = strOptString;
                            }
                            aVar.b(aVar3.a(-1, str2, strOptString, pVar.getActivityContext().getApplicationContext()));
                            f.Sq().Sr();
                        }
                    }
                });
            }
        }
        strOptString = "";
        if (aVar != null) {
            f.Sq().a(new f.b() { // from class: com.ximalaya.ting.android.host.hybrid.provider.page.b.a.1
                @Override // com.ximalaya.ting.android.host.manager.f.b
                public void gB(String str2) {
                    if (pVar.getAttachFragment() != null && (pVar.getAttachFragment() instanceof BaseFragment) && ((BaseFragment) pVar.getAttachFragment()).IX()) {
                        a aVar3 = a.this;
                        if (!TextUtils.isEmpty(strOptString)) {
                            str2 = strOptString;
                        }
                        aVar.b(aVar3.a(0, str2, strOptString, pVar.getActivityContext().getApplicationContext()));
                        f.Sq().Sr();
                    }
                }

                @Override // com.ximalaya.ting.android.host.manager.f.b
                public void gC(String str2) {
                    if (pVar.getAttachFragment() != null && (pVar.getAttachFragment() instanceof BaseFragment) && ((BaseFragment) pVar.getAttachFragment()).IX()) {
                        a aVar3 = a.this;
                        if (!TextUtils.isEmpty(strOptString)) {
                            str2 = strOptString;
                        }
                        aVar.b(aVar3.a(-1, str2, strOptString, pVar.getActivityContext().getApplicationContext()));
                        f.Sq().Sr();
                    }
                }
            });
        }
    }

    public void a(final JSONArray jSONArray, final String str, final Activity activity, final String str2) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        final j jVar = new j(activity);
        jVar.setMessage("请稍候...");
        jVar.setCancelable(false);
        jVar.setCanceledOnTouchOutside(false);
        org.a.a.a aVarA = b.a(ajc$tjp_0, this, jVar);
        try {
            jVar.show();
            PluginAgent.aspectOf().afterDialogShow(aVarA);
            h.bZ(activity.getApplicationContext()).a(str, (h.e) null, new h.a() { // from class: com.ximalaya.ting.android.host.hybrid.provider.page.b.a.2
                @Override // com.ximalaya.ting.android.framework.c.h.a
                public void e(String str3, Bitmap bitmap) {
                    JSONArray jSONArray2;
                    jVar.cancel();
                    if (bitmap == null || bitmap.isRecycled() || (jSONArray2 = jSONArray) == null || jSONArray2.length() <= 0) {
                        return;
                    }
                    if (jSONArray.length() > 1) {
                        r.a(activity, jSONArray, bitmap, str, str2);
                    } else {
                        r.a(activity, jSONArray.optString(0), bitmap, 33);
                    }
                }
            }, false);
        } catch (Throwable th) {
            PluginAgent.aspectOf().afterDialogShow(aVarA);
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public z a(int i, String str, String str2, Context context) {
        String str3 = i == 0 ? "分享成功" : "分享失败";
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("device", "android");
            jSONObject.put("deviceId", com.ximalaya.ting.android.host.util.a.c.getDeviceToken(context));
            jSONObject.put("appVersion", CommonRequestM.getInstanse().getVersionName());
            jSONObject.put("osVersion", String.valueOf(Build.VERSION.SDK_INT));
            if (TextUtils.isEmpty(str)) {
                jSONObject.put("channel", str2);
            } else {
                jSONObject.put("channel", str);
            }
            return new z(i, str3, jSONObject);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
