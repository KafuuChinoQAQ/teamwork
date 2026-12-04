package com.ximalaya.ting.android.shareservice;

import android.app.Activity;
import android.content.Context;
import com.ximalaya.ting.android.shareservice.base.IShareDstType;
import com.ximalaya.ting.android.shareservice.base.IShareResultCallBack;
import com.ximalaya.ting.android.shareservice.base.IShareService;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class e implements IShareService {
    private boolean cXG;
    private IShareDstType cXH;
    private List<com.ximalaya.ting.android.shareservice.a> chU;

    static class a {
        public static e cXJ = new e();
    }

    private e() {
        this.chU = new ArrayList();
        if (this.cXG) {
            return;
        }
        init(null, null);
        this.cXG = true;
    }

    public static e arI() {
        return a.cXJ;
    }

    @Override // com.ximalaya.ting.android.shareservice.base.IShareService
    public void share(IShareDstType iShareDstType, Activity activity, d dVar, IShareResultCallBack iShareResultCallBack) {
        releaseShareTypeCallback(this.cXH);
        this.cXH = iShareDstType;
        if (iShareDstType != null) {
            iShareDstType.doShareAction(activity, dVar, iShareResultCallBack);
        }
    }

    @Override // com.ximalaya.ting.android.shareservice.base.IShareService
    public void releaseShareTypeCallback(IShareDstType iShareDstType) {
        if (iShareDstType != null) {
            iShareDstType.releaseData();
        }
    }

    @Override // com.ximalaya.ting.android.shareservice.base.IShareService
    public void share(String str, Activity activity, d dVar, IShareResultCallBack iShareResultCallBack) {
        if (str != null) {
            com.ximalaya.ting.android.shareservice.a aVarQueryShareType = queryShareType(str);
            if (aVarQueryShareType != null) {
                share(aVarQueryShareType, activity, dVar, iShareResultCallBack);
            } else {
                if (this.cXG) {
                    return;
                }
                init(null, null);
                share(str, activity, dVar, iShareResultCallBack);
            }
        }
    }

    @Override // com.ximalaya.ting.android.shareservice.base.IShareService
    public List<com.ximalaya.ting.android.shareservice.a> getShareDstTypes() {
        return this.chU;
    }

    @Override // com.ximalaya.ting.android.shareservice.base.IShareService
    public void addShareType(com.ximalaya.ting.android.shareservice.a aVar) {
        if (this.chU.contains(aVar)) {
            return;
        }
        this.chU.add(aVar);
    }

    @Override // com.ximalaya.ting.android.shareservice.base.IShareService
    public com.ximalaya.ting.android.shareservice.a queryShareType(String str) {
        for (int i = 0; i < this.chU.size(); i++) {
            if (this.chU.get(i).getEnName().equals(str)) {
                return this.chU.get(i);
            }
        }
        return null;
    }

    @Override // com.ximalaya.ting.android.shareservice.base.IShareService
    public void init(Context context) {
        init(context, null);
    }

    @Override // com.ximalaya.ting.android.shareservice.base.IShareService
    public synchronized void init(Context context, c cVar) {
        if (this.cXG && cVar == null) {
            return;
        }
        if (cVar != null) {
            this.chU.clear();
            String strArn = cVar.arn();
            if (strArn != null) {
                IShareDstType.CommonShareType.TYPE_WX_CIRCLE.setTitle(strArn);
            }
            int iArs = cVar.ars();
            if (iArs > 0) {
                IShareDstType.CommonShareType.TYPE_WX_CIRCLE.setIconResId(iArs);
            }
            String strAro = cVar.aro();
            if (strAro != null) {
                IShareDstType.CommonShareType.TYPE_WX.setTitle(strAro);
            }
            int iArt = cVar.art();
            if (iArt > 0) {
                IShareDstType.CommonShareType.TYPE_WX.setIconResId(iArt);
            }
            String strArp = cVar.arp();
            if (strArp != null) {
                IShareDstType.CommonShareType.TYPE_SINA_WB.setTitle(strArp);
            }
            int iAru = cVar.aru();
            if (iAru > 0) {
                IShareDstType.CommonShareType.TYPE_SINA_WB.setIconResId(iAru);
            }
            String strArq = cVar.arq();
            if (strArq != null) {
                IShareDstType.CommonShareType.TYPE_QQ.setTitle(strArq);
            }
            int iArv = cVar.arv();
            if (iArv > 0) {
                IShareDstType.CommonShareType.TYPE_QQ.setIconResId(iArv);
            }
            String strArr = cVar.arr();
            if (strArr != null) {
                IShareDstType.CommonShareType.TYPE_QZONE.setTitle(strArr);
            }
            int iArw = cVar.arw();
            if (iArw > 0) {
                IShareDstType.CommonShareType.TYPE_QZONE.setIconResId(iArw);
            }
        }
        if (this.chU.size() > 0) {
            this.chU.clear();
        }
        this.chU.add(new j(IShareDstType.CommonShareType.TYPE_WX_CIRCLE));
        this.chU.add(new i(IShareDstType.CommonShareType.TYPE_WX));
        this.chU.add(new h(IShareDstType.CommonShareType.TYPE_SINA_WB));
        this.chU.add(new f(IShareDstType.CommonShareType.TYPE_QQ));
        this.chU.add(new g(IShareDstType.CommonShareType.TYPE_QZONE));
    }

    @Override // com.ximalaya.ting.android.shareservice.base.IShareService
    public void sortShareDstType(List<com.ximalaya.ting.android.shareservice.a> list) {
        if (list == null) {
            return;
        }
        Collections.sort(list, new Comparator<com.ximalaya.ting.android.shareservice.a>() { // from class: com.ximalaya.ting.android.shareservice.e.1
            @Override // java.util.Comparator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public int compare(com.ximalaya.ting.android.shareservice.a aVar, com.ximalaya.ting.android.shareservice.a aVar2) {
                if (aVar == null) {
                    return -1;
                }
                return (aVar2 != null && aVar.getIndex() < aVar2.getIndex()) ? -1 : 1;
            }
        });
    }
}
