package com.tencent.connect.common;

import android.content.Intent;
import com.tencent.open.a.f;
import com.tencent.open.d.g;
import com.tencent.open.d.i;
import com.tencent.tauth.d;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class b {
    private static b bjz;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Map<String, a> f3528b;

    public static b FN() {
        if (bjz == null) {
            bjz = new b();
        }
        return bjz;
    }

    private b() {
        this.f3528b = Collections.synchronizedMap(new HashMap());
        if (this.f3528b == null) {
            this.f3528b = Collections.synchronizedMap(new HashMap());
        }
    }

    public Object a(int i, com.tencent.tauth.b bVar) {
        a aVarPut;
        String strA = g.a(i);
        if (strA == null) {
            f.e("openSDK_LOG.UIListenerManager", "setListener action is null! rquestCode=" + i);
            return null;
        }
        synchronized (this.f3528b) {
            aVarPut = this.f3528b.put(strA, new a(i, bVar));
        }
        if (aVarPut == null) {
            return null;
        }
        return aVarPut.bjB;
    }

    public Object a(String str, com.tencent.tauth.b bVar) {
        a aVarPut;
        int iA = g.a(str);
        if (iA == -1) {
            f.e("openSDK_LOG.UIListenerManager", "setListnerWithAction fail, action = " + str);
            return null;
        }
        synchronized (this.f3528b) {
            aVarPut = this.f3528b.put(str, new a(iA, bVar));
        }
        if (aVarPut == null) {
            return null;
        }
        return aVarPut.bjB;
    }

    public com.tencent.tauth.b hI(int i) {
        String strA = g.a(i);
        if (strA == null) {
            f.e("openSDK_LOG.UIListenerManager", "getListner action is null! rquestCode=" + i);
            return null;
        }
        return eu(strA);
    }

    public com.tencent.tauth.b eu(String str) {
        a aVar;
        if (str == null) {
            f.e("openSDK_LOG.UIListenerManager", "getListnerWithAction action is null!");
            return null;
        }
        synchronized (this.f3528b) {
            aVar = this.f3528b.get(str);
            this.f3528b.remove(str);
        }
        if (aVar == null) {
            return null;
        }
        return aVar.bjB;
    }

    public void a(Intent intent, com.tencent.tauth.b bVar) {
        f.c("openSDK_LOG.UIListenerManager", "handleDataToListener");
        if (intent == null) {
            bVar.onCancel();
            return;
        }
        String stringExtra = intent.getStringExtra("key_action");
        if ("action_login".equals(stringExtra)) {
            int intExtra = intent.getIntExtra("key_error_code", 0);
            if (intExtra == 0) {
                String stringExtra2 = intent.getStringExtra("key_response");
                if (stringExtra2 != null) {
                    try {
                        bVar.aX(i.aL(stringExtra2));
                        return;
                    } catch (JSONException e) {
                        bVar.a(new d(-4, "服务器返回数据格式有误!", stringExtra2));
                        f.b("openSDK_LOG.UIListenerManager", "OpenUi, onActivityResult, json error", e);
                        return;
                    }
                }
                f.b("openSDK_LOG.UIListenerManager", "OpenUi, onActivityResult, onComplete");
                bVar.aX(new JSONObject());
                return;
            }
            f.e("openSDK_LOG.UIListenerManager", "OpenUi, onActivityResult, onError = " + intExtra + "");
            bVar.a(new d(intExtra, intent.getStringExtra("key_error_msg"), intent.getStringExtra("key_error_detail")));
            return;
        }
        if ("action_share".equals(stringExtra)) {
            String stringExtra3 = intent.getStringExtra("result");
            String stringExtra4 = intent.getStringExtra("response");
            if ("cancel".equals(stringExtra3)) {
                bVar.onCancel();
                return;
            }
            if ("error".equals(stringExtra3)) {
                bVar.a(new d(-6, "unknown error", stringExtra4 + ""));
                return;
            }
            if ("complete".equals(stringExtra3)) {
                try {
                    bVar.aX(new JSONObject(stringExtra4 == null ? "{\"ret\": 0}" : stringExtra4));
                } catch (JSONException e2) {
                    e2.printStackTrace();
                    bVar.a(new d(-4, "json error", stringExtra4 + ""));
                }
            }
        }
    }

    private com.tencent.tauth.b b(int i, com.tencent.tauth.b bVar) {
        if (i == 11101) {
            f.e("openSDK_LOG.UIListenerManager", "登录的接口回调不能重新构建，暂时无法提供，先记录下来这种情况是否存在");
        } else if (i == 11105) {
            f.e("openSDK_LOG.UIListenerManager", "Social Api 的接口回调需要使用param来重新构建，暂时无法提供，先记录下来这种情况是否存在");
        } else if (i == 11106) {
            f.e("openSDK_LOG.UIListenerManager", "Social Api 的H5接口回调需要使用param来重新构建，暂时无法提供，先记录下来这种情况是否存在");
        }
        return bVar;
    }

    public boolean a(int i, int i2, Intent intent, com.tencent.tauth.b bVar) {
        f.c("openSDK_LOG.UIListenerManager", "onActivityResult req=" + i + " res=" + i2);
        com.tencent.tauth.b bVarHI = hI(i);
        if (bVarHI == null) {
            if (bVar != null) {
                bVarHI = b(i, bVar);
            } else {
                f.e("openSDK_LOG.UIListenerManager", "onActivityResult can't find the listener");
                return false;
            }
        }
        if (i2 != -1) {
            bVarHI.onCancel();
        } else {
            if (intent == null) {
                bVarHI.a(new d(-6, "onActivityResult intent data is null.", "onActivityResult intent data is null."));
                return true;
            }
            String stringExtra = intent.getStringExtra("key_action");
            if ("action_login".equals(stringExtra)) {
                int intExtra = intent.getIntExtra("key_error_code", 0);
                if (intExtra == 0) {
                    String stringExtra2 = intent.getStringExtra("key_response");
                    if (stringExtra2 != null) {
                        try {
                            bVarHI.aX(i.aL(stringExtra2));
                        } catch (JSONException e) {
                            bVarHI.a(new d(-4, "服务器返回数据格式有误!", stringExtra2));
                            f.b("openSDK_LOG.UIListenerManager", "OpenUi, onActivityResult, json error", e);
                        }
                    } else {
                        f.b("openSDK_LOG.UIListenerManager", "OpenUi, onActivityResult, onComplete");
                        bVarHI.aX(new JSONObject());
                    }
                } else {
                    f.e("openSDK_LOG.UIListenerManager", "OpenUi, onActivityResult, onError = " + intExtra + "");
                    bVarHI.a(new d(intExtra, intent.getStringExtra("key_error_msg"), intent.getStringExtra("key_error_detail")));
                }
            } else if ("action_share".equals(stringExtra)) {
                String stringExtra3 = intent.getStringExtra("result");
                String stringExtra4 = intent.getStringExtra("response");
                if ("cancel".equals(stringExtra3)) {
                    bVarHI.onCancel();
                } else if ("error".equals(stringExtra3)) {
                    bVarHI.a(new d(-6, "unknown error", stringExtra4 + ""));
                } else if ("complete".equals(stringExtra3)) {
                    try {
                        bVarHI.aX(new JSONObject(stringExtra4 == null ? "{\"ret\": 0}" : stringExtra4));
                    } catch (JSONException e2) {
                        e2.printStackTrace();
                        bVarHI.a(new d(-4, "json error", stringExtra4 + ""));
                    }
                }
            } else {
                int intExtra2 = intent.getIntExtra("key_error_code", 0);
                if (intExtra2 == 0) {
                    String stringExtra5 = intent.getStringExtra("key_response");
                    if (stringExtra5 != null) {
                        try {
                            bVarHI.aX(i.aL(stringExtra5));
                        } catch (JSONException unused) {
                            bVarHI.a(new d(-4, "服务器返回数据格式有误!", stringExtra5));
                        }
                    } else {
                        bVarHI.aX(new JSONObject());
                    }
                } else {
                    bVarHI.a(new d(intExtra2, intent.getStringExtra("key_error_msg"), intent.getStringExtra("key_error_detail")));
                }
            }
        }
        return true;
    }

    public class a {
        public int bjA;
        public com.tencent.tauth.b bjB;

        public a(int i, com.tencent.tauth.b bVar) {
            this.bjA = i;
            this.bjB = bVar;
        }
    }
}
