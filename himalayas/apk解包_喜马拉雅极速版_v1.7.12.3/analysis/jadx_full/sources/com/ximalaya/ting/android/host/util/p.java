package com.ximalaya.ting.android.host.util;

import com.ximalaya.ting.android.downloadservice.base.IDownloadService;

/* JADX INFO: loaded from: classes.dex */
public class p {
    public static IDownloadService getDownloadService() {
        IDownloadService iDownloadService = (IDownloadService) com.ximalaya.ting.android.routeservice.a.arl().x(IDownloadService.class);
        if (iDownloadService != null) {
            return iDownloadService;
        }
        com.ximalaya.ting.android.routeservice.a.arl().a(IDownloadService.class, com.ximalaya.ting.android.host.manager.j.h.class);
        return (IDownloadService) com.ximalaya.ting.android.routeservice.a.arl().x(IDownloadService.class);
    }

    public static com.ximalaya.ting.android.routeservice.service.d.a ZA() {
        com.ximalaya.ting.android.routeservice.service.d.a aVar = (com.ximalaya.ting.android.routeservice.service.d.a) com.ximalaya.ting.android.routeservice.a.arl().x(com.ximalaya.ting.android.routeservice.service.d.a.class);
        if (aVar != null) {
            return aVar;
        }
        com.ximalaya.ting.android.routeservice.a.arl().a(com.ximalaya.ting.android.routeservice.service.d.a.class, com.ximalaya.ting.android.framework.c.n.class);
        return (com.ximalaya.ting.android.routeservice.service.d.a) com.ximalaya.ting.android.routeservice.a.arl().x(com.ximalaya.ting.android.routeservice.service.d.a.class);
    }
}
