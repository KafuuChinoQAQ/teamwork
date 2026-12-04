package com.ximalaya.ting.android.host.manager.share;

import android.app.Activity;
import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.provider.MediaStore;
import android.text.TextUtils;
import com.coloros.mcssdk.mode.Message;
import com.ximalaya.ting.android.host.util.p;
import com.ximalaya.ting.android.shareservice.base.ISDKShareLifeCycleListener;
import com.ximalaya.ting.android.shareservice.base.IShareDstType;
import java.io.File;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public class b implements ISDKShareLifeCycleListener {
    private static com.tencent.tauth.b chs;

    private int jm(String str) {
        return IShareDstType.SHARE_TYPE_QQ.equals(str) ? 0 : 1;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:84:0x029c  */
    /* JADX WARN: Code duplicated, block: B:85:0x02b5  */
    /* JADX WARN: Code duplicated, block: B:88:0x02c4  */
    /* JADX WARN: Code duplicated, block: B:89:0x02cd  */
    /* JADX WARN: Instruction removed from duplicated block: B:84:0x029c, please report this as an issue */
    public void a(com.ximalaya.ting.android.host.model.share.b bVar, k kVar, Activity activity, i.c cVar) {
        if (kVar == null || bVar == null || activity == null || activity.isFinishing()) {
            return;
        }
        int i = kVar.ciK;
        com.ximalaya.ting.android.shareservice.d.a aVar = new com.ximalaya.ting.android.shareservice.d.a(jm(kVar.ciL));
        Bundle bundle = new Bundle();
        if (i != 35) {
            if (!TextUtils.isEmpty(bVar.picUrl)) {
                bundle.putString("imageUrl", bVar.picUrl + "");
            }
            bundle.putString("targetUrl", bVar.url + "");
        }
        bundle.putInt("req_type", 1);
        bVar.shareFrom = i;
        switch (i) {
            case 11:
            case 37:
            case 50:
            case 53:
                if (kVar.ciz != null) {
                    bundle.putInt("req_type", 2);
                    if (!TextUtils.isEmpty(bVar.audioUrl)) {
                        bundle.putString("audio_url", bVar.audioUrl);
                    }
                    bundle.putString(Message.TITLE, bVar.title);
                    bundle.putString("summary", bVar.content);
                }
                break;
            case 12:
            case 13:
            case 36:
                bundle.putString(Message.TITLE, bVar.title);
                bundle.putString("summary", bVar.content);
                break;
            case 14:
                if (TextUtils.isEmpty(bVar.title)) {
                    bundle.putString(Message.TITLE, "活动");
                } else {
                    bundle.putString(Message.TITLE, bVar.title + "");
                }
                if (!TextUtils.isEmpty(bVar.content)) {
                    bundle.putString("summary", bVar.content);
                } else {
                    bundle.putString("summary", "快来参加活动吧- -！");
                }
                break;
            case 15:
                if (TextUtils.isEmpty(bVar.title)) {
                    bundle.putString(Message.TITLE, "活动");
                } else {
                    bundle.putString(Message.TITLE, bVar.title + "");
                }
                if (!TextUtils.isEmpty(bVar.content)) {
                    bundle.putString("summary", bVar.content);
                } else {
                    bundle.putString("summary", "赞！一起帮我给声音投个票!");
                }
                break;
            case 16:
                if (TextUtils.isEmpty(bVar.title)) {
                    bundle.putString(Message.TITLE, "活动");
                } else {
                    bundle.putString(Message.TITLE, bVar.title + "");
                }
                if (!TextUtils.isEmpty(bVar.content)) {
                    bundle.putString("summary", bVar.content);
                } else {
                    bundle.putString("summary", "我正在听，快来看看吧！");
                }
                break;
            case 17:
                if (TextUtils.isEmpty(bVar.title)) {
                    bundle.putString(Message.TITLE, "听单");
                } else {
                    bundle.putString(Message.TITLE, bVar.title + "");
                }
                if (!TextUtils.isEmpty(bVar.content)) {
                    bundle.putString("summary", bVar.content);
                } else {
                    bundle.putString("summary", "我正在听，快来看看吧！");
                }
                break;
            case 18:
                if (TextUtils.isEmpty(bVar.title)) {
                    bundle.putString(Message.TITLE, "听单");
                } else {
                    bundle.putString(Message.TITLE, bVar.title + "");
                }
                if (!TextUtils.isEmpty(bVar.content)) {
                    bundle.putString("summary", bVar.content);
                } else {
                    bundle.putString("summary", "我正在听，快来看看吧！");
                }
                break;
            case 19:
            case 20:
            case 24:
            case 27:
            case 30:
            case 31:
            case 34:
            case 47:
            case 51:
                if (TextUtils.isEmpty(bVar.title)) {
                    bundle.putString(Message.TITLE, "来自喜马拉雅的分享");
                } else {
                    bundle.putString(Message.TITLE, bVar.title + "");
                }
                if (!TextUtils.isEmpty(bVar.content)) {
                    bundle.putString("summary", bVar.content);
                } else {
                    bundle.putString("summary", "");
                }
                break;
            case 21:
                if (TextUtils.isEmpty(bVar.title)) {
                    bundle.putString(Message.TITLE, "音乐");
                } else {
                    bundle.putString(Message.TITLE, bVar.title + "");
                }
                if (!TextUtils.isEmpty(bVar.content)) {
                    bundle.putString("summary", bVar.content);
                } else {
                    bundle.putString("summary", "音乐分享");
                }
                break;
            case 22:
                if (TextUtils.isEmpty(bVar.title)) {
                    bundle.putString(Message.TITLE, "视频");
                } else {
                    bundle.putString(Message.TITLE, bVar.title + "");
                }
                if (!TextUtils.isEmpty(bVar.content)) {
                    bundle.putString("summary", bVar.content);
                } else {
                    bundle.putString("summary", "视频分享");
                }
                break;
            case 23:
            case 25:
                if (TextUtils.isEmpty(bVar.title)) {
                    bundle.putString(Message.TITLE, "链接");
                } else {
                    bundle.putString(Message.TITLE, bVar.title + "");
                }
                if (!TextUtils.isEmpty(bVar.content)) {
                    bundle.putString("summary", bVar.content);
                } else {
                    bundle.putString("summary", "链接分享");
                }
                break;
            case 26:
                if (TextUtils.isEmpty(bVar.title)) {
                    bundle.putString(Message.TITLE, "付费会员");
                } else {
                    bundle.putString(Message.TITLE, bVar.title + "");
                }
                if (!TextUtils.isEmpty(bVar.content)) {
                    bundle.putString("summary", bVar.content);
                } else {
                    bundle.putString("summary", "付费会员分享");
                }
                if (TextUtils.isEmpty(bVar.title)) {
                    bundle.putString(Message.TITLE, "图片");
                } else {
                    bundle.putString(Message.TITLE, bVar.title + "");
                }
                if (!TextUtils.isEmpty(bVar.content)) {
                    bundle.putString("summary", bVar.content);
                } else {
                    bundle.putString("summary", "图片分享");
                }
                break;
            case 33:
                if (TextUtils.isEmpty(bVar.title)) {
                    bundle.putString(Message.TITLE, bVar.title + "");
                } else {
                    bundle.putString(Message.TITLE, "图片");
                }
                if (!TextUtils.isEmpty(bVar.content)) {
                    bundle.putString("summary", bVar.content);
                } else {
                    bundle.putString("summary", "图片分享");
                }
                break;
            case 35:
                bundle.putString("imageLocalUrl", kVar.picUrl);
                bundle.putInt("req_type", 5);
                break;
            case 38:
            case 49:
                bundle.putString(Message.TITLE, kVar.ciz.getTrackTitle() + "");
                if (kVar.ciz != null && kVar.ciz.getAnnouncer() != null) {
                    if (TextUtils.isEmpty(kVar.ciz.getAnnouncer().getNickname())) {
                        bundle.putString("summary", kVar.ciz.getTrackTitle() + "");
                    } else {
                        bundle.putString("summary", kVar.ciz.getAnnouncer().getNickname() + "");
                    }
                }
                break;
            case 41:
            case 46:
            case 57:
                String trackTitle = bVar.title;
                String nickname = bVar.nickname;
                String str = bVar.content;
                String coverUrlLarge = bVar.picUrl;
                if (kVar.ciz != null) {
                    bundle.putInt("req_type", 2);
                    if (!TextUtils.isEmpty(bVar.audioUrl)) {
                        bundle.putString("audio_url", bVar.audioUrl);
                    }
                    if (TextUtils.isEmpty(trackTitle)) {
                        trackTitle = kVar.ciz.getTrackTitle();
                    }
                    if (TextUtils.isEmpty(nickname)) {
                        nickname = kVar.ciz.getAnnouncer() != null ? kVar.ciz.getAnnouncer().getNickname() : null;
                    }
                    if (TextUtils.isEmpty(coverUrlLarge)) {
                        coverUrlLarge = kVar.ciz.getCoverUrlMiddle();
                    }
                    if (TextUtils.isEmpty(coverUrlLarge)) {
                        coverUrlLarge = kVar.ciz.getCoverUrlSmall();
                    }
                    if (TextUtils.isEmpty(coverUrlLarge)) {
                        coverUrlLarge = kVar.ciz.getCoverUrlLarge();
                    }
                }
                if (!TextUtils.isEmpty(str)) {
                    nickname = str;
                }
                bundle.putString(Message.TITLE, trackTitle);
                bundle.putString("summary", nickname);
                bundle.putString("imageUrl", coverUrlLarge);
                break;
            case 42:
            case 43:
            case 52:
                if (!TextUtils.isEmpty(bVar.title)) {
                    bundle.putString(Message.TITLE, bVar.title + "");
                }
                if (!TextUtils.isEmpty(bVar.content)) {
                    bundle.putString("summary", bVar.content + "");
                }
                break;
            case 54:
                if (!TextUtils.isEmpty(bVar.title)) {
                    bundle.putString(Message.TITLE, bVar.title + "");
                }
                if (!TextUtils.isEmpty(bVar.content)) {
                    bundle.putString("summary", bVar.content + "");
                }
                break;
            case 55:
            case 56:
                if (TextUtils.isEmpty(bVar.title)) {
                    bundle.putString(Message.TITLE, kVar.title + "");
                } else {
                    bundle.putString(Message.TITLE, bVar.title + "");
                }
                if (!TextUtils.isEmpty(bVar.content)) {
                    bundle.putString("summary", bVar.content + "");
                }
                break;
        }
        bundle.putString("appName", "喜马拉雅");
        aVar.setBundle(bundle);
        aVar.a(this);
        ((j) com.ximalaya.ting.android.routeservice.a.arl().x(j.class)).share(kVar.ciL, activity, aVar, cVar);
    }

    public void a(com.ximalaya.ting.android.host.model.share.b bVar, Activity activity, i.c cVar) {
        Bundle bundle = new Bundle();
        com.ximalaya.ting.android.shareservice.d.a aVar = new com.ximalaya.ting.android.shareservice.d.a(jm(bVar.thirdPartyName));
        bundle.putInt("req_type", 1);
        if (!TextUtils.isEmpty(bVar.title)) {
            bundle.putString(Message.TITLE, bVar.title);
            bundle.putString("summary", bVar.content);
        } else {
            bundle.putString(Message.TITLE, bVar.content);
        }
        bundle.putString("targetUrl", bVar.url);
        ArrayList<String> arrayList = new ArrayList<>();
        if (!TextUtils.isEmpty(bVar.picUrl)) {
            arrayList.add(bVar.picUrl);
        } else {
            arrayList.add("http://s1.xmcdn.com/css/img/common/track_640.jpg");
        }
        bundle.putStringArrayList("imageUrl", arrayList);
        aVar.setBundle(bundle);
        aVar.a(this);
        ((j) com.ximalaya.ting.android.routeservice.a.arl().x(j.class)).share(bVar.thirdPartyName, activity, aVar, cVar);
    }

    public void a(com.ximalaya.ting.android.host.model.share.b bVar, Activity activity, String str, Bitmap bitmap, i.c cVar) {
        String strFF = com.ximalaya.ting.android.framework.g.k.fF(str);
        String str2 = p.ZA().JN() + "/" + strFF;
        if (new File(str2).exists()) {
            a(bVar, activity, str2, cVar);
            return;
        }
        File fileFD = com.ximalaya.ting.android.framework.g.k.fD(str2);
        try {
            com.ximalaya.ting.android.framework.g.c.bvZ = 100;
            boolean zB = com.ximalaya.ting.android.framework.g.c.b(bitmap, str2, strFF);
            com.ximalaya.ting.android.framework.g.c.bvZ = 70;
            if (zB) {
                MediaStore.Images.Media.insertImage(activity.getContentResolver(), fileFD.getAbsolutePath(), "喜马拉雅", "");
                activity.sendBroadcast(new Intent("android.intent.action.MEDIA_SCANNER_SCAN_FILE", com.ximalaya.ting.android.framework.g.j.fromFile(fileFD)));
                a(bVar, activity, fileFD.getAbsolutePath(), cVar);
            }
        } catch (Exception unused) {
        }
    }

    private void a(com.ximalaya.ting.android.host.model.share.b bVar, Activity activity, String str, i.c cVar) {
        Bundle bundle = new Bundle();
        bundle.putInt("req_type", 5);
        bundle.putString("imageLocalUrl", str);
        bundle.putString("appName", "喜马拉雅");
        bundle.putInt("cflag", 2);
        com.ximalaya.ting.android.shareservice.d.a aVar = new com.ximalaya.ting.android.shareservice.d.a(jm(bVar.thirdPartyName));
        aVar.setBundle(bundle);
        aVar.a(this);
        ((j) com.ximalaya.ting.android.routeservice.a.arl().x(j.class)).share(bVar.thirdPartyName, activity, aVar, cVar);
    }

    public static com.tencent.tauth.b Yb() {
        return chs;
    }

    @Override // com.ximalaya.ting.android.shareservice.base.ISDKShareLifeCycleListener
    public void setTencentIUIListener(com.tencent.tauth.b bVar) {
        chs = bVar;
    }
}
