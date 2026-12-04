package com.ximalaya.ting.android.host.manager.share;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import com.sina.weibo.sdk.auth.Oauth2AccessToken;
import com.tencent.smtt.sdk.TbsConfig;
import com.tencent.smtt.sdk.TbsVideoCacheTask;
import com.ximalaya.ting.android.host.manager.request.CommonRequestM;
import com.ximalaya.ting.android.shareservice.base.IShareDstType;
import com.ximalaya.ting.android.shareservice.base.IShareResultCallBack;
import com.ximalaya.ting.android.shareservice.base.IShareService;
import com.ximalaya.ting.android.shareservice.base.ShareFailMsg;
import com.ximalaya.ting.android.xmtrace.PluginAgent;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class i {
    private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;
    private Activity aYD;
    private boolean chY;
    private k cin;
    private com.ximalaya.ting.android.host.model.share.b cio;
    private com.ximalaya.ting.android.shareservice.a cip;
    private boolean ciq;
    private a cir;
    private c cis;
    private c cit;

    public interface a {
        void d(com.ximalaya.ting.android.shareservice.a aVar);
    }

    public interface b {
        void c(com.ximalaya.ting.android.shareservice.a aVar);
    }

    static {
        ajc$preClinit();
    }

    private static void ajc$preClinit() {
        org.a.b.b.b bVar = new org.a.b.b.b("ShareManager.java", i.class);
        ajc$tjp_0 = bVar.a("method-call", bVar.b("1", com.ximalaya.ting.android.host.model.ad.c.TYPE_TOUTIAO_SHOW, "com.ximalaya.ting.android.host.manager.share.ShareDialog", "", "", "", "void"), 115);
    }

    public void a(com.ximalaya.ting.android.host.model.share.b bVar) {
        this.cio = bVar;
        if (IShareDstType.SHARE_TYPE_SINA_WB.equals(this.cin.ciL)) {
            this.cip = jn(this.cin.ciL);
            new l().a(this.aYD, this.cin, this.cis);
        }
    }

    public i(Activity activity, k kVar) {
        this(activity, kVar, true);
    }

    public i(Activity activity, k kVar, boolean z) {
        this.ciq = true;
        this.chY = true;
        this.cis = new c() { // from class: com.ximalaya.ting.android.host.manager.share.i.9
            @Override // com.ximalaya.ting.android.host.manager.share.i.c, com.ximalaya.ting.android.shareservice.base.IShareResultCallBack
            public void onShareSuccess() {
                super.onShareSuccess();
                com.ximalaya.ting.android.framework.g.g.fA("分享成功！");
                i iVar = i.this;
                iVar.a(iVar.aYD, i.this.cio, i.this.cin);
                com.ximalaya.ting.android.host.manager.f.Sq().i(i.this.cin.ciL, true);
            }

            @Override // com.ximalaya.ting.android.host.manager.share.i.c, com.ximalaya.ting.android.shareservice.base.IShareResultCallBack
            public void onShareFail(ShareFailMsg shareFailMsg) {
                super.onShareFail(shareFailMsg);
                com.ximalaya.ting.android.framework.g.g.fz(shareFailMsg.getErrorMsg() == null ? "分享失败！" : shareFailMsg.getErrorMsg());
                com.ximalaya.ting.android.host.manager.f.Sq().i(i.this.cin.ciL, false);
            }
        };
        this.cit = new c() { // from class: com.ximalaya.ting.android.host.manager.share.i.2
            @Override // com.ximalaya.ting.android.host.manager.share.i.c, com.ximalaya.ting.android.shareservice.base.IShareResultCallBack
            public void onShareSuccess() {
                super.onShareSuccess();
                com.ximalaya.ting.android.host.manager.f.Sq().i(i.this.cin.ciL, true);
            }

            @Override // com.ximalaya.ting.android.host.manager.share.i.c, com.ximalaya.ting.android.shareservice.base.IShareResultCallBack
            public void onShareFail(ShareFailMsg shareFailMsg) {
                super.onShareFail(shareFailMsg);
                com.ximalaya.ting.android.host.manager.f.Sq().i(i.this.cin.ciL, false);
            }
        };
        this.aYD = activity;
        this.cin = kVar;
        this.ciq = z;
    }

    public i(Activity activity, k kVar, a aVar) {
        this.ciq = true;
        this.chY = true;
        this.cis = new c() { // from class: com.ximalaya.ting.android.host.manager.share.i.9
            @Override // com.ximalaya.ting.android.host.manager.share.i.c, com.ximalaya.ting.android.shareservice.base.IShareResultCallBack
            public void onShareSuccess() {
                super.onShareSuccess();
                com.ximalaya.ting.android.framework.g.g.fA("分享成功！");
                i iVar = i.this;
                iVar.a(iVar.aYD, i.this.cio, i.this.cin);
                com.ximalaya.ting.android.host.manager.f.Sq().i(i.this.cin.ciL, true);
            }

            @Override // com.ximalaya.ting.android.host.manager.share.i.c, com.ximalaya.ting.android.shareservice.base.IShareResultCallBack
            public void onShareFail(ShareFailMsg shareFailMsg) {
                super.onShareFail(shareFailMsg);
                com.ximalaya.ting.android.framework.g.g.fz(shareFailMsg.getErrorMsg() == null ? "分享失败！" : shareFailMsg.getErrorMsg());
                com.ximalaya.ting.android.host.manager.f.Sq().i(i.this.cin.ciL, false);
            }
        };
        this.cit = new c() { // from class: com.ximalaya.ting.android.host.manager.share.i.2
            @Override // com.ximalaya.ting.android.host.manager.share.i.c, com.ximalaya.ting.android.shareservice.base.IShareResultCallBack
            public void onShareSuccess() {
                super.onShareSuccess();
                com.ximalaya.ting.android.host.manager.f.Sq().i(i.this.cin.ciL, true);
            }

            @Override // com.ximalaya.ting.android.host.manager.share.i.c, com.ximalaya.ting.android.shareservice.base.IShareResultCallBack
            public void onShareFail(ShareFailMsg shareFailMsg) {
                super.onShareFail(shareFailMsg);
                com.ximalaya.ting.android.host.manager.f.Sq().i(i.this.cin.ciL, false);
            }
        };
        this.aYD = activity;
        this.cin = kVar;
        this.cir = aVar;
    }

    public void eo(boolean z) {
        this.chY = z;
    }

    public d Yg() {
        return kD(4);
    }

    public d kD(int i) {
        Activity activity = this.aYD;
        if (activity == null || activity.isFinishing()) {
            com.ximalaya.ting.android.framework.g.g.fz("无效的参数！");
            return null;
        }
        d dVar = new d(this.aYD, this.cin, this.chY, new b() { // from class: com.ximalaya.ting.android.host.manager.share.i.1
            @Override // com.ximalaya.ting.android.host.manager.share.i.b
            public void c(com.ximalaya.ting.android.shareservice.a aVar) {
                i.this.cip = aVar;
                i.this.cin.ciL = aVar.getEnName();
                i.this.b(aVar);
                if (i.this.cir != null) {
                    i.this.cir.d(aVar);
                }
            }
        });
        dVar.kC(i);
        dVar.getWindow().setFlags(8, 8);
        org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, dVar);
        try {
            dVar.show();
            PluginAgent.aspectOf().afterDialogShow(aVarA);
            dVar.getWindow().getDecorView().setSystemUiVisibility(this.aYD.getWindow().getDecorView().getSystemUiVisibility());
            dVar.getWindow().clearFlags(8);
            new com.ximalaya.ting.android.host.xdcs.a.b().setModuleType("selectSharePlatform").statIting("lite-event", com.ximalaya.ting.android.host.xdcs.a.b.SERVICE_ID_DYNAMIC_MODULE);
            return dVar;
        } catch (Throwable th) {
            PluginAgent.aspectOf().afterDialogShow(aVarA);
            throw th;
        }
    }

    public void OT() {
        Activity activity = this.aYD;
        if (activity == null || activity.isFinishing()) {
            com.ximalaya.ting.android.framework.g.g.fz("无效的参数！");
            return;
        }
        k kVar = this.cin;
        if (kVar == null || TextUtils.isEmpty(kVar.ciL)) {
            com.ximalaya.ting.android.framework.g.g.fz("必须填写分型类型！");
            return;
        }
        this.cip = jn(this.cin.ciL);
        com.ximalaya.ting.android.shareservice.a aVar = this.cip;
        if (aVar == null) {
            com.ximalaya.ting.android.framework.g.g.fz("暂不支持这种分享！");
        } else {
            b(aVar);
        }
    }

    public void b(com.ximalaya.ting.android.host.model.share.b bVar) {
        this.cip = jn(this.cin.ciL);
        if (this.cip == null) {
            com.ximalaya.ting.android.framework.g.g.fz("暂不支持这种分享！");
        } else {
            a(bVar, this.cin);
        }
    }

    public void c(com.ximalaya.ting.android.host.model.share.b bVar) {
        this.cio = bVar;
        if (IShareDstType.SHARE_TYPE_WX_FRIEND.equals(this.cin.ciL) || IShareDstType.SHARE_TYPE_WX_CIRCLE.equals(this.cin.ciL)) {
            this.cip = jn(this.cin.ciL);
            new m().b(this.aYD, this.cin, this.cis);
        }
    }

    public void d(com.ximalaya.ting.android.host.model.share.b bVar) {
        this.cio = bVar;
        if (IShareDstType.SHARE_TYPE_QQ.equals(this.cin.ciL)) {
            this.cip = jn(this.cin.ciL);
            new com.ximalaya.ting.android.host.manager.share.b().a(bVar, this.aYD, bVar.url, this.cin.auJ, this.cis);
        }
    }

    public void e(com.ximalaya.ting.android.host.model.share.b bVar) {
        this.cio = bVar;
        if (IShareDstType.SHARE_TYPE_QZONE.equals(this.cin.ciL)) {
            this.cip = jn(this.cin.ciL);
            new com.ximalaya.ting.android.host.manager.share.b().a(bVar, this.aYD, this.cis);
        }
    }

    public static com.ximalaya.ting.android.shareservice.a jn(String str) {
        IShareService iShareService = (IShareService) com.ximalaya.ting.android.routeservice.a.arl().x(j.class);
        com.ximalaya.ting.android.shareservice.a aVarQueryShareType = iShareService.queryShareType(str);
        if (aVarQueryShareType == null && (aVarQueryShareType = com.ximalaya.ting.android.host.manager.share.a.jl(str)) != null) {
            iShareService.addShareType(aVarQueryShareType);
        }
        return aVarQueryShareType;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(com.ximalaya.ting.android.shareservice.a aVar) {
        a(this.cin);
    }

    public void a(final k kVar) {
        if (!com.ximalaya.ting.android.xmutil.f.fN(this.aYD)) {
            com.ximalaya.ting.android.framework.g.g.jt(com.ximalaya.ting.android.host.a.h.host_network_error);
            return;
        }
        if (kVar == null || kVar.ciL == null) {
            return;
        }
        if (this.cis != null) {
            if (kVar.ciL.equals(IShareDstType.SHARE_TYPE_QQ)) {
                if (!com.ximalaya.ting.android.host.util.a.h.ar(this.aYD, TbsConfig.APP_QQ)) {
                    this.cis.onShareFail(new ShareFailMsg(99, "请安装QQ客户端"));
                    return;
                }
            } else if ((kVar.ciL.equals(IShareDstType.SHARE_TYPE_WX_FRIEND) || kVar.ciL.equals(IShareDstType.SHARE_TYPE_WX_CIRCLE)) && !com.ximalaya.ting.android.host.util.a.h.ar(this.aYD, "com.tencent.mm")) {
                this.cis.onShareFail(new ShareFailMsg(99, "请安装微信客户端"));
                return;
            }
        }
        String str = kVar.ciL;
        if ("download".equals(str)) {
            return;
        }
        final int i = kVar.ciK;
        final com.ximalaya.ting.android.host.model.share.b bVar = new com.ximalaya.ting.android.host.model.share.b();
        bVar.thirdPartyName = str;
        final HashMap map = new HashMap();
        map.put("tpName", str);
        if (kVar.ciL.equals("more")) {
            map.put("tpName", TbsVideoCacheTask.KEY_VIDEO_CACHE_PARAM_URL);
        }
        String str2 = null;
        switch (i) {
            case 11:
            case 37:
            case 53:
                String str3 = com.ximalaya.ting.android.host.util.b.e.cnI;
                if (kVar.ciz != null) {
                    bVar.trackId = kVar.ciz.getDataId() + "";
                    map.put("srcId", kVar.ciz.getDataId() + "");
                } else {
                    bVar.trackId = kVar.trackId + "";
                    map.put("srcId", kVar.trackId + "");
                }
                map.put("srcType", "7");
                map.put("subType", "1042");
                CommonRequestM.getShareContent(map, new com.ximalaya.ting.android.opensdk.b.c<com.ximalaya.ting.android.host.model.share.b>() { // from class: com.ximalaya.ting.android.host.manager.share.i.3
                    @Override // com.ximalaya.ting.android.opensdk.b.c
                    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
                    public void onSuccess(com.ximalaya.ting.android.host.model.share.b bVar2) {
                        i.this.a(bVar2, kVar);
                        i.this.a((Map<String, String>) map, bVar2, true);
                    }

                    @Override // com.ximalaya.ting.android.opensdk.b.c
                    public void onError(int i2, String str4) {
                        i.this.jo(str4);
                    }
                });
                return;
            case 12:
            case 36:
                String str4 = com.ximalaya.ting.android.host.util.b.e.cnJ;
                if (kVar.Yi() != null) {
                    map.put("srcId", "" + kVar.Yi().getId());
                    bVar.albumId = kVar.Yi().getId() + "";
                } else {
                    map.put("srcId", "" + kVar.albumId);
                    bVar.albumId = kVar.albumId + "";
                }
                map.put("srcType", "6");
                map.put("subType", "1041");
                CommonRequestM.getShareContent(map, new com.ximalaya.ting.android.opensdk.b.c<com.ximalaya.ting.android.host.model.share.b>() { // from class: com.ximalaya.ting.android.host.manager.share.i.4
                    @Override // com.ximalaya.ting.android.opensdk.b.c
                    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
                    public void onSuccess(com.ximalaya.ting.android.host.model.share.b bVar2) {
                        i.this.a(bVar2, kVar);
                        i.this.a((Map<String, String>) map, bVar2, true);
                    }

                    @Override // com.ximalaya.ting.android.opensdk.b.c
                    public void onError(int i2, String str5) {
                        i.this.jo(str5);
                    }
                });
                return;
            case 19:
                str2 = com.ximalaya.ting.android.host.util.b.e.cnQ;
                if (kVar.ciB != null) {
                    if (kVar.ciB.getParams() != null) {
                        com.ximalaya.ting.android.host.model.share.c.a params = kVar.ciB.getParams();
                        map.put("srcId", params.getSrcId());
                        map.put("srcType", params.getSrcType());
                        map.put("subType", params.getSubType());
                        CommonRequestM.getShareContent(map, new com.ximalaya.ting.android.opensdk.b.c<com.ximalaya.ting.android.host.model.share.b>() { // from class: com.ximalaya.ting.android.host.manager.share.i.5
                            @Override // com.ximalaya.ting.android.opensdk.b.c
                            /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
                            public void onSuccess(com.ximalaya.ting.android.host.model.share.b bVar2) {
                                i.this.a(bVar2, kVar);
                                i.this.a((Map<String, String>) map, bVar2, true);
                            }

                            @Override // com.ximalaya.ting.android.opensdk.b.c
                            public void onError(int i2, String str5) {
                                i.this.jo(str5);
                            }
                        });
                        return;
                    }
                    String url = kVar.ciB.getUrl();
                    try {
                        url = URLEncoder.encode(kVar.ciB.getUrl(), "utf-8");
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                    map.put("linkUrl", url);
                    try {
                        map.put("linkTitle", URLEncoder.encode(kVar.ciB.getTitle(), "utf-8"));
                    } catch (UnsupportedEncodingException e2) {
                        e2.printStackTrace();
                        map.put("linkTitle", kVar.ciB.getTitle());
                    }
                    if (!TextUtils.isEmpty(kVar.ciB.getContent())) {
                        try {
                            map.put("linkContent", URLEncoder.encode(kVar.ciB.getContent(), "utf-8"));
                        } catch (UnsupportedEncodingException e3) {
                            e3.printStackTrace();
                        }
                    }
                    try {
                        if (!TextUtils.isEmpty(kVar.ciB.getPicUrl())) {
                            map.put("linkCoverPath", URLEncoder.encode(kVar.ciB.getPicUrl(), "utf-8"));
                        }
                    } catch (UnsupportedEncodingException e4) {
                        e4.printStackTrace();
                    }
                }
                break;
        }
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        CommonRequestM.getShareContent(str2, bVar, map, new com.ximalaya.ting.android.opensdk.b.c<com.ximalaya.ting.android.host.model.share.b>() { // from class: com.ximalaya.ting.android.host.manager.share.i.6
            @Override // com.ximalaya.ting.android.opensdk.b.c
            /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
            public void onSuccess(com.ximalaya.ting.android.host.model.share.b bVar2) {
                if (i.this.aYD == null || i.this.aYD.isFinishing()) {
                    return;
                }
                i.this.a(bVar2, bVar, i);
                i.this.a(bVar2, kVar);
            }

            @Override // com.ximalaya.ting.android.opensdk.b.c
            public void onError(int i2, String str5) {
                com.ximalaya.ting.android.host.model.share.b bVar2 = new com.ximalaya.ting.android.host.model.share.b();
                bVar2.ret = -1;
                bVar2.msg = str5;
                i.this.a(bVar2, kVar);
            }
        });
    }

    public void a(com.ximalaya.ting.android.host.model.share.b bVar, k kVar) {
        this.cio = bVar;
        if (bVar == null || bVar.ret != 0 || kVar == null) {
            if (bVar != null) {
                jo(bVar.msg);
            }
            return;
        }
        bVar.shareFrom = kVar.ciK;
        bVar.thirdPartyName = kVar.ciL;
        switch (kVar.ciL) {
            case "weixin":
            case "weixinGroup":
                if (kVar.ciK == 33 || kVar.ciK == 45) {
                    new m().b(this.aYD, kVar, this.cis);
                    break;
                } else {
                    new m().b(bVar, kVar, this.aYD, this.cis);
                    break;
                }
                break;
            case "qq":
                if (kVar.ciK == 33 || kVar.ciK == 45) {
                    if (!TextUtils.isEmpty(kVar.picUrl) && kVar.auJ != null) {
                        new com.ximalaya.ting.android.host.manager.share.b().a(bVar, this.aYD, kVar.picUrl, kVar.auJ, this.cis);
                        break;
                    }
                } else {
                    new com.ximalaya.ting.android.host.manager.share.b().a(bVar, kVar, this.aYD, this.cis);
                    break;
                }
                break;
            case "qzone":
                new com.ximalaya.ting.android.host.manager.share.b().a(bVar, this.aYD, this.cis);
                break;
            case "tSina":
                new l().a(this.aYD, bVar, kVar, this.cis);
                break;
            default:
                jo("暂时不支持此分享类型！");
                break;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:95:0x08bc  */
    /* JADX WARN: Code duplicated, block: B:96:0x08e6  */
    /* JADX WARN: Instruction removed from duplicated block: B:95:0x08bc, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:96:0x08e6, please report this as an issue */
    public void a(Context context, com.ximalaya.ting.android.host.model.share.b bVar, k kVar) {
        if (bVar != null) {
            HashMap map = new HashMap();
            HashMap map2 = new HashMap();
            map.put("tpName", bVar.thirdPartyName);
            map.put("rowKey", bVar.rowKey);
            map.put("content", bVar.content + "");
            com.ximalaya.ting.android.host.xdcs.a.b bVar2 = new com.ximalaya.ting.android.host.xdcs.a.b();
            bVar2.setEventGroup("share");
            String str = bVar.thirdPartyName;
            switch (bVar.shareFrom) {
                case 11:
                case 37:
                    if (kVar.ciz != null) {
                        map.put("srcId", kVar.ciz.getDataId() + "");
                        bVar2.setItemId(kVar.ciz.getDataId() + "");
                    } else {
                        map.put("srcId", kVar.trackId + "");
                        bVar2.setItemId(kVar.trackId);
                    }
                    map.put("srcType", "7");
                    map.put("subType", "1042");
                    bVar2.setItem("track");
                    bVar2.setFunction("track");
                    break;
                case 12:
                case 36:
                    map2.put(com.ximalaya.ting.android.host.xdcs.a.b.ALBUMID, bVar.albumId);
                    if (kVar.Yi() != null) {
                        map.put("srcId", "" + kVar.Yi().getId());
                        bVar2.setItemId(kVar.Yi().getId());
                    } else {
                        map.put("srcId", "" + kVar.albumId);
                        bVar2.setItemId(kVar.albumId);
                    }
                    map.put("srcType", "6");
                    map.put("subType", "1041");
                    bVar2.setItem("album");
                    break;
                case 13:
                    map2.put("shareUid", bVar.shareUid);
                    map.put("srcId", bVar.shareUid);
                    map.put("srcType", "1");
                    map.put("subType", "1017");
                    bVar2.setItem(com.ximalaya.ting.android.host.xdcs.a.b.USER);
                    bVar2.setItemId(bVar.shareUid);
                    break;
                case 14:
                case 15:
                case 16:
                    map2.put("activityId", bVar.activityId);
                    map.put("activityId", bVar.activityId);
                    bVar2.setItem("activity");
                    bVar2.setItemId(bVar.activityId);
                    break;
                case 18:
                    map2.put("specialId", bVar.specialId);
                    map.put("specialId", bVar.specialId);
                    bVar2.setItem("subject");
                    bVar2.setItemId(bVar.specialId);
                    break;
                case 19:
                case 21:
                case 22:
                case 23:
                case 24:
                    if (kVar.ciB != null && kVar.ciB.getParams() != null) {
                        map.put("srcId", kVar.ciB.getParams().getSrcId());
                        map.put("srcType", kVar.ciB.getParams().getSrcType());
                        map.put("subType", kVar.ciB.getParams().getSubType());
                    } else {
                        map2.put("linkUrl", bVar.url);
                        map2.put("linkTitle", bVar.title);
                        map2.put("linkContent", bVar.content);
                        map2.put("linkCoverPath", bVar.picUrl);
                        map.put("linkUrl", bVar.url);
                        map.put("linkTitle", bVar.title);
                        map.put("linkContent", bVar.content);
                        map.put("linkCoverPath", bVar.picUrl);
                    }
                    break;
                case 20:
                    map2.put("device", "android");
                    map2.put(com.ximalaya.ting.android.hybridview.e.a.cHK, com.ximalaya.ting.android.host.util.a.c.getVersion(this.aYD.getApplicationContext()));
                    if (kVar != null) {
                        map2.put("rankingListId", kVar.rankingListId + "");
                        map2.put("subCategoryId", kVar.categoryId + "");
                        map2.put("target", kVar.ciC);
                        map.put("rankingListId", kVar.rankingListId + "");
                        map.put("subCategoryId", kVar.categoryId + "");
                        map.put("target", kVar.ciC);
                    }
                    map.put("device", "android");
                    map.put(com.ximalaya.ting.android.hybridview.e.a.cHK, com.ximalaya.ting.android.host.util.a.c.getVersion(this.aYD.getApplicationContext()));
                    break;
                case 26:
                    map2.put(Oauth2AccessToken.KEY_UID, "" + bVar.shareUid);
                    map.put(Oauth2AccessToken.KEY_UID, "" + bVar.shareUid);
                    break;
                case 27:
                    map.put("srcType", "59");
                    map.put("subType", "1030");
                    if (kVar != null && kVar.liveId > 0) {
                        map2.put(com.ximalaya.ting.android.host.xdcs.a.b.LIVE_ID, "" + kVar.liveId);
                        map.put("srcId", "" + kVar.liveId);
                    } else if (kVar != null && kVar.roomId > 0) {
                        map2.put(com.ximalaya.ting.android.host.xdcs.a.b.LIVE_ID, "" + kVar.roomId);
                        map.put("srcId", "" + kVar.roomId);
                    }
                    break;
                case 28:
                    if (kVar != null && TextUtils.equals("album", kVar.ciD)) {
                        map2.put(com.ximalaya.ting.android.host.xdcs.a.b.ALBUMID, "" + kVar.ciE);
                        map.put(com.ximalaya.ting.android.host.xdcs.a.b.ALBUMID, "" + kVar.ciE);
                        if (kVar != null && kVar.ciF != 0) {
                            map2.put(com.ximalaya.ting.android.host.xdcs.a.b.COUPON_ID, kVar.ciF + "");
                            map.put(com.ximalaya.ting.android.host.xdcs.a.b.COUPON_ID, kVar.ciF + "");
                        }
                    } else if (kVar != null) {
                        map2.put("couponActivityId", "" + kVar.ciE);
                        map.put("couponActivityId", "" + kVar.ciE);
                    }
                    break;
                case 29:
                    if (kVar != null) {
                        map2.put("couponActivityId", kVar.activityId + "");
                        map2.put("orderNum", kVar.ciG);
                        map.put("couponActivityId", kVar.activityId + "");
                        map.put("orderNum", kVar.ciG);
                    }
                    bVar2.setEventGroup("");
                    bVar2.setItem("redPackets");
                    bVar2.setItemId(bVar.activityId);
                    break;
                case 30:
                case 31:
                    if (kVar != null) {
                        if (bVar.shareFrom == 31) {
                            map2.put(com.ximalaya.ting.android.host.xdcs.a.b.TRACK_ID, kVar.trackId + "");
                            map.put(com.ximalaya.ting.android.host.xdcs.a.b.TRACK_ID, kVar.trackId + "");
                        } else {
                            map2.put(com.ximalaya.ting.android.host.xdcs.a.b.ALBUMID, kVar.albumId + "");
                            map.put(com.ximalaya.ting.android.host.xdcs.a.b.ALBUMID, kVar.albumId + "");
                        }
                        map2.put("type", kVar.ciH + "");
                        map.put("type", kVar.ciH + "");
                        map2.put("subtype", kVar.ciI + "");
                        map.put("subtype", kVar.ciI + "");
                    }
                    break;
                case 34:
                    if (com.ximalaya.ting.android.host.manager.a.c.SI()) {
                        map2.put("ownerId", com.ximalaya.ting.android.host.manager.a.c.getUid() + "");
                        map.put("ownerId", com.ximalaya.ting.android.host.manager.a.c.getUid() + "");
                    }
                    map2.put(com.ximalaya.ting.android.host.xdcs.a.b.ALBUMID, bVar.albumId);
                    if (kVar.Yi() != null) {
                        map.put("srcId", "" + kVar.Yi().getId());
                        bVar2.setItemId(kVar.Yi().getId());
                    } else {
                        map.put("srcId", "" + kVar.albumId);
                        bVar2.setItemId(kVar.albumId);
                    }
                    map.put("srcType", "6");
                    map.put("subType", "1041");
                    bVar2.setItem("album");
                    break;
                case 35:
                    if (kVar != null) {
                        map2.put("srcType", kVar.ciH + "");
                        map2.put("posterTemplate", kVar.ciN + "");
                        map2.put("subType", kVar.ciI + "");
                        map.put("srcType", kVar.ciH + "");
                        map.put("posterTemplate", kVar.ciN + "");
                        map.put("subType", kVar.ciI + "");
                        if (kVar.trackId > 0) {
                            map2.put(com.ximalaya.ting.android.host.xdcs.a.b.TRACK_ID, kVar.trackId + "");
                            map.put(com.ximalaya.ting.android.host.xdcs.a.b.TRACK_ID, kVar.trackId + "");
                            if (kVar.ciH == 7) {
                                map2.put("isVideo", "true");
                                map.put("isVideo", "true");
                            }
                        } else if (kVar.albumId > 0) {
                            map2.put(com.ximalaya.ting.android.host.xdcs.a.b.ALBUMID, kVar.albumId + "");
                            map.put(com.ximalaya.ting.android.host.xdcs.a.b.ALBUMID, kVar.albumId + "");
                        } else if (kVar.uid > 0) {
                            map2.put("shareUid", kVar.uid + "");
                            map.put("shareUid", kVar.uid + "");
                        }
                    }
                    break;
                case 38:
                case 49:
                    map2.put(com.ximalaya.ting.android.host.xdcs.a.b.TRACK_ID, bVar.trackId);
                    map.put(com.ximalaya.ting.android.host.xdcs.a.b.TRACK_ID, bVar.trackId);
                    map2.put("isVideo", "true");
                    map.put("isVideo", "true");
                    break;
                case 39:
                    if (kVar != null) {
                        map2.put("srcType", kVar.ciH + "");
                        map2.put("subType", kVar.ciI + "");
                        map2.put("lessonId", kVar.weikeCourseId + "");
                        map2.put("lessonType", kVar.weikeCourseType + "");
                        map.put("srcType", kVar.ciH + "");
                        map.put("subType", kVar.ciI + "");
                        map.put("lessonId", kVar.weikeCourseId + "");
                        map.put("lessonType", kVar.weikeCourseType + "");
                    }
                    break;
                case 40:
                    if (kVar != null && kVar.ciz != null) {
                        map2.put(com.ximalaya.ting.android.host.xdcs.a.b.TRACK_ID, "" + kVar.ciz.getDataId());
                        map2.put("subType", String.valueOf(1));
                        map.put(com.ximalaya.ting.android.host.xdcs.a.b.TRACK_ID, "" + kVar.ciz.getDataId());
                        map.put("subType", String.valueOf(1));
                    }
                    break;
                case 41:
                case 46:
                case 57:
                    if (kVar != null && kVar.ciz != null) {
                        map2.put(com.ximalaya.ting.android.host.xdcs.a.b.TRACK_ID, "" + kVar.ciz.getDataId());
                        map2.put("subType", String.valueOf(4));
                        map.put("subType", String.valueOf(4));
                        map.put("srcId", kVar.ciz.getDataId() + "");
                        map.put("srcType", "7");
                    }
                    break;
                case 42:
                    map.put("subType", "1026");
                    map.put("srcType", "13");
                    map.put("srcId", kVar.communityId + "");
                    break;
                case 45:
                    if (kVar != null) {
                        map2.put("srcType", kVar.ciH + "");
                        map.put("srcType", kVar.ciH + "");
                        map2.put("subType", kVar.ciI + "");
                        map.put("subType", kVar.ciI + "");
                    }
                    break;
                case 51:
                    bVar2.setItem(com.ximalaya.ting.android.host.xdcs.a.b.LOCALTING);
                    if (kVar != null) {
                        bVar2.setItemId(kVar.ciO);
                        map.put("subType", "1027");
                        map.put("srcType", "12");
                        map.put("srcCode", kVar.ciO);
                    }
                    if (bVar != null) {
                        if (IShareDstType.SHARE_TYPE_SINA_WB.equals(str)) {
                            str = "weibo";
                        }
                        if (IShareDstType.SHARE_TYPE_QZONE.equals(str)) {
                            str = "qqZone";
                        }
                    }
                    break;
                case 52:
                    map.put("srcType", "15");
                    map.put("subType", "1024");
                    if (kVar != null) {
                        map.put(com.ximalaya.ting.android.host.xdcs.a.b.ALBUMID, kVar.feedId + "");
                    }
                    break;
                case 54:
                    map.put("srcType", "61");
                    map.put("subType", "1023");
                    map.put("srcId", kVar.radioId + "");
                    break;
                case 55:
                    map.put("srcType", "16");
                    map.put("subType", "1025");
                    map.put("srcId", kVar.topicId + "");
                    break;
                case 56:
                    map.put("srcType", "62");
                    map.put("subType", "1033");
                    map.put("srcId", kVar.topicId + "");
                    break;
            }
            bVar2.setShareType(str).statIting("lite-event", "share");
            switch (bVar.shareFrom) {
                case 11:
                case 12:
                case 13:
                case 23:
                case 27:
                case 30:
                case 34:
                case 36:
                case 37:
                case 41:
                case 42:
                case 46:
                case 50:
                case 51:
                case 52:
                case 54:
                case 55:
                case 56:
                case 57:
                    a((Map<String, String>) map, bVar, false);
                    break;
                default:
                    CommonRequestM.startShare(map, new com.ximalaya.ting.android.opensdk.b.c<Boolean>() { // from class: com.ximalaya.ting.android.host.manager.share.i.7
                        @Override // com.ximalaya.ting.android.opensdk.b.c
                        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
                        public void onSuccess(Boolean bool) {
                        }

                        @Override // com.ximalaya.ting.android.opensdk.b.c
                        public void onError(int i, String str2) {
                        }
                    });
                    break;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(Map<String, String> map, com.ximalaya.ting.android.host.model.share.b bVar, boolean z) {
        if (map.isEmpty() || bVar == null) {
            return;
        }
        if (z) {
            map.put("shareStatus", com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT);
            map.put("rowKey", bVar.rowKey);
            map.put("content", bVar.content + "");
        } else {
            map.put("shareStatus", "1");
        }
        map.put(com.ximalaya.ting.android.hybridview.e.a.a.cIe, CommonRequestM.genSignature(this.aYD, map));
        CommonRequestM.startShareNew(map, new com.ximalaya.ting.android.opensdk.b.c<Boolean>() { // from class: com.ximalaya.ting.android.host.manager.share.i.8
            @Override // com.ximalaya.ting.android.opensdk.b.c
            /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
            public void onSuccess(Boolean bool) {
            }

            @Override // com.ximalaya.ting.android.opensdk.b.c
            public void onError(int i, String str) {
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(com.ximalaya.ting.android.host.model.share.b bVar, com.ximalaya.ting.android.host.model.share.b bVar2, int i) {
        bVar.activityId = bVar2.activityId;
        bVar.albumId = bVar2.albumId;
        bVar.shareUid = bVar2.shareUid;
        bVar.specialId = bVar2.specialId;
        bVar.thirdPartyName = bVar2.thirdPartyName;
        bVar.trackId = bVar2.trackId;
        bVar.shareFrom = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void jo(String str) {
        if (str == null) {
            str = "分享失败！";
        }
        com.ximalaya.ting.android.framework.g.g.fz(str);
        com.ximalaya.ting.android.host.manager.f.Sq().i(this.cin.ciL, false);
    }

    public abstract class c implements IShareResultCallBack {
        public c() {
        }

        private void Yh() {
            ((j) com.ximalaya.ting.android.routeservice.a.arl().x(j.class)).releaseShareTypeCallback(i.this.cip);
        }

        @Override // com.ximalaya.ting.android.shareservice.base.IShareResultCallBack
        public void onShareSuccess() {
            Yh();
        }

        @Override // com.ximalaya.ting.android.shareservice.base.IShareResultCallBack
        public void onShareFail(ShareFailMsg shareFailMsg) {
            Yh();
        }
    }
}
