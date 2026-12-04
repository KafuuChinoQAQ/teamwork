package com.ximalaya.ting.android.host.service;

import android.app.Activity;
import android.app.Notification;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentFilter;
import android.text.TextUtils;
import com.coloros.mcssdk.PushManager;
import com.sina.weibo.sdk.auth.Oauth2AccessToken;
import com.ximalaya.ting.android.downloadservice.base.BaseDownloadTask;
import com.ximalaya.ting.android.downloadservice.base.IDownloadCallback;
import com.ximalaya.ting.android.framework.BaseApplication;
import com.ximalaya.ting.android.framework.c.c;
import com.ximalaya.ting.android.framework.c.h;
import com.ximalaya.ting.android.framework.c.o;
import com.ximalaya.ting.android.framework.g.g;
import com.ximalaya.ting.android.host.MainApplication;
import com.ximalaya.ting.android.host.activity.MainActivity;
import com.ximalaya.ting.android.host.activity.WelComeActivity;
import com.ximalaya.ting.android.host.fragment.NoNetworkHintFragment;
import com.ximalaya.ting.android.host.fragment.web.nativeweb.NativeHybridFragment;
import com.ximalaya.ting.android.host.manager.bundleframework.route.a.i;
import com.ximalaya.ting.android.host.manager.e;
import com.ximalaya.ting.android.host.manager.login.model.LoginInfoModelNew;
import com.ximalaya.ting.android.host.manager.request.CommonRequestM;
import com.ximalaya.ting.android.host.model.ad.AnchorAlbumAd;
import com.ximalaya.ting.android.host.model.track.TrackM;
import com.ximalaya.ting.android.host.util.a.l;
import com.ximalaya.ting.android.host.util.j;
import com.ximalaya.ting.android.host.util.p;
import com.ximalaya.ting.android.host.util.v;
import com.ximalaya.ting.android.opensdk.model.PlayableModel;
import com.ximalaya.ting.android.opensdk.model.advertis.Advertis;
import com.ximalaya.ting.android.opensdk.model.advertis.AdvertisList;
import com.ximalaya.ting.android.opensdk.model.album.SubordinatedAlbum;
import com.ximalaya.ting.android.opensdk.model.track.Track;
import com.ximalaya.ting.android.opensdk.player.a.b;
import com.ximalaya.ting.android.opensdk.player.service.XmPlayerException;
import com.ximalaya.ting.android.opensdk.util.m;
import com.ximalaya.ting.android.player.n;
import com.ximalaya.ting.android.player.u;
import com.ximalaya.ting.android.player.x;
import com.ximalaya.ting.android.xmutil.d;
import com.ximalaya.ting.android.xmutil.f;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class a extends com.ximalaya.ting.android.framework.e.a implements com.ximalaya.ting.android.opensdk.player.a.b, b, com.ximalaya.ting.android.opensdk.player.service.a {
    public static int clo = 0;
    public static int clp = 0;
    public static int clq = 0;
    public static boolean clr = false;
    public static com.ximalaya.ting.android.framework.view.dialog.a cls;
    public static long clt;
    private BroadcastReceiver clA;
    private boolean clB;
    IDownloadCallback clC;
    private String clu;
    private final Map<Long, AnchorAlbumAd> clv;
    private boolean clw;
    private boolean clx;
    private Map<String, String> cly;
    private com.ximalaya.ting.android.host.model.a clz;

    @Override // com.ximalaya.ting.android.opensdk.player.service.a
    public void LU() {
    }

    @Override // com.ximalaya.ting.android.opensdk.player.service.a
    public void LV() {
    }

    @Override // com.ximalaya.ting.android.opensdk.player.service.a
    public void LW() {
    }

    @Override // com.ximalaya.ting.android.opensdk.player.a.b
    public void Ne() {
    }

    @Override // com.ximalaya.ting.android.opensdk.player.a.b
    public void Nf() {
    }

    @Override // com.ximalaya.ting.android.opensdk.player.a.b
    public void Ng() {
    }

    @Override // com.ximalaya.ting.android.opensdk.player.a.b
    public void Nh() {
    }

    @Override // com.ximalaya.ting.android.opensdk.player.service.a
    public void a(double d, boolean z) {
    }

    @Override // com.ximalaya.ting.android.opensdk.player.a.b
    public void a(Advertis advertis, int i) {
    }

    @Override // com.ximalaya.ting.android.opensdk.player.a.b
    public void a(AdvertisList advertisList) {
    }

    @Override // com.ximalaya.ting.android.opensdk.player.a.b
    public void bM(int i, int i2) {
    }

    @Override // com.ximalaya.ting.android.opensdk.player.service.a
    public void f(String str, int i, String str2) {
    }

    @Override // com.ximalaya.ting.android.opensdk.player.service.a
    public void jM(int i) {
    }

    @Override // com.ximalaya.ting.android.framework.e.a, com.ximalaya.ting.android.opensdk.player.service.c
    public void jp(int i) {
    }

    @Override // com.ximalaya.ting.android.opensdk.player.service.a
    public void k(double d) {
    }

    private a() {
        this.clu = "版权方要求，该资源在该地区无法播放";
        this.clv = new HashMap();
        this.clw = true;
        this.clx = false;
        this.clB = false;
        this.clC = new IDownloadCallback() { // from class: com.ximalaya.ting.android.host.service.a.5
            @Override // com.ximalaya.ting.android.downloadservice.base.IDownloadCallback
            public void onCancel(Track track) {
            }

            @Override // com.ximalaya.ting.android.downloadservice.base.IDownloadCallback
            public void onDelete() {
            }

            @Override // com.ximalaya.ting.android.downloadservice.base.IDownloadCallback
            public void onDownloadProgress(Track track) {
            }

            @Override // com.ximalaya.ting.android.downloadservice.base.IDownloadCallback
            public void onError(Track track) {
            }

            @Override // com.ximalaya.ting.android.downloadservice.base.IDownloadCallback
            public void onStartNewTask(Track track) {
            }

            @Override // com.ximalaya.ting.android.downloadservice.base.IDownloadCallback
            public void onUpdateTrack(Track track) {
            }

            @Override // com.ximalaya.ting.android.downloadservice.base.IDownloadCallback
            public void onComplete(Track track) {
                h.bZ(a.this.mContext).a(track.getCoverUrlSmall(), (h.a) null);
                h.bZ(a.this.mContext).a(track.getCoverUrlLarge(), (h.a) null);
                if (track.getAlbum() != null) {
                    h.bZ(a.this.mContext).a(track.getAlbum().getCoverUrlSmall(), (h.a) null);
                }
            }
        };
    }

    @Override // com.ximalaya.ting.android.opensdk.player.service.a
    public void LT() {
        com.ximalaya.ting.android.opensdk.player.a aVarES;
        if (this.mContext == null || (aVarES = com.ximalaya.ting.android.opensdk.player.a.eS(this.mContext)) == null) {
            return;
        }
        aVarES.ala();
    }

    /* JADX INFO: renamed from: com.ximalaya.ting.android.host.service.a$a, reason: collision with other inner class name */
    private static class C0255a {
        private static final a clJ = new a();
    }

    public static synchronized a YY() {
        return C0255a.clJ;
    }

    @Override // com.ximalaya.ting.android.framework.e.a
    public void a(Context context, com.ximalaya.ting.android.opensdk.player.a aVar) {
        super.a(context, aVar);
        aVar.a((b) this);
        aVar.a((com.ximalaya.ting.android.opensdk.player.a.b) this);
        aVar.a((com.ximalaya.ting.android.opensdk.player.service.a) this);
        p.getDownloadService().registerDownloadCallback(this.clC);
        try {
            i.f(new i.a() { // from class: com.ximalaya.ting.android.host.service.a.1
                @Override // com.ximalaya.ting.android.host.manager.bundleframework.route.a.i.a
                public void a(com.ximalaya.ting.android.host.manager.bundleframework.model.a aVar2) {
                    if (com.ximalaya.ting.android.host.manager.bundleframework.a.bZp.bundleName.equals(aVar2.bundleName)) {
                        i.a(this);
                    }
                }
            });
        } catch (Exception e) {
            e.printStackTrace();
        }
        YZ();
    }

    private void YZ() {
        if (this.clA == null) {
            this.clA = new BroadcastReceiver() { // from class: com.ximalaya.ting.android.host.service.a.6
                @Override // android.content.BroadcastReceiver
                public void onReceive(Context context, Intent intent) {
                    String action = intent.getAction();
                    d.d(com.ximalaya.ting.android.framework.e.a.TAG, action + " : " + System.currentTimeMillis());
                    boolean z = m.fr(context).getBoolean("KEY_LOCK_SCREEN_OPEN", true);
                    boolean z2 = m.fr(context).getBoolean("KEY_LOCK_SCREEN_CHECKBOX_CHECKED", true);
                    d.d(com.ximalaya.ting.android.framework.e.a.TAG, "ScreenChangeBroadCast action: " + action + ", isOpenLockScreen: " + z + ", isLockScreenCheckBoxChecked: " + z2 + " " + System.currentTimeMillis());
                    if (z2 && z) {
                        j.az(context, action);
                    }
                }
            };
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.intent.action.SCREEN_ON");
            intentFilter.addAction("android.intent.action.SCREEN_OFF");
            try {
                if (BaseApplication.mAppInstance != null) {
                    BaseApplication.mAppInstance.registerReceiver(this.clA, intentFilter);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public void Za() {
        if (this.clA != null) {
            try {
                if (BaseApplication.mAppInstance != null) {
                    BaseApplication.mAppInstance.unregisterReceiver(this.clA);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
            this.clA = null;
        }
    }

    @Override // com.ximalaya.ting.android.framework.e.a, com.ximalaya.ting.android.opensdk.player.service.c
    public boolean a(XmPlayerException xmPlayerException) throws Throwable {
        PendingIntent activity;
        d.logToSd("TingLocalMediaService onError:" + xmPlayerException);
        PlayableModel playableModelAlh = this.bvi.alh();
        if (playableModelAlh == null || com.ximalaya.ting.android.host.util.c.d.i(playableModelAlh)) {
            try {
                if (i.UQ() != null) {
                    i.UQ().UC().TZ();
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
            return super.a(xmPlayerException);
        }
        boolean zFN = f.fN(this.mContext);
        d.logToSd("TingLocalMediaService onError showDialog");
        clr = true;
        clt = System.currentTimeMillis();
        Activity topActivity = MainApplication.getTopActivity();
        boolean z = topActivity != null && (topActivity instanceof WelComeActivity);
        if (com.ximalaya.ting.android.framework.g.b.cr(this.mContext) && !z && topActivity != null && !topActivity.isFinishing()) {
            if (xmPlayerException != null && ((xmPlayerException.anV() == 2010 || xmPlayerException.anV() == 2011) && com.ximalaya.ting.android.host.util.c.d.k(playableModelAlh))) {
                if (TextUtils.isEmpty(xmPlayerException.getMessage())) {
                    g.eQ("获取内容失败，请稍后再试");
                } else {
                    g.eQ(xmPlayerException.getMessage());
                }
            } else if (this.clx) {
                I(topActivity);
            } else {
                b(topActivity, zFN);
                this.clx = true;
            }
        } else if (!com.ximalaya.ting.android.framework.g.b.cr(this.mContext)) {
            l.L(this.mContext, 8);
            try {
                if (zFN) {
                    Intent intent = new Intent(this.mContext, (Class<?>) MainActivity.class);
                    intent.putExtra("intent_parcel_class_name", i.UU().UE().Ud().getName());
                    intent.putExtra("willShowDialog", true);
                    activity = PendingIntent.getActivity(this.mContext, 0, intent, 134217728);
                } else {
                    activity = PendingIntent.getActivity(this.mContext, 0, new Intent("android.settings.WIRELESS_SETTINGS"), 134217728);
                }
                String str = zFN ? "发生网络错误,已暂停播放" : "当前网络不可用,点击检查你的网络设置";
                Notification notificationA = l.a(this.mContext, "提示", str, str, activity);
                NotificationManager notificationManager = (NotificationManager) this.mContext.getSystemService(PushManager.MESSAGE_TYPE_NOTI);
                if (notificationA != null && notificationManager != null) {
                    notificationManager.notify(8, notificationA);
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
        if (zFN) {
            o.O("PlayError", "exception=" + xmPlayerException + ";track=" + this.bvi.alh());
        }
        return super.a(xmPlayerException);
    }

    public static void b(final Activity activity, final boolean z) {
        if (l.Q(activity)) {
            com.ximalaya.ting.android.framework.view.dialog.a aVarC = new com.ximalaya.ting.android.framework.view.dialog.a(activity).D(z ? "发生网络错误，是否重试？" : "当前网络不可用,请检查你的网络设置").a(z ? "重试" : "检查网络网络", new com.ximalaya.ting.android.framework.view.dialog.a.InterfaceC0193a() { // from class: com.ximalaya.ting.android.host.service.a.8
                @Override // com.ximalaya.ting.android.framework.view.dialog.a.InterfaceC0193a
                public void Li() {
                    if (z) {
                        l.L(BaseApplication.getMyApplicationContext(), 8);
                        com.ximalaya.ting.android.opensdk.player.a.eS(activity).play();
                    } else {
                        try {
                            activity.startActivity(new Intent("android.settings.WIRELESS_SETTINGS"));
                        } catch (Exception unused) {
                        }
                    }
                    a.jz("重试");
                }
            }).c("取消", new com.ximalaya.ting.android.framework.view.dialog.a.InterfaceC0193a() { // from class: com.ximalaya.ting.android.host.service.a.7
                @Override // com.ximalaya.ting.android.framework.view.dialog.a.InterfaceC0193a
                public void Li() {
                    a.jz("取消");
                }
            });
            aVarC.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.ximalaya.ting.android.host.service.a.9
                @Override // android.content.DialogInterface.OnDismissListener
                public void onDismiss(DialogInterface dialogInterface) {
                    a.Ze();
                }
            });
            aVarC.Ld();
            jA("发生网络错误弹窗");
            cls = aVarC;
        }
    }

    private void I(final Activity activity) {
        String str;
        if (this.cly == null) {
            this.cly = Zb();
        }
        if (this.cly == null) {
            b(activity, f.fN(activity));
            this.clx = true;
            return;
        }
        if (c.Jp()) {
            str = this.cly.get("xiaomi");
        } else if (c.Jq()) {
            str = this.cly.get("oppo");
        } else if (c.Jr()) {
            str = this.cly.get("huawei");
        } else if (c.Js()) {
            str = this.cly.get("vivo");
        } else {
            b(activity, f.fN(activity));
            this.clx = true;
            return;
        }
        new com.ximalaya.ting.android.framework.view.dialog.a(activity).D(str).a("查看如何设置", new com.ximalaya.ting.android.framework.view.dialog.a.InterfaceC0193a() { // from class: com.ximalaya.ting.android.host.service.a.11
            @Override // com.ximalaya.ting.android.framework.view.dialog.a.InterfaceC0193a
            public void Li() {
                Activity activity2 = activity;
                if (activity2 != null && (activity2 instanceof MainActivity)) {
                    if (com.ximalaya.ting.android.host.util.c.c.eB(BaseApplication.getMyApplicationContext())) {
                        ((MainActivity) activity).F(NativeHybridFragment.f("http://m.ximalaya.com/marketing/activity/512/ts-" + System.currentTimeMillis(), true));
                    } else {
                        ((MainActivity) activity).F(new NoNetworkHintFragment());
                    }
                }
                a.this.jy("查看如何关闭");
            }
        }).c("取消", new com.ximalaya.ting.android.framework.view.dialog.a.InterfaceC0193a() { // from class: com.ximalaya.ting.android.host.service.a.10
            @Override // com.ximalaya.ting.android.framework.view.dialog.a.InterfaceC0193a
            public void Li() {
                a.this.jy("取消");
            }
        }).Ld();
        jA("引导关闭省电功能弹窗");
        this.clx = false;
    }

    private Map<String, String> Zb() {
        String jsonString = com.ximalaya.ting.android.configurecenter.d.Hu().getJsonString("toc", "error-tips", "");
        HashMap map = null;
        if (TextUtils.isEmpty(jsonString)) {
            return null;
        }
        try {
            JSONArray jSONArrayOptJSONArray = new JSONObject(jsonString).optJSONArray("tips");
            if (jSONArrayOptJSONArray == null) {
                return null;
            }
            HashMap map2 = new HashMap();
            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                try {
                    JSONObject jSONObject = jSONArrayOptJSONArray.getJSONObject(i);
                    if (jSONObject != null) {
                        String strOptString = jSONObject.optString("type");
                        String strOptString2 = jSONObject.optString("text");
                        if (!TextUtils.isEmpty(strOptString) && !TextUtils.isEmpty(strOptString2)) {
                            map2.put(strOptString, strOptString2);
                        }
                    }
                } catch (JSONException e) {
                    e = e;
                    map = map2;
                }
            }
            return map2;
        } catch (JSONException e2) {
            e = e2;
        }
        e.printStackTrace();
        return map;
    }

    @Override // com.ximalaya.ting.android.framework.e.a, com.ximalaya.ting.android.opensdk.player.service.c
    public void Kk() {
        PlayableModel playableModelAlh = com.ximalaya.ting.android.opensdk.player.a.eS(this.mContext).alh();
        if (playableModelAlh instanceof Track) {
            Track track = (Track) playableModelAlh;
            String str = track.getTemplateId() + n.jr(track.getTemplateUrl());
            String string = m.fr(this.mContext).getString("spDownloadedSoundPieces");
            String string2 = m.fr(this.mContext).getString("SOUND_PIECE_VIP_EXPIRE");
            final String str2 = new SimpleDateFormat("yyyyMMdd").format(new Date());
            String string3 = m.fr(this.mContext).getString("SOUND_PIECE_VIP_EXPIRE_PLAY_DATE");
            boolean z = com.ximalaya.ting.android.host.manager.g.St().getBoolean("mark_hint_sound_has_played");
            if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(string) && string.contains(str) && str.equals(string2) && !str2.equals(string3) && z) {
                com.ximalaya.ting.android.opensdk.player.a.eS(this.mContext).stop();
                com.ximalaya.ting.android.host.manager.t.d.a(this.mContext, track, new u.c() { // from class: com.ximalaya.ting.android.host.service.a.12
                    @Override // com.ximalaya.ting.android.player.u.c
                    public void b(x xVar) {
                        m.fr(a.this.mContext).av("SOUND_PIECE_VIP_EXPIRE_PLAY_DATE", str2);
                        com.ximalaya.ting.android.opensdk.player.a.eS(a.this.mContext).play();
                    }
                }, new u.d() { // from class: com.ximalaya.ting.android.host.service.a.13
                    @Override // com.ximalaya.ting.android.player.u.d
                    public boolean a(x xVar, int i, int i2, String str3) {
                        com.ximalaya.ting.android.opensdk.player.a.eS(a.this.mContext).play();
                        return true;
                    }
                });
            } else if (track.isAudition() && track.getTemplateId() > 0) {
                com.ximalaya.ting.android.host.manager.t.d.a(this.mContext, track, (u.c) null, (u.d) null);
            }
            long dataId = playableModelAlh.getDataId();
            SubordinatedAlbum album = track.getAlbum();
            e.Sj().a(dataId, album != null ? album.getAlbumId() : 0L, 100);
        }
        m mVarFr = m.fr(this.mContext);
        boolean z2 = mVarFr.getBoolean("isOnForPlan", false);
        int i = mVarFr.getInt("delay_minutes_index", -1);
        if (z2 && i == 1) {
            try {
                i.UU().UF().dt(this.mContext);
                return;
            } catch (Exception e) {
                e.printStackTrace();
                return;
            }
        }
        a(mVarFr);
    }

    private void a(m mVar) {
        int i = clo;
        if (i > 0) {
            clo = i - 1;
            int i2 = clo;
            if (i2 == 0) {
                clq = 0;
                clp = 0;
                mVar.j("isOnForPlan", false);
                mVar.m("delay_minutes_index", -1);
                mVar.j("plan_play_stop_time", 0L);
                return;
            }
            if (i2 == 1) {
                com.ximalaya.ting.android.opensdk.player.a.eS(this.mContext).bd(-1L);
                clp = 0;
                clq = 0;
            } else if (i2 == 2) {
                clp = clq;
                clq = 0;
            }
        }
    }

    private void aQ(final long j) {
        HashMap map = new HashMap();
        map.put("device", "android");
        map.put(com.ximalaya.ting.android.host.xdcs.a.b.TRACK_ID, j + "");
        CommonRequestM.getTrackInfoDetail(map, new com.ximalaya.ting.android.opensdk.b.c<TrackM>() { // from class: com.ximalaya.ting.android.host.service.a.2
            @Override // com.ximalaya.ting.android.opensdk.b.c
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public void onSuccess(TrackM trackM) {
                PlayableModel playableModelAlh;
                if (trackM == null || trackM.getType() == 4 || (playableModelAlh = com.ximalaya.ting.android.opensdk.player.a.eS(a.this.mContext).alh()) == null || !(playableModelAlh instanceof Track) || playableModelAlh.getDataId() != trackM.getDataId()) {
                    return;
                }
                Track track = (Track) playableModelAlh;
                track.updateBaseInfoByTrack(trackM);
                com.ximalaya.ting.android.opensdk.player.a.eS(a.this.mContext).C(track);
                if (p.getDownloadService().isDownloaded(track)) {
                    if (!trackM.canPlayTrack() && !com.ximalaya.ting.android.host.util.c.d.y(trackM)) {
                        if (trackM.isVipTrack() && !com.ximalaya.ting.android.host.manager.a.c.SO()) {
                            g.fz("本条声音需开通会员才可收听哦");
                        } else if (!trackM.isVipTrack() && trackM.isPaid() && !trackM.isAuthorized()) {
                            g.fz("请使用喜马拉雅完整版播放本节目");
                        }
                    }
                    BaseDownloadTask baseDownloadTaskQueryTaskFromCacheById = p.getDownloadService().queryTaskFromCacheById(track.getDataId());
                    if (baseDownloadTaskQueryTaskFromCacheById != null && baseDownloadTaskQueryTaskFromCacheById.getTrack() != null) {
                        baseDownloadTaskQueryTaskFromCacheById.getTrack().setAuthorized(track.isAuthorized());
                        baseDownloadTaskQueryTaskFromCacheById.getTrack().setAuthorizedType(track.getAuthorizedType());
                        com.ximalaya.ting.android.downloadservice.a.c.i(baseDownloadTaskQueryTaskFromCacheById.getTrack());
                    }
                }
                a.this.b(trackM);
            }

            @Override // com.ximalaya.ting.android.opensdk.b.c
            public void onError(int i, String str) {
                Track trackEI = com.ximalaya.ting.android.host.util.c.d.eI(a.this.mContext);
                if (trackEI != null && trackEI.getDataId() == j && i == 927) {
                    a.this.clu = str;
                    g.fz(str);
                    trackEI.setHasCopyRight(false);
                    trackEI.setUpdateStatus(true);
                    com.ximalaya.ting.android.opensdk.player.a.eS(a.this.mContext).C(trackEI);
                    com.ximalaya.ting.android.host.util.c.d.dC(a.this.mContext);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(TrackM trackM) {
        if (this.clz == null) {
            this.clz = new com.ximalaya.ting.android.host.model.a();
        }
        if (trackM.getAlbum() != null) {
            this.clz.albumId = trackM.getAlbum().getAlbumId();
            this.clz.headSkip = (int) trackM.getHeadSkip();
            this.clz.tailSkip = (int) trackM.getTailSkip();
            bQ(com.ximalaya.ting.android.opensdk.player.a.eS(this.mContext).alj(), com.ximalaya.ting.android.opensdk.player.a.eS(this.mContext).getDuration());
        }
    }

    @Override // com.ximalaya.ting.android.framework.e.a, com.ximalaya.ting.android.opensdk.player.service.c
    public void Km() {
        super.Km();
        com.ximalaya.ting.android.host.util.c.b.b(this.bvi.alh());
    }

    @Override // com.ximalaya.ting.android.framework.e.a, com.ximalaya.ting.android.opensdk.player.service.c
    public void Kn() {
        super.Kn();
        com.ximalaya.ting.android.host.util.c.b.c(this.bvi.alh());
    }

    @Override // com.ximalaya.ting.android.framework.e.a, com.ximalaya.ting.android.opensdk.player.service.c
    public void bK(int i, int i2) {
        super.bK(i, i2);
        if (this.bvi != null && (this.bvj instanceof Track)) {
            Track track = (Track) this.bvj;
            if (!track.canPlayTrack() && !com.ximalaya.ting.android.host.util.c.d.y(track)) {
                this.bvi.stop();
            }
            e.Sj().bO(i, i2);
        }
        bQ(i, i2);
    }

    @Override // com.ximalaya.ting.android.framework.e.a, com.ximalaya.ting.android.opensdk.player.service.c
    public void Kh() {
        super.Kh();
        Ze();
        YZ();
        com.ximalaya.ting.android.host.util.e.e.I(null);
        PlayableModel playableModelAlh = this.bvi.alh();
        boolean z = playableModelAlh instanceof Track;
        if (z && !((Track) playableModelAlh).isHasCopyRight()) {
            com.ximalaya.ting.android.host.util.c.d.dC(this.mContext);
            g.fz(this.clu);
        }
        com.ximalaya.ting.android.host.manager.ac.a.YD().kJ(0);
        com.ximalaya.ting.android.host.util.c.b.d(playableModelAlh);
        com.ximalaya.ting.android.opensdk.player.e.f.apk().fy(true);
        if (playableModelAlh != null && com.ximalaya.ting.android.host.util.c.d.i(playableModelAlh)) {
            try {
                if (i.UQ() != null) {
                    i.UQ().UC().eb(false);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        if (z) {
            com.ximalaya.ting.android.host.manager.q.c.Xx().x((Track) playableModelAlh);
        }
    }

    private void bQ(int i, int i2) {
        PlayableModel playableModelAlh;
        SubordinatedAlbum album;
        if (this.clz == null || (playableModelAlh = this.bvi.alh()) == null || !(playableModelAlh instanceof Track) || (album = ((Track) playableModelAlh).getAlbum()) == null || album.getAlbumId() != this.clz.albumId || this.clz.headSkip + this.clz.tailSkip > i2) {
            return;
        }
        if (i < this.clz.headSkip) {
            d.i("TingLocalMediaService", "跳过片头");
            com.ximalaya.ting.android.opensdk.player.a.eS(this.mContext).seekTo(this.clz.headSkip);
        }
        int i3 = i2 - i;
        if (i3 > this.clz.tailSkip || i3 <= 1000) {
            return;
        }
        d.i("TingLocalMediaService", "跳过片尾");
        com.ximalaya.ting.android.opensdk.player.a.eS(this.mContext).seekTo(i2 - 1000);
    }

    @Override // com.ximalaya.ting.android.framework.e.a, com.ximalaya.ting.android.opensdk.player.service.c
    public void Kj() {
        super.Kj();
    }

    @Override // com.ximalaya.ting.android.framework.e.a, com.ximalaya.ting.android.opensdk.player.service.c
    public void Ki() {
        com.ximalaya.ting.android.host.util.c.b.e(this.bvi.alh());
        com.ximalaya.ting.android.opensdk.player.e.f.apk().fy(false);
        PlayableModel playableModelAlh = this.bvi.alh();
        if (playableModelAlh == null || !com.ximalaya.ting.android.host.util.c.d.i(playableModelAlh)) {
            return;
        }
        try {
            if (i.UQ() != null) {
                i.UQ().UC().eb(true);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.ximalaya.ting.android.framework.e.a, com.ximalaya.ting.android.opensdk.player.service.b
    public String k(Track track) {
        return super.k(track);
    }

    @Override // com.ximalaya.ting.android.framework.e.a, com.ximalaya.ting.android.opensdk.player.service.b
    public void l(final Track track) {
        final Activity topActivity = BaseApplication.getTopActivity();
        if (track == null || topActivity == null || !(topActivity instanceof MainActivity)) {
            return;
        }
        new com.ximalaya.ting.android.framework.view.dialog.a(topActivity).D("播放器升级,该音频暂时无法播放,请选择").fN("重新下载").a(new com.ximalaya.ting.android.framework.view.dialog.a.InterfaceC0193a() { // from class: com.ximalaya.ting.android.host.service.a.4
            @Override // com.ximalaya.ting.android.framework.view.dialog.a.InterfaceC0193a
            public void Li() {
                if (f.fM(topActivity) == f.a.NETWORKTYPE_INVALID) {
                    g.fz("没有网络");
                    return;
                }
                if (TextUtils.isEmpty(track.getDownloadUrl())) {
                    HashMap map = new HashMap();
                    StringBuilder sb = new StringBuilder();
                    sb.append(track.getAnnouncer() != null ? track.getAnnouncer().getAnnouncerId() : 0L);
                    sb.append("");
                    map.put(Oauth2AccessToken.KEY_UID, sb.toString());
                    map.put("device", "android");
                    map.put(com.ximalaya.ting.android.host.xdcs.a.b.TRACK_ID, track.getDataId() + "");
                    map.put("traceId", v.getTraceId());
                    map.put(com.ximalaya.ting.android.host.xdcs.a.b.START_TIME, "" + System.currentTimeMillis());
                    map.put("sequenceId", track.getSequenceId());
                    map.put("sendDataTime ", "" + System.currentTimeMillis());
                    map.put("clientTraffic ", "" + track.getDownloadedSize());
                    long downloadedSize = track.getDownloadedSize();
                    long downloadSize = track.getDownloadSize();
                    map.put("downloadPercent", (downloadSize != 0 ? (downloadedSize * 100) / downloadSize : 0L) + "");
                    CommonRequestM.getInstanse().getDownloadTrackInfo(map, new com.ximalaya.ting.android.opensdk.b.c<Track>() { // from class: com.ximalaya.ting.android.host.service.a.4.1
                        @Override // com.ximalaya.ting.android.opensdk.b.c
                        /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
                        public void onSuccess(Track track2) {
                            if (track2 != null) {
                                track2.setPlayCount(track.getPlayCount());
                                track2.setFavoriteCount(track.getFavoriteCount());
                                track2.setCommentCount(track.getCommentCount());
                                track2.setCoverUrlLarge(track.getCoverUrlLarge());
                                track2.setCoverUrlMiddle(track.getCoverUrlMiddle());
                                track2.setCoverUrlSmall(track.getCoverUrlSmall());
                                if (!track2.isPaid() && TextUtils.isEmpty(track2.getDownloadUrl())) {
                                    o.O("download", "resource=DownloadedTrackListFragment1;track={" + track2.toString() + "}");
                                }
                                com.ximalaya.ting.android.downloadservice.d.f(track);
                                p.getDownloadService().resetDownloadSavePath(track);
                                if ((!track2.isPayTrack() || track2.isAuthorized()) && p.getDownloadService().addTask(track2)) {
                                    g.fA("重新加入下载列表");
                                } else {
                                    g.fz("重新下载失败");
                                }
                            }
                        }

                        @Override // com.ximalaya.ting.android.opensdk.b.c
                        public void onError(int i, String str) {
                            g.fz("重新下载失败");
                        }
                    });
                    return;
                }
                if (!track.isPaid() && TextUtils.isEmpty(track.getDownloadUrl())) {
                    o.O("download", "resource=DownloadedTrackListFragment2;track={" + track.toString() + "}");
                }
                com.ximalaya.ting.android.downloadservice.d.f(track);
                p.getDownloadService().resetDownloadSavePath(track);
                if (p.getDownloadService().addTask(track)) {
                    return;
                }
                g.fz("重新下载失败");
            }
        }).fO("在线播放").b(new com.ximalaya.ting.android.framework.view.dialog.a.InterfaceC0193a() { // from class: com.ximalaya.ting.android.host.service.a.3
            @Override // com.ximalaya.ting.android.framework.view.dialog.a.InterfaceC0193a
            public void Li() {
                com.ximalaya.ting.android.downloadservice.d.f(track);
                p.getDownloadService().resetDownloadSavePath(track);
                com.ximalaya.ting.android.opensdk.player.a.eS(a.this.mContext).play();
            }
        }).cY(true).cZ(true).de(false).Ld();
    }

    @Override // com.ximalaya.ting.android.framework.e.a, com.ximalaya.ting.android.opensdk.player.service.b
    public void Ko() {
        com.ximalaya.ting.android.host.manager.b.a.dg(this.mContext);
    }

    public static void Zc() {
        Ze();
        if (C0255a.clJ != null) {
            C0255a.clJ.Za();
        }
    }

    @Override // com.ximalaya.ting.android.framework.e.a, com.ximalaya.ting.android.opensdk.player.service.c
    public void a(PlayableModel playableModel, PlayableModel playableModel2) {
        Ze();
        super.a(playableModel, playableModel2);
        if (playableModel2 == null && (playableModel instanceof Track)) {
            Track track = (Track) playableModel;
            LoginInfoModelNew loginInfoModelNewSL = com.ximalaya.ting.android.host.manager.a.c.SH().SL();
            if ((loginInfoModelNewSL == null || !loginInfoModelNewSL.isVip()) && !track.isAuthorized() && track.getSampleDuration() > 0 && track.isVipTrack()) {
                com.ximalaya.ting.android.host.util.e.e.f(this.mContext.getString(com.ximalaya.ting.android.host.a.h.host_free_over_be_vip), 3000);
            }
        }
        boolean z = playableModel2 instanceof Track;
        if (z && ((Track) playableModel2).getPlaySource() == 31) {
            boolean z2 = MainApplication.getTopActivity() instanceof WelComeActivity;
        }
        if (this.clB && (playableModel instanceof Track) && z) {
            Track track2 = (Track) playableModel;
            if (track2.isFree()) {
                Track track3 = (Track) playableModel2;
                if (!track3.isAudition() && track3.getPlaySource() != 9 && !track3.isAuthorized()) {
                    this.clB = false;
                    if (track2.getAlbum() != null && track3.getAlbum() != null && track2.getAlbum().getAlbumId() == track3.getAlbum().getAlbumId()) {
                        com.ximalaya.ting.android.host.util.e.e.f(this.mContext.getString(com.ximalaya.ting.android.host.a.h.host_free_over_play_pay), 4000);
                    }
                }
            }
        }
        if (z && "track".equals(playableModel2.getKind()) && !((Track) playableModel2).isUpdateStatus()) {
            aQ(playableModel2.getDataId());
        }
        Zd();
        if (z) {
            AnchorAlbumAd anchorAlbumAdRemove = this.clv.remove(Long.valueOf(playableModel2.getDataId()));
            if (com.ximalaya.ting.android.host.manager.c.a.a(anchorAlbumAdRemove)) {
                com.ximalaya.ting.android.host.manager.c.a.c(MainApplication.getMyApplicationContext(), anchorAlbumAdRemove, anchorAlbumAdRemove.createAdReportModel("tingClick", 0).ignoreTarget(true).build());
            }
            if (com.ximalaya.ting.android.opensdk.player.a.eS(this.mContext).ali()) {
                com.ximalaya.ting.android.host.manager.i.a.j(this.mContext, ((Track) playableModel2).isPayTrack());
            }
        }
    }

    private void Zd() {
        int i;
        switch (clo) {
            case 2:
                clq = 0;
                com.ximalaya.ting.android.opensdk.player.a aVarES = com.ximalaya.ting.android.opensdk.player.a.eS(this.mContext);
                com.ximalaya.ting.android.opensdk.player.service.f.a aVarAlm = aVarES.alm();
                int duration = aVarES.getDuration();
                int currentIndex = aVarES.getCurrentIndex();
                int iAlp = aVarES.alp();
                if (aVarAlm == com.ximalaya.ting.android.opensdk.player.service.f.a.PLAY_MODEL_SINGLE_LOOP) {
                    clp = duration;
                } else if (aVarAlm == com.ximalaya.ting.android.opensdk.player.service.f.a.PLAY_MODEL_LIST_LOOP) {
                    int i2 = currentIndex + 1;
                    if (i2 >= iAlp) {
                        i2 = 0;
                    }
                    Track trackMe = aVarES.me(i2);
                    if (trackMe != null) {
                        clp = trackMe.getDuration() * 1000;
                    }
                } else if (aVarAlm == com.ximalaya.ting.android.opensdk.player.service.f.a.PLAY_MODEL_LIST) {
                    int i3 = currentIndex + 1;
                    i = i3 < iAlp ? i3 : -1;
                    Track trackMe2 = aVarES.me(i);
                    if (i > 0 && trackMe2 != null) {
                        clp = trackMe2.getDuration() * 1000;
                    } else if (i < 0) {
                        clp = 0;
                        clo = 1;
                    }
                }
                break;
            case 3:
                com.ximalaya.ting.android.opensdk.player.a aVarES2 = com.ximalaya.ting.android.opensdk.player.a.eS(this.mContext);
                com.ximalaya.ting.android.opensdk.player.service.f.a aVarAlm2 = aVarES2.alm();
                int duration2 = aVarES2.getDuration();
                int currentIndex2 = aVarES2.getCurrentIndex();
                int iAlp2 = aVarES2.alp();
                if (aVarAlm2 == com.ximalaya.ting.android.opensdk.player.service.f.a.PLAY_MODEL_SINGLE_LOOP) {
                    clp = duration2;
                    clq = duration2;
                } else if (aVarAlm2 == com.ximalaya.ting.android.opensdk.player.service.f.a.PLAY_MODEL_LIST_LOOP) {
                    int i4 = currentIndex2 + 1;
                    if (i4 >= iAlp2) {
                        i4 = 0;
                    }
                    Track trackMe3 = aVarES2.me(i4);
                    if (trackMe3 != null) {
                        clp = trackMe3.getDuration() * 1000;
                        int i5 = i4 + 1;
                        if (i5 >= iAlp2) {
                            i5 = 0;
                        }
                        Track trackMe4 = aVarES2.me(i5);
                        if (trackMe4 != null) {
                            clq = trackMe4.getDuration() * 1000;
                        }
                    }
                } else if (aVarAlm2 == com.ximalaya.ting.android.opensdk.player.service.f.a.PLAY_MODEL_LIST) {
                    int i6 = currentIndex2 + 1;
                    if (i6 >= iAlp2) {
                        i6 = -1;
                    }
                    Track trackMe5 = aVarES2.me(i6);
                    if (i6 > 0 && trackMe5 != null) {
                        clp = trackMe5.getDuration() * 1000;
                        int i7 = 1 + i6;
                        i = i7 < iAlp2 ? i7 : -1;
                        Track trackMe6 = aVarES2.me(i);
                        if (i > 0 && trackMe6 != null) {
                            clq = trackMe6.getDuration() * 1000;
                        } else if (i < 0) {
                            clo = 2;
                            clq = 0;
                        }
                    } else if (i6 < 0) {
                        clp = 0;
                        clq = 0;
                        clo = 1;
                    }
                }
                break;
            default:
                clp = 0;
                clq = 0;
                break;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void Ze() {
        clr = false;
        com.ximalaya.ting.android.framework.view.dialog.a aVar = cls;
        if (aVar != null) {
            try {
                aVar.Lh();
            } catch (Exception e) {
                e.printStackTrace();
            }
            cls = null;
        }
        clt = 0L;
    }

    @Override // com.ximalaya.ting.android.opensdk.player.a.b
    public void Zf() {
        if (this.clw) {
            this.clv.clear();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void jy(String str) {
        new com.ximalaya.ting.android.host.xdcs.a.b().setPopupType("安卓引导关闭省电功能弹窗").setItem(com.ximalaya.ting.android.host.xdcs.a.b.ITEM_BUTTON).setItemId(str).statIting("lite-event", "appPushClick");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void jz(String str) {
        new com.ximalaya.ting.android.host.xdcs.a.b().setPopupType("安卓发生网络错误弹窗").setItem(com.ximalaya.ting.android.host.xdcs.a.b.ITEM_BUTTON).setItemId(str).statIting("lite-event", "appPushClick");
    }

    private static void jA(String str) {
        new com.ximalaya.ting.android.host.xdcs.a.b().setPushType(str).statIting("lite-event", com.ximalaya.ting.android.host.xdcs.a.b.SERVICE_ID_APP_PUSH);
    }
}
