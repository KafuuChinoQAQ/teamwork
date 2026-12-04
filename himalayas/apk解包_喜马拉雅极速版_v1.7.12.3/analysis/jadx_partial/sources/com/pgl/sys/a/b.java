package com.pgl.sys.a;

import android.content.Context;
import android.util.Log;
import com.pgl.a.b.f;
import com.pgl.sys.a.b.c;
import com.tencent.smtt.sdk.TbsListener;
import com.umeng.commonsdk.proguard.e;
import java.util.Calendar;
import java.util.HashMap;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class b implements Runnable {
    private com.pgl.sys.a.a.a aUE;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Context f2956b;

    b(Context context, com.pgl.sys.a.a.a aVar) {
        this.aUE = aVar;
        this.f2956b = context;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.lang.Runnable
    public void run() {
        com.pgl.sys.ces.b bVarA;
        StringBuilder sb;
        String strValueOf = String.valueOf(System.currentTimeMillis());
        try {
            try {
                String str = com.pgl.a.a.a.b() + "/v1/getInfoPgl";
                long timeInMillis = com.pgl.sys.ces.b.a().f2961a ? Calendar.getInstance().getTimeInMillis() : 0L;
                byte[] bArr = (byte[]) com.pgl.sys.ces.a.meta(301, this.f2956b, null);
                long timeInMillis2 = com.pgl.sys.ces.b.a().f2961a ? Calendar.getInstance().getTimeInMillis() : 0L;
                if (com.pgl.sys.ces.b.a().f2961a) {
                    Log.d("CZL_Efficient", "[Efficient] selas : " + (timeInMillis2 - timeInMillis));
                }
                if (bArr == null || bArr.length <= 0) {
                    throw new NullPointerException("NullPointerException");
                }
                HashMap map = new HashMap();
                map.put(e.w, "android");
                map.put("app_key", a.c + "");
                map.put(com.ximalaya.ting.android.hybridview.e.a.cHK, "1.0.3");
                map.put("version_code", "4");
                map.put("time", strValueOf);
                int i = 0;
                int i2 = 0;
                while (i < 3) {
                    JSONObject jSONObject = new JSONObject(c.a(str, map, bArr));
                    i2 = jSONObject.getInt("code");
                    if (i2 != 500) {
                        if (i2 != 200) {
                            if (i2 != 202) {
                                break;
                            }
                            a.f2955b = true;
                            String string = jSONObject.getString("token_id");
                            a.d = string;
                            com.pgl.sys.ces.a.meta(TbsListener.ErrorCode.ERROR_UNMATCH_TBSCORE_VER_THIRDPARTY, this.f2956b, string);
                            break;
                        }
                        a.f2955b = true;
                        a.d = jSONObject.getString("token_id");
                        break;
                    }
                    i++;
                    f.a(i * 3 * 1000);
                }
                a.f2954a = i2;
                bVarA = com.pgl.sys.ces.b.a();
                sb = new StringBuilder();
                sb.append("SS-");
                sb.append(a.f2954a);
                bVarA.reportNow(sb.toString());
                com.pgl.sys.a.a.a aVar = this.aUE;
                if (aVar != null) {
                    aVar.a(a.a());
                }
            } catch (Throwable unused) {
                a.f2954a = 500;
                bVarA = com.pgl.sys.ces.b.a();
                sb = new StringBuilder();
            }
        } catch (Throwable th) {
            com.pgl.sys.ces.b.a().reportNow("SS-" + a.f2954a);
            throw th;
        }
    }
}
