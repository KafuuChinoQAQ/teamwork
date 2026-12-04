package com.ximalaya.ting.android.host.manager.request;

import android.content.Context;
import android.text.TextUtils;
import com.ximalaya.ting.android.framework.c.o;
import com.ximalaya.ting.android.host.manager.h;
import com.ximalaya.ting.android.host.util.a.l;
import com.ximalaya.ting.android.opensdk.model.xdcs.e;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
public class d implements com.ximalaya.ting.android.routeservice.service.f.b {
    private Context mAppContext;
    private ExecutorService mExecutorService;

    private d() {
    }

    @Override // com.ximalaya.ting.android.routeservice.base.IService
    public void init(Context context) {
        this.mAppContext = context;
        this.mExecutorService = new ThreadPoolExecutor(1, 1, 0L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue(30), new ThreadFactory() { // from class: com.ximalaya.ting.android.host.manager.request.d.1
            @Override // java.util.concurrent.ThreadFactory
            public Thread newThread(Runnable runnable) {
                return new Thread(runnable, "xdcs_post_thread");
            }
        }, new RejectedExecutionHandler() { // from class: com.ximalaya.ting.android.host.manager.request.d.2
            @Override // java.util.concurrent.RejectedExecutionHandler
            public void rejectedExecution(Runnable runnable, ThreadPoolExecutor threadPoolExecutor) {
                if (runnable instanceof a) {
                    com.ximalaya.ting.android.xmutil.d.e("XdcsPostManager", "task is rejected " + ((a) runnable).getUrl());
                }
            }
        });
    }

    @Override // com.ximalaya.ting.android.routeservice.service.f.b
    public void a(e eVar) {
        if (jk(com.ximalaya.ting.android.host.util.b.e.aad().abZ())) {
            a(com.ximalaya.ting.android.host.util.b.e.aad().abZ(), eVar);
        }
    }

    @Override // com.ximalaya.ting.android.routeservice.service.f.b
    public void a(String str, String str2, final com.ximalaya.ting.android.routeservice.service.f.a<String> aVar) {
        if (jk(str) && str2 != null && str2.length() <= 512000) {
            a(str, str2, new com.ximalaya.ting.android.opensdk.b.c<String>() { // from class: com.ximalaya.ting.android.host.manager.request.d.3
                @Override // com.ximalaya.ting.android.opensdk.b.c
                public void onSuccess(String str3) {
                    com.ximalaya.ting.android.routeservice.service.f.a aVar2 = aVar;
                    if (aVar2 != null) {
                        aVar2.onSuccess(str3);
                    }
                }

                @Override // com.ximalaya.ting.android.opensdk.b.c
                public void onError(int i, String str3) {
                    com.ximalaya.ting.android.routeservice.service.f.a aVar2 = aVar;
                    if (aVar2 != null) {
                        aVar2.onError(i, str3);
                    }
                }
            });
        }
    }

    public boolean jk(String str) {
        if (TextUtils.isEmpty(str) || !com.ximalaya.ting.android.opensdk.httputil.b.cJV) {
            return false;
        }
        if (str.equals(com.ximalaya.ting.android.host.util.b.e.aad().abV())) {
            return com.ximalaya.ting.android.opensdk.httputil.b.cJU;
        }
        if (str.equals(com.ximalaya.ting.android.host.util.b.e.aad().abZ()) || str.equals(com.ximalaya.ting.android.host.util.b.e.aad().abW())) {
            return com.ximalaya.ting.android.opensdk.httputil.b.cJU && com.ximalaya.ting.android.opensdk.httputil.b.cJT;
        }
        if (str.equals(com.ximalaya.ting.android.host.util.b.e.aad().acc())) {
            return com.ximalaya.ting.android.opensdk.httputil.b.cJU && com.ximalaya.ting.android.opensdk.httputil.b.cJT;
        }
        return true;
    }

    @Override // com.ximalaya.ting.android.routeservice.service.f.b
    public void a(e eVar, boolean z) {
        String strAbV = com.ximalaya.ting.android.host.util.b.e.aad().abV();
        if (jk(strAbV)) {
            a(strAbV, eVar);
        }
    }

    @Override // com.ximalaya.ting.android.routeservice.service.f.b
    public void b(e eVar) {
        if (jk(com.ximalaya.ting.android.host.util.b.e.aad().acc())) {
            a(com.ximalaya.ting.android.host.util.b.e.aad().acc(), eVar);
        }
    }

    @Override // com.ximalaya.ting.android.routeservice.service.f.b
    public void O(String str, String str2) {
        o.O(str, str2);
    }

    @Override // com.ximalaya.ting.android.routeservice.service.f.b
    public boolean XX() {
        return com.ximalaya.ting.android.configurecenter.d.Hu().getBool("sys", "log_switc", true);
    }

    private void a(final String str, e eVar) {
        Map<String, String> props;
        if (eVar == null) {
            return;
        }
        if (!l.c(eVar.events)) {
            for (com.ximalaya.ting.android.opensdk.model.xdcs.d dVar : eVar.events) {
                if (dVar != null && (props = dVar.getProps()) != null) {
                    com.ximalaya.ting.android.routeservice.service.b.a aVarAkW = com.ximalaya.ting.android.opensdk.httputil.util.freeflow.a.akW();
                    props.put("isOrderFreeFlow", (aVarAkW != null ? aVarAkW.Xd() : false) + "");
                }
            }
        }
        new com.ximalaya.ting.android.opensdk.util.a().a(eVar, new com.ximalaya.ting.android.opensdk.util.a.InterfaceC0281a<String>() { // from class: com.ximalaya.ting.android.host.manager.request.d.4
            @Override // com.ximalaya.ting.android.opensdk.util.a.InterfaceC0281a
            public void j(Exception exc) {
            }

            @Override // com.ximalaya.ting.android.opensdk.util.a.InterfaceC0281a
            /* JADX INFO: renamed from: fm, reason: merged with bridge method [inline-methods] */
            public void bg(String str2) {
                if (TextUtils.isEmpty(str2) || str2.length() >= 512000) {
                    return;
                }
                d.this.b(str, str2, null);
            }
        });
    }

    public void a(String str, String str2, com.ximalaya.ting.android.opensdk.b.c<String> cVar) {
        if (str2 == null || TextUtils.isEmpty(str2)) {
            return;
        }
        if (str.equals(com.ximalaya.ting.android.host.util.b.e.aad().aca()) || str.equals(com.ximalaya.ting.android.host.util.b.e.aad().abW())) {
            CommonRequestM.getInstanse();
            CommonRequestM.basePostRequestWithStr(str, str2, cVar, new CommonRequestM.b<String>() { // from class: com.ximalaya.ting.android.host.manager.request.d.5
                @Override // com.ximalaya.ting.android.host.manager.request.CommonRequestM.b
                public String success(String str3) throws Exception {
                    return str3;
                }
            });
        } else {
            b(str, str2, cVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(final String str, final String str2, final com.ximalaya.ting.android.opensdk.b.c<String> cVar) {
        if (h.Su().Sv()) {
            this.mExecutorService.execute(new a(str, new Runnable() { // from class: com.ximalaya.ting.android.host.manager.request.d.6
                @Override // java.lang.Runnable
                public void run() throws Throwable {
                    com.ximalaya.ting.android.xmutil.d.d("XdcsPostManager", "start post url " + str + " time " + System.currentTimeMillis());
                    CommonRequestM.basePostRequestWithGzipedStrSync(str, str2, cVar, new CommonRequestM.b<String>() { // from class: com.ximalaya.ting.android.host.manager.request.d.6.1
                        @Override // com.ximalaya.ting.android.host.manager.request.CommonRequestM.b
                        public String success(String str3) throws Exception {
                            com.ximalaya.ting.android.xmutil.d.d("XdcsPostManager", "call post content " + str3);
                            return str3;
                        }
                    });
                    StringBuilder sb = new StringBuilder();
                    sb.append("end post content ");
                    sb.append(System.currentTimeMillis());
                    com.ximalaya.ting.android.xmutil.d.d("XdcsPostManager", sb.toString());
                }
            }));
        }
    }

    class a implements Runnable {
        Runnable Gu;
        String mUrl;

        public String getUrl() {
            return this.mUrl;
        }

        public a(String str, Runnable runnable) {
            this.mUrl = str;
            this.Gu = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.Gu.run();
        }
    }
}
