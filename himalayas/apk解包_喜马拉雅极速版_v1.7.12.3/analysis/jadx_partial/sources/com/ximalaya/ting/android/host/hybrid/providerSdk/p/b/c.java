package com.ximalaya.ting.android.host.hybrid.providerSdk.p.b;

import android.content.Intent;
import android.graphics.Bitmap;
import android.provider.MediaStore;
import android.text.TextUtils;
import com.tencent.smtt.sdk.TbsVideoCacheTask;
import com.ximalaya.ting.android.framework.c.h;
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
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class c extends com.ximalaya.ting.android.hybridview.e.c {
    private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;

    static {
        ajc$preClinit();
    }

    private static void ajc$preClinit() {
        org.a.b.b.b bVar = new org.a.b.b.b("DownloadImageAction.java", c.class);
        ajc$tjp_0 = bVar.a("method-call", bVar.b("1", com.ximalaya.ting.android.host.model.ad.c.TYPE_TOUTIAO_SHOW, "com.ximalaya.ting.android.framework.view.dialog.MyProgressDialog", "", "", "", "void"), 70);
    }

    @Override // com.ximalaya.ting.android.hybridview.e.c
    public boolean PE() {
        return false;
    }

    @Override // com.ximalaya.ting.android.hybridview.e.c
    public void a(p pVar, JSONObject jSONObject, com.ximalaya.ting.android.hybridview.e.d.a aVar, Component component, String str) {
        super.a(pVar, jSONObject, aVar, component, str);
        long jCurrentTimeMillis = System.currentTimeMillis();
        String strOptString = jSONObject.optString("source");
        String strOptString2 = jSONObject.optString("type");
        if (!TbsVideoCacheTask.KEY_VIDEO_CACHE_PARAM_URL.equals(strOptString2) && !"base64".equals(strOptString2)) {
            aVar.b(z.g(-1L, "error type"));
        } else if (!TextUtils.isEmpty(strOptString)) {
            a(pVar, strOptString, strOptString2, aVar, jCurrentTimeMillis);
        } else {
            aVar.b(z.g(-1L, "url 不能为空"));
        }
    }

    public void a(p pVar, String str, String str2, com.ximalaya.ting.android.hybridview.e.d.a aVar, long j) {
        final j jVar = new j(pVar.getActivityContext());
        jVar.setTitle("保存图片");
        jVar.setMessage("请稍等...");
        org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, jVar);
        try {
            jVar.show();
            PluginAgent.aspectOf().afterDialogShow(aVarA);
            c(pVar, str, aVar, jVar);
            pVar.a(new q.a() { // from class: com.ximalaya.ting.android.host.hybrid.providerSdk.p.b.c.1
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

    private void c(final p pVar, final String str, final com.ximalaya.ting.android.hybridview.e.d.a aVar, final j jVar) {
        try {
            String strDecode = URLDecoder.decode(str, "utf-8");
            if (!strDecode.startsWith("http") && !strDecode.startsWith("https")) {
                File file = new File(strDecode);
                if (file.exists()) {
                    try {
                        MediaStore.Images.Media.insertImage(pVar.getActivityContext().getContentResolver(), file.getAbsolutePath(), "喜马拉雅", "");
                    } catch (FileNotFoundException e) {
                        e.printStackTrace();
                    }
                    pVar.getActivityContext().sendBroadcast(new Intent("android.intent.action.MEDIA_SCANNER_SCAN_FILE", com.ximalaya.ting.android.framework.g.j.fromFile(file)));
                    aVar.b(z.bp(strDecode));
                } else {
                    aVar.b(z.g(-1L, str + "download error"));
                }
                if (jVar != null) {
                    jVar.dismiss();
                    return;
                }
                return;
            }
            h.bZ(pVar.getActivityContext()).a(strDecode, new h.a() { // from class: com.ximalaya.ting.android.host.hybrid.providerSdk.p.b.c.2
                @Override // com.ximalaya.ting.android.framework.c.h.a
                public void e(String str2, Bitmap bitmap) throws Throwable {
                    jVar.cancel();
                    int iLastIndexOf = str2.lastIndexOf(46);
                    if (iLastIndexOf == -1) {
                        return;
                    }
                    String str3 = n.jr(str2) + str2.substring(iLastIndexOf);
                    String str4 = com.ximalaya.ting.android.host.util.p.ZA().JN() + "/" + str3;
                    File fileFD = k.fD(str4);
                    boolean zB = false;
                    try {
                        if (bitmap != null) {
                            com.ximalaya.ting.android.framework.g.c.bvZ = 100;
                            zB = com.ximalaya.ting.android.framework.g.c.b(bitmap, str4, str3);
                            com.ximalaya.ting.android.framework.g.c.bvZ = 70;
                        } else if (str.endsWith(".gif")) {
                            fileFD = new File(str2);
                            if (fileFD.exists()) {
                                zB = true;
                            }
                        }
                        if (zB) {
                            MediaStore.Images.Media.insertImage(pVar.getActivityContext().getContentResolver(), fileFD.getAbsolutePath(), "喜马拉雅", "");
                            pVar.getActivityContext().sendBroadcast(new Intent("android.intent.action.MEDIA_SCANNER_SCAN_FILE", com.ximalaya.ting.android.framework.g.j.fromFile(fileFD)));
                            if (pVar.getActivityContext() != null) {
                                aVar.b(z.bp(str4));
                                g.fA("保存成功");
                                return;
                            }
                            return;
                        }
                        aVar.b(z.g(-1L, "保存失败，内容为空"));
                        g.fz("保存失败");
                    } catch (IOException e2) {
                        aVar.b(z.g(-1L, "磁盘写入失败"));
                        g.fz("保存失败");
                        e2.printStackTrace();
                    }
                }
            });
        } catch (UnsupportedEncodingException e2) {
            aVar.b(z.g(-1L, "Encoding fail"));
            e2.printStackTrace();
            g.fz("保存失败");
        }
    }
}
