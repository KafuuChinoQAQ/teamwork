package com.ss.android.socialbase.downloader.g;

import android.text.TextUtils;
import com.ss.android.socialbase.downloader.c.ae;
import com.ss.android.socialbase.downloader.downloader.b;
import com.ss.android.socialbase.downloader.downloader.q;
import com.ss.android.socialbase.downloader.f.c;
import com.tencent.smtt.sdk.TbsVideoCacheTask;
import com.xiaomi.mipush.sdk.Constants;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class a {
    public static void a(ae aeVar, c cVar, com.ss.android.socialbase.downloader.d.a aVar, int i) {
        if (aeVar == null) {
            return;
        }
        try {
            JSONObject jSONObjectA = a(aeVar.b(), cVar, aVar, i);
            if (jSONObjectA == null) {
                jSONObjectA = new JSONObject();
            }
            aeVar.a(jSONObjectA);
        } catch (Throwable unused) {
        }
    }

    private static JSONObject a(String str, c cVar, com.ss.android.socialbase.downloader.d.a aVar, int i) {
        JSONObject jSONObject;
        int iC;
        try {
            jSONObject = new JSONObject();
            try {
                q qVarDC = b.DC();
                String strB = "";
                String strValueOf = "";
                String strA = "";
                if (qVarDC != null) {
                    strB = qVarDC.b();
                    try {
                        if (TextUtils.isDigitsOnly(strB)) {
                            strValueOf = String.valueOf(Long.valueOf(strB).longValue() % 100);
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                    strA = qVarDC.a();
                    iC = qVarDC.c();
                } else {
                    iC = 0;
                }
                jSONObject.put("event_page", str);
                jSONObject.put(Constants.APP_ID, strA);
                jSONObject.put("device_id", strB);
                jSONObject.put("device_id_postfix", strValueOf);
                jSONObject.put("update_version", iC);
                jSONObject.put("download_status", i);
                if (cVar != null) {
                    jSONObject.put("download_id", cVar.g());
                    jSONObject.put("name", cVar.h());
                    jSONObject.put(TbsVideoCacheTask.KEY_VIDEO_CACHE_PARAM_URL, cVar.j());
                    jSONObject.put("download_time", cVar.ET());
                    jSONObject.put("cur_bytes", cVar.Q());
                    jSONObject.put("total_bytes", cVar.ED());
                    jSONObject.put("network_quality", cVar.EE());
                    int i2 = 1;
                    jSONObject.put("only_wifi", cVar.x() ? 1 : 0);
                    jSONObject.put("need_https_degrade", cVar.EI() ? 1 : 0);
                    jSONObject.put("https_degrade_retry_used", cVar.t() ? 1 : 0);
                    jSONObject.put("md5", cVar.A());
                    jSONObject.put("chunk_count", cVar.Fr());
                    jSONObject.put("is_force", cVar.EB() ? 1 : 0);
                    jSONObject.put("retry_count", cVar.D());
                    jSONObject.put("cur_retry_time", cVar.EK());
                    jSONObject.put("need_retry_delay", cVar.EJ() ? 1 : 0);
                    jSONObject.put("need_reuse_first_connection", cVar.J() ? 1 : 0);
                    jSONObject.put("default_http_service_backup", cVar.o() ? 1 : 0);
                    jSONObject.put("retry_delay_status", cVar.EN().ordinal());
                    jSONObject.put("backup_url_used", cVar.Ew() ? 1 : 0);
                    jSONObject.put("download_byte_error_retry_status", cVar.EC().ordinal());
                    jSONObject.put("forbidden_handler_status", cVar.EO().ordinal());
                    jSONObject.put("need_independent_process", cVar.Ex() ? 1 : 0);
                    jSONObject.put("head_connection_error_msg", cVar.c() != null ? cVar.c() : "");
                    jSONObject.put("extra", cVar.y() != null ? cVar.y() : "");
                    if (!cVar.EA()) {
                        i2 = 0;
                    }
                    jSONObject.put("add_listener_to_same_task", i2);
                    if (cVar.EY() != null) {
                        jSONObject.put("backup_url_count", cVar.EY().size());
                        jSONObject.put("cur_backup_url_index", cVar.s());
                    }
                    if (cVar.E() != null) {
                        jSONObject.put("forbidden_urls", cVar.E().toString());
                    }
                }
                if (aVar != null) {
                    jSONObject.put("error_code", aVar.a());
                    jSONObject.put("error_msg", aVar.b());
                }
            } catch (JSONException e2) {
                e = e2;
                e.printStackTrace();
            }
        } catch (JSONException e3) {
            e = e3;
            jSONObject = null;
        }
        return jSONObject;
    }
}
