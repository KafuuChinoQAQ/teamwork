package com.ximalaya.ting.android.host.manager.share;

import android.app.Activity;
import android.content.Context;
import com.ximalaya.ting.android.routeservice.base.IService;
import com.ximalaya.ting.android.shareservice.base.IShareDstType;
import com.ximalaya.ting.android.shareservice.base.IShareResultCallBack;
import com.ximalaya.ting.android.shareservice.base.IShareService;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class j implements IService, IShareService {
    com.ximalaya.ting.android.shareservice.e ciy;

    @Override // com.ximalaya.ting.android.routeservice.base.IService
    public void init(Context context) {
        this.ciy = com.ximalaya.ting.android.shareservice.e.arI();
        this.ciy.init(context, new com.ximalaya.ting.android.shareservice.c.a().mV(com.ximalaya.ting.android.host.a.d.host_icon_share_qq).mW(com.ximalaya.ting.android.host.a.d.host_icon_share_qzone).mU(com.ximalaya.ting.android.host.a.d.host_icon_share_sina).mT(com.ximalaya.ting.android.host.a.d.host_icon_share_weixin).mS(com.ximalaya.ting.android.host.a.d.host_icon_share_weixin_circle).arx());
    }

    @Override // com.ximalaya.ting.android.shareservice.base.IShareService
    public void init(Context context, com.ximalaya.ting.android.shareservice.c cVar) {
        this.ciy = com.ximalaya.ting.android.shareservice.e.arI();
        this.ciy.init(context, cVar);
    }

    @Override // com.ximalaya.ting.android.shareservice.base.IShareService
    public void share(IShareDstType iShareDstType, Activity activity, com.ximalaya.ting.android.shareservice.d dVar, IShareResultCallBack iShareResultCallBack) {
        this.ciy.share(iShareDstType, activity, dVar, iShareResultCallBack);
    }

    @Override // com.ximalaya.ting.android.shareservice.base.IShareService
    public void share(String str, Activity activity, com.ximalaya.ting.android.shareservice.d dVar, IShareResultCallBack iShareResultCallBack) {
        this.ciy.share(str, activity, dVar, iShareResultCallBack);
    }

    @Override // com.ximalaya.ting.android.shareservice.base.IShareService
    public void sortShareDstType(List<com.ximalaya.ting.android.shareservice.a> list) {
        this.ciy.sortShareDstType(list);
    }

    @Override // com.ximalaya.ting.android.shareservice.base.IShareService
    public void releaseShareTypeCallback(IShareDstType iShareDstType) {
        this.ciy.releaseShareTypeCallback(iShareDstType);
    }

    @Override // com.ximalaya.ting.android.shareservice.base.IShareService
    public List<com.ximalaya.ting.android.shareservice.a> getShareDstTypes() {
        return this.ciy.getShareDstTypes();
    }

    @Override // com.ximalaya.ting.android.shareservice.base.IShareService
    public void addShareType(com.ximalaya.ting.android.shareservice.a aVar) {
        this.ciy.addShareType(aVar);
    }

    @Override // com.ximalaya.ting.android.shareservice.base.IShareService
    public com.ximalaya.ting.android.shareservice.a queryShareType(String str) {
        return this.ciy.queryShareType(str);
    }
}
