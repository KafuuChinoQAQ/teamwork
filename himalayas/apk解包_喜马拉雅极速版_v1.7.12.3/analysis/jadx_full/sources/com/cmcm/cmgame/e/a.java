package com.cmcm.cmgame.e;

import android.text.TextUtils;
import android.util.Log;
import com.cmcm.cmgame.c.g;
import com.cmcm.cmgame.report.m;
import com.cmcm.cmgame.utils.ai;
import com.cmcm.cmgame.utils.t;

/* JADX INFO: loaded from: classes.dex */
public final class a {
    private static g aNK;
    public static final a aNL = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Object f2560b = new Object();
    private static String d;

    /* JADX INFO: renamed from: com.cmcm.cmgame.e.a$a, reason: collision with other inner class name */
    static final class C0089a extends a.b.b.d implements a.b.a.b<com.cmcm.cmgame.c.b, Boolean, a.e> {
        public static final C0089a aNM = new C0089a();

        C0089a() {
            super(2);
        }

        @Override // a.b.a.b
        public /* synthetic */ a.e j(com.cmcm.cmgame.c.b bVar, Boolean bool) {
            a(bVar, bool.booleanValue());
            return a.e.dGz;
        }

        public final void a(com.cmcm.cmgame.c.b bVar, boolean z) {
            a.b.b.c.i(bVar, "data");
            a.aNL.a(bVar);
        }
    }

    static final class b extends a.b.b.d implements a.b.a.b<Integer, Exception, a.e> {
        public static final b aNN = new b();

        b() {
            super(2);
        }

        @Override // a.b.a.b
        public /* synthetic */ a.e j(Integer num, Exception exc) {
            a(num.intValue(), exc);
            return a.e.dGz;
        }

        public final void a(int i, Exception exc) {
            a.b.b.c.i(exc, "e");
            Log.e("gamesdk_Request", "游客登录失败", exc);
            new m().a(1, 3, "请求异常");
        }
    }

    static final class c extends a.b.b.d implements a.b.a.b<com.cmcm.cmgame.c.b, Boolean, a.e> {
        public static final c aNO = new c();

        c() {
            super(2);
        }

        @Override // a.b.a.b
        public /* synthetic */ a.e j(com.cmcm.cmgame.c.b bVar, Boolean bool) {
            a(bVar, bool.booleanValue());
            return a.e.dGz;
        }

        public final void a(com.cmcm.cmgame.c.b bVar, boolean z) {
            a.b.b.c.i(bVar, "data");
            if (!(bVar.getUserInfo().getToken().length() == 0)) {
                a.aNL.a(bVar);
            } else {
                new m().a(4, 2, "请求到的数据为空");
            }
        }
    }

    static final class d extends a.b.b.d implements a.b.a.b<Integer, Exception, a.e> {
        public static final d aNP = new d();

        d() {
            super(2);
        }

        @Override // a.b.a.b
        public /* synthetic */ a.e j(Integer num, Exception exc) {
            a(num.intValue(), exc);
            return a.e.dGz;
        }

        public final void a(int i, Exception exc) {
            a.b.b.c.i(exc, "e");
            Log.e("gamesdk_Request", "请求AuthLogin接口异常了 type:" + i, exc);
            new m().a(4, 3, "请求异常");
        }
    }

    static final class e extends a.b.b.d implements a.b.a.b<com.cmcm.cmgame.c.d, Boolean, a.e> {
        public static final e aNQ = new e();

        e() {
            super(2);
        }

        @Override // a.b.a.b
        public /* synthetic */ a.e j(com.cmcm.cmgame.c.d dVar, Boolean bool) {
            a(dVar, bool.booleanValue());
            return a.e.dGz;
        }

        public final void a(com.cmcm.cmgame.c.d dVar, boolean z) {
            a.b.b.c.i(dVar, "data");
            if (!TextUtils.isEmpty(dVar.getRefreshToken())) {
                a aVar = a.aNL;
                String refreshToken = dVar.getRefreshToken();
                if (refreshToken == null) {
                    a.b.b.c.aBz();
                }
                aVar.a(refreshToken);
                if (!TextUtils.isEmpty(dVar.getRestorePayload())) {
                    a aVar2 = a.aNL;
                    String restorePayload = dVar.getRestorePayload();
                    if (restorePayload == null) {
                        a.b.b.c.aBz();
                    }
                    aVar2.b(restorePayload);
                    com.cmcm.cmgame.g gVarYK = com.cmcm.cmgame.utils.m.yK();
                    if (gVarYK != null) {
                        String restorePayload2 = dVar.getRestorePayload();
                        if (restorePayload2 == null) {
                            a.b.b.c.aBz();
                        }
                        gVarYK.bi(restorePayload2);
                    }
                }
                ai.a("key_last_refresh_token", System.currentTimeMillis());
                return;
            }
            new m().a(2, 2, "请求到的数据为空");
        }
    }

    static final class f extends a.b.b.d implements a.b.a.b<Integer, Exception, a.e> {
        public static final f aNR = new f();

        f() {
            super(2);
        }

        @Override // a.b.a.b
        public /* synthetic */ a.e j(Integer num, Exception exc) {
            a(num.intValue(), exc);
            return a.e.dGz;
        }

        public final void a(int i, Exception exc) {
            a.b.b.c.i(exc, "e");
            Log.e("gamesdk_Request", "请求刷新token接口异常了 type:" + i, exc);
            new m().a(2, 3, "请求异常");
        }
    }

    private a() {
    }

    private final g xL() {
        g gVar;
        synchronized (f2560b) {
            gVar = aNK;
        }
        return gVar;
    }

    private final void a(g gVar) {
        synchronized (f2560b) {
            aNK = gVar;
            a.e eVar = a.e.dGz;
        }
    }

    public final String a() {
        g gVarXL = xL();
        if (gVarXL != null) {
            return gVarXL.getToken();
        }
        String strA = ai.a("key_biz_token_cache", "");
        a.b.b.c.h(strA, "PreferencesUtils.getStri…(KEY_BIZ_TOKEN_CACHE, \"\")");
        return strA;
    }

    public final long b() {
        g gVarXL = xL();
        if (gVarXL != null) {
            return gVarXL.getUid();
        }
        return ai.b("key_user_id_cache", 0L);
    }

    public final String c() {
        g gVarXL = xL();
        if (gVarXL != null) {
            return gVarXL.getRestorePayLoad();
        }
        String strA = ai.a("key_restore_payload_cache", "");
        a.b.b.c.h(strA, "PreferencesUtils.getStri…ESTORE_PAYLOAD_CACHE, \"\")");
        return strA;
    }

    public final boolean d() {
        return a().length() > 0;
    }

    public final void e() {
        if (d()) {
            return;
        }
        if (!TextUtils.isEmpty(n())) {
            k();
        } else {
            a(xM());
        }
    }

    private final void a(com.cmcm.cmgame.f.a.b<com.cmcm.cmgame.c.b> bVar) {
        Log.d("gamesdk_Request", "get tourist account");
        com.cmcm.cmgame.f.d.a(com.cmcm.cmgame.f.d.aON, false, 1, (Object) null).bm(com.cmcm.cmgame.e.b.aNS.a()).a(bVar);
    }

    private final com.cmcm.cmgame.f.a.b<com.cmcm.cmgame.c.b> xM() {
        return new com.cmcm.cmgame.f.a.b(com.cmcm.cmgame.c.b.class, new com.cmcm.cmgame.f.g.a()).a(C0089a.aNM).b(b.aNN);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(com.cmcm.cmgame.c.b bVar) {
        com.cmcm.cmgame.g gVarYK;
        synchronized (f2560b) {
            if (bVar.getUserInfo().getToken().length() == 0) {
                Log.e("gamesdk_Request", "更新用户数据，token为空");
                new m().a(1, 2, "请求到的数据为空");
                return;
            }
            aNL.a(bVar.getUserInfo());
            ai.b("key_biz_token_cache", bVar.getUserInfo().getToken());
            ai.a("key_user_id_cache", bVar.getUserInfo().getUid());
            ai.b("key_restore_payload_cache", bVar.getUserInfo().getRestorePayLoad());
            ai.c("key_account_is_login", true);
            Log.i("gamesdk_Request", "updateLoginInfo loginInfo: " + bVar.getUserInfo().getRestorePayLoad());
            if (!TextUtils.isEmpty(bVar.getUserInfo().getRestorePayLoad()) && (gVarYK = com.cmcm.cmgame.utils.m.yK()) != null) {
                gVarYK.bi(bVar.getUserInfo().getRestorePayLoad());
            }
            com.cmcm.cmgame.e.e.b();
            a.e eVar = a.e.dGz;
        }
    }

    public final void f() {
        com.cmcm.cmgame.e.e.a();
    }

    public final void h() {
        if (!d()) {
            Log.i("gamesdk_Request", "未登录，不需要刷新token");
            return;
        }
        long jB = ai.b("key_last_refresh_token", 0L);
        if (jB > 0 && t.aPy.a(jB)) {
            Log.i("gamesdk_Request", "今天刷新token已完成");
        } else {
            Log.i("gamesdk_Request", "开始刷新token");
            xN().a(e.aNQ).b(f.aNR);
        }
    }

    private final void k() {
        Log.i("gamesdk_Request", "开始AuthLogin");
        xO().a(c.aNO).b(d.aNP);
    }

    private final com.cmcm.cmgame.f.a.b<com.cmcm.cmgame.c.d> xN() {
        com.cmcm.cmgame.f.a.b<com.cmcm.cmgame.c.d> bVar = new com.cmcm.cmgame.f.a.b<>(com.cmcm.cmgame.c.d.class, new com.cmcm.cmgame.f.g.a());
        com.cmcm.cmgame.f.d.a(com.cmcm.cmgame.f.d.aON, false, 1, (Object) null).bm(com.cmcm.cmgame.e.b.aNS.b()).a(bVar);
        return bVar;
    }

    private final com.cmcm.cmgame.f.a.b<com.cmcm.cmgame.c.b> xO() {
        com.cmcm.cmgame.f.a.b<com.cmcm.cmgame.c.b> bVar = new com.cmcm.cmgame.f.a.b<>(com.cmcm.cmgame.c.b.class, new com.cmcm.cmgame.f.g.a());
        com.cmcm.cmgame.f.d.a(com.cmcm.cmgame.f.d.aON, false, 1, (Object) null).bm(com.cmcm.cmgame.e.b.aNS.c()).a(bVar);
        return bVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(String str) {
        g gVarXL = xL();
        if (gVarXL != null) {
            gVarXL.setToken(str);
        }
        ai.b("key_biz_token_cache", str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b(String str) {
        g gVarXL = xL();
        if (gVarXL != null) {
            gVarXL.setRestorePayLoad(str);
        }
        ai.b("key_restore_payload_cache", str);
    }

    private final String n() {
        Log.i("gamesdk_Request", "getTruelyRestorePayload restorePayLoad: " + c() + " tmpRestorePayLoad: " + d);
        if (!TextUtils.isEmpty(c())) {
            return c();
        }
        if (TextUtils.isEmpty(d)) {
            return "";
        }
        String str = d;
        if (str == null) {
            a.b.b.c.aBz();
        }
        b(str);
        return d;
    }
}
