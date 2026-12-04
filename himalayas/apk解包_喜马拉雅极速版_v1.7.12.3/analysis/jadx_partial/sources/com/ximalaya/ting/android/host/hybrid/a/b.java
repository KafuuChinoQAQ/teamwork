package com.ximalaya.ting.android.host.hybrid.a;

import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import com.ximalaya.ting.android.host.manager.request.CommonRequestM;
import com.ximalaya.ting.android.host.model.u.c;
import com.ximalaya.ting.android.host.util.b.e;
import com.ximalaya.ting.android.host.util.o;
import com.ximalaya.ting.android.opensdk.b.d;
import com.ximalaya.ting.android.opensdk.util.j;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class b {

    public interface a {
        void PD();

        void g(long j, long j2);

        void gO(String str);

        void r(int i, String str);
    }

    public static String jY(int i) {
        String str = "";
        if (i == 1) {
            str = c.TYPE_ADUIO.name;
        } else if (i == 10) {
            str = c.TYPE_PICTURE.name;
        }
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        return e.aad().aao() + "dtres/" + str + "/upload";
    }

    public static void a(String str, List<String> list, a aVar) {
        AsyncTaskC0211b asyncTaskC0211b = new AsyncTaskC0211b();
        asyncTaskC0211b.a(aVar);
        asyncTaskC0211b.o(list, c.TYPE_ADUIO.name, str);
    }

    public static void a(final String str, List<String> list, boolean z, a aVar) {
        final AsyncTaskC0211b asyncTaskC0211b = new AsyncTaskC0211b();
        asyncTaskC0211b.a(aVar);
        if (z) {
            com.ximalaya.ting.android.framework.g.c.a(list, false, 3145728L, new com.ximalaya.ting.android.framework.g.c.b() { // from class: com.ximalaya.ting.android.host.hybrid.a.b.1
                @Override // com.ximalaya.ting.android.framework.g.c.b
                public void a(Map<String, Uri> map, boolean z2) {
                    ArrayList arrayList = new ArrayList();
                    Iterator<Uri> it = map.values().iterator();
                    while (it.hasNext()) {
                        arrayList.add(it.next().getPath());
                    }
                    asyncTaskC0211b.o(arrayList, c.TYPE_PICTURE.name, str);
                }
            });
        } else {
            com.ximalaya.ting.android.framework.g.c.a(list, false, new com.ximalaya.ting.android.framework.g.c.b() { // from class: com.ximalaya.ting.android.host.hybrid.a.b.2
                @Override // com.ximalaya.ting.android.framework.g.c.b
                public void a(Map<String, Uri> map, boolean z2) {
                    ArrayList arrayList = new ArrayList();
                    Iterator<Uri> it = map.values().iterator();
                    while (it.hasNext()) {
                        arrayList.add(it.next().getPath());
                    }
                    asyncTaskC0211b.o(arrayList, c.TYPE_PICTURE.name, str);
                }
            });
        }
    }

    /* JADX INFO: renamed from: com.ximalaya.ting.android.host.hybrid.a.b$b, reason: collision with other inner class name */
    private static class AsyncTaskC0211b extends j<Object, Void, String> {
        private List<String> bMY;
        private a bMZ;
        private String type;
        private String url;
        private Handler mHandler = new Handler(Looper.getMainLooper());
        private d bNa = new d() { // from class: com.ximalaya.ting.android.host.hybrid.a.b.b.2
            @Override // com.ximalaya.ting.android.opensdk.b.d
            public void onSuccess() {
            }

            @Override // com.ximalaya.ting.android.opensdk.b.d
            public void f(final long j, final long j2) {
                if (AsyncTaskC0211b.this.bMZ != null) {
                    AsyncTaskC0211b.this.mHandler.post(new Runnable() { // from class: com.ximalaya.ting.android.host.hybrid.a.b.b.2.1
                        @Override // java.lang.Runnable
                        public void run() {
                            if (AsyncTaskC0211b.this.bMZ != null) {
                                AsyncTaskC0211b.this.bMZ.g(j, j2);
                            }
                        }
                    });
                }
            }

            @Override // com.ximalaya.ting.android.opensdk.b.d
            public void onError(final int i, final String str) {
                AsyncTaskC0211b.this.mHandler.post(new Runnable() { // from class: com.ximalaya.ting.android.host.hybrid.a.b.b.2.2
                    @Override // java.lang.Runnable
                    public void run() {
                        if (AsyncTaskC0211b.this.bMZ != null) {
                            AsyncTaskC0211b.this.bMZ.r(i, str);
                            AsyncTaskC0211b.this.bMZ = null;
                        }
                    }
                });
                if (com.ximalaya.ting.android.opensdk.a.b.isDebug) {
                    Log.d("UploadFileTask", "Upload photo fail, error code: " + i + ", error content: " + str);
                }
            }
        };

        public void a(a aVar) {
            this.bMZ = aVar;
        }

        @Override // android.os.AsyncTask
        protected void onPreExecute() {
            super.onPreExecute();
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public String doInBackground(Object... objArr) {
            try {
                Thread.sleep(1000L);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            int i = 0;
            this.bMY = (List) objArr[0];
            this.type = (String) objArr[1];
            this.url = objArr[2] == null ? null : (String) objArr[2];
            List<String> list = this.bMY;
            if (list == null || list.isEmpty()) {
                return null;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            for (String str : this.bMY) {
                if (!TextUtils.isEmpty(str)) {
                    File file = new File(str);
                    if (!file.exists()) {
                        return null;
                    }
                    linkedHashMap.put("myfile" + i, file);
                    linkedHashMap2.put("fileSize", file.length() + "");
                    i++;
                }
            }
            if (linkedHashMap.keySet().isEmpty()) {
                return null;
            }
            if (!TextUtils.isEmpty(this.url)) {
                return c(this.url, linkedHashMap, linkedHashMap2);
            }
            return b(linkedHashMap, linkedHashMap2);
        }

        private String b(Map<String, File> map, Map<String, String> map2) {
            return CommonRequestM.uploadFile(this.type, map, map2, this.bNa);
        }

        private String c(String str, Map<String, File> map, Map<String, String> map2) {
            return CommonRequestM.uploadFileWithUrl(str, map, map2, this.bNa);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: gP, reason: merged with bridge method [inline-methods] */
        public void onPostExecute(String str) {
            a aVar = this.bMZ;
            if (aVar != null) {
                if (str != null) {
                    try {
                        JSONObject jSONObject = new JSONObject(str);
                        if (jSONObject.optInt("ret") == 50001) {
                            JSONObject jSONObject2 = new JSONObject(jSONObject.optString("data"));
                            HashMap map = new HashMap();
                            map.put("captchaId", jSONObject2.optString("captchaId"));
                            map.put(com.ximalaya.ting.android.hybridview.e.a.cHK, jSONObject2.optString(com.ximalaya.ting.android.hybridview.e.a.cHK));
                            map.put("captchaInfo", jSONObject2.optString("captchaInfo"));
                            new o(new o.a() { // from class: com.ximalaya.ting.android.host.hybrid.a.b.b.1
                                @Override // com.ximalaya.ting.android.host.util.o.a
                                public void p(int i, String str2) {
                                }

                                @Override // com.ximalaya.ting.android.host.util.o.a
                                public void OK() {
                                    AsyncTaskC0211b.this.bMZ.PD();
                                }

                                @Override // com.ximalaya.ting.android.host.util.o.a
                                public void o(int i, String str2) {
                                    AsyncTaskC0211b.this.bMZ.r(i, str2);
                                }
                            }).I(map);
                        } else {
                            this.bMZ.gO(str);
                        }
                        return;
                    } catch (JSONException e) {
                        e.printStackTrace();
                        return;
                    }
                }
                aVar.r(-1, "网络返回数据为空");
            }
        }
    }
}
