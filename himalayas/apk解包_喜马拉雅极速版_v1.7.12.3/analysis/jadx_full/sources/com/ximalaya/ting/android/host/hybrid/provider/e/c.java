package com.ximalaya.ting.android.host.hybrid.provider.e;

import android.content.Context;
import android.content.DialogInterface;
import android.text.TextUtils;
import com.tencent.smtt.sdk.TbsVideoCacheTask;
import com.ximalaya.ting.android.framework.view.dialog.g;
import com.ximalaya.ting.android.host.hybridviewmodule.HybridViewApplication;
import com.ximalaya.ting.android.host.manager.bundleframework.route.a.i;
import com.ximalaya.ting.android.hybridview.component.Component;
import com.ximalaya.ting.android.hybridview.e.d;
import com.ximalaya.ting.android.hybridview.p;
import com.ximalaya.ting.android.hybridview.z;
import com.ximalaya.ting.android.xmtrace.PluginAgent;
import java.io.File;
import java.io.FileFilter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class c extends com.ximalaya.ting.android.hybridview.e.c {
    private static final String TAG;
    private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;

    private static void ajc$preClinit() {
        org.a.b.b.b bVar = new org.a.b.b.b("UploadFileAction.java", c.class);
        ajc$tjp_0 = bVar.a("method-call", bVar.b("1", com.ximalaya.ting.android.host.model.ad.c.TYPE_TOUTIAO_SHOW, "com.ximalaya.ting.android.framework.view.dialog.HorizontalProgressDialog", "", "", "", "void"), 250);
    }

    @Override // com.ximalaya.ting.android.hybridview.e.c
    public boolean PE() {
        return false;
    }

    static {
        ajc$preClinit();
        TAG = "hybrid" + c.class.getSimpleName();
    }

    @Override // com.ximalaya.ting.android.hybridview.e.c
    public void a(p pVar, JSONObject jSONObject, d.a aVar, Component component, String str) {
        g gVarCI;
        super.a(pVar, jSONObject, aVar, component, str);
        long jCurrentTimeMillis = System.currentTimeMillis();
        int iOptInt = jSONObject.optInt("type", 0);
        boolean zOptBoolean = jSONObject.optBoolean("showProgress", false);
        String strOptString = jSONObject.optString(TbsVideoCacheTask.KEY_VIDEO_CACHE_PARAM_URL);
        ArrayList arrayList = new ArrayList();
        if (zOptBoolean) {
            try {
                try {
                    gVarCI = cI(pVar.getAttachFragment().getContext());
                } catch (Exception e) {
                    e = e;
                    Exception exc = e;
                    aVar.b(z.ajr());
                    a(arrayList, strOptString, false, iOptInt, jCurrentTimeMillis, "异常info: " + exc.toString());
                    exc.printStackTrace();
                    return;
                }
            } catch (Exception e2) {
                e = e2;
                Exception exc2 = e;
                aVar.b(z.ajr());
                a(arrayList, strOptString, false, iOptInt, jCurrentTimeMillis, "异常info: " + exc2.toString());
                exc2.printStackTrace();
                return;
            }
        } else {
            gVarCI = null;
        }
        a(pVar, aVar, arrayList, strOptString, iOptInt, jCurrentTimeMillis, jSONObject, gVarCI, a(pVar, gVarCI, aVar, arrayList, strOptString, iOptInt, jCurrentTimeMillis, jSONObject));
    }

    private void a(g gVar) {
        if (gVar == null || !gVar.isShowing()) {
            return;
        }
        gVar.dismiss();
    }

    public static void a(List<String> list, JSONArray jSONArray) {
        if (jSONArray == null || jSONArray.length() <= 0) {
            return;
        }
        for (int i = 0; i < jSONArray.length(); i++) {
            String strOptString = jSONArray.optString(i);
            if (!TextUtils.isEmpty(strOptString)) {
                if (strOptString.startsWith("/") && new File(strOptString).exists()) {
                    list.add(strOptString);
                } else {
                    try {
                        String strGR = gR(strOptString);
                        if (!TextUtils.isEmpty(strGR)) {
                            list.add(strGR);
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
            }
        }
    }

    public static String gR(final String str) {
        File[] fileArrListFiles;
        try {
            File file = new File(i.UM().UL().Um());
            if (!file.exists() || !file.isDirectory() || (fileArrListFiles = file.listFiles(new FileFilter() { // from class: com.ximalaya.ting.android.host.hybrid.provider.e.c.1
                @Override // java.io.FileFilter
                public boolean accept(File file2) {
                    return file2.getName().contains(str);
                }
            })) == null || fileArrListFiles.length <= 0) {
                return null;
            }
            return fileArrListFiles[0].getAbsolutePath();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    @Override // com.ximalaya.ting.android.hybridview.e.c
    public void b(p pVar) {
        super.b(pVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public com.ximalaya.ting.android.host.hybrid.a.b.a a(final p pVar, final g gVar, final d.a aVar, final List<String> list, final String str, final int i, final long j, final JSONObject jSONObject) {
        return new com.ximalaya.ting.android.host.hybrid.a.b.a() { // from class: com.ximalaya.ting.android.host.hybrid.provider.e.c.2
            @Override // com.ximalaya.ting.android.host.hybrid.a.b.a
            public void gO(String str2) {
                g gVar2 = gVar;
                if (gVar2 != null && gVar2.isShowing()) {
                    gVar.dismiss();
                }
                try {
                    JSONObject jSONObject2 = new JSONObject(str2);
                    int iOptInt = jSONObject2.optInt("ret", -1);
                    if (iOptInt != 0) {
                        String strOptString = jSONObject2.optString("msg");
                        aVar.b(z.g(iOptInt, strOptString));
                        c.this.a(list, str, false, i, j, strOptString);
                    } else {
                        aVar.b(z.bp(str2));
                        c.this.a(list, str, true, i, j, null);
                    }
                } catch (JSONException e) {
                    aVar.b(z.a(-1L, "结果解析异常", str2));
                    c.this.a(list, str, false, i, j, "结果解析异常");
                    e.printStackTrace();
                }
            }

            @Override // com.ximalaya.ting.android.host.hybrid.a.b.a
            public void r(int i2, String str2) {
                g gVar2 = gVar;
                if (gVar2 != null && gVar2.isShowing()) {
                    gVar.dismiss();
                }
                aVar.b(z.g(-1L, "上传出错"));
                c.this.a(list, str, false, i, j, "errorCode: " + i2 + ", errorMsg: " + str2);
            }

            @Override // com.ximalaya.ting.android.host.hybrid.a.b.a
            public void g(long j2, long j3) {
                g gVar2 = gVar;
                if (gVar2 == null || !gVar2.isShowing()) {
                    return;
                }
                gVar.setProgress((int) ((j2 * 100) / j3));
            }

            @Override // com.ximalaya.ting.android.host.hybrid.a.b.a
            public void PD() {
                try {
                    c.this.a(pVar, aVar, (List<String>) list, str, i, j, jSONObject, gVar, c.this.a(pVar, gVar, aVar, list, str, i, j, jSONObject));
                } catch (Exception e) {
                    aVar.b(z.ajr());
                    c.this.a(list, str, false, i, j, "异常info: " + e.toString());
                    e.printStackTrace();
                }
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(p pVar, d.a aVar, List<String> list, String str, int i, long j, JSONObject jSONObject, g gVar, com.ximalaya.ting.android.host.hybrid.a.b.a aVar2) throws Exception {
        a(list, jSONObject.optJSONArray("path"));
        if (list.size() == 0) {
            a(gVar);
            aVar.b(z.g(-1L, "获取上传的文件失败"));
        } else if (i == 1) {
            com.ximalaya.ting.android.host.hybrid.a.b.a(str, list, aVar2);
        } else if (i == 10) {
            com.ximalaya.ting.android.host.hybrid.a.b.a(str, list, jSONObject.optBoolean("originalPic", false), aVar2);
        } else {
            aVar.b(z.g(-1L, "类型参数错误"));
            a(list, str, false, i, j, "类型参数错误");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(List<String> list, String str, boolean z, int i, long j, String str2) {
        StringBuilder sb = new StringBuilder();
        long length = 0;
        for (String str3 : list) {
            if (!TextUtils.isEmpty(str3)) {
                File file = new File(str3);
                if (!file.exists()) {
                    sb.append("bad path: ");
                    sb.append(str3);
                    sb.append(", ");
                } else {
                    sb.append(file.getName());
                    sb.append(", ");
                    length += file.length();
                }
            }
        }
        HashMap map = new HashMap();
        map.put(TbsVideoCacheTask.KEY_VIDEO_CACHE_PARAM_FILENAME, sb.toString());
        map.put("size", Long.valueOf(length));
        map.put("suc", Boolean.valueOf(z));
        map.put("uploadtime", Long.valueOf(System.currentTimeMillis() - j));
        if (TextUtils.isEmpty(str)) {
            str = com.ximalaya.ting.android.host.hybrid.a.b.jY(i);
        }
        map.put(TbsVideoCacheTask.KEY_VIDEO_CACHE_PARAM_URL, str);
        if (str2 != null) {
            map.put("note", str2);
        }
        HybridViewApplication.QL().k("fileupload", map);
    }

    private g cI(Context context) {
        g gVar = new g(context);
        gVar.setIndeterminate(true);
        gVar.setCancelable(false);
        gVar.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.ximalaya.ting.android.host.hybrid.provider.e.c.3
            @Override // android.content.DialogInterface.OnDismissListener
            public void onDismiss(DialogInterface dialogInterface) {
            }
        });
        gVar.setTitle("文件上传中...");
        org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, gVar);
        try {
            gVar.show();
            return gVar;
        } finally {
            PluginAgent.aspectOf().afterDialogShow(aVarA);
        }
    }
}
