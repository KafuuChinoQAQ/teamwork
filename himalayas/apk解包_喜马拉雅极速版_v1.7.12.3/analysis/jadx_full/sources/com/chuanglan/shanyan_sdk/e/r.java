package com.chuanglan.shanyan_sdk.e;

import android.content.Context;
import android.os.SystemClock;
import android.util.Base64;
import com.cmic.sso.sdk.auth.AuthnHelper;
import com.cmic.sso.sdk.auth.TokenListener;
import com.sdk.base.api.UiOauthListener;
import com.sdk.base.framework.bean.OauthResultMode;
import com.sdk.mobile.handler.UiHandler;
import com.sdk.mobile.manager.login.cucc.UiOauthManager;
import com.sdk.mobile.manager.login.manager.UiConfig;
import com.xiaomi.mipush.sdk.Constants;
import com.ximalaya.ting.android.opensdk.model.advertis.Advertis;
import com.ximalaya.ting.android.xmtrace.model.Event;
import java.util.concurrent.ExecutorService;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static boolean f2469a = false;
    private static volatile r aJG;
    private a aJH;
    private UiHandler aJI;
    private Context c;
    private AuthnHelper d;
    private boolean g = false;
    private String h;

    public interface a {
        void a();

        void a(int i, String str, int i2, String str2, String str3, long j, long j2, long j3);

        void a(int i, String str, String str2, long j, long j2, long j3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String a(OauthResultMode oauthResultMode, long j, long j2, long j3) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("code", oauthResultMode.getCode() + "");
            jSONObject.put("status", oauthResultMode.getStatus() + "");
            if (oauthResultMode.getMsg() != null) {
                jSONObject.put("msg", oauthResultMode.getMsg());
            }
            if (oauthResultMode.getObject() != null) {
                jSONObject.put("obj", oauthResultMode.getObject());
            }
            if (oauthResultMode.getSeq() != null) {
                jSONObject.put("seq", oauthResultMode.getSeq());
            }
        } catch (Exception e) {
            e.printStackTrace();
            a(1014, "CUCCtoJsonString" + e.toString(), 4, "1014", e.getClass().getName(), j, j2, j3);
        }
        return jSONObject.toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str, String str2, UiHandler uiHandler, boolean z, long j, long j2, long j3) {
        String str3;
        try {
            String str4 = (String) com.chuanglan.shanyan_sdk.c.q.b(this.c, com.ximalaya.ting.android.hybridview.e.a.a.cIc, "");
            String str5 = (String) com.chuanglan.shanyan_sdk.c.q.b(this.c, "accountFlag", "");
            this.aJI = uiHandler;
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("ap", str4);
            jSONObject.put("tk", str2);
            jSONObject.put("dd", com.chuanglan.shanyan_sdk.c.q.b(this.c, "DID", ""));
            jSONObject.put("ud", com.chuanglan.shanyan_sdk.c.q.b(this.c, "uuid", ""));
            jSONObject.put("vs", "2.3.0.0");
            String strA = com.chuanglan.shanyan_sdk.c.b.a(this.h);
            String strEncodeToString = Base64.encodeToString(com.chuanglan.shanyan_sdk.c.b.a(jSONObject.toString().getBytes("utf-8"), strA.substring(0, 16), strA.substring(16)), 11);
            JSONObject jSONObject2 = new JSONObject();
            if (com.chuanglan.shanyan_sdk.c.f.b(str5) && "1".equals(str5)) {
                str3 = "A" + str + str4 + Constants.ACCEPT_TIME_SEPARATOR_SERVER + strEncodeToString;
            } else {
                str3 = "A" + str + Constants.ACCEPT_TIME_SEPARATOR_SERVER + strEncodeToString;
            }
            jSONObject2.put("token", str3);
            a(1000, jSONObject2.toString(), str2, j, j2, j3);
            if (z) {
                c();
                if (this.d != null) {
                    this.d.quitAuthActivity();
                }
            }
        } catch (Exception e) {
            a(1014, "getMobileNum()" + e.toString(), 3, "1014", e.getClass().getName(), j, j2, j3);
            if (z) {
                c();
                AuthnHelper authnHelper = this.d;
                if (authnHelper != null) {
                    authnHelper.quitAuthActivity();
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str, String str2, boolean z, long j, long j2, long j3) {
        String str3 = (String) com.chuanglan.shanyan_sdk.c.q.b(this.c, "ctcc_number", "");
        String str4 = (String) com.chuanglan.shanyan_sdk.c.q.b(this.c, "ctcc_accessCode", "");
        String str5 = (String) com.chuanglan.shanyan_sdk.c.q.b(this.c, "ctcc_gwAuth", "");
        if (!com.chuanglan.shanyan_sdk.c.f.b(str3) || !com.chuanglan.shanyan_sdk.c.f.b(str4) || !com.chuanglan.shanyan_sdk.c.f.b(str5)) {
            com.chuanglan.shanyan_sdk.a.vB().a(3, "CTCC", j2, j3);
        } else {
            com.chuanglan.shanyan_sdk.a.vB().vC();
            com.chuanglan.shanyan_sdk.c.a.a(this.c, str4, str3, str5, str, str2, z, j, j2, j3);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(final boolean z, final long j, final long j2, final long j3) {
        UiConfig uiConfig = new UiConfig();
        uiConfig.setAdapterSystemBar(true);
        uiConfig.setShowLoading(false);
        uiConfig.setShowProtocolBox(true);
        this.g = true;
        Integer num = (Integer) com.chuanglan.shanyan_sdk.c.q.b(this.c, "getPhoneInfoTimeOut", 4);
        if (num == null) {
            num = 4;
        }
        UiOauthManager.getInstance(this.c).openActivity(uiConfig, num.intValue(), new UiOauthListener() { // from class: com.chuanglan.shanyan_sdk.e.r.2
            @Override // com.sdk.base.api.UiOauthListener
            public void onFailed(OauthResultMode oauthResultMode, UiHandler uiHandler) {
                if (z) {
                    uiHandler.finish();
                }
                r rVar = r.this;
                rVar.a(1007, rVar.a(oauthResultMode, j, j2, j3), 4, "1007", r.this.b(oauthResultMode, j, j2, j3), j, j2, j3);
            }

            /* JADX WARN: Code duplicated, block: B:16:0x00b9 A[Catch: Exception -> 0x00ee, TryCatch #0 {Exception -> 0x00ee, blocks: (B:5:0x0010, B:7:0x0016, B:10:0x0039, B:13:0x0051, B:14:0x0082, B:16:0x00b9, B:17:0x00bd), top: B:27:0x0010 }] */
            @Override // com.sdk.base.api.UiOauthListener
            public void onSuccess(OauthResultMode oauthResultMode, UiHandler uiHandler) {
                if (r.this.g) {
                    r.this.g = false;
                    try {
                        if (oauthResultMode.getObject() != null) {
                            String strOptString = new JSONObject(oauthResultMode.getObject().toString()).optString("accessCode");
                            int code = oauthResultMode.getCode();
                            int status = oauthResultMode.getStatus();
                            if (com.chuanglan.shanyan_sdk.c.f.b(strOptString) && code == 0) {
                                r.this.a("2", strOptString, uiHandler, z, j, j2, j3);
                            } else if (101007 == status) {
                                r.this.a(Advertis.TYPE_VIDEO_AND_DANMU, "点击返回，用户取消免密登录", 4, status + "", r.this.b(oauthResultMode, j, j2, j3), j, j2, j3);
                            } else {
                                r.this.a(1003, r.this.a(oauthResultMode, j, j2, j3), 4, "1003", r.this.b(oauthResultMode, j, j2, j3), j, j2, j3);
                                if (z) {
                                    uiHandler.finish();
                                }
                            }
                        } else {
                            r.this.a(1003, r.this.a(oauthResultMode, j, j2, j3), 4, "1003", r.this.b(oauthResultMode, j, j2, j3), j, j2, j3);
                            if (z) {
                                uiHandler.finish();
                            }
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                        if (z) {
                            uiHandler.finish();
                        }
                        r.this.a(1014, "mCUCCLogin()" + e.toString(), 4, "1014", e.getClass().getName(), j, j2, j3);
                    }
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String b(OauthResultMode oauthResultMode, long j, long j2, long j3) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("code", oauthResultMode.getCode() + "");
            jSONObject.put("status", oauthResultMode.getStatus() + "");
            if (oauthResultMode.getMsg() != null) {
                jSONObject.put("msg", oauthResultMode.getMsg());
            }
            if (oauthResultMode.getSeq() != null) {
                jSONObject.put("seq", oauthResultMode.getSeq());
            }
        } catch (Exception e) {
            e.printStackTrace();
            a(1014, "CUCCtoJsonString" + e.toString(), 4, "1014", e.getClass().getName(), j, j2, j3);
        }
        return jSONObject.toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(String str, String str2, boolean z, long j, long j2, long j3) {
        com.chuanglan.shanyan_sdk.a.vB().vC();
        c(str, str2, z, j, j2, j3);
    }

    private void c(String str, String str2, final boolean z, final long j, final long j2, final long j3) {
        f2469a = true;
        this.d.loginAuth(str, str2, new TokenListener() { // from class: com.chuanglan.shanyan_sdk.e.r.3
            @Override // com.cmic.sso.sdk.auth.TokenListener
            public void onGetTokenComplete(int i, JSONObject jSONObject) {
                AuthnHelper authnHelper;
                if (r.f2469a) {
                    r.f2469a = false;
                    try {
                        if (jSONObject == null) {
                            r.this.a(1003, "loginAuth()SDK获取token失败", 4, "1003", "SDK获取token失败", j, j2, j3);
                            if (!z || r.this.d == null) {
                                return;
                            } else {
                                authnHelper = r.this.d;
                            }
                        } else if (jSONObject.has("resultCode")) {
                            int iOptInt = jSONObject.optInt("resultCode");
                            if (jSONObject.has("token") && iOptInt == 103000) {
                                r.this.a("1", jSONObject.optString("token"), (UiHandler) null, z, j, j2, j3);
                                return;
                            }
                            if (iOptInt == 102101 || iOptInt == 102102 || iOptInt == 102103 || iOptInt == 200025 || iOptInt == 102507) {
                                r.this.a(1007, "loginAuth()" + jSONObject.toString(), 4, iOptInt + "", com.chuanglan.shanyan_sdk.c.a.p(jSONObject), j, j2, j3);
                                if (!z || r.this.d == null) {
                                    return;
                                } else {
                                    authnHelper = r.this.d;
                                }
                            } else {
                                if (iOptInt == 200020) {
                                    r.this.a(Advertis.TYPE_VIDEO_AND_DANMU, "点击返回，用户取消免密登录", 4, iOptInt + "", jSONObject.toString(), j, j2, j3);
                                    return;
                                }
                                r.this.a(1003, "loginAuth()" + jSONObject.toString(), 4, iOptInt + "", com.chuanglan.shanyan_sdk.c.a.p(jSONObject), j, j2, j3);
                                if (!z || r.this.d == null) {
                                    return;
                                } else {
                                    authnHelper = r.this.d;
                                }
                            }
                        } else {
                            r.this.a(1003, "loginAuth()" + jSONObject.toString(), 4, "1003", com.chuanglan.shanyan_sdk.c.a.p(jSONObject), j, j2, j3);
                            if (!z || r.this.d == null) {
                                return;
                            } else {
                                authnHelper = r.this.d;
                            }
                        }
                        authnHelper.quitAuthActivity();
                    } catch (Exception e) {
                        e.printStackTrace();
                        r.this.a(1014, "loginAuth()" + e.toString(), 4, "1014", e.getClass().getName(), j, j2, j3);
                        if (!z || r.this.d == null) {
                            return;
                        }
                        r.this.d.quitAuthActivity();
                    }
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d() {
        a aVar = this.aJH;
        if (aVar != null) {
            aVar.a();
        }
    }

    public static r wN() {
        if (aJG == null) {
            synchronized (r.class) {
                if (aJG == null) {
                    aJG = new r();
                }
            }
        }
        return aJG;
    }

    public void a(int i, String str, int i2, String str2, String str3, long j, long j2, long j3) {
        a aVar = this.aJH;
        if (aVar != null) {
            aVar.a(i, str, i2, str2, str3, j, j2, j3);
        }
    }

    public void a(int i, String str, String str2, long j, long j2, long j3) {
        a aVar = this.aJH;
        if (aVar != null) {
            aVar.a(i, str, str2, j, j2, j3);
        }
    }

    public void a(Context context, AuthnHelper authnHelper, String str) {
        this.c = context;
        this.d = authnHelper;
        this.h = str;
    }

    public void a(a aVar) {
        this.aJH = aVar;
    }

    public void a(ExecutorService executorService, final boolean z, final String str, final String str2, final String str3, final long j, final long j2) {
        if (com.chuanglan.shanyan_sdk.b.aHP.getAndSet(false)) {
            executorService.execute(new Runnable() { // from class: com.chuanglan.shanyan_sdk.e.r.1
                @Override // java.lang.Runnable
                public void run() {
                    r rVar;
                    String str4;
                    String str5;
                    boolean z2;
                    long jLongValue;
                    long j3;
                    long j4;
                    com.chuanglan.shanyan_sdk.b.D = SystemClock.uptimeMillis();
                    Long lValueOf = Long.valueOf(SystemClock.uptimeMillis());
                    try {
                        com.chuanglan.shanyan_sdk.c.j.b("ProcessLogger", "startOpenLoginAuth===isFinish=" + z);
                        r.this.d();
                        switch (str3) {
                            case "CMCC":
                                com.chuanglan.shanyan_sdk.a.vB().vC();
                                rVar = r.this;
                                str4 = str;
                                str5 = str2;
                                z2 = z;
                                jLongValue = lValueOf.longValue();
                                j3 = j;
                                j4 = j2;
                                break;
                            case "CUCC":
                                com.chuanglan.shanyan_sdk.a.vB().vC();
                                r.this.a(z, lValueOf.longValue(), j, j2);
                                return;
                            case "CTCC":
                                r.this.a(str, str2, z, lValueOf.longValue(), j, j2);
                                return;
                            default:
                                com.chuanglan.shanyan_sdk.a.vB().vC();
                                rVar = r.this;
                                str4 = str;
                                str5 = str2;
                                z2 = z;
                                jLongValue = lValueOf.longValue();
                                j3 = j;
                                j4 = j2;
                                break;
                        }
                        rVar.b(str4, str5, z2, jLongValue, j3, j4);
                    } catch (Exception e) {
                        e.printStackTrace();
                        r.this.a(1014, "prestart()" + e.toString(), 3, "1014", e.getClass().getName(), lValueOf.longValue(), j, j2);
                    }
                }
            });
        }
    }

    public void b() {
        if (this.c == null) {
            com.chuanglan.shanyan_sdk.a.vB().b(1014, 3, Event.VALUE_TYPE_SOURCE_MODULE, com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT, "openLoginAuthMethod()未初始化", System.currentTimeMillis() + "", 0L, 0L, "1014", "openLoginAuthMethod()未初始化", false, false);
            return;
        }
        com.chuanglan.shanyan_sdk.b.y = SystemClock.uptimeMillis();
        long jUptimeMillis = SystemClock.uptimeMillis();
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            com.chuanglan.shanyan_sdk.c.j.b("ProcessLogger", "openLoginAuthMethod===" + com.chuanglan.shanyan_sdk.b.aHP.get());
            if (com.chuanglan.shanyan_sdk.c.n.a(this.c) && com.chuanglan.shanyan_sdk.b.aHP.get()) {
                com.chuanglan.shanyan_sdk.b.aHR.set(true);
                com.chuanglan.shanyan_sdk.a.vB().a(3, null, jUptimeMillis, jCurrentTimeMillis);
                com.chuanglan.shanyan_sdk.b.J = false;
            } else {
                a(1031, "拉起授权页请求频繁", 3, "1031", "拉起授权页请求频繁", SystemClock.uptimeMillis(), jUptimeMillis, jCurrentTimeMillis);
            }
        } catch (Exception e) {
            e.printStackTrace();
            a(1014, "openLoginAuthMethod()" + e.toString(), 3, "1014", e.getClass().getName(), SystemClock.uptimeMillis(), jUptimeMillis, jCurrentTimeMillis);
        }
    }

    public void c() {
        UiHandler uiHandler = this.aJI;
        if (uiHandler != null) {
            uiHandler.disMiss();
            this.aJI.finish();
            this.aJI = null;
        }
    }
}
