package com.bytedance.tea.crash.upload;

import android.app.IntentService;
import android.content.Intent;
import android.text.TextUtils;
import com.tencent.smtt.sdk.TbsListener;
import java.io.File;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class CrashUploadService extends IntentService {
    public CrashUploadService() {
        super("CrashUploadService");
    }

    @Override // android.app.IntentService
    protected void onHandleIntent(Intent intent) {
        if (intent == null) {
            return;
        }
        com.bytedance.tea.crash.c cVar = intent.hasExtra("crash_type") ? (com.bytedance.tea.crash.c) intent.getSerializableExtra("crash_type") : null;
        String stringExtra = intent.getStringExtra("upload_url");
        String stringExtra2 = intent.getStringExtra("crash_json_value");
        String stringExtra3 = intent.getStringExtra("crash_info_file_path");
        String stringExtra4 = intent.getStringExtra("crash_dump_file_path");
        com.bytedance.tea.crash.b.a.vi().a(getApplication());
        if (TextUtils.isEmpty(stringExtra2) || TextUtils.isEmpty(stringExtra) || com.bytedance.tea.crash.b.a.vi().a(stringExtra3) || !a(stringExtra, stringExtra2, stringExtra4, cVar).a()) {
            return;
        }
        if (cVar == com.bytedance.tea.crash.c.NATIVE) {
            if (com.bytedance.tea.crash.g.d.b(new File(stringExtra3).getParentFile(), true)) {
                return;
            }
            com.bytedance.tea.crash.b.a.vi().a(com.bytedance.tea.crash.b.a.a.aW(stringExtra3));
        } else {
            if (TextUtils.isEmpty(stringExtra3) || com.bytedance.tea.crash.g.d.a(stringExtra3)) {
                return;
            }
            com.bytedance.tea.crash.b.a.vi().a(com.bytedance.tea.crash.b.a.a.aW(stringExtra3));
        }
    }

    private f a(String str, String str2, String str3, com.bytedance.tea.crash.c cVar) {
        if (cVar == null) {
            return new f(TbsListener.ErrorCode.EXCEED_UNZIP_RETRY_NUM);
        }
        try {
            JSONObject jSONObject = new JSONObject(str2);
            jSONObject.put("upload_scene", "new_process");
            str2 = jSONObject.toString();
        } catch (JSONException e) {
            e.printStackTrace();
        }
        if (cVar == com.bytedance.tea.crash.c.NATIVE) {
            return b.d(str, str2, str3);
        }
        if (cVar == com.bytedance.tea.crash.c.LAUNCH) {
            return b.l(str, str2);
        }
        return b.f(str, str2, b.a());
    }

    @Override // android.app.IntentService, android.app.Service
    public void onDestroy() {
        super.onDestroy();
        System.exit(0);
    }
}
