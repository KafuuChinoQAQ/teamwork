package com.ximalaya.ting.android.host.manager.ab;

import android.content.Context;
import android.text.TextUtils;
import com.google.gson.Gson;
import com.ximalaya.ting.android.framework.g.k;
import com.ximalaya.ting.android.host.MainApplication;
import com.ximalaya.ting.android.host.manager.request.CommonRequestM;
import com.ximalaya.ting.android.host.model.u.b;
import com.ximalaya.ting.android.host.model.u.c;
import com.ximalaya.ting.android.opensdk.b.d;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.HashMap;

/* JADX INFO: loaded from: classes2.dex */
public class a {
    private static byte[] cfI = new byte[0];
    private static byte[] ckj = new byte[0];
    private static String ckk;

    public static String a(String str, c cVar, d dVar, String... strArr) throws FileNotFoundException {
        new b(strArr);
        HashMap map = new HashMap();
        for (int i = 0; i < strArr.length; i++) {
            map.put("upload_file" + i, new File(strArr[i]));
        }
        HashMap map2 = new HashMap();
        map2.put("device", "android");
        String strUploadFileWithUrl = CommonRequestM.uploadFileWithUrl(str, map, map2, dVar);
        com.ximalaya.ting.android.xmutil.d.d("upload", strUploadFileWithUrl);
        return strUploadFileWithUrl;
    }

    public static void YC() {
        String strFE = k.fE(ckk);
        if (TextUtils.isEmpty(strFE)) {
            return;
        }
        try {
            a((com.ximalaya.ting.android.host.model.u.a) new Gson().fromJson(strFE, com.ximalaya.ting.android.host.model.u.a.class), true);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private static void a(final com.ximalaya.ting.android.host.model.u.a aVar, final boolean z) {
        final String json = new Gson().toJson(aVar);
        com.ximalaya.ting.android.xmutil.d.log("uploadErrEvent 上传的内容 : " + json);
        CommonRequestM.uploadErrorInfo(json, new com.ximalaya.ting.android.opensdk.b.c<Boolean>() { // from class: com.ximalaya.ting.android.host.manager.ab.a.1
            @Override // com.ximalaya.ting.android.opensdk.b.c
            public void onError(int i, String str) {
            }

            @Override // com.ximalaya.ting.android.opensdk.b.c
            /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
            public void onSuccess(Boolean bool) throws Throwable {
                com.ximalaya.ting.android.host.model.u.a aVar2;
                com.ximalaya.ting.android.xmutil.d.log("uploadErrorInfo   返回的东西是   " + bool);
                if (TextUtils.isEmpty(a.ckk)) {
                    a.dQ(MainApplication.getMyApplicationContext());
                }
                if (!bool.booleanValue()) {
                    if (new File(a.ckk).exists()) {
                        try {
                            aVar2 = (com.ximalaya.ting.android.host.model.u.a) new Gson().fromJson(k.fE(a.ckk), com.ximalaya.ting.android.host.model.u.a.class);
                        } catch (Exception e) {
                            k.fB(a.ckk);
                            e.printStackTrace();
                            aVar2 = null;
                        }
                        if (aVar2 != null && aVar2.getEvents() != null && !aVar2.getEvents().isEmpty()) {
                            aVar.getEvents().addAll(aVar2.getEvents());
                        }
                        k.T(new Gson().toJson(aVar2), a.ckk);
                        return;
                    }
                    k.T(json, a.ckk);
                    return;
                }
                if (z) {
                    k.fB(a.ckk);
                }
            }
        });
    }

    public static void dQ(Context context) {
        if (context == null) {
            return;
        }
        ckk = context.getExternalFilesDir("") + File.separator + "uploadErr" + File.separator + "err.log";
        YC();
    }
}
