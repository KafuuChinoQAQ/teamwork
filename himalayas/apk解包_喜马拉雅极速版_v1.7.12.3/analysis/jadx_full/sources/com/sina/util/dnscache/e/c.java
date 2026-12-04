package com.sina.util.dnscache.e;

import com.ximalaya.ting.android.host.model.album.r;
import com.ximalaya.ting.android.xmutil.d;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class c implements b {
    public static long aXI = 3600000;
    private ArrayList<a> aXJ = new ArrayList<>();

    public c() {
        this.aXJ.add(new com.sina.util.dnscache.e.a.a());
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // com.sina.util.dnscache.e.b
    public synchronized int y(String str, String str2) {
        for (int i = 0; i < this.aXJ.size(); i++) {
            a aVar = this.aXJ.get(i);
            d.i(r.REC_REASON_TYPE_TAG, "测速模块" + aVar.getClass().getSimpleName() + "启动,\n优先级是：" + aVar.getPriority() + "\n该模块是否开启：" + aVar.Au());
            if (aVar.Au()) {
                int iY = aVar.y(str, str2);
                d.i(r.REC_REASON_TYPE_TAG, "测速模块" + aVar.getClass().getSimpleName() + "结束,\n测速的结果是（RTT）：" + iY);
                if (iY > -1) {
                    return iY;
                }
            }
        }
        return -1;
    }
}
