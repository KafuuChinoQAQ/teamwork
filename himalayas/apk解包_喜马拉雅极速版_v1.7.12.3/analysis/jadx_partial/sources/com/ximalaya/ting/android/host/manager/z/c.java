package com.ximalaya.ting.android.host.manager.z;

import com.ximalaya.ting.android.host.model.album.AlbumM;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class c {
    private static c ckc;
    private final String ckb = "tagUnRecord";
    private List<Long> ckd = new ArrayList();

    public static synchronized c YA() {
        if (ckc == null) {
            ckc = new c();
        }
        return ckc;
    }

    private c() {
    }

    public void d(AlbumM albumM) {
        e(albumM.getId(), albumM.isFavorite());
    }

    public void e(long j, boolean z) {
        if (z) {
            if (this.ckd.contains(Long.valueOf(j))) {
                return;
            }
            this.ckd.add(Long.valueOf(j));
        } else if (this.ckd.contains(Long.valueOf(j))) {
            this.ckd.remove(Long.valueOf(j));
        }
    }
}
