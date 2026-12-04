package com.ximalaya.ting.android.host.hybrid;

import android.content.Context;
import com.ximalaya.ting.android.host.manager.request.CommonRequestM;
import com.ximalaya.ting.android.hybridview.ac;
import com.ximalaya.ting.android.hybridview.ad;
import com.ximalaya.ting.android.hybridview.component.Component;
import com.ximalaya.ting.android.opensdk.util.j;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class d implements ad, com.ximalaya.ting.android.opensdk.b.c<String> {
    private static final String TAG = "d";
    private static d bMI;
    private Context context;

    private d(Context context) {
        this.context = context.getApplicationContext();
    }

    public static d cH(Context context) {
        if (bMI == null) {
            synchronized (d.class) {
                if (bMI == null) {
                    bMI = new d(context);
                }
            }
        }
        return bMI;
    }

    @Override // com.ximalaya.ting.android.opensdk.b.c
    public void onSuccess(final String str) {
        new j<Void, Void, Void>() { // from class: com.ximalaya.ting.android.host.hybrid.d.1
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // android.os.AsyncTask
            /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
            public Void doInBackground(Void... voidArr) {
                List<Component> listAp = com.ximalaya.ting.android.host.hybrid.b.a.ap(d.this.context, str);
                if (listAp == null || listAp.size() <= 0) {
                    return null;
                }
                com.ximalaya.ting.android.hybridview.b.as(listAp);
                return null;
            }
        }.o(new Void[0]);
    }

    @Override // com.ximalaya.ting.android.hybridview.ad
    public void a(final ac acVar) {
        CommonRequestM.getH5ComponentConfig(null, com.ximalaya.ting.android.hybridview.b.aiR(), acVar != null ? new com.ximalaya.ting.android.opensdk.b.c<String>() { // from class: com.ximalaya.ting.android.host.hybrid.d.2
            @Override // com.ximalaya.ting.android.opensdk.b.c
            public void onSuccess(final String str) {
                new j<Void, Void, List>() { // from class: com.ximalaya.ting.android.host.hybrid.d.2.1
                    /* JADX INFO: Access modifiers changed from: protected */
                    @Override // android.os.AsyncTask
                    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
                    public List doInBackground(Void... voidArr) {
                        return com.ximalaya.ting.android.host.hybrid.b.a.ap(d.this.context, str);
                    }

                    /* JADX INFO: Access modifiers changed from: protected */
                    @Override // android.os.AsyncTask
                    /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
                    public void onPostExecute(List list) {
                        acVar.at(list);
                    }
                }.o(new Void[0]);
            }

            @Override // com.ximalaya.ting.android.opensdk.b.c
            public void onError(int i, String str) {
                acVar.G(i, str);
            }
        } : this);
    }

    @Override // com.ximalaya.ting.android.opensdk.b.c
    public void onError(int i, String str) {
        com.ximalaya.ting.android.xmutil.d.e(TAG, "---refreshComp---" + i + "---" + str);
    }
}
