package com.ximalaya.ting.android.host.manager.a;

import android.annotation.SuppressLint;
import android.content.Context;
import com.ximalaya.ting.android.host.manager.request.CommonRequestM;
import com.ximalaya.ting.android.host.model.b.k;
import com.ximalaya.ting.android.opensdk.util.m;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class b {
    public static final String TAG = "b";
    private static c bWB;
    private static b bWy;
    private HashMap<Integer, Integer> bWA;
    private m bWG;
    private a bWI;
    private HashMap<Integer, Integer> bWz;
    private Context mContext;
    private int score = -1;
    private int bWC = 0;
    private int bWD = 0;
    public boolean bWE = false;
    public boolean bWF = false;
    private int bWH = 3;
    private long uid = bWB.SL().getUid();
    private String token = bWB.SL().getToken();

    public interface a {
    }

    private b(Context context) {
        this.mContext = context.getApplicationContext();
        this.bWG = m.fr(this.mContext);
    }

    public static b dc(Context context) {
        bWB = c.SH();
        if (bWB.SL() == null) {
            bWy = null;
            return null;
        }
        if (bWy == null) {
            synchronized (b.class) {
                bWy = new b(context);
            }
        }
        return bWy;
    }

    @SuppressLint({"UseSparseArrays"})
    public void SD() {
        if (this.bWE) {
            return;
        }
        this.bWz = new HashMap<>();
        this.bWA = new HashMap<>();
        HashMap map = new HashMap();
        map.put("device", "android");
        CommonRequestM.getScoreConfig(map, new com.ximalaya.ting.android.opensdk.b.c<com.ximalaya.ting.android.host.model.e.b<k>>() { // from class: com.ximalaya.ting.android.host.manager.a.b.1
            @Override // com.ximalaya.ting.android.opensdk.b.c
            public void onError(int i, String str) {
            }

            @Override // com.ximalaya.ting.android.opensdk.b.c
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public void onSuccess(com.ximalaya.ting.android.host.model.e.b<k> bVar) {
                List<k> list;
                if (b.bWy == null || bVar.getRet() != 0 || (list = bVar.getList()) == null) {
                    return;
                }
                for (k kVar : list) {
                    b.this.bWz.put(Integer.valueOf(kVar.getBehavior()), Integer.valueOf(kVar.getPoint()));
                    b.this.bWA.put(Integer.valueOf(kVar.getBehavior()), Integer.valueOf(kVar.getOperatePerDay()));
                }
                b.this.bWE = true;
            }
        });
    }

    public void kh(int i) {
        this.score = i;
    }

    public void SE() {
        HashMap map = new HashMap();
        map.put("device", "android");
        CommonRequestM.queryPoints(map, new com.ximalaya.ting.android.opensdk.b.c<Integer>() { // from class: com.ximalaya.ting.android.host.manager.a.b.2
            @Override // com.ximalaya.ting.android.opensdk.b.c
            public void onError(int i, String str) {
            }

            @Override // com.ximalaya.ting.android.opensdk.b.c
            /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
            public void onSuccess(Integer num) {
                if (num == null) {
                    return;
                }
                b.this.kh(num.intValue());
                b.this.bWF = true;
            }
        });
    }

    public void a(a aVar) {
        this.bWI = aVar;
    }
}
