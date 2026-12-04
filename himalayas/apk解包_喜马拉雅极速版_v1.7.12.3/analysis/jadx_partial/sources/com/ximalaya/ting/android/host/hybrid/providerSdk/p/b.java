package com.ximalaya.ting.android.host.hybrid.providerSdk.p;

import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.graphics.Bitmap;
import android.net.Uri;
import android.text.TextUtils;
import com.coloros.mcssdk.mode.CommandMessage;
import com.coloros.mcssdk.mode.Message;
import com.tencent.smtt.sdk.TbsListener;
import com.ximalaya.ting.android.framework.fragment.BaseFragment;
import com.ximalaya.ting.android.host.util.r;
import com.ximalaya.ting.android.hybridview.component.Component;
import com.ximalaya.ting.android.hybridview.p;
import com.ximalaya.ting.android.hybridview.z;
import com.ximalaya.ting.android.shareservice.base.IShareDstType;
import com.ximalaya.ting.android.xmtrace.PluginAgent;
import java.io.File;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class b extends com.ximalaya.ting.android.hybridview.e.c {
    private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;
    BroadcastReceiver bPW;

    static {
        ajc$preClinit();
    }

    private static void ajc$preClinit() {
        org.a.b.b.b bVar = new org.a.b.b.b("JsSdkShareAction.java", b.class);
        ajc$tjp_0 = bVar.a("method-call", bVar.b("1", com.ximalaya.ting.android.host.model.ad.c.TYPE_TOUTIAO_SHOW, "com.ximalaya.ting.android.framework.view.dialog.MyProgressDialog", "", "", "", "void"), TbsListener.ErrorCode.NEEDDOWNLOAD_FALSE_6);
    }

    @Override // com.ximalaya.ting.android.hybridview.e.c
    public boolean PE() {
        return false;
    }

    @Override // com.ximalaya.ting.android.hybridview.e.c
    public void a(final p pVar, JSONObject jSONObject, final com.ximalaya.ting.android.hybridview.e.d.a aVar, Component component, String str) {
        String strOptString;
        String strOptString2;
        super.a(pVar, jSONObject, aVar, component, str);
        String strOptString3 = jSONObject.optString(Message.TITLE);
        String strOptString4 = jSONObject.optString("desc");
        String strOptString5 = jSONObject.optString("link");
        String strOptString6 = jSONObject.optString("imgUrl");
        String strOptString7 = jSONObject.optString("type");
        String strOptString8 = jSONObject.optString("dataUrl");
        final String str2 = "";
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(CommandMessage.PARAMS);
        String strOptString9 = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optString("content") : "";
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("channel");
        if (jSONArrayOptJSONArray != null) {
            jSONArrayOptJSONArray.length();
            strOptString = "";
        } else {
            strOptString = jSONObject.optString("channel", "");
        }
        if (!TextUtils.isEmpty(strOptString7) && "picture".equals(strOptString7)) {
            if (jSONArrayOptJSONArray == null) {
                jSONArrayOptJSONArray = new JSONArray().put(strOptString);
            }
            a(jSONArrayOptJSONArray, strOptString6, pVar.getActivityContext(), strOptString3);
        } else if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 1) {
            r.b(pVar.getActivityContext(), jSONArrayOptJSONArray, new com.ximalaya.ting.android.host.model.share.c(strOptString5, strOptString6, strOptString3, strOptString4, strOptString9), strOptString7, strOptString8);
        } else {
            try {
                strOptString2 = jSONArrayOptJSONArray.optString(0);
            } catch (Exception e) {
                e.printStackTrace();
                strOptString2 = strOptString;
            }
            if (!TextUtils.isEmpty(strOptString7) && "miniProgram".equals(strOptString7)) {
                r.a(pVar.getActivityContext(), strOptString2, strOptString3, strOptString4, strOptString5, strOptString6, strOptString7, strOptString8, jSONObject.optString("miniProgramId"), jSONObject.optString("miniProgramPath"), jSONObject.optInt("miniProgramType", 0));
            } else {
                r.a(pVar.getActivityContext(), strOptString2, strOptString3, strOptString4, strOptString5, strOptString6, strOptString7, strOptString8, strOptString9);
            }
            str2 = strOptString2;
        }
        if (aVar != null) {
            com.ximalaya.ting.android.host.manager.f.Sq().a(new com.ximalaya.ting.android.host.manager.f.b() { // from class: com.ximalaya.ting.android.host.hybrid.providerSdk.p.b.1
                @Override // com.ximalaya.ting.android.host.manager.f.b
                public void gB(String str3) {
                    if (pVar.getAttachFragment() != null && (pVar.getAttachFragment() instanceof BaseFragment) && ((BaseFragment) pVar.getAttachFragment()).IX()) {
                        b bVar = b.this;
                        if (!TextUtils.isEmpty(str2)) {
                            str3 = str2;
                        }
                        aVar.b(bVar.a(0, str3, str2, pVar.getActivityContext().getApplicationContext()));
                        com.ximalaya.ting.android.host.manager.f.Sq().Sr();
                    }
                }

                @Override // com.ximalaya.ting.android.host.manager.f.b
                public void gC(String str3) {
                    if (pVar.getAttachFragment() != null && (pVar.getAttachFragment() instanceof BaseFragment) && ((BaseFragment) pVar.getAttachFragment()).IX()) {
                        b bVar = b.this;
                        if (!TextUtils.isEmpty(str2)) {
                            str3 = str2;
                        }
                        aVar.b(bVar.a(-1, str3, str2, pVar.getActivityContext().getApplicationContext()));
                        com.ximalaya.ting.android.host.manager.f.Sq().Sr();
                    }
                }
            });
        }
        this.bPW = new BroadcastReceiver() { // from class: com.ximalaya.ting.android.host.hybrid.providerSdk.p.b.2
            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context, Intent intent) {
                aVar.b(z.g(-1L, "分享取消"));
                android.support.v4.content.c.N(pVar.getActivityContext()).unregisterReceiver(this);
            }
        };
        android.support.v4.content.c.N(pVar.getActivityContext()).a(this.bPW, new IntentFilter("com.ximalaya.android.ting.ACTION_CANCEL_SHARE_DIALOG"));
    }

    @Override // com.ximalaya.ting.android.hybridview.e.c
    public void b(p pVar) {
        super.b(pVar);
        if (this.bPW != null) {
            android.support.v4.content.c.N(pVar.getActivityContext()).unregisterReceiver(this.bPW);
        }
    }

    @Override // com.ximalaya.ting.android.hybridview.e.c
    public void a(p pVar) {
        super.a(pVar);
        if (this.bPW != null) {
            android.support.v4.content.c.N(pVar.getActivityContext()).unregisterReceiver(this.bPW);
        }
    }

    public void a(final JSONArray jSONArray, String str, final Activity activity, final String str2) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        final com.ximalaya.ting.android.framework.view.dialog.j jVar = new com.ximalaya.ting.android.framework.view.dialog.j(activity);
        jVar.setMessage("请稍候...");
        jVar.setCancelable(false);
        jVar.setCanceledOnTouchOutside(false);
        org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, jVar);
        try {
            jVar.show();
            PluginAgent.aspectOf().afterDialogShow(aVarA);
            if (!str.startsWith("http") && !str.startsWith("https")) {
                try {
                    File file = new File(str);
                    if (file.exists()) {
                        str = Uri.fromFile(file).toString();
                    }
                } catch (Exception unused) {
                }
            }
            final String str3 = str;
            com.ximalaya.ting.android.framework.c.h.bZ(activity.getApplicationContext()).a(str, (com.ximalaya.ting.android.framework.c.h.e) null, new com.ximalaya.ting.android.framework.c.h.a() { // from class: com.ximalaya.ting.android.host.hybrid.providerSdk.p.b.3
                @Override // com.ximalaya.ting.android.framework.c.h.a
                public void e(String str4, Bitmap bitmap) {
                    JSONArray jSONArray2;
                    jVar.cancel();
                    if (bitmap == null || bitmap.isRecycled() || (jSONArray2 = jSONArray) == null || jSONArray2.length() <= 0) {
                        return;
                    }
                    if (jSONArray.length() > 1) {
                        r.a(activity, jSONArray, bitmap, str3, str2);
                        return;
                    }
                    if (TextUtils.equals(IShareDstType.SHARE_TYPE_WX_CIRCLE, jSONArray.optString(0)) || TextUtils.equals(IShareDstType.SHARE_TYPE_WX_FRIEND, jSONArray.optString(0))) {
                        r.a(activity, jSONArray.optString(0), bitmap, 33);
                        return;
                    }
                    if (TextUtils.equals(IShareDstType.SHARE_TYPE_QQ, jSONArray.optString(0))) {
                        r.a(activity, str4, bitmap);
                    } else if (TextUtils.equals(IShareDstType.SHARE_TYPE_QZONE, jSONArray.optString(0))) {
                        r.a(activity, str4, str2);
                    } else if (TextUtils.equals(IShareDstType.SHARE_TYPE_SINA_WB, jSONArray.optString(0))) {
                        r.b(activity, jSONArray.optString(0), bitmap, 33);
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
