package com.ximalaya.ting.android.host.fragment.web.a;

import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import com.coloros.mcssdk.mode.CommandMessage;
import com.coloros.mcssdk.mode.Message;
import com.tencent.smtt.sdk.TbsListener;
import com.ximalaya.ting.android.framework.c.h;
import com.ximalaya.ting.android.framework.view.dialog.j;
import com.ximalaya.ting.android.host.manager.request.CommonRequestM;
import com.ximalaya.ting.android.host.util.r;
import com.ximalaya.ting.android.shareservice.base.IShareDstType;
import com.ximalaya.ting.android.xmtrace.PluginAgent;
import java.io.File;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.net.URLEncoder;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class f extends c {
    private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;
    private final com.ximalaya.ting.android.host.manager.a.b.a bKQ;
    private final com.ximalaya.ting.android.host.manager.f.b bKR;
    private String mChannel;

    static {
        ajc$preClinit();
    }

    private static void ajc$preClinit() {
        org.a.b.b.b bVar = new org.a.b.b.b("JSShareModule.java", f.class);
        ajc$tjp_0 = bVar.a("method-call", bVar.b("1", com.ximalaya.ting.android.host.model.ad.c.TYPE_TOUTIAO_SHOW, "com.ximalaya.ting.android.framework.view.dialog.MyProgressDialog", "", "", "", "void"), TbsListener.ErrorCode.COPY_TMPDIR_ERROR);
    }

    public f(Context context, com.ximalaya.ting.android.host.fragment.web.a.InterfaceC0208a interfaceC0208a) {
        super(context, interfaceC0208a);
        this.bKQ = new com.ximalaya.ting.android.host.manager.a.b.a() { // from class: com.ximalaya.ting.android.host.fragment.web.a.f.1
        };
        this.bKR = new com.ximalaya.ting.android.host.manager.f.b() { // from class: com.ximalaya.ting.android.host.fragment.web.a.f.2
            @Override // com.ximalaya.ting.android.host.manager.f.b
            public void gB(String str) {
                com.ximalaya.ting.android.xmutil.d.d("JSBaseModule", "onShareSuccess IN");
                if (!f.this.bIS.IX()) {
                    com.ximalaya.ting.android.xmutil.d.d("JSBaseModule", "onShareSuccess OUT");
                    return;
                }
                f fVar = f.this;
                if (!TextUtils.isEmpty(fVar.mChannel)) {
                    str = f.this.mChannel;
                }
                String strQ = fVar.q(0, str);
                com.ximalaya.ting.android.xmutil.d.d("JSBaseModule", "result");
                if (!TextUtils.isEmpty(strQ)) {
                    try {
                        f.this.X(URLEncoder.encode(strQ, "UTF-8"), f.this.bIS.Ov());
                    } catch (UnsupportedEncodingException e) {
                        e.printStackTrace();
                    }
                }
                com.ximalaya.ting.android.host.manager.f.Sq().Sr();
                com.ximalaya.ting.android.xmutil.d.d("JSBaseModule", "onShareSuccess OUT");
            }

            @Override // com.ximalaya.ting.android.host.manager.f.b
            public void gC(String str) {
                com.ximalaya.ting.android.xmutil.d.d("JSBaseModule", "onShareFail IN");
                if (f.this.bIS.IX()) {
                    f fVar = f.this;
                    if (!TextUtils.isEmpty(fVar.mChannel)) {
                        str = f.this.mChannel;
                    }
                    String strQ = fVar.q(-1, str);
                    if (!TextUtils.isEmpty(strQ)) {
                        f fVar2 = f.this;
                        fVar2.X(strQ, fVar2.bIS.Ov());
                    }
                    com.ximalaya.ting.android.host.manager.f.Sq().Sr();
                }
            }
        };
    }

    public void appShareSound(String str, String str2) {
        final int iIntValue;
        final long jLongValue;
        try {
            iIntValue = Integer.valueOf(str).intValue();
            jLongValue = Long.valueOf(str2).longValue();
        } catch (Exception unused) {
            iIntValue = -1;
            jLongValue = -1;
        }
        runOnUiThread(new Runnable() { // from class: com.ximalaya.ting.android.host.fragment.web.a.f.3
            @Override // java.lang.Runnable
            public void run() {
                if (iIntValue < 0 || jLongValue < 0) {
                    f.this.gp("活动不存在！");
                } else {
                    r.a(f.this.bIS.getActivity(), iIntValue, jLongValue, 16);
                }
            }
        });
    }

    public void appShareActivity(String str) {
        final int iIntValue;
        try {
            iIntValue = Integer.valueOf(str).intValue();
        } catch (Exception unused) {
            iIntValue = -1;
        }
        runOnUiThread(new Runnable() { // from class: com.ximalaya.ting.android.host.fragment.web.a.f.4
            @Override // java.lang.Runnable
            public void run() {
                if (iIntValue < 0) {
                    f.this.gp("活动不存在！");
                } else {
                    r.b(f.this.bIS.getActivity(), iIntValue, 14);
                }
            }
        });
    }

    public void appShareActivity(String str, final String str2) {
        final int iIntValue;
        try {
            iIntValue = Integer.valueOf(str).intValue();
        } catch (Exception unused) {
            iIntValue = -1;
        }
        if (this.bIS.getActivity() == null) {
            return;
        }
        runOnUiThread(new Runnable() { // from class: com.ximalaya.ting.android.host.fragment.web.a.f.5
            @Override // java.lang.Runnable
            public void run() {
                if (iIntValue < 0) {
                    f.this.gp("活动不存在！");
                    return;
                }
                try {
                    r.b(f.this.bIS.getActivity(), iIntValue, 14);
                    if (TextUtils.isEmpty(str2)) {
                        return;
                    }
                    f.this.bIS.gt(str2);
                    if (com.ximalaya.ting.android.host.manager.a.b.dc(f.this.mContext) != null) {
                        com.ximalaya.ting.android.host.manager.a.b.dc(f.this.mContext).a(f.this.bKQ);
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
    }

    public void appShareVote(String str, String str2) {
        final int iIntValue;
        final long jLongValue;
        try {
            iIntValue = Integer.valueOf(str).intValue();
            jLongValue = Long.valueOf(str2).longValue();
        } catch (Exception unused) {
            iIntValue = -1;
            jLongValue = -1;
        }
        runOnUiThread(new Runnable() { // from class: com.ximalaya.ting.android.host.fragment.web.a.f.6
            @Override // java.lang.Runnable
            public void run() {
                if (iIntValue < 0 || jLongValue < 0) {
                    f.this.gp("活动不存在！");
                } else {
                    r.a(f.this.bIS.getActivity(), iIntValue, jLongValue, 15);
                }
            }
        });
    }

    public void a(String str, final JSONArray jSONArray, String str2, final String str3) {
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        final j jVar = new j(this.mActivity);
        jVar.setMessage("请稍候...");
        jVar.setCancelable(false);
        jVar.setCanceledOnTouchOutside(false);
        org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, jVar);
        try {
            jVar.show();
            PluginAgent.aspectOf().afterDialogShow(aVarA);
            if (!str2.startsWith("http") && !str2.startsWith("https")) {
                try {
                    File file = new File(str2);
                    if (file.exists()) {
                        str2 = Uri.fromFile(file).toString();
                    }
                } catch (Exception unused) {
                }
            }
            final String str4 = str2;
            h.bZ(this.mContext).a(str2, (h.e) null, new h.a() { // from class: com.ximalaya.ting.android.host.fragment.web.a.f.7
                @Override // com.ximalaya.ting.android.framework.c.h.a
                public void e(String str5, Bitmap bitmap) {
                    JSONArray jSONArray2;
                    jVar.cancel();
                    if (bitmap == null || bitmap.isRecycled() || (jSONArray2 = jSONArray) == null || jSONArray2.length() <= 0) {
                        return;
                    }
                    if (jSONArray.length() > 1) {
                        r.a(f.this.mActivity, jSONArray, bitmap, str4, str3);
                        return;
                    }
                    if (TextUtils.equals(IShareDstType.SHARE_TYPE_WX_CIRCLE, jSONArray.optString(0)) || TextUtils.equals(IShareDstType.SHARE_TYPE_WX_FRIEND, jSONArray.optString(0))) {
                        r.a(f.this.mActivity, jSONArray.optString(0), bitmap, 33);
                    } else if (TextUtils.equals(IShareDstType.SHARE_TYPE_QQ, jSONArray.optString(0))) {
                        r.a(f.this.mActivity, str5, bitmap);
                    }
                }
            }, false);
        } catch (Throwable th) {
            PluginAgent.aspectOf().afterDialogShow(aVarA);
            throw th;
        }
    }

    public void multiShare(String str, String str2) {
        String strOptString;
        String strOptString2;
        String strOptString3;
        JSONObject jSONObjectOptJSONObject;
        try {
            str2 = URLDecoder.decode(str2, "utf-8");
        } catch (UnsupportedEncodingException e) {
            e.printStackTrace();
        }
        try {
            JSONObject jSONObject = new JSONObject(str2);
            String strOptString4 = jSONObject.optString(Message.TITLE);
            String strOptString5 = jSONObject.optString("desc");
            String strOptString6 = jSONObject.optString("link");
            String strOptString7 = jSONObject.optString("imgUrl");
            String strOptString8 = jSONObject.optString("type");
            String strOptString9 = jSONObject.optString("dataUrl");
            if (!jSONObject.has(CommandMessage.PARAMS) || (jSONObjectOptJSONObject = jSONObject.optJSONObject(CommandMessage.PARAMS)) == null) {
                strOptString = null;
                strOptString2 = null;
                strOptString3 = null;
            } else {
                strOptString2 = jSONObjectOptJSONObject.optString("srcId", "");
                strOptString3 = jSONObjectOptJSONObject.optString("srcType", "");
                strOptString = jSONObjectOptJSONObject.optString("subType", "");
            }
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("channel");
            String strOptString10 = (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() <= 0) ? jSONObject.optString("channel", "") : "";
            if (!TextUtils.isEmpty(strOptString8) && "picture".equals(strOptString8)) {
                if (jSONArrayOptJSONArray == null) {
                    jSONArrayOptJSONArray = new JSONArray().put(strOptString10);
                }
                a(str, jSONArrayOptJSONArray, strOptString7, strOptString4);
            } else if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
                com.ximalaya.ting.android.host.manager.share.d dVarA = r.a(this.mActivity, jSONArrayOptJSONArray, new com.ximalaya.ting.android.host.model.share.c(strOptString6, strOptString7, strOptString4, strOptString5, !TextUtils.isEmpty(strOptString2) ? new com.ximalaya.ting.android.host.model.share.c.a(strOptString2, strOptString3, strOptString) : null), strOptString8, strOptString9);
                if (dVarA != null && this.bIS != null) {
                    this.bIS.a(dVarA);
                    this.bIS.Ow().a(this.bIS.getAdvertis(), 4, this.bIS.getSourceId());
                    this.bIS.Ow().setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.ximalaya.ting.android.host.fragment.web.a.f.8
                        @Override // android.content.DialogInterface.OnDismissListener
                        public void onDismiss(DialogInterface dialogInterface) {
                            f.this.bIS.a((com.ximalaya.ting.android.host.manager.share.d) null);
                        }
                    });
                }
            } else {
                this.mChannel = strOptString10;
                r.a(this.mActivity, strOptString10, strOptString4, strOptString5, strOptString6, strOptString7, strOptString8, strOptString9);
            }
            this.bIS.gt(str);
            if (TextUtils.isEmpty(str)) {
                return;
            }
            com.ximalaya.ting.android.host.manager.f.Sq().a(this.bKR);
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
    }

    public void shareForCoupon(String str, String str2) {
        try {
            str2 = URLDecoder.decode(str2, "utf-8");
        } catch (UnsupportedEncodingException e) {
            e.printStackTrace();
        }
        try {
            JSONObject jSONObject = new JSONObject(str2);
            String strOptString = jSONObject.optString("type");
            long jOptLong = jSONObject.optLong(com.ximalaya.ting.android.host.xdcs.a.b.ALBUMID);
            if (jOptLong == 0) {
                jOptLong = jSONObject.optLong("activityId");
            }
            r.a(this.mActivity, strOptString, jOptLong, jSONObject.optLong(com.ximalaya.ting.android.host.xdcs.a.b.COUPON_ID), 28);
            this.bIS.gt(str);
            if (TextUtils.isEmpty(str)) {
                return;
            }
            com.ximalaya.ting.android.host.manager.f.Sq().a(this.bKR);
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String q(int i, String str) {
        com.ximalaya.ting.android.xmutil.d.d("JSBaseModule", "createMultiShareResult IN");
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("ret", i);
            if (i == 0) {
                jSONObject.put("msg", "分享成功");
            } else {
                jSONObject.put("msg", "分享失败");
            }
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("device", "android");
            jSONObject2.put("deviceId", com.ximalaya.ting.android.host.util.a.c.getDeviceToken(this.mContext));
            jSONObject2.put("appVersion", CommonRequestM.getInstanse().getVersionName());
            jSONObject2.put("osVersion", String.valueOf(Build.VERSION.SDK_INT));
            if (TextUtils.isEmpty(str)) {
                jSONObject2.put("channel", this.mChannel);
            } else {
                jSONObject2.put("channel", str);
            }
            jSONObject.put("data", jSONObject2);
            return jSONObject.toString();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
