package com.ximalaya.ting.android.host.hybrid.providerSdk.p.b;

import android.text.TextUtils;
import android.util.Base64;
import com.xiaomi.mipush.sdk.Constants;
import com.ximalaya.ting.android.framework.g.g;
import com.ximalaya.ting.android.framework.g.k;
import com.ximalaya.ting.android.framework.view.dialog.j;
import com.ximalaya.ting.android.hybridview.component.Component;
import com.ximalaya.ting.android.hybridview.l;
import com.ximalaya.ting.android.hybridview.p;
import com.ximalaya.ting.android.hybridview.q;
import com.ximalaya.ting.android.hybridview.z;
import com.ximalaya.ting.android.player.n;
import com.ximalaya.ting.android.xmtrace.PluginAgent;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.charset.Charset;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class b extends com.ximalaya.ting.android.hybridview.e.c {
    private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;

    static {
        ajc$preClinit();
    }

    private static void ajc$preClinit() {
        org.a.b.b.b bVar = new org.a.b.b.b("DownloadBase64ImageAction.java", b.class);
        ajc$tjp_0 = bVar.a("method-call", bVar.b("1", com.ximalaya.ting.android.host.model.ad.c.TYPE_TOUTIAO_SHOW, "com.ximalaya.ting.android.framework.view.dialog.MyProgressDialog", "", "", "", "void"), 59);
    }

    @Override // com.ximalaya.ting.android.hybridview.e.c
    public boolean PE() {
        return false;
    }

    @Override // com.ximalaya.ting.android.hybridview.e.c
    public void a(p pVar, JSONObject jSONObject, com.ximalaya.ting.android.hybridview.e.d.a aVar, Component component, String str) {
        super.a(pVar, jSONObject, aVar, component, str);
        String strOptString = jSONObject.optString("data");
        String strOptString2 = jSONObject.optString("type");
        if (!"base64".equals(strOptString2) && !"json".equals(strOptString2)) {
            aVar.b(z.g(-1L, "error type"));
        } else if (!TextUtils.isEmpty(strOptString)) {
            a(pVar, strOptString, strOptString2, aVar);
        } else {
            aVar.b(z.g(-1L, "source 不能为空"));
        }
    }

    public void a(p pVar, String str, String str2, com.ximalaya.ting.android.hybridview.e.d.a aVar) {
        final j jVar = new j(pVar.getActivityContext());
        jVar.setTitle("保存图片");
        jVar.setMessage("请稍等...");
        org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, jVar);
        try {
            jVar.show();
            PluginAgent.aspectOf().afterDialogShow(aVarA);
            if ("base64".equals(str2)) {
                a(pVar, str, aVar, jVar);
            } else if ("json".equals(str2)) {
                b(pVar, str, aVar, jVar);
            }
            pVar.a(new q.a() { // from class: com.ximalaya.ting.android.host.hybrid.providerSdk.p.b.b.1
                @Override // com.ximalaya.ting.android.hybridview.q.a, com.ximalaya.ting.android.hybridview.q
                public void b(l lVar) {
                    j jVar2 = jVar;
                    if (jVar2 != null && jVar2.isShowing()) {
                        jVar.dismiss();
                    }
                    super.b(lVar);
                }

                @Override // com.ximalaya.ting.android.hybridview.q.a, com.ximalaya.ting.android.hybridview.q
                public void a(l lVar) {
                    j jVar2 = jVar;
                    if (jVar2 != null && jVar2.isShowing()) {
                        jVar.dismiss();
                    }
                    super.a(lVar);
                }
            });
        } catch (Throwable th) {
            PluginAgent.aspectOf().afterDialogShow(aVarA);
            throw th;
        }
    }

    private void a(final p pVar, final String str, final com.ximalaya.ting.android.hybridview.e.d.a aVar, final j jVar) {
        new com.ximalaya.ting.android.opensdk.util.j<Void, Void, Boolean>() { // from class: com.ximalaya.ting.android.host.hybrid.providerSdk.p.b.b.2
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // android.os.AsyncTask
            /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
            public Boolean doInBackground(Void... voidArr) {
                int iIndexOf = str.indexOf(Constants.ACCEPT_TIME_SEPARATOR_SP);
                if (iIndexOf == -1) {
                    aVar.b(z.g(-1L, "base64 format error"));
                    return false;
                }
                String strReplaceAll = str.substring(0, iIndexOf).replaceAll("data:image/(.+);base64", "$1");
                if (TextUtils.isEmpty(strReplaceAll)) {
                    aVar.b(z.g(-1L, "base64 format error"));
                    return false;
                }
                try {
                    String str2 = pVar.getActivityContext().getExternalCacheDir().getAbsolutePath() + "/" + (n.jr(str) + "." + strReplaceAll);
                    File file = new File(str2);
                    if (file.exists()) {
                        if (pVar.getActivityContext() != null) {
                            aVar.b(z.bp(str2));
                            return true;
                        }
                    } else {
                        file = k.fD(str2);
                    }
                    if (b.this.a(Base64.decode(str.substring(iIndexOf), 0), file)) {
                        if (pVar.getActivityContext() != null) {
                            aVar.b(z.bp(str2));
                            return true;
                        }
                    } else {
                        aVar.b(z.g(-1L, "保存失败，写文件失败"));
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                    aVar.b(z.g(-1L, e.getMessage()));
                }
                return false;
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // android.os.AsyncTask
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public void onPostExecute(Boolean bool) {
                super.onPostExecute(bool);
                j jVar2 = jVar;
                if (jVar2 != null) {
                    jVar2.dismiss();
                }
                if (bool.booleanValue()) {
                    g.fA("保存成功");
                } else {
                    g.fz("保存失败");
                }
            }
        }.o(new Void[0]);
    }

    private void b(final p pVar, final String str, final com.ximalaya.ting.android.hybridview.e.d.a aVar, final j jVar) {
        new com.ximalaya.ting.android.opensdk.util.j<Void, Void, Boolean>() { // from class: com.ximalaya.ting.android.host.hybrid.providerSdk.p.b.b.3
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // android.os.AsyncTask
            /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
            public Boolean doInBackground(Void... voidArr) {
                try {
                    String str2 = pVar.getActivityContext().getExternalCacheDir().getAbsolutePath() + "/" + (n.jr(str) + ".json");
                    if (b.this.a(str.getBytes(Charset.forName("UTF-8")), k.fD(str2))) {
                        if (pVar.getActivityContext() != null) {
                            aVar.b(z.bp(str2));
                            return true;
                        }
                    } else {
                        aVar.b(z.g(-1L, "保存失败，写文件失败"));
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                    aVar.b(z.g(-1L, e.getMessage()));
                }
                return false;
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // android.os.AsyncTask
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public void onPostExecute(Boolean bool) {
                super.onPostExecute(bool);
                j jVar2 = jVar;
                if (jVar2 != null) {
                    jVar2.dismiss();
                }
                if (bool.booleanValue()) {
                    g.fA("保存成功");
                } else {
                    g.fz("保存失败");
                }
            }
        }.o(new Void[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean a(byte[] bArr, File file) throws Throwable {
        if (file == null || !file.exists()) {
            return false;
        }
        FileOutputStream fileOutputStream = null;
        try {
            try {
                FileOutputStream fileOutputStream2 = new FileOutputStream(file);
                try {
                    fileOutputStream2.write(bArr);
                    fileOutputStream2.close();
                    try {
                        fileOutputStream2.close();
                    } catch (IOException e) {
                        e.printStackTrace();
                    }
                    return true;
                } catch (IOException e2) {
                    e = e2;
                    fileOutputStream = fileOutputStream2;
                    e.printStackTrace();
                    if (fileOutputStream != null) {
                        try {
                            fileOutputStream.close();
                        } catch (IOException e3) {
                            e3.printStackTrace();
                        }
                    }
                    return false;
                } catch (Throwable th) {
                    th = th;
                    fileOutputStream = fileOutputStream2;
                    if (fileOutputStream != null) {
                        try {
                            fileOutputStream.close();
                        } catch (IOException e4) {
                            e4.printStackTrace();
                        }
                    }
                    throw th;
                }
            } catch (IOException e5) {
                e = e5;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }
}
