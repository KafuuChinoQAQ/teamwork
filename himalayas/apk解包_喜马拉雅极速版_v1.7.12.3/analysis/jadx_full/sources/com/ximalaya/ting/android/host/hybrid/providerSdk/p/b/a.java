package com.ximalaya.ting.android.host.hybrid.providerSdk.p.b;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.net.Uri;
import android.support.v4.app.Fragment;
import com.ximalaya.ting.android.framework.g.j;
import com.ximalaya.ting.android.framework.view.dialog.g;
import com.ximalaya.ting.android.host.util.a.f;
import com.ximalaya.ting.android.xmtrace.PluginAgent;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class a {
    private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;
    private Fragment bSB;
    private com.ximalaya.ting.android.opensdk.b.c<String> bSC;
    private JSONObject bSD;
    private boolean bSE;
    private boolean bSF;
    private boolean bSG;
    private int bSH;
    private String bSI;
    private Context mContext;
    private int max;
    private int quality;

    static {
        ajc$preClinit();
    }

    private static void ajc$preClinit() {
        org.a.b.b.b bVar = new org.a.b.b.b("ActImageController.java", a.class);
        ajc$tjp_0 = bVar.a("method-call", bVar.b("1", com.ximalaya.ting.android.host.model.ad.c.TYPE_TOUTIAO_SHOW, "com.ximalaya.ting.android.framework.view.dialog.HorizontalProgressDialog", "", "", "", "void"), 239);
    }

    public a(Context context, Fragment fragment, JSONObject jSONObject) {
        this.mContext = context;
        this.bSB = fragment;
        this.bSD = jSONObject;
        F(jSONObject);
    }

    private void F(JSONObject jSONObject) {
        this.bSI = jSONObject.optString("uploadUrl");
        this.bSF = jSONObject.optBoolean("compression", true);
        this.bSG = jSONObject.optBoolean("multiple", false);
        this.max = jSONObject.optInt("max");
        int i = this.max;
        if (i > 9) {
            this.max = 9;
        } else if (i < 1) {
            this.max = 1;
        }
        if (!this.bSG) {
            this.max = 1;
        }
        this.bSH = jSONObject.optInt("resize");
        int i2 = this.bSH;
        if (i2 > 100 || i2 <= 0) {
            this.bSH = 100;
        }
        this.quality = jSONObject.optInt("quality");
        int i3 = this.quality;
        if (i3 > 100 || i3 <= 0) {
            this.quality = 100;
        }
        this.bSE = jSONObject.optBoolean("clip", false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void f(Activity activity, String str) {
        File file = new File(str);
        if (activity instanceof f.c) {
            f.a(activity, this.bSB, j.fromFile(file), (f.c) activity, new f.b() { // from class: com.ximalaya.ting.android.host.hybrid.providerSdk.p.b.a.1
                @Override // com.ximalaya.ting.android.host.util.a.f.b
                public void h(String str2, boolean z) {
                    if (str2 != null) {
                        File file2 = new File(str2);
                        if (!file2.exists()) {
                            if (a.this.bSC != null) {
                                a.this.bSC.onError(-1, "user canceled");
                                return;
                            }
                            return;
                        }
                        com.ximalaya.ting.android.xmutil.d.e("ActImageController", "crop file " + file2.getAbsolutePath());
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(file2.getAbsolutePath());
                        a.this.V(arrayList);
                    }
                }

                @Override // com.ximalaya.ting.android.host.util.a.f.b
                public void hi(String str2) {
                    if (a.this.bSC != null) {
                        a.this.bSC.onError(-1, "user canceled");
                    }
                }
            }, new com.ximalaya.ting.android.host.util.a.e.a().kT(640).kU(640).ZR());
        }
    }

    public void c(com.ximalaya.ting.android.opensdk.b.c<String> cVar) {
        this.bSC = cVar;
    }

    public void U(List<String> list) {
        if (this.bSE && !this.bSG && this.max == 1 && list.size() == 1) {
            f((Activity) this.mContext, list.get(0));
        } else {
            V(list);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void V(List<String> list) {
        if (this.bSF) {
            com.ximalaya.ting.android.framework.g.c.a(list, false, this.bSH, this.quality, new com.ximalaya.ting.android.framework.g.c.b() { // from class: com.ximalaya.ting.android.host.hybrid.providerSdk.p.b.a.2
                @Override // com.ximalaya.ting.android.framework.g.c.b
                public void a(Map<String, Uri> map, boolean z) {
                    a.this.y(map);
                }
            });
        } else {
            W(list);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void y(Map<String, Uri> map) {
        if (map == null || map.size() == 0) {
            com.ximalaya.ting.android.opensdk.b.c<String> cVar = this.bSC;
            if (cVar != null) {
                cVar.onError(-1, "compressImages return null");
                return;
            }
            return;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<Map.Entry<String, Uri>> it = map.entrySet().iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().getValue().getPath());
        }
        W(arrayList);
    }

    private void W(final List<String> list) {
        Context context = this.mContext;
        if (context == null || !(context instanceof Activity)) {
            return;
        }
        ((Activity) context).runOnUiThread(new Runnable() { // from class: com.ximalaya.ting.android.host.hybrid.providerSdk.p.b.a.3
            @Override // java.lang.Runnable
            public void run() {
                a.this.X(list);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void X(final List<String> list) {
        final g gVarCI = cI(this.mContext);
        com.ximalaya.ting.android.host.hybrid.a.b.a(this.bSI, list, true, new com.ximalaya.ting.android.host.hybrid.a.b.a() { // from class: com.ximalaya.ting.android.host.hybrid.providerSdk.p.b.a.4
            @Override // com.ximalaya.ting.android.host.hybrid.a.b.a
            public void gO(String str) {
                g gVar = gVarCI;
                if (gVar != null && gVar.isShowing()) {
                    gVarCI.dismiss();
                }
                com.ximalaya.ting.android.xmutil.d.e("ActImageController", str);
                try {
                    JSONObject jSONObject = new JSONObject(str);
                    if (jSONObject.optInt("ret", -1) == 0) {
                        if (a.this.bSC != null) {
                            a.this.bSC.onSuccess(str);
                        }
                    } else {
                        String strOptString = jSONObject.optString("msg");
                        if (a.this.bSC != null) {
                            a.this.bSC.onError(-1, strOptString);
                        }
                    }
                } catch (JSONException e) {
                    if (a.this.bSC != null) {
                        a.this.bSC.onError(-1, "结果解析异常" + str);
                    }
                    e.printStackTrace();
                }
            }

            @Override // com.ximalaya.ting.android.host.hybrid.a.b.a
            public void r(int i, String str) {
                g gVar = gVarCI;
                if (gVar != null && gVar.isShowing()) {
                    gVarCI.dismiss();
                }
                if (a.this.bSC != null) {
                    a.this.bSC.onError(-1, "upload fail");
                }
            }

            @Override // com.ximalaya.ting.android.host.hybrid.a.b.a
            public void g(long j, long j2) {
                g gVar = gVarCI;
                if (gVar == null || !gVar.isShowing()) {
                    return;
                }
                gVarCI.setProgress((int) ((j * 100) / j2));
            }

            @Override // com.ximalaya.ting.android.host.hybrid.a.b.a
            public void PD() {
                g gVar = gVarCI;
                if (gVar != null && gVar.isShowing()) {
                    gVarCI.dismiss();
                }
                a.this.X(list);
            }
        });
    }

    private g cI(Context context) {
        g gVar = new g(context);
        gVar.setIndeterminate(true);
        gVar.setCancelable(false);
        gVar.setCanceledOnTouchOutside(false);
        gVar.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.ximalaya.ting.android.host.hybrid.providerSdk.p.b.a.5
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

    public void destroy() {
        this.bSB = null;
        this.mContext = null;
    }
}
