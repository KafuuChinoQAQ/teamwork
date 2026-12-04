package com.ximalaya.ting.lite.main.album.b;

import android.content.Context;
import com.tencent.bugly.Bugly;
import com.xiaomi.mipush.sdk.Constants;
import com.ximalaya.ting.android.host.model.album.AlbumM;
import com.ximalaya.ting.android.host.util.n;
import com.ximalaya.ting.android.host.xdcs.a.b;
import com.ximalaya.ting.android.opensdk.b.c;
import com.ximalaya.ting.lite.main.model.album.g;
import com.ximalaya.ting.lite.main.model.album.h;
import com.ximalaya.ting.lite.main.model.album.l;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public class a {
    private g dkx;
    private Context mContext;
    private boolean dhj = false;
    private int dky = 1;
    private Set<Long> dkz = new HashSet();

    static /* synthetic */ int b(a aVar) {
        int i = aVar.dky + 1;
        aVar.dky = i;
        return i;
    }

    public a(Context context, g gVar) {
        this.mContext = context;
        this.dkx = gVar;
    }

    public void g(final c<List<AlbumM>> cVar) {
        if (this.dhj) {
            cVar.onError(0, "");
            return;
        }
        this.dhj = true;
        if (this.dky == 0) {
            cVar.onSuccess(this.dkx.getList());
            this.dkz.clear();
            int i = this.dky + 1;
            this.dky = i;
            this.dky = i % this.dkx.getLoopCount();
            this.dhj = false;
            return;
        }
        int size = this.dkx.getList().size();
        String strAvU = avU();
        HashMap map = new HashMap();
        map.put("useRecommendModel", Bugly.SDK_IS_DEV);
        map.put("categoryId", this.dkx.getCategoryId() + "");
        map.put(h.RECOMMEND_KEYWORD_ID, this.dkx.getKeywordId() + "");
        map.put("pageId", "1");
        map.put("pageSize", String.valueOf(size));
        map.put("excludedAlbumIds", strAvU);
        map.put("excludedOffset", String.valueOf(this.dky * size));
        map.put(b.MODULE_TYPE, String.valueOf(this.dkx.getModuleType()));
        map.put("personalRecSubType", this.dkx.getPersonalRecSubType());
        com.ximalaya.ting.lite.main.d.a.s(n.H(map), new c<l<AlbumM>>() { // from class: com.ximalaya.ting.lite.main.album.b.a.1
            @Override // com.ximalaya.ting.android.opensdk.b.c
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public void onSuccess(l<AlbumM> lVar) {
                if (lVar == null) {
                    cVar.onError(0, "");
                } else {
                    Iterator<AlbumM> it = lVar.getList().iterator();
                    while (it.hasNext()) {
                        a.this.dkz.add(Long.valueOf(it.next().getId()));
                    }
                    cVar.onSuccess(lVar.getList());
                    a aVar = a.this;
                    aVar.dky = a.b(aVar) % a.this.dkx.getLoopCount();
                }
                a.this.dhj = false;
            }

            @Override // com.ximalaya.ting.android.opensdk.b.c
            public void onError(int i2, String str) {
                cVar.onError(i2, str);
                a.this.dhj = false;
            }
        });
    }

    private String avU() {
        StringBuilder sb = new StringBuilder();
        Iterator<Long> it = this.dkz.iterator();
        while (it.hasNext()) {
            sb.append(it.next().longValue());
            sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        }
        if (sb.length() > 0) {
            sb.deleteCharAt(sb.length() - 1);
        }
        return sb.toString();
    }
}
