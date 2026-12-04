package com.ximalaya.ting.android.firework;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.support.v4.app.Fragment;
import android.text.TextUtils;
import com.coloros.mcssdk.mode.Message;
import com.google.gson.Gson;
import com.sina.weibo.sdk.auth.Oauth2AccessToken;
import com.tencent.smtt.sdk.TbsVideoCacheTask;
import com.ximalaya.ting.android.firework.model.AdModel;
import com.ximalaya.ting.android.firework.model.AdShowInfo;
import com.ximalaya.ting.android.firework.model.Firework;
import com.ximalaya.ting.android.firework.model.FireworkData;
import com.ximalaya.ting.android.firework.model.FireworkShowInfo;
import com.ximalaya.ting.android.firework.model.Location;
import com.ximalaya.ting.android.firework.model.NativeDialog;
import com.ximalaya.ting.android.firework.model.Plan;
import com.ximalaya.ting.android.xmtrace.model.Event;
import com.ximalaya.ting.httpclient.e;
import com.ximalaya.ting.httpclient.k;
import java.lang.ref.WeakReference;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.URLDecoder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class b {
    private int appId;
    private int bpi;
    private HandlerC0187b bqA;
    private HandlerC0187b bqB;
    private com.ximalaya.ting.android.firework.a.a bqC;
    private String bqD;
    private FireworkData bqE;
    private long bqF;
    private AtomicBoolean bqG;
    private boolean bqH;
    private boolean bqI;
    private int bqJ;
    private boolean bqK;
    private boolean bqL;
    private boolean bqM;
    private com.ximalaya.ting.android.firework.a.d bqN;
    private ArrayList<Map<String, String>> bqO;
    private com.ximalaya.ting.android.firework.a.b bqx;
    private com.ximalaya.ting.android.firework.a.c bqy;
    private ConcurrentHashMap<String, a> bqz;
    private Context context;
    private long lastUpdateTime;

    private static class c {
        public static b brd = new b(null);
    }

    /* synthetic */ b(AnonymousClass1 anonymousClass1) {
        this();
    }

    static /* synthetic */ int b(b bVar) {
        int i = bVar.bqJ;
        bVar.bqJ = i + 1;
        return i;
    }

    static /* synthetic */ int c(b bVar) {
        int i = bVar.bqJ;
        bVar.bqJ = i - 1;
        return i;
    }

    private b() {
        this.bqz = new ConcurrentHashMap<>();
        this.bpi = 1;
        this.bqG = new AtomicBoolean(false);
        this.bqH = false;
        this.bqI = false;
        this.bqK = false;
        this.bqL = false;
        this.bqM = false;
        this.bqN = new com.ximalaya.ting.android.firework.a.d() { // from class: com.ximalaya.ting.android.firework.b.2
            @Override // com.ximalaya.ting.android.firework.a.d
            public void z(Fragment fragment) {
                b.this.bqC.z(fragment);
            }

            @Override // com.ximalaya.ting.android.firework.a.d
            public void A(Fragment fragment) {
                b.this.bqC.A(fragment);
            }

            @Override // com.ximalaya.ting.android.firework.a.d
            public void Ig() {
                b.this.bqC.Ig();
            }

            @Override // com.ximalaya.ting.android.firework.a.d
            public void Ih() {
                b.this.bqC.Ih();
            }
        };
        this.bqO = new ArrayList<>();
    }

    public static b HU() {
        return c.brd;
    }

    public void setEnvironment(int i) {
        this.bpi = i;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$ArrayArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public void aZ(Object obj) {
        if (this.bqC == null || !this.bqG.get()) {
            return;
        }
        String strBd = d.bd(obj);
        if (this.bqC.isOpen() && !this.bqx.eJ(strBd)) {
            this.bqF = com.ximalaya.ting.android.d.a.currentTimeMillis();
            this.bqD = strBd;
            FireworkData fireworkData = this.bqE;
            if (fireworkData == null || fireworkData.locations == null || this.bqE.locations.size() <= 0 || this.bqE.plans == null || this.bqE.plans.size() <= 0 || TextUtils.isEmpty(strBd) || strBd == null) {
                return;
            }
            WeakReference weakReference = new WeakReference(obj);
            if (this.bqK) {
                HandlerC0187b handlerC0187b = this.bqA;
                handlerC0187b.sendMessageDelayed(handlerC0187b.obtainMessage(9, new Object[]{weakReference, strBd}), 1500L);
            } else {
                HandlerC0187b handlerC0187b2 = this.bqA;
                handlerC0187b2.sendMessage(handlerC0187b2.obtainMessage(9, new Object[]{weakReference, strBd}));
            }
        }
    }

    public String bK(Context context) {
        if (!this.bqG.get()) {
            return null;
        }
        String strBN = this.bqx.bN(context);
        return strBN == null ? this.bqD : strBN;
    }

    public Context getContext() {
        return this.context;
    }

    public void update() {
        com.ximalaya.ting.android.firework.a.b bVar;
        if (this.bqA == null || (bVar = this.bqx) == null || !bVar.isOpen()) {
            return;
        }
        if (this.bqE == null) {
            HandlerC0187b handlerC0187b = this.bqA;
            handlerC0187b.sendMessage(handlerC0187b.obtainMessage(1));
        } else {
            HandlerC0187b handlerC0187b2 = this.bqA;
            handlerC0187b2.sendMessage(handlerC0187b2.obtainMessage(5));
        }
    }

    /* JADX INFO: renamed from: com.ximalaya.ting.android.firework.b$1, reason: invalid class name */
    class AnonymousClass1 implements Application.ActivityLifecycleCallbacks {
        final /* synthetic */ b bqP;

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity, Bundle bundle) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStarted(Activity activity) {
            if (this.bqP.bqJ < 0) {
                this.bqP.bqJ = 0;
            }
            if (this.bqP.bqJ == 0) {
                this.bqP.bqK = true;
            } else {
                this.bqP.bqK = false;
            }
            b.b(this.bqP);
            this.bqP.bqM = true;
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(Activity activity) {
            b.c(this.bqP);
            if (this.bqP.bqJ <= 0) {
                this.bqP.Ie();
                this.bqP.bqM = false;
                this.bqP.bqL = true;
            }
        }
    }

    public void cE(boolean z) {
        if (z != this.bqI) {
            cG(z);
        }
        this.bqI = d.bM(this.context) && z;
    }

    public boolean HV() {
        cE(bL(this.context));
        return this.bqI;
    }

    public boolean a(NativeDialog nativeDialog) {
        com.ximalaya.ting.android.firework.a.b bVar = this.bqx;
        if (bVar == null || !bVar.Ii() || nativeDialog == null || !this.bqG.get() || this.bqE == null || TextUtils.isEmpty(nativeDialog.dialogId) || TextUtils.isEmpty(nativeDialog.nativeId) || this.bqE.natives == null) {
            return true;
        }
        NativeDialog nativeDialog2 = null;
        for (NativeDialog nativeDialog3 : this.bqE.natives) {
            if (nativeDialog.nativeId.equals(nativeDialog3.nativeId)) {
                nativeDialog2 = nativeDialog3;
                break;
            }
        }
        if (nativeDialog2 == null) {
            HandlerC0187b handlerC0187b = this.bqA;
            if (handlerC0187b != null) {
                handlerC0187b.sendMessage(handlerC0187b.obtainMessage(6, nativeDialog));
            }
            return true;
        }
        if (!nativeDialog2.isOn()) {
            return false;
        }
        if (!nativeDialog2.inFrequency) {
            return true;
        }
        nativeDialog.setInFrequency(true);
        return this.bqE.inTimeLimit(com.ximalaya.ting.android.d.a.currentTimeMillis());
    }

    public void cF(boolean z) {
        this.bqH = z;
    }

    private Firework c(List<Firework> list, int i) {
        for (Firework firework : list) {
            if (firework.getId() == i) {
                return firework;
            }
        }
        return null;
    }

    public void ba(Object obj) {
        if (this.bqC == null || !this.bqG.get()) {
            return;
        }
        String strBd = d.bd(obj);
        if (obj instanceof Activity) {
            this.bqC.o((Activity) obj);
        } else if (obj instanceof Fragment) {
            this.bqC.B((Fragment) obj);
        }
        a aVarRemove = this.bqz.remove(strBd);
        if (aVarRemove != null) {
            aVarRemove.brc.set(true);
        }
        HandlerC0187b handlerC0187b = this.bqA;
        handlerC0187b.sendMessage(handlerC0187b.obtainMessage(4));
    }

    public void onBackPressed() {
        if (this.bqC == null || !this.bqG.get()) {
            return;
        }
        this.bqC.onBackPressed();
        HandlerC0187b handlerC0187b = this.bqA;
        handlerC0187b.sendMessage(handlerC0187b.obtainMessage(4));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void HW() {
        if (Firework.isChanged() || Plan.isChanged() || Location.isChanged() || FireworkData.isChanged()) {
            Firework.setChanged(false);
            Plan.setChanged(false);
            Location.setChanged(false);
            FireworkData.setChanged(false);
            K("firework_data_content", new Gson().toJson(this.bqE));
        }
    }

    public void ap(long j) {
        FireworkData fireworkData = this.bqE;
        if (fireworkData != null) {
            fireworkData.setLastPopupTime(j);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public synchronized Location eE(String str) {
        for (Location location : this.bqE.locations) {
            if (str.equals(location.value)) {
                if (!location.inLimit(this.bqF) && !this.bqI) {
                    break;
                }
                return location;
            }
        }
        return null;
    }

    private void K(String str, String str2) {
        try {
            SharedPreferences.Editor editorEdit = this.context.getSharedPreferences("firework_cache.cache", 0).edit();
            editorEdit.putString(str, str2);
            editorEdit.apply();
        } catch (Exception unused) {
        }
    }

    private void cG(boolean z) {
        try {
            SharedPreferences.Editor editorEdit = this.context.getSharedPreferences("firework_cache.cache", 0).edit();
            editorEdit.putBoolean("is_debug", z);
            editorEdit.apply();
        } catch (Exception unused) {
        }
    }

    private boolean bL(Context context) {
        try {
            return context.getSharedPreferences("firework_cache.cache", 0).getBoolean("is_debug", false);
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    private void HX() {
        this.lastUpdateTime = com.ximalaya.ting.android.d.a.currentTimeMillis();
    }

    public long getLastUpdateTime() {
        return this.lastUpdateTime;
    }

    private String eF(String str) {
        try {
            return this.context.getSharedPreferences("firework_cache.cache", 0).getString(str, null);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean bb(Object obj) {
        if (obj instanceof Activity) {
            return !((Activity) obj).isFinishing();
        }
        if (!(obj instanceof Fragment)) {
            return false;
        }
        Fragment fragment = (Fragment) obj;
        return !fragment.isHidden() && fragment.isAdded() && fragment.getUserVisibleHint() && d.isParentFraVisible(fragment);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public synchronized void a(Object obj, a aVar) {
        if (bb(obj) && !aVar.brc.get()) {
            for (int i = aVar.bqX; i < aVar.bra.planIds.size(); i++) {
                for (Plan plan : this.bqE.plans) {
                    if (aVar.brc.get()) {
                        a("f_plan", null, null, null, null, null, false, "11", "find_plan_page_hidden", aVar.bra);
                        return;
                    }
                    if ((!plan.isTerminated() && aVar.bra.planIds.get(i) != null && plan.id == aVar.bra.planIds.get(i).intValue() && plan.startAt <= this.bqF && plan.endAt >= this.bqF && (plan.status == 3 || plan.status == 2)) || this.bqI) {
                        aVar.bqX = i;
                        aVar.bqZ = plan;
                        a("f_plan", plan.id + "", plan.name, null, null, plan.type + "", false, null, "find", aVar.bra);
                        if (plan.isAdPopup()) {
                            a("f_plan", plan.id + "", plan.name, null, null, plan.type + "", false, null, "find_ad", aVar.bra);
                            a(obj, aVar, plan);
                            return;
                        }
                        Firework fireworkA = a(aVar, plan);
                        if (fireworkA != null) {
                            a("f_firework", plan.id + "", plan.name, fireworkA.getId() + "", null, plan.type + "", false, null, "find_firework", aVar.bra);
                            if (!TextUtils.isEmpty(fireworkA.httpCheckCallback)) {
                                if (isValidUrl(fireworkA.httpCheckCallback)) {
                                    a(obj, aVar, plan, fireworkA, fireworkA.httpCheckCallback);
                                    return;
                                }
                            } else {
                                aVar.brb = fireworkA;
                                c(obj, aVar);
                                return;
                            }
                        }
                    }
                }
            }
            a("f_firework", null, null, null, null, null, false, null, "not find plan", aVar.bra);
            return;
        }
        a("f_plan", null, null, null, null, null, false, "11", "find_plan_page_hidden", aVar.bra);
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    private synchronized Firework a(a aVar, Plan plan) {
        for (int i = aVar.bqY; i < plan.getFireworks().size(); i++) {
            Firework firework = plan.getFireworks().get(i);
            if (!firework.isHasShow()) {
                if (this.bqI) {
                    return firework;
                }
                if (firework.prevFireworkId == 0) {
                    if (this.bqF <= firework.startAt + firework.expireMilliseconds && this.bqF >= firework.startAt && this.bqF <= firework.startAt + firework.expireMilliseconds) {
                        aVar.bqY = i;
                        return firework;
                    }
                } else if (firework.startAt == 0) {
                    Firework fireworkC = c(plan.getFireworks(), firework.prevFireworkId);
                    if (fireworkC != null) {
                        if (fireworkC.getRealEndTime() <= 0) {
                            fireworkC.setRealEndTime(fireworkC.startAt + fireworkC.expireMilliseconds);
                            fireworkC.setStatus(1);
                        }
                        long realEndTime = fireworkC.getRealEndTime() + firework.preDelayMilliseconds + firework.expireMilliseconds;
                        if (realEndTime >= this.bqF) {
                            aVar.bqY = i;
                            return firework;
                        }
                        firework.setRealEndTime(realEndTime);
                        firework.setStatus(1);
                    }
                } else if (this.bqF >= firework.startAt && this.bqF <= firework.startAt + firework.expireMilliseconds) {
                    aVar.bqY = i;
                    return firework;
                }
            }
        }
        return null;
    }

    private void a(final Object obj, final a aVar, Plan plan, final Firework firework, String str) {
        String str2;
        String str3;
        Firework fireworkC = c(plan.getFireworks(), firework.prevFireworkId);
        HashMap map = new HashMap();
        map.put("planId", plan.id + "");
        map.put("fireworkId", firework.getId() + "");
        if (fireworkC == null) {
            str2 = com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT;
        } else {
            str2 = fireworkC.getId() + "";
        }
        map.put("prevFireworkId", str2);
        if (fireworkC == null) {
            str3 = "-1";
        } else {
            str3 = fireworkC.getStatus() + "";
        }
        map.put("prevFireworkStatus", str3);
        map.put("ts", com.ximalaya.ting.android.d.a.currentTimeMillis() + "");
        long jIk = this.bqy.Ik();
        if (jIk != 0) {
            map.put(Oauth2AccessToken.KEY_UID, jIk + "");
        }
        HZ();
        com.ximalaya.ting.httpclient.d.atu().mU(str).S(this.bqy.Il()).T(map).a(k.atA()).b(new com.ximalaya.ting.httpclient.c() { // from class: com.ximalaya.ting.android.firework.b.3
            @Override // com.ximalaya.ting.httpclient.c
            protected void d(int i, Object obj2) {
                if (!(obj2 instanceof String)) {
                    b.this.d(obj, aVar);
                } else {
                    b.this.a((String) obj2, obj, aVar, firework);
                }
            }

            @Override // com.ximalaya.ting.httpclient.c
            protected void e(int i, Object obj2) {
                b.this.d(obj, aVar);
            }

            @Override // com.ximalaya.ting.httpclient.c
            protected void i(Exception exc) {
                b.this.d(obj, aVar);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(Object obj, a aVar) {
        aVar.bqX++;
        if (aVar.bqX >= aVar.bra.planIds.size()) {
            return;
        }
        a(obj, aVar);
    }

    private void a(final Object obj, final a aVar, final Plan plan) {
        HashMap map = new HashMap(3);
        map.put("planId", plan.id + "");
        map.put("isFreeTraffic", this.bqy.In() + "");
        map.put(com.ximalaya.ting.android.hybridview.e.a.a.cIc, this.appId + "");
        map.put("locationId", aVar.bra.locationId + "");
        HZ();
        com.ximalaya.ting.httpclient.d.atu().mU(Id()).S(this.bqy.Il()).T(map).a(k.atA()).a(new com.ximalaya.ting.httpclient.c() { // from class: com.ximalaya.ting.android.firework.b.4
            @Override // com.ximalaya.ting.httpclient.c
            protected void d(int i, Object obj2) {
                AdModel adModel;
                if (!(obj2 instanceof String)) {
                    b.this.a("ad_callback", plan.id + "", plan.name, null, null, plan.type + "", false, "2", "网络返回数据错误", aVar.bra);
                    b.this.b(obj, aVar);
                    return;
                }
                try {
                    JSONObject jSONObject = new JSONObject((String) obj2);
                    if (jSONObject.optInt("ret") != 0) {
                        b.this.b(obj, aVar);
                        b.this.a("ad_callback", plan.id + "", plan.name, null, null, plan.type + "", false, "2", "ret != 0", aVar.bra);
                        return;
                    }
                    String strOptString = jSONObject.optString("data");
                    if (TextUtils.isEmpty(strOptString)) {
                        b.this.b(obj, aVar);
                        b.this.a("ad_callback", plan.id + "", plan.name, null, null, plan.type + "", false, "2", "net data is null", aVar.bra);
                        return;
                    }
                    List list = (List) new Gson().fromJson(strOptString, new com.google.gson.c.a<List<AdModel>>() { // from class: com.ximalaya.ting.android.firework.b.4.1
                    }.getType());
                    if (list != null && list.size() != 0) {
                        int size = 0;
                        if (list.size() == 1) {
                            adModel = (AdModel) list.get(0);
                        } else {
                            int iNextInt = new Random(com.ximalaya.ting.android.d.a.currentTimeMillis()).nextInt(list.size());
                            if (iNextInt > 0) {
                                size = iNextInt >= list.size() ? list.size() - 1 : iNextInt;
                            }
                            adModel = (AdModel) list.get(size);
                        }
                        b.this.a("ad_callback", plan.id + "", plan.name, null, adModel.getId() + "", plan.type + "", false, null, "succ", aVar.bra);
                        b.this.a(obj, aVar, adModel);
                        return;
                    }
                    b.this.b(obj, aVar);
                    b.this.a("ad_callback", plan.id + "", plan.name, null, null, plan.type + "", false, "2", "ads list is null", aVar.bra);
                } catch (Exception e) {
                    b.this.a("ad_callback", plan.id + "", plan.name, null, null, plan.type + "", false, "2", e.getClass().getSimpleName(), aVar.bra);
                    b.this.b(obj, aVar);
                }
            }

            @Override // com.ximalaya.ting.httpclient.c
            protected void e(int i, Object obj2) {
                b.this.a("ad_callback", plan.id + "", plan.name, null, null, plan.type + "", false, Event.VALUE_TYPE_SOURCE_MODULE, "net fail " + i, aVar.bra);
                b.this.b(obj, aVar);
            }

            @Override // com.ximalaya.ting.httpclient.c
            protected void i(Exception exc) {
                b.this.a("ad_callback", plan.id + "", plan.name, null, null, plan.type + "", false, Event.VALUE_TYPE_SOURCE_MODULE, "net error " + exc.getClass().getSimpleName(), aVar.bra);
                b.this.b(obj, aVar);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(Object obj, a aVar, AdModel adModel) {
        try {
            String strDecode = URLDecoder.decode(adModel.realLink);
            Uri uri = Uri.parse(strDecode);
            String queryParameter = uri.getQueryParameter(TbsVideoCacheTask.KEY_VIDEO_CACHE_PARAM_URL);
            if (queryParameter != null) {
                adModel.setCommonPath(a(uri, queryParameter));
            } else if (strDecode.startsWith("http")) {
                adModel.setCommonPath(a(uri, strDecode));
            } else {
                adModel.setCommonPath(strDecode);
            }
            AdShowInfo adShowInfoL = com.ximalaya.ting.android.firework.b.a.bO(this.context).L(adModel.getCommonPath(), adModel.resMd5);
            if (adShowInfoL == null) {
                aVar.brb = adModel;
                c(obj, aVar);
                return;
            }
            if (FireworkData.inResAndDestPageLimit(this.bqF, adShowInfoL)) {
                aVar.brb = adModel;
                c(obj, aVar);
                return;
            }
            if (adModel.resMd5 != null && adModel.resMd5.equals(adShowInfoL.resMd5)) {
                a("check_url", aVar.bqZ.id + "", aVar.bqZ.name, null, adModel.getId() + "", aVar.bqZ.type + "", false, "4", "resRepetition:(" + adShowInfoL.resMd5 + " : " + adModel.resMd5 + ")", aVar.bra);
            } else {
                a("check_url", aVar.bqZ.id + "", aVar.bqZ.name, null, adModel.getId() + "", aVar.bqZ.type + "", false, "5", "sameDestPage:(" + adShowInfoL.destUrl + " : " + adModel.realLink + ")", aVar.bra);
            }
            b(obj, aVar);
        } catch (Exception unused) {
            a("check_url", aVar.bqZ.id + "", aVar.bqZ.name, null, adModel.getId() + "", aVar.bqZ.type + "", false, "6", "jump url or res md5 error:" + adModel.realLink, aVar.bra);
            b(obj, aVar);
        }
    }

    private String a(Uri uri, String str) {
        Uri uri2 = Uri.parse(str);
        List<String> pathSegments = uri2.getPathSegments();
        if (pathSegments != null) {
            for (String str2 : pathSegments) {
                if (!TextUtils.isEmpty(str2)) {
                    if (str2.startsWith("ts-")) {
                        str = str.replace(str2, "*");
                        break;
                    }
                    if (str2.length() == String.valueOf(this.bqF).length() && Character.isDigit(str2.charAt(0)) && Character.isDigit(str2.charAt(str2.length() - 1)) && eG(str2)) {
                        str = str.replace(str2, "*");
                        break;
                    }
                }
            }
        }
        Set<String> queryParameterNames = uri2.getQueryParameterNames();
        if (queryParameterNames == null) {
            return str;
        }
        for (String str3 : queryParameterNames) {
            if ("ts".equals(str3)) {
                return str.replace(str3 + "=" + uri.getQueryParameter(str3), "*");
            }
        }
        return str;
    }

    private boolean eG(String str) {
        try {
            long jLongValue = Long.valueOf(str).longValue();
            return jLongValue <= this.bqF + 2592000000L && jLongValue >= this.bqF - 2592000000L;
        } catch (Exception unused) {
            return false;
        }
    }

    private boolean isValidUrl(String str) {
        if (str == null) {
            return false;
        }
        try {
            new URL(str);
            return str.startsWith("http") || str.startsWith("https");
        } catch (MalformedURLException e) {
            e.printStackTrace();
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str, Object obj, a aVar, Firework firework) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (jSONObject.optInt("ret", -1) != 0) {
                d(obj, aVar);
                return;
            }
            if (jSONObject.optBoolean("terminatePlan", false)) {
                aVar.bqZ.setTerminated(true);
                aVar.bqY = 0;
                aVar.bqX++;
                if (aVar.bqX >= aVar.bra.planIds.size()) {
                    return;
                }
                a(obj, aVar);
                a("callback", aVar.bqZ.id + "", aVar.bqZ.name, firework.getId() + "", null, aVar.bqZ.type + "", false, "7", "terminate", aVar.bra);
                return;
            }
            if (!jSONObject.optBoolean("showFirework", false)) {
                a("callback", aVar.bqZ.id + "", aVar.bqZ.name, firework.getId() + "", null, aVar.bqZ.type + "", false, "8", "not show", aVar.bra);
                aVar.bqY = aVar.bqY + 1;
                if (aVar.bqY >= aVar.bqZ.getFireworks().size()) {
                    aVar.bqY = 0;
                    aVar.bqX++;
                    firework.setStatus(1);
                    if (aVar.bqX >= aVar.bra.planIds.size()) {
                        return;
                    }
                    a(obj, aVar);
                    return;
                }
                a(obj, aVar);
                return;
            }
            a("callback", aVar.bqZ.id + "", aVar.bqZ.name, firework.getId() + "", null, aVar.bqZ.type + "", false, null, "succ", aVar.bra);
            aVar.brb = firework;
            c(obj, aVar);
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void HY() {
        String strEF = eF("firework_data_content");
        if (!TextUtils.isEmpty(strEF)) {
            try {
                this.bqE = (FireworkData) new Gson().fromJson(strEF, FireworkData.class);
                if (this.bqE != null) {
                    this.bqE.initDayShowCount();
                    if (this.bqE.locations != null) {
                        Location.initDayShowCount(this.bqE.locations);
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        Ia();
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$ArrayArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    private void c(Object obj, a aVar) {
        if (aVar.brc.get()) {
            HU().a("real_show", aVar.bqZ.id + "", aVar.bqZ.name, aVar.brb.getId() + "", aVar.brb.getId() + "", aVar.bqZ.type + "", false, "11", "page hidden", aVar.bra);
            return;
        }
        HandlerC0187b handlerC0187b = this.bqB;
        handlerC0187b.sendMessage(handlerC0187b.obtainMessage(2, new Object[]{obj, aVar}));
        HandlerC0187b handlerC0187b2 = this.bqA;
        handlerC0187b2.sendMessage(handlerC0187b2.obtainMessage(4));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d(Object obj, a aVar) {
        a("callback", aVar.bqZ.id + "", aVar.bqZ.name, aVar.brb.getId() + "", null, aVar.bqZ.type + "", false, "9", "net fail", aVar.bra);
        aVar.bqY = 0;
        aVar.bqX = aVar.bqX + 1;
        if (aVar.bqX >= aVar.bra.planIds.size()) {
            return;
        }
        a(obj, aVar);
    }

    private void HZ() {
        com.ximalaya.ting.android.firework.a.c cVar = this.bqy;
        if (cVar == null || cVar.Im() == null) {
            com.ximalaya.ting.httpclient.d.atu().a(e.fQ(this.context));
        } else {
            com.ximalaya.ting.httpclient.d.atu().a(new e.a(this.context).b(this.bqy.Im()).atw());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Ia() {
        com.ximalaya.ting.android.firework.a.b bVar;
        String strIj;
        if (this.bqy == null || (bVar = this.bqx) == null || !bVar.isOpen() || (strIj = this.bqy.Ij()) == null) {
            return;
        }
        HZ();
        com.ximalaya.ting.httpclient.d.atu().mU(getUrl()).mV(strIj).S(this.bqy.Il()).a(k.atA()).b(new com.ximalaya.ting.httpclient.c() { // from class: com.ximalaya.ting.android.firework.b.5
            @Override // com.ximalaya.ting.httpclient.c
            protected void e(int i, Object obj) {
            }

            @Override // com.ximalaya.ting.httpclient.c
            protected void i(Exception exc) {
            }

            @Override // com.ximalaya.ting.httpclient.c
            protected void d(int i, Object obj) {
                if (this.headers != null && b.this.bqy != null) {
                    b.this.bqy.t(this.headers);
                }
                if (obj instanceof String) {
                    try {
                        b.this.eH((String) obj);
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public void eH(String str) throws Exception {
        boolean z;
        FireworkData data = FireworkData.parseData(str, this.bqy);
        if (data == null) {
            return;
        }
        synchronized (HU()) {
            if (this.bqE == null) {
                this.bqE = new FireworkData();
            }
            this.bqE.limitCount = data.limitCount;
            this.bqE.intervalMilliseconds = data.intervalMilliseconds;
            HX();
            if (data.plans != null && !data.plans.isEmpty() && data.locations != null && !data.locations.isEmpty()) {
                if (this.bqE.plans == null || this.bqE.plans.size() <= 0) {
                    this.bqE.plans = data.plans;
                    this.bqE.locations = data.locations;
                    this.bqE.natives = data.natives;
                    a(data);
                } else {
                    this.bqE.natives = data.natives;
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    Iterator<Plan> it = this.bqE.plans.iterator();
                    while (true) {
                        boolean z2 = true;
                        if (!it.hasNext()) {
                            break;
                        }
                        Plan next = it.next();
                        Iterator<Plan> it2 = data.plans.iterator();
                        while (true) {
                            if (!it2.hasNext()) {
                                z2 = false;
                                break;
                            }
                            Plan next2 = it2.next();
                            if (next.id == next2.id) {
                                arrayList2.add(next2);
                                if (next2.status != 8 && next.updateAt != next2.updateAt) {
                                    next.update(next2);
                                    break;
                                } else {
                                    if (next2.status != 8) {
                                        break;
                                    }
                                    next.status = next2.status;
                                    break;
                                }
                            }
                        }
                        if (!z2) {
                            arrayList.add(next);
                        }
                    }
                    if (!arrayList.isEmpty()) {
                        this.bqE.plans.removeAll(arrayList);
                        Iterator it3 = arrayList.iterator();
                        while (it3.hasNext()) {
                            Iterator<Firework> it4 = ((Plan) it3.next()).getFireworks().iterator();
                            while (it4.hasNext()) {
                                this.bqx.b(it4.next());
                            }
                        }
                    }
                    if (!arrayList2.isEmpty()) {
                        data.plans.removeAll(arrayList2);
                    }
                    if (data.plans.size() > 0) {
                        this.bqE.plans.addAll(data.plans);
                    }
                    a(data);
                    if (this.bqE.locations == null) {
                        this.bqE.locations = data.locations;
                    } else {
                        ArrayList arrayList3 = new ArrayList();
                        ArrayList arrayList4 = new ArrayList();
                        for (Location location : this.bqE.locations) {
                            Iterator<Location> it5 = data.locations.iterator();
                            while (true) {
                                if (!it5.hasNext()) {
                                    z = false;
                                    break;
                                }
                                Location next3 = it5.next();
                                if (location.value.equals(next3.value)) {
                                    location.update(next3);
                                    arrayList3.add(next3);
                                    z = true;
                                    break;
                                }
                            }
                            if (!z) {
                                arrayList4.add(location);
                            }
                        }
                        if (arrayList3.size() > 0) {
                            data.locations.removeAll(arrayList3);
                        }
                        if (arrayList4.size() > 0) {
                            this.bqE.locations.removeAll(arrayList4);
                        }
                        if (data.locations.size() > 0) {
                            this.bqE.locations.addAll(data.locations);
                        }
                    }
                }
                K("firework_data_content", new Gson().toJson(this.bqE));
                return;
            }
            this.bqE.plans = data.plans;
            this.bqE.locations = data.locations;
            this.bqE.natives = data.natives;
            K("firework_data_content", new Gson().toJson(this.bqE));
        }
    }

    private void a(FireworkData fireworkData) {
        if (this.bqx == null || fireworkData == null || fireworkData.plans.isEmpty()) {
            return;
        }
        for (Plan plan : fireworkData.plans) {
            HashMap map = new HashMap();
            map.put(Oauth2AccessToken.KEY_UID, this.bqy.Ik() + "");
            map.put("deviceId", this.bqy.getDeviceId());
            map.put("planId", plan.id + "");
            map.put("planName", plan.name);
            map.put("receiveAt", com.ximalaya.ting.android.d.a.currentTimeMillis() + "");
            this.bqx.b("firework", "receive", map);
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public void Ib() {
        synchronized (HU()) {
            if (this.bqE != null && this.bqE.plans != null) {
                for (Plan plan : this.bqE.plans) {
                    if (plan.getFireworks() != null) {
                        Iterator<Firework> it = plan.getFireworks().iterator();
                        while (it.hasNext()) {
                            this.bqx.a(it.next());
                        }
                    }
                }
            }
        }
    }

    public void s(Map<String, String> map) {
        com.ximalaya.ting.android.firework.a.b bVar;
        if (map == null || this.bqy == null || (bVar = this.bqx) == null || !bVar.Ii()) {
            return;
        }
        map.put(Oauth2AccessToken.KEY_UID, this.bqy.Ik() + "");
        map.put("deviceId", this.bqy.getDeviceId());
        this.bqx.b("firework", "native", map);
    }

    private String getUrl() {
        if (this.bpi == 4) {
            return "http://mobile.test.ximalaya.com/firework-portal/v3/sync?appId=" + this.appId;
        }
        return "http://mobile.ximalaya.com/firework-portal/v3/sync?appId=" + this.appId;
    }

    private String Ic() {
        if (this.bpi == 4) {
            return "http://mobile.test.ximalaya.com/firework-portal/v2/registry?appId=" + this.appId;
        }
        return "http://mobile.ximalaya.com/firework-portal/v2/registry?appId=" + this.appId;
    }

    private String Id() {
        if (this.bpi == 4) {
            return "http://mobile.test.ximalaya.com/firework-callback/ad/popup/" + com.ximalaya.ting.android.d.a.currentTimeMillis();
        }
        return "http://mobile.ximalaya.com/firework-callback/ad/popup/" + com.ximalaya.ting.android.d.a.currentTimeMillis();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(final NativeDialog nativeDialog) {
        HashMap map = new HashMap();
        map.put("nativeName", nativeDialog.dialogId);
        map.put("nativeId", nativeDialog.nativeId);
        if (!TextUtils.isEmpty(nativeDialog.title)) {
            map.put(Message.TITLE, nativeDialog.title);
        }
        if (!TextUtils.isEmpty(nativeDialog.dialogClass)) {
            map.put("dialogClass", nativeDialog.dialogClass);
        }
        map.put(com.umeng.commonsdk.proguard.e.w, "android");
        map.put(com.ximalaya.ting.android.hybridview.e.a.cHK, this.bqy.getAppVersion());
        map.put(com.ximalaya.ting.android.hybridview.e.a.a.cIe, this.bqy.u(map));
        String json = new Gson().toJson(map);
        HZ();
        com.ximalaya.ting.httpclient.d.atu().mU(Ic()).S(this.bqy.Il()).mV(json).a(k.atA()).b(new com.ximalaya.ting.httpclient.c() { // from class: com.ximalaya.ting.android.firework.b.6
            @Override // com.ximalaya.ting.httpclient.c
            protected void e(int i, Object obj) {
            }

            @Override // com.ximalaya.ting.httpclient.c
            protected void i(Exception exc) {
            }

            @Override // com.ximalaya.ting.httpclient.c
            protected void d(int i, Object obj) {
                if (obj instanceof String) {
                    try {
                        if (new JSONObject((String) obj).optInt("ret", -1) == 0) {
                            b.this.c(new NativeDialog(nativeDialog.nativeId));
                        }
                    } catch (JSONException e) {
                        e.printStackTrace();
                    }
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c(NativeDialog nativeDialog) {
        FireworkData fireworkData = this.bqE;
        if (fireworkData == null || fireworkData.natives == null || this.bqE.natives.contains(nativeDialog)) {
            return;
        }
        synchronized (HU()) {
            this.bqE.natives.add(nativeDialog);
        }
    }

    /* JADX INFO: renamed from: com.ximalaya.ting.android.firework.b$b, reason: collision with other inner class name */
    private class HandlerC0187b extends Handler {
        final /* synthetic */ b bqP;

        @Override // android.os.Handler
        public void handleMessage(android.os.Message message) {
            WeakReference weakReference;
            Object obj;
            int i = message.what;
            if (i != 16) {
                switch (i) {
                    case 1:
                        b.HU().HY();
                        b.HU().HV();
                        return;
                    case 2:
                        if (message.obj instanceof Object[]) {
                            Object[] objArr = (Object[]) message.obj;
                            if (objArr.length != 2) {
                                return;
                            }
                            Object obj2 = objArr[0];
                            a aVar = (a) objArr[1];
                            if (obj2 instanceof Activity) {
                                Activity activity = (Activity) obj2;
                                if (activity.isFinishing()) {
                                    return;
                                }
                                b.HU().bqC.a(activity, aVar);
                                return;
                            }
                            if (obj2 instanceof Fragment) {
                                Fragment fragment = (Fragment) obj2;
                                if (d.isParentFraVisible(fragment)) {
                                    b.HU().bqC.a(fragment, aVar);
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        return;
                    case 3:
                        return;
                    case 4:
                        b.HU().HW();
                        return;
                    case 5:
                        b.HU().Ia();
                        return;
                    case 6:
                        if (message.obj instanceof NativeDialog) {
                            b.HU().b((NativeDialog) message.obj);
                            return;
                        }
                        return;
                    default:
                        switch (i) {
                            case 8:
                                if (message.obj instanceof AdModel) {
                                    AdModel adModel = (AdModel) message.obj;
                                    AdShowInfo adShowInfo = new AdShowInfo();
                                    adShowInfo.adId = adModel.getId();
                                    adShowInfo.showTime = adModel.getRealStartTime();
                                    adShowInfo.resMd5 = adModel.resMd5;
                                    adShowInfo.destUrl = adModel.getCommonPath();
                                    com.ximalaya.ting.android.firework.b.a.bO(b.HU().getContext()).a(adShowInfo);
                                    com.ximalaya.ting.android.firework.b.a.bO(b.HU().getContext()).aq(adModel.getRealStartTime() - FireworkData.getResAndDestPageIntervals());
                                    return;
                                }
                                return;
                            case 9:
                                if (message.obj instanceof Object[]) {
                                    Object[] objArr2 = (Object[]) message.obj;
                                    if (objArr2.length == 2 && (weakReference = (WeakReference) objArr2[0]) != null && (obj = weakReference.get()) != null && this.bqP.bb(obj)) {
                                        String str = (String) objArr2[1];
                                        Location locationEE = this.bqP.eE(str);
                                        if (locationEE == null || locationEE.planIds == null || locationEE.planIds.size() <= 0) {
                                            return;
                                        }
                                        this.bqP.a("f_location", null, null, null, null, null, false, null, "find", locationEE);
                                        if (!this.bqP.bqE.inLimit(com.ximalaya.ting.android.d.a.currentTimeMillis()) && !this.bqP.bqI) {
                                            this.bqP.a("in_t_lmt", null, null, null, null, null, false, "1", "limit", locationEE);
                                            return;
                                        }
                                        a aVar2 = new a(locationEE, str);
                                        this.bqP.bqz.put(aVar2.pageName, aVar2);
                                        this.bqP.a(obj, aVar2);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            default:
                                return;
                        }
                }
            }
            if (this.bqP.bqO.size() > 0) {
                synchronized (b.HU()) {
                    Iterator it = this.bqP.bqO.iterator();
                    while (it.hasNext()) {
                        this.bqP.bqx.b("firework", "close_type", (Map) it.next());
                    }
                    this.bqP.If();
                }
            }
        }
    }

    public void a(String str, String str2, String str3, String str4, String str5, String str6, boolean z, String str7, String str8, Location location) {
        if (this.bqx == null) {
            return;
        }
        HashMap map = new HashMap();
        map.put("step", str);
        map.put("planId", str2);
        map.put("planName", str3);
        map.put("fireworkId", str4);
        map.put(com.ximalaya.ting.android.host.xdcs.a.b.adId, str5);
        map.put("type", str6);
        map.put("result", String.valueOf(z));
        map.put("reason", str7);
        map.put("detail", a(location));
        map.put("des", str8);
        map.put(com.ximalaya.ting.android.hybridview.e.a.a.cIf, this.bqF + "");
        if (location != null) {
            map.put("locationId", location.getLocationId() + "");
        }
        this.bqx.b("firework", "fTrace", map);
    }

    private String a(Location location) {
        HashMap map = new HashMap();
        if (this.bqE == null) {
            map.put("data", "null");
            return new Gson().toJson(map);
        }
        map.put("totalLimit", this.bqE.limitCount + "");
        map.put("lastShowTime", this.bqE.getLastPopupTime() + "");
        map.put("showCount", this.bqE.getShowCount() + "");
        map.put("tInterval", this.bqE.getIntervalMilliseconds() + "");
        if (location != null) {
            map.put("pLimit", location.limitCount + "");
            map.put("pShowCount", location.getShowCount() + "");
            map.put("pInterval", location.getIntervalMilliSeconds() + "");
        }
        return new Gson().toJson(map);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void Ie() {
        if (this.bqO.size() > 0) {
            this.bqO.get(this.bqO.size() - 1).put("closeType", "4");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void If() {
        if (this.bqO.size() > 0) {
            synchronized (this) {
                this.bqO.clear();
            }
        }
    }

    public static class a {
        public Location bra;
        public FireworkShowInfo brb;
        public String pageName;
        public int bqX = 0;
        public int bqY = 0;
        public Plan bqZ = null;
        public AtomicBoolean brc = new AtomicBoolean(false);

        public a(Location location, String str) {
            this.pageName = str;
            this.bra = location;
        }
    }
}
