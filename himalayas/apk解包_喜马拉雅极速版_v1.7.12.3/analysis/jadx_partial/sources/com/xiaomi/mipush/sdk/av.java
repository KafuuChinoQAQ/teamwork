package com.xiaomi.mipush.sdk;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageInfo;
import android.content.pm.ServiceInfo;
import android.net.Uri;
import android.text.TextUtils;
import com.xiaomi.push.Cif;
import com.xiaomi.push.bk;
import com.xiaomi.push.da;
import com.xiaomi.push.eu;
import com.xiaomi.push.ev;
import com.xiaomi.push.fa;
import com.xiaomi.push.hg;
import com.xiaomi.push.hl;
import com.xiaomi.push.hq;
import com.xiaomi.push.hs;
import com.xiaomi.push.ht;
import com.xiaomi.push.hu;
import com.xiaomi.push.hw;
import com.xiaomi.push.hx;
import com.xiaomi.push.ib;
import com.xiaomi.push.ic;
import com.xiaomi.push.id;
import com.xiaomi.push.ie;
import com.xiaomi.push.ih;
import com.xiaomi.push.ij;
import com.xiaomi.push.il;
import com.xiaomi.push.in;
import com.xiaomi.push.ip;
import com.xiaomi.push.iq;
import com.xiaomi.push.ir;
import com.xiaomi.push.iw;
import com.ximalaya.ting.android.firework.model.FireworkData;
import java.net.MalformedURLException;
import java.net.URISyntaxException;
import java.net.URL;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.TimeZone;

/* JADX INFO: loaded from: classes.dex */
public class av {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static av f4432a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static Object f62a = new Object();

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static Queue<String> f63a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private Context f64a;

    private av(Context context) {
        this.f64a = context.getApplicationContext();
        if (this.f64a == null) {
            this.f64a = context;
        }
    }

    /* JADX WARN: Code duplicated, block: B:60:0x0144  */
    public static Intent a(Context context, String str, Map<String, String> map) {
        Intent launchIntentForPackage;
        String str2;
        StringBuilder sb;
        String message;
        if (map != null && map.containsKey("notify_effect")) {
            String str3 = map.get("notify_effect");
            int i = -1;
            String str4 = map.get("intent_flag");
            try {
                if (!TextUtils.isEmpty(str4)) {
                    i = Integer.parseInt(str4);
                }
            } catch (NumberFormatException e) {
                com.xiaomi.channel.commonutils.logger.b.d("Cause by intent_flag: " + e.getMessage());
            }
            if (com.xiaomi.push.service.ap.f4882a.equals(str3)) {
                try {
                    launchIntentForPackage = context.getPackageManager().getLaunchIntentForPackage(str);
                } catch (Exception e2) {
                    com.xiaomi.channel.commonutils.logger.b.d("Cause: " + e2.getMessage());
                    launchIntentForPackage = null;
                }
            } else if (com.xiaomi.push.service.ap.f4883b.equals(str3)) {
                if (map.containsKey("intent_uri")) {
                    String str5 = map.get("intent_uri");
                    if (str5 != null) {
                        try {
                            launchIntentForPackage = Intent.parseUri(str5, 1);
                            try {
                                launchIntentForPackage.setPackage(str);
                            } catch (URISyntaxException e3) {
                                e = e3;
                                sb = new StringBuilder();
                                sb.append("Cause: ");
                                message = e.getMessage();
                                sb.append(message);
                                com.xiaomi.channel.commonutils.logger.b.d(sb.toString());
                            }
                        } catch (URISyntaxException e4) {
                            e = e4;
                            launchIntentForPackage = null;
                        }
                    } else {
                        launchIntentForPackage = null;
                    }
                } else if (map.containsKey("class_name")) {
                    String str6 = map.get("class_name");
                    Intent intent = new Intent();
                    intent.setComponent(new ComponentName(str, str6));
                    launchIntentForPackage = intent;
                } else {
                    launchIntentForPackage = null;
                }
            } else if (!com.xiaomi.push.service.ap.c.equals(str3) || (str2 = map.get("web_uri")) == null) {
                launchIntentForPackage = null;
            } else {
                String strTrim = str2.trim();
                if (!strTrim.startsWith("http://") && !strTrim.startsWith("https://")) {
                    strTrim = "http://" + strTrim;
                }
                try {
                    String protocol = new URL(strTrim).getProtocol();
                    if ("http".equals(protocol) || "https".equals(protocol)) {
                        launchIntentForPackage = new Intent("android.intent.action.VIEW");
                        try {
                            launchIntentForPackage.setData(Uri.parse(strTrim));
                        } catch (MalformedURLException e5) {
                            e = e5;
                            sb = new StringBuilder();
                            sb.append("Cause: ");
                            message = e.getMessage();
                            sb.append(message);
                            com.xiaomi.channel.commonutils.logger.b.d(sb.toString());
                        }
                    } else {
                        launchIntentForPackage = null;
                    }
                } catch (MalformedURLException e6) {
                    e = e6;
                    launchIntentForPackage = null;
                }
            }
            if (launchIntentForPackage != null) {
                if (i >= 0) {
                    launchIntentForPackage.setFlags(i);
                }
                launchIntentForPackage.addFlags(268435456);
                try {
                    if (context.getPackageManager().resolveActivity(launchIntentForPackage, 65536) != null) {
                        return launchIntentForPackage;
                    }
                    com.xiaomi.channel.commonutils.logger.b.m17a("not resolve activity:" + launchIntentForPackage);
                } catch (Exception e7) {
                    com.xiaomi.channel.commonutils.logger.b.d("Cause: " + e7.getMessage());
                }
            }
        }
        return null;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:43:0x013c  */
    private PushMessageHandler.a a(ic icVar, boolean z, byte[] bArr, String str, int i) {
        ev evVarA;
        String packageName;
        String strM282a;
        int i2;
        String str2;
        MiPushMessage miPushMessage = null;
        miPushMessage = null;
        miPushMessage = null;
        miPushMessage = null;
        miPushMessage = null;
        miPushMessage = null;
        miPushMessage = null;
        miPushMessage = null;
        miPushMessage = null;
        miPushMessage = null;
        miPushMessage = null;
        miPushMessage = null;
        miPushMessage = null;
        miPushMessage = null;
        miPushMessage = null;
        miPushMessage = null;
        miPushMessage = null;
        miPushMessage = null;
        miPushMessage = null;
        miPushMessage = null;
        miPushMessage = null;
        miPushMessage = null;
        miPushMessage = null;
        miPushMessage = null;
        miPushMessage = null;
        miPushMessage = null;
        miPushMessage = null;
        miPushMessage = null;
        miPushMessage = null;
        miPushMessage = null;
        miPushMessage = null;
        ArrayList arrayList = null;
        ArrayList arrayList2 = null;
        miPushMessage = null;
        ArrayList arrayList3 = null;
        miPushMessage = null;
        try {
            ir irVarA = ar.a(this.f64a, icVar);
            if (irVarA == null) {
                com.xiaomi.channel.commonutils.logger.b.d("receiving an un-recognized message. " + icVar.f632a);
                ev.a(this.f64a).b(this.f64a.getPackageName(), eu.m282a(i), str, "receiving an un-recognized message.");
                return null;
            }
            hg hgVarA = icVar.a();
            com.xiaomi.channel.commonutils.logger.b.m17a("processing a message, action=" + hgVarA);
            switch (ax.f4434a[hgVarA.ordinal()]) {
                case 1:
                    if (d.m55a(this.f64a).m65d() && !z) {
                        com.xiaomi.channel.commonutils.logger.b.m17a("receive a message in pause state. drop it");
                        ev.a(this.f64a).a(this.f64a.getPackageName(), eu.m282a(i), str, "receive a message in pause state. drop it");
                        return null;
                    }
                    ij ijVar = (ij) irVarA;
                    hs hsVarA = ijVar.a();
                    if (hsVarA == null) {
                        com.xiaomi.channel.commonutils.logger.b.d("receive an empty message without push content, drop it");
                        ev.a(this.f64a).b(this.f64a.getPackageName(), eu.m282a(i), str, "receive an empty message without push content, drop it");
                        return null;
                    }
                    if (z) {
                        if (com.xiaomi.push.service.z.m582a(icVar)) {
                            MiPushClient.reportIgnoreRegMessageClicked(this.f64a, hsVarA.m385a(), icVar.m428a(), icVar.f639b, hsVarA.b());
                        } else {
                            MiPushClient.reportMessageClicked(this.f64a, hsVarA.m385a(), icVar.m428a(), hsVarA.b());
                        }
                    }
                    if (!z) {
                        if (!TextUtils.isEmpty(ijVar.d()) && MiPushClient.aliasSetTime(this.f64a, ijVar.d()) < 0) {
                            MiPushClient.addAlias(this.f64a, ijVar.d());
                        } else if (!TextUtils.isEmpty(ijVar.c()) && MiPushClient.topicSubscribedTime(this.f64a, ijVar.c()) < 0) {
                            MiPushClient.addTopic(this.f64a, ijVar.c());
                        }
                    }
                    String strM385a = (icVar.f633a == null || icVar.f633a.m394a() == null) ? null : icVar.f633a.f546a.get("jobkey");
                    if (TextUtils.isEmpty(strM385a)) {
                        strM385a = hsVarA.m385a();
                    }
                    if (z || !m34a(this.f64a, strM385a)) {
                        MiPushMessage miPushMessageGenerateMessage = PushMessageHelper.generateMessage(ijVar, icVar.m428a(), z);
                        if (miPushMessageGenerateMessage.getPassThrough() == 0 && !z && com.xiaomi.push.service.z.m584a(miPushMessageGenerateMessage.getExtra())) {
                            com.xiaomi.push.service.z.m578a(this.f64a, icVar, bArr);
                            return null;
                        }
                        com.xiaomi.channel.commonutils.logger.b.m17a("receive a message, msgid=" + hsVarA.m385a() + ", jobkey=" + strM385a);
                        if (z && miPushMessageGenerateMessage.getExtra() != null && miPushMessageGenerateMessage.getExtra().containsKey("notify_effect")) {
                            Map<String, String> extra = miPushMessageGenerateMessage.getExtra();
                            String str3 = extra.get("notify_effect");
                            if (com.xiaomi.push.service.z.m582a(icVar)) {
                                Intent intentA = a(this.f64a, icVar.f639b, extra);
                                intentA.putExtra("eventMessageType", i);
                                intentA.putExtra("messageId", str);
                                if (intentA == null) {
                                    com.xiaomi.channel.commonutils.logger.b.m17a("Getting Intent fail from ignore reg message. ");
                                    ev.a(this.f64a).b(this.f64a.getPackageName(), eu.m282a(i), str, "Getting Intent fail from ignore reg message.");
                                    return null;
                                }
                                String strC = hsVarA.c();
                                if (!TextUtils.isEmpty(strC)) {
                                    intentA.putExtra("payload", strC);
                                }
                                this.f64a.startActivity(intentA);
                                ev.a(this.f64a).a(this.f64a.getPackageName(), eu.m282a(i), str, 3006, "business message is clicked typeId " + str3);
                            } else {
                                Context context = this.f64a;
                                Intent intentA2 = a(context, context.getPackageName(), extra);
                                if (intentA2 != null) {
                                    if (!str3.equals(com.xiaomi.push.service.ap.c)) {
                                        intentA2.putExtra(PushMessageHelper.KEY_MESSAGE, miPushMessageGenerateMessage);
                                        intentA2.putExtra("eventMessageType", i);
                                        intentA2.putExtra("messageId", str);
                                    }
                                    this.f64a.startActivity(intentA2);
                                    com.xiaomi.channel.commonutils.logger.b.m17a("start activity succ");
                                    ev.a(this.f64a).a(this.f64a.getPackageName(), eu.m282a(i), str, 1006, "notification message is clicked typeId " + str3);
                                    if (str3.equals(com.xiaomi.push.service.ap.c)) {
                                        ev.a(this.f64a).a(this.f64a.getPackageName(), eu.m282a(i), str, "try open web page typeId " + str3);
                                    }
                                }
                            }
                            return null;
                        }
                        miPushMessage = miPushMessageGenerateMessage;
                    } else {
                        com.xiaomi.channel.commonutils.logger.b.m17a("drop a duplicate message, key=" + strM385a);
                        ev.a(this.f64a).c(this.f64a.getPackageName(), eu.m282a(i), str, "drop a duplicate message, key=" + strM385a);
                    }
                    if (icVar.m428a() == null && !z) {
                        a(ijVar, icVar);
                    }
                    return miPushMessage;
                case 2:
                    ih ihVar = (ih) irVarA;
                    String str4 = d.m55a(this.f64a).f82a;
                    if (TextUtils.isEmpty(str4) || !TextUtils.equals(str4, ihVar.m456a())) {
                        com.xiaomi.channel.commonutils.logger.b.m17a("bad Registration result:");
                        ev.a(this.f64a).b(this.f64a.getPackageName(), eu.m282a(i), str, "bad Registration result:");
                        return null;
                    }
                    d.m55a(this.f64a).f82a = null;
                    if (ihVar.f694a == 0) {
                        d.m55a(this.f64a).b(ihVar.f704e, ihVar.f705f, ihVar.f711l);
                        evVarA = ev.a(this.f64a);
                        packageName = this.f64a.getPackageName();
                        strM282a = eu.m282a(i);
                        i2 = 6006;
                        str2 = "receive register result success";
                    } else {
                        evVarA = ev.a(this.f64a);
                        packageName = this.f64a.getPackageName();
                        strM282a = eu.m282a(i);
                        i2 = 6006;
                        str2 = "receive register result fail";
                    }
                    evVarA.a(packageName, strM282a, str, i2, str2);
                    if (!TextUtils.isEmpty(ihVar.f704e)) {
                        arrayList3 = new ArrayList();
                        arrayList3.add(ihVar.f704e);
                    }
                    MiPushCommandMessage miPushCommandMessageGenerateCommandMessage = PushMessageHelper.generateCommandMessage(fa.COMMAND_REGISTER.f354a, arrayList3, ihVar.f694a, ihVar.f703d, null);
                    ay.a(this.f64a).m51d();
                    return miPushCommandMessageGenerateCommandMessage;
                case 3:
                    if (((in) irVarA).f770a == 0) {
                        d.m55a(this.f64a).m57a();
                        MiPushClient.clearExtras(this.f64a);
                    }
                    PushMessageHandler.a();
                    return miPushMessage;
                case 4:
                    il ilVar = (il) irVarA;
                    if (ilVar.f745a == 0) {
                        MiPushClient.addTopic(this.f64a, ilVar.a());
                    }
                    if (!TextUtils.isEmpty(ilVar.a())) {
                        arrayList2 = new ArrayList();
                        arrayList2.add(ilVar.a());
                    }
                    return PushMessageHelper.generateCommandMessage(fa.COMMAND_SUBSCRIBE_TOPIC.f354a, arrayList2, ilVar.f745a, ilVar.f751d, ilVar.b());
                case 5:
                    ip ipVar = (ip) irVarA;
                    if (ipVar.f790a == 0) {
                        MiPushClient.removeTopic(this.f64a, ipVar.a());
                    }
                    if (!TextUtils.isEmpty(ipVar.a())) {
                        arrayList = new ArrayList();
                        arrayList.add(ipVar.a());
                    }
                    return PushMessageHelper.generateCommandMessage(fa.COMMAND_UNSUBSCRIBE_TOPIC.f354a, arrayList, ipVar.f790a, ipVar.f796d, ipVar.b());
                case 6:
                    da.a(this.f64a.getPackageName(), this.f64a, irVarA, hg.Command, bArr.length);
                    ib ibVar = (ib) irVarA;
                    String strA = ibVar.a();
                    List<String> listM423a = ibVar.m423a();
                    if (ibVar.f620a == 0) {
                        if (TextUtils.equals(strA, fa.COMMAND_SET_ACCEPT_TIME.f354a) && listM423a != null && listM423a.size() > 1) {
                            MiPushClient.addAcceptTime(this.f64a, listM423a.get(0), listM423a.get(1));
                            if ("00:00".equals(listM423a.get(0)) && "00:00".equals(listM423a.get(1))) {
                                d.m55a(this.f64a).a(true);
                            } else {
                                d.m55a(this.f64a).a(false);
                            }
                            listM423a = a(TimeZone.getTimeZone("GMT+08"), TimeZone.getDefault(), listM423a);
                        } else if (TextUtils.equals(strA, fa.COMMAND_SET_ALIAS.f354a) && listM423a != null && listM423a.size() > 0) {
                            MiPushClient.addAlias(this.f64a, listM423a.get(0));
                        } else if (TextUtils.equals(strA, fa.COMMAND_UNSET_ALIAS.f354a) && listM423a != null && listM423a.size() > 0) {
                            MiPushClient.removeAlias(this.f64a, listM423a.get(0));
                        } else if (TextUtils.equals(strA, fa.COMMAND_SET_ACCOUNT.f354a) && listM423a != null && listM423a.size() > 0) {
                            MiPushClient.addAccount(this.f64a, listM423a.get(0));
                        } else if (TextUtils.equals(strA, fa.COMMAND_UNSET_ACCOUNT.f354a) && listM423a != null && listM423a.size() > 0) {
                            MiPushClient.removeAccount(this.f64a, listM423a.get(0));
                        } else if (TextUtils.equals(strA, fa.COMMAND_CHK_VDEVID.f354a)) {
                            if (listM423a != null && listM423a.size() > 0) {
                                com.xiaomi.push.i.a(this.f64a, listM423a.get(0));
                            }
                            return null;
                        }
                    }
                    return PushMessageHelper.generateCommandMessage(strA, listM423a, ibVar.f620a, ibVar.f628d, ibVar.b());
                case 7:
                    da.a(this.f64a.getPackageName(), this.f64a, irVarA, hg.Notification, bArr.length);
                    if (!(irVarA instanceof hx)) {
                        if (irVarA instanceof Cif) {
                            Cif cif = (Cif) irVarA;
                            if ("registration id expired".equalsIgnoreCase(cif.f656d)) {
                                List<String> allAlias = MiPushClient.getAllAlias(this.f64a);
                                List<String> allTopic = MiPushClient.getAllTopic(this.f64a);
                                List<String> allUserAccount = MiPushClient.getAllUserAccount(this.f64a);
                                String acceptTime = MiPushClient.getAcceptTime(this.f64a);
                                MiPushClient.reInitialize(this.f64a, hu.RegIdExpired);
                                for (String str5 : allAlias) {
                                    MiPushClient.removeAlias(this.f64a, str5);
                                    MiPushClient.setAlias(this.f64a, str5, null);
                                }
                                for (String str6 : allTopic) {
                                    MiPushClient.removeTopic(this.f64a, str6);
                                    MiPushClient.subscribe(this.f64a, str6, null);
                                }
                                for (String str7 : allUserAccount) {
                                    MiPushClient.removeAccount(this.f64a, str7);
                                    MiPushClient.setUserAccount(this.f64a, str7, null);
                                }
                                String[] strArrSplit = acceptTime.split(Constants.ACCEPT_TIME_SEPARATOR_SP);
                                if (strArrSplit.length == 2) {
                                    MiPushClient.removeAcceptTime(this.f64a);
                                    MiPushClient.addAcceptTime(this.f64a, strArrSplit[0], strArrSplit[1]);
                                }
                            } else if ("client_info_update_ok".equalsIgnoreCase(cif.f656d)) {
                                if (cif.m443a() != null && cif.m443a().containsKey("app_version")) {
                                    d.m55a(this.f64a).m58a(cif.m443a().get("app_version"));
                                }
                            } else if (!hq.AwakeApp.f511a.equalsIgnoreCase(cif.f656d)) {
                                try {
                                    if (hq.NormalClientConfigUpdate.f511a.equalsIgnoreCase(cif.f656d)) {
                                        ie ieVar = new ie();
                                        iq.a(ieVar, cif.m448a());
                                        com.xiaomi.push.service.ah.a(com.xiaomi.push.service.ag.a(this.f64a), ieVar);
                                    } else if (hq.CustomClientConfigUpdate.f511a.equalsIgnoreCase(cif.f656d)) {
                                        id idVar = new id();
                                        iq.a(idVar, cif.m448a());
                                        com.xiaomi.push.service.ah.a(com.xiaomi.push.service.ag.a(this.f64a), idVar);
                                    } else if (hq.SyncInfoResult.f511a.equalsIgnoreCase(cif.f656d)) {
                                        be.a(this.f64a, cif);
                                    } else if (hq.ForceSync.f511a.equalsIgnoreCase(cif.f656d)) {
                                        com.xiaomi.channel.commonutils.logger.b.m17a("receive force sync notification");
                                        be.a(this.f64a, false);
                                    } else if (hq.CancelPushMessage.f511a.equals(cif.f656d)) {
                                        if (cif.m443a() != null) {
                                            int i3 = -2;
                                            if (cif.m443a().containsKey(com.xiaomi.push.service.ap.J)) {
                                                String str8 = cif.m443a().get(com.xiaomi.push.service.ap.J);
                                                if (!TextUtils.isEmpty(str8)) {
                                                    try {
                                                        i3 = Integer.parseInt(str8);
                                                    } catch (NumberFormatException e) {
                                                        e.printStackTrace();
                                                    }
                                                }
                                            }
                                            if (i3 >= -1) {
                                                MiPushClient.clearNotification(this.f64a, i3);
                                            } else {
                                                MiPushClient.clearNotification(this.f64a, cif.m443a().containsKey(com.xiaomi.push.service.ap.H) ? cif.m443a().get(com.xiaomi.push.service.ap.H) : "", cif.m443a().containsKey(com.xiaomi.push.service.ap.I) ? cif.m443a().get(com.xiaomi.push.service.ap.I) : "");
                                            }
                                        }
                                        break;
                                    } else if (hq.HybridRegisterResult.f511a.equals(cif.f656d)) {
                                        ih ihVar2 = new ih();
                                        iq.a(ihVar2, cif.m448a());
                                        MiPushClient4Hybrid.onReceiveRegisterResult(this.f64a, ihVar2);
                                    } else if (hq.HybridUnregisterResult.f511a.equals(cif.f656d)) {
                                        in inVar = new in();
                                        iq.a(inVar, cif.m448a());
                                        MiPushClient4Hybrid.onReceiveUnregisterResult(this.f64a, inVar);
                                    } else if (hq.PushLogUpload.f511a.equals(cif.f656d) && cif.m443a() != null && cif.m443a().containsKey("packages")) {
                                        String[] strArrSplit2 = cif.m443a().get("packages").split(Constants.ACCEPT_TIME_SEPARATOR_SP);
                                        if (TextUtils.equals(this.f64a.getPackageName(), "com.xiaomi.xmsf")) {
                                            Logger.uploadLogFile(this.f64a, true);
                                            a(this.f64a, strArrSplit2);
                                        } else {
                                            Logger.uploadLogFile(this.f64a, false);
                                        }
                                    }
                                } catch (iw e2) {
                                    com.xiaomi.channel.commonutils.logger.b.a(e2);
                                }
                            } else if (icVar.m436b() && cif.m443a() != null && cif.m443a().containsKey("awake_info")) {
                                String str9 = cif.m443a().get("awake_info");
                                Context context2 = this.f64a;
                                p.a(context2, d.m55a(context2).m56a(), com.xiaomi.push.service.ag.a(this.f64a).a(hl.AwakeInfoUploadWaySwitch.a(), 0), str9);
                            }
                        }
                        break;
                    } else {
                        hx hxVar = (hx) irVarA;
                        String strA2 = hxVar.a();
                        if (hq.DisablePushMessage.f511a.equalsIgnoreCase(hxVar.f596d)) {
                            if (hxVar.f589a == 0) {
                                synchronized (ao.class) {
                                    if (ao.a(this.f64a).m33a(strA2)) {
                                        ao.a(this.f64a).c(strA2);
                                        if ("syncing".equals(ao.a(this.f64a).a(bd.DISABLE_PUSH))) {
                                            ao.a(this.f64a).a(bd.DISABLE_PUSH, "synced");
                                            MiPushClient.clearNotification(this.f64a);
                                            MiPushClient.clearLocalNotificationType(this.f64a);
                                            PushMessageHandler.a();
                                            ay.a(this.f64a).m48b();
                                        }
                                    }
                                }
                            } else if ("syncing".equals(ao.a(this.f64a).a(bd.DISABLE_PUSH))) {
                                synchronized (ao.class) {
                                    if (ao.a(this.f64a).m33a(strA2)) {
                                        if (ao.a(this.f64a).a(strA2) < 10) {
                                            ao.a(this.f64a).b(strA2);
                                            ay.a(this.f64a).a(true, strA2);
                                        } else {
                                            ao.a(this.f64a).c(strA2);
                                        }
                                    }
                                }
                            } else {
                                ao.a(this.f64a).c(strA2);
                            }
                            break;
                        } else if (hq.EnablePushMessage.f511a.equalsIgnoreCase(hxVar.f596d)) {
                            if (hxVar.f589a == 0) {
                                synchronized (ao.class) {
                                    if (ao.a(this.f64a).m33a(strA2)) {
                                        ao.a(this.f64a).c(strA2);
                                        if ("syncing".equals(ao.a(this.f64a).a(bd.ENABLE_PUSH))) {
                                            ao.a(this.f64a).a(bd.ENABLE_PUSH, "synced");
                                        }
                                    }
                                }
                            } else if ("syncing".equals(ao.a(this.f64a).a(bd.ENABLE_PUSH))) {
                                synchronized (ao.class) {
                                    if (ao.a(this.f64a).m33a(strA2)) {
                                        if (ao.a(this.f64a).a(strA2) < 10) {
                                            ao.a(this.f64a).b(strA2);
                                            ay.a(this.f64a).a(false, strA2);
                                        } else {
                                            ao.a(this.f64a).c(strA2);
                                        }
                                    }
                                }
                            } else {
                                ao.a(this.f64a).c(strA2);
                            }
                            break;
                        } else if (hq.ThirdPartyRegUpdate.f511a.equalsIgnoreCase(hxVar.f596d)) {
                            b(hxVar);
                        } else if (hq.UploadTinyData.f511a.equalsIgnoreCase(hxVar.f596d)) {
                            a(hxVar);
                        }
                    }
                    return miPushMessage;
                default:
                    return miPushMessage;
            }
        } catch (v e3) {
            com.xiaomi.channel.commonutils.logger.b.a(e3);
            a(icVar);
            ev.a(this.f64a).a(this.f64a.getPackageName(), eu.m282a(i), str, e3);
            return null;
        } catch (iw e4) {
            com.xiaomi.channel.commonutils.logger.b.a(e4);
            com.xiaomi.channel.commonutils.logger.b.d("receive a message which action string is not valid. is the reg expired?");
            ev.a(this.f64a).a(this.f64a.getPackageName(), eu.m282a(i), str, e4);
            return null;
        }
    }

    private PushMessageHandler.a a(ic icVar, byte[] bArr) {
        String str;
        String str2 = null;
        try {
            ir irVarA = ar.a(this.f64a, icVar);
            if (irVarA == null) {
                com.xiaomi.channel.commonutils.logger.b.d("message arrived: receiving an un-recognized message. " + icVar.f632a);
                return null;
            }
            hg hgVarA = icVar.a();
            com.xiaomi.channel.commonutils.logger.b.m17a("message arrived: processing an arrived message, action=" + hgVarA);
            if (ax.f4434a[hgVarA.ordinal()] != 1) {
                return null;
            }
            ij ijVar = (ij) irVarA;
            hs hsVarA = ijVar.a();
            if (hsVarA != null) {
                if (icVar.f633a != null && icVar.f633a.m394a() != null) {
                    str2 = icVar.f633a.f546a.get("jobkey");
                }
                MiPushMessage miPushMessageGenerateMessage = PushMessageHelper.generateMessage(ijVar, icVar.m428a(), false);
                miPushMessageGenerateMessage.setArrivedMessage(true);
                com.xiaomi.channel.commonutils.logger.b.m17a("message arrived: receive a message, msgid=" + hsVarA.m385a() + ", jobkey=" + str2);
                return miPushMessageGenerateMessage;
            }
            str = "message arrived: receive an empty message without push content, drop it";
        } catch (v e) {
            com.xiaomi.channel.commonutils.logger.b.a(e);
            str = "message arrived: receive a message but decrypt failed. report when click.";
        } catch (iw e2) {
            com.xiaomi.channel.commonutils.logger.b.a(e2);
            str = "message arrived: receive a message which action string is not valid. is the reg expired?";
        }
        com.xiaomi.channel.commonutils.logger.b.d(str);
        return null;
    }

    public static av a(Context context) {
        if (f4432a == null) {
            f4432a = new av(context);
        }
        return f4432a;
    }

    private void a() {
        SharedPreferences sharedPreferences = this.f64a.getSharedPreferences("mipush_extra", 0);
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (Math.abs(jCurrentTimeMillis - sharedPreferences.getLong(Constants.SP_KEY_LAST_REINITIALIZE, 0L)) > FireworkData.GLOBAL_INTERVAL) {
            MiPushClient.reInitialize(this.f64a, hu.PackageUnregistered);
            sharedPreferences.edit().putLong(Constants.SP_KEY_LAST_REINITIALIZE, jCurrentTimeMillis).commit();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(Context context, PackageInfo packageInfo) {
        ServiceInfo[] serviceInfoArr = packageInfo.services;
        if (serviceInfoArr != null) {
            for (ServiceInfo serviceInfo : serviceInfoArr) {
                if (serviceInfo.exported && serviceInfo.enabled && "com.xiaomi.mipush.sdk.PushMessageHandler".equals(serviceInfo.name) && !context.getPackageName().equals(serviceInfo.packageName)) {
                    try {
                        Intent intent = new Intent();
                        intent.setClassName(serviceInfo.packageName, serviceInfo.name);
                        intent.setAction("com.xiaomi.mipush.sdk.SYNC_LOG");
                        PushMessageHandler.a(context, intent);
                        return;
                    } catch (Throwable unused) {
                        return;
                    }
                }
            }
        }
    }

    public static void a(Context context, String str) {
        synchronized (f62a) {
            f63a.remove(str);
            d.m55a(context);
            SharedPreferences sharedPreferencesA = d.a(context);
            String strA = com.xiaomi.push.ay.a(f63a, Constants.ACCEPT_TIME_SEPARATOR_SP);
            SharedPreferences.Editor editorEdit = sharedPreferencesA.edit();
            editorEdit.putString("pref_msg_ids", strA);
            com.xiaomi.push.r.a(editorEdit);
        }
    }

    private void a(Context context, String[] strArr) {
        com.xiaomi.push.ai.a(context).a(new aw(this, strArr, context));
    }

    private void a(hx hxVar) {
        String strA = hxVar.a();
        com.xiaomi.channel.commonutils.logger.b.b("receive ack " + strA);
        Map<String, String> mapM408a = hxVar.m408a();
        if (mapM408a != null) {
            String str = mapM408a.get("real_source");
            if (TextUtils.isEmpty(str)) {
                return;
            }
            com.xiaomi.channel.commonutils.logger.b.b("receive ack : messageId = " + strA + "  realSource = " + str);
            bk.a(this.f64a).a(strA, str, Boolean.valueOf(hxVar.f589a == 0));
        }
    }

    private void a(ic icVar) {
        com.xiaomi.channel.commonutils.logger.b.m17a("receive a message but decrypt failed. report now.");
        Cif cif = new Cif(icVar.m428a().f544a, false);
        cif.c(hq.DecryptMessageFail.f511a);
        cif.b(icVar.m429a());
        cif.d(icVar.f639b);
        cif.f651a = new HashMap();
        cif.f651a.put("regid", MiPushClient.getRegId(this.f64a));
        ay.a(this.f64a).a(cif, hg.Notification, false, (ht) null);
    }

    private void a(ij ijVar, ic icVar) {
        ht htVarM428a = icVar.m428a();
        hw hwVar = new hw();
        hwVar.b(ijVar.b());
        hwVar.a(ijVar.m463a());
        hwVar.a(ijVar.a().a());
        if (!TextUtils.isEmpty(ijVar.c())) {
            hwVar.c(ijVar.c());
        }
        if (!TextUtils.isEmpty(ijVar.d())) {
            hwVar.d(ijVar.d());
        }
        hwVar.a(iq.a(this.f64a, icVar));
        ay.a(this.f64a).a(hwVar, hg.AckMessage, htVarM428a);
    }

    private void a(String str, long j, f fVar) {
        bd bdVarA = m.a(fVar);
        if (bdVarA == null) {
            return;
        }
        if (j == 0) {
            synchronized (ao.class) {
                if (ao.a(this.f64a).m33a(str)) {
                    ao.a(this.f64a).c(str);
                    if ("syncing".equals(ao.a(this.f64a).a(bdVarA))) {
                        ao.a(this.f64a).a(bdVarA, "synced");
                    }
                }
            }
            return;
        }
        if (!"syncing".equals(ao.a(this.f64a).a(bdVarA))) {
            ao.a(this.f64a).c(str);
            return;
        }
        synchronized (ao.class) {
            if (ao.a(this.f64a).m33a(str)) {
                if (ao.a(this.f64a).a(str) < 10) {
                    ao.a(this.f64a).b(str);
                    ay.a(this.f64a).a(str, bdVarA, fVar);
                } else {
                    ao.a(this.f64a).c(str);
                }
            }
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    private static boolean m34a(Context context, String str) {
        synchronized (f62a) {
            d.m55a(context);
            SharedPreferences sharedPreferencesA = d.a(context);
            if (f63a == null) {
                String[] strArrSplit = sharedPreferencesA.getString("pref_msg_ids", "").split(Constants.ACCEPT_TIME_SEPARATOR_SP);
                f63a = new LinkedList();
                for (String str2 : strArrSplit) {
                    f63a.add(str2);
                }
            }
            if (f63a.contains(str)) {
                return true;
            }
            f63a.add(str);
            if (f63a.size() > 25) {
                f63a.poll();
            }
            String strA = com.xiaomi.push.ay.a(f63a, Constants.ACCEPT_TIME_SEPARATOR_SP);
            SharedPreferences.Editor editorEdit = sharedPreferencesA.edit();
            editorEdit.putString("pref_msg_ids", strA);
            com.xiaomi.push.r.a(editorEdit);
            return false;
        }
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    private boolean m35a(ic icVar) {
        if (!TextUtils.equals(Constants.HYBRID_PACKAGE_NAME, icVar.b()) && !TextUtils.equals(Constants.HYBRID_DEBUG_PACKAGE_NAME, icVar.b())) {
            return false;
        }
        Map<String, String> mapM394a = icVar.m428a() == null ? null : icVar.m428a().m394a();
        if (mapM394a == null) {
            return false;
        }
        String str = mapM394a.get(Constants.EXTRA_KEY_PUSH_SERVER_ACTION);
        return TextUtils.equals(str, Constants.EXTRA_VALUE_HYBRID_MESSAGE) || TextUtils.equals(str, Constants.EXTRA_VALUE_PLATFORM_MESSAGE);
    }

    private void b(hx hxVar) {
        long j;
        f fVar;
        com.xiaomi.channel.commonutils.logger.b.c("ASSEMBLE_PUSH : " + hxVar.toString());
        String strA = hxVar.a();
        Map<String, String> mapM408a = hxVar.m408a();
        if (mapM408a != null) {
            String str = mapM408a.get(Constants.ASSEMBLE_PUSH_REG_INFO);
            if (TextUtils.isEmpty(str)) {
                return;
            }
            if (str.contains("brand:" + ap.FCM.name())) {
                com.xiaomi.channel.commonutils.logger.b.m17a("ASSEMBLE_PUSH : receive fcm token sync ack");
                j.b(this.f64a, f.ASSEMBLE_PUSH_FCM, str);
                j = hxVar.f589a;
                fVar = f.ASSEMBLE_PUSH_FCM;
            } else {
                if (str.contains("brand:" + ap.HUAWEI.name())) {
                    com.xiaomi.channel.commonutils.logger.b.m17a("ASSEMBLE_PUSH : receive hw token sync ack");
                    j.b(this.f64a, f.ASSEMBLE_PUSH_HUAWEI, str);
                    j = hxVar.f589a;
                    fVar = f.ASSEMBLE_PUSH_HUAWEI;
                } else {
                    if (str.contains("brand:" + ap.OPPO.name())) {
                        com.xiaomi.channel.commonutils.logger.b.m17a("ASSEMBLE_PUSH : receive COS token sync ack");
                        j.b(this.f64a, f.ASSEMBLE_PUSH_COS, str);
                        j = hxVar.f589a;
                        fVar = f.ASSEMBLE_PUSH_COS;
                    } else {
                        if (!str.contains("brand:" + ap.VIVO.name())) {
                            return;
                        }
                        com.xiaomi.channel.commonutils.logger.b.m17a("ASSEMBLE_PUSH : receive FTOS token sync ack");
                        j.b(this.f64a, f.ASSEMBLE_PUSH_FTOS, str);
                        j = hxVar.f589a;
                        fVar = f.ASSEMBLE_PUSH_FTOS;
                    }
                }
            }
            a(strA, j, fVar);
        }
    }

    private void b(ic icVar) {
        ht htVarM428a = icVar.m428a();
        hw hwVar = new hw();
        hwVar.b(icVar.m429a());
        hwVar.a(htVarM428a.m393a());
        hwVar.a(htVarM428a.m391a());
        if (!TextUtils.isEmpty(htVarM428a.m398b())) {
            hwVar.c(htVarM428a.m398b());
        }
        hwVar.a(iq.a(this.f64a, icVar));
        ay.a(this.f64a).a(hwVar, hg.AckMessage, false, icVar.m428a());
    }

    public PushMessageHandler.a a(Intent intent) {
        String str;
        String action = intent.getAction();
        com.xiaomi.channel.commonutils.logger.b.m17a("receive an intent from server, action=" + action);
        String stringExtra = intent.getStringExtra("mrt");
        if (stringExtra == null) {
            stringExtra = Long.toString(System.currentTimeMillis());
        }
        String stringExtra2 = intent.getStringExtra("messageId");
        int intExtra = intent.getIntExtra("eventMessageType", -1);
        if ("com.xiaomi.mipush.RECEIVE_MESSAGE".equals(action)) {
            byte[] byteArrayExtra = intent.getByteArrayExtra("mipush_payload");
            boolean booleanExtra = intent.getBooleanExtra("mipush_notified", false);
            if (byteArrayExtra == null) {
                com.xiaomi.channel.commonutils.logger.b.d("receiving an empty message, drop");
                ev.a(this.f64a).a(this.f64a.getPackageName(), intent, "receiving an empty message, drop");
                return null;
            }
            ic icVar = new ic();
            try {
                iq.a(icVar, byteArrayExtra);
                d dVarM55a = d.m55a(this.f64a);
                ht htVarM428a = icVar.m428a();
                if (icVar.a() == hg.SendMessage && htVarM428a != null && !dVarM55a.m65d() && !booleanExtra) {
                    htVarM428a.a("mrt", stringExtra);
                    htVarM428a.a("mat", Long.toString(System.currentTimeMillis()));
                    if (m35a(icVar)) {
                        com.xiaomi.channel.commonutils.logger.b.b("this is a mina's message, ack later");
                        htVarM428a.a(Constants.EXTRA_KEY_HYBRID_MESSAGE_TS, String.valueOf(htVarM428a.m391a()));
                        htVarM428a.a(Constants.EXTRA_KEY_HYBRID_DEVICE_STATUS, String.valueOf((int) iq.a(this.f64a, icVar)));
                    } else {
                        b(icVar);
                    }
                }
                if (icVar.a() == hg.SendMessage && !icVar.m436b()) {
                    if (!com.xiaomi.push.service.z.m582a(icVar)) {
                        Object[] objArr = new Object[2];
                        objArr[0] = icVar.b();
                        objArr[1] = htVarM428a != null ? htVarM428a.m393a() : "";
                        com.xiaomi.channel.commonutils.logger.b.m17a(String.format("drop an un-encrypted messages. %1$s, %2$s", objArr));
                        ev evVarA = ev.a(this.f64a);
                        String packageName = this.f64a.getPackageName();
                        Object[] objArr2 = new Object[2];
                        objArr2[0] = icVar.b();
                        objArr2[1] = htVarM428a != null ? htVarM428a.m393a() : "";
                        evVarA.a(packageName, intent, String.format("drop an un-encrypted messages. %1$s, %2$s", objArr2));
                        return null;
                    }
                    if (!booleanExtra || htVarM428a.m394a() == null || !htVarM428a.m394a().containsKey("notify_effect")) {
                        com.xiaomi.channel.commonutils.logger.b.m17a(String.format("drop an un-encrypted messages. %1$s, %2$s", icVar.b(), htVarM428a.m393a()));
                        ev evVarA2 = ev.a(this.f64a);
                        String packageName2 = this.f64a.getPackageName();
                        Object[] objArr3 = new Object[2];
                        objArr3[0] = icVar.b();
                        objArr3[1] = htVarM428a != null ? htVarM428a.m393a() : "";
                        evVarA2.a(packageName2, intent, String.format("drop an un-encrypted messages. %1$s, %2$s", objArr3));
                        return null;
                    }
                }
                if (dVarM55a.m64c() || icVar.f632a == hg.Registration) {
                    if (!dVarM55a.m64c() || !dVarM55a.m66e()) {
                        return a(icVar, booleanExtra, byteArrayExtra, stringExtra2, intExtra);
                    }
                    if (icVar.f632a == hg.UnRegistration) {
                        dVarM55a.m57a();
                        MiPushClient.clearExtras(this.f64a);
                        PushMessageHandler.a();
                    } else {
                        MiPushClient.unregisterPush(this.f64a);
                    }
                } else {
                    if (com.xiaomi.push.service.z.m582a(icVar)) {
                        return a(icVar, booleanExtra, byteArrayExtra, stringExtra2, intExtra);
                    }
                    com.xiaomi.channel.commonutils.logger.b.d("receive message without registration. need re-register!");
                    ev.a(this.f64a).a(this.f64a.getPackageName(), intent, "receive message without registration. need re-register!");
                    a();
                }
            } catch (iw | Exception e) {
                ev.a(this.f64a).a(this.f64a.getPackageName(), intent, e);
                com.xiaomi.channel.commonutils.logger.b.a(e);
            }
        } else {
            if ("com.xiaomi.mipush.ERROR".equals(action)) {
                MiPushCommandMessage miPushCommandMessage = new MiPushCommandMessage();
                ic icVar2 = new ic();
                try {
                    byte[] byteArrayExtra2 = intent.getByteArrayExtra("mipush_payload");
                    if (byteArrayExtra2 != null) {
                        iq.a(icVar2, byteArrayExtra2);
                    }
                } catch (iw unused) {
                }
                miPushCommandMessage.setCommand(String.valueOf(icVar2.a()));
                miPushCommandMessage.setResultCode(intent.getIntExtra("mipush_error_code", 0));
                miPushCommandMessage.setReason(intent.getStringExtra("mipush_error_msg"));
                com.xiaomi.channel.commonutils.logger.b.d("receive a error message. code = " + intent.getIntExtra("mipush_error_code", 0) + ", msg= " + intent.getStringExtra("mipush_error_msg"));
                return miPushCommandMessage;
            }
            if ("com.xiaomi.mipush.MESSAGE_ARRIVED".equals(action)) {
                byte[] byteArrayExtra3 = intent.getByteArrayExtra("mipush_payload");
                if (byteArrayExtra3 == null) {
                    com.xiaomi.channel.commonutils.logger.b.d("message arrived: receiving an empty message, drop");
                    return null;
                }
                ic icVar3 = new ic();
                try {
                    iq.a(icVar3, byteArrayExtra3);
                    d dVarM55a2 = d.m55a(this.f64a);
                    if (com.xiaomi.push.service.z.m582a(icVar3)) {
                        str = "message arrived: receive ignore reg message, ignore!";
                    } else if (!dVarM55a2.m64c()) {
                        str = "message arrived: receive message without registration. need unregister or re-register!";
                    } else {
                        if (!dVarM55a2.m64c() || !dVarM55a2.m66e()) {
                            return a(icVar3, byteArrayExtra3);
                        }
                        str = "message arrived: app info is invalidated";
                    }
                    com.xiaomi.channel.commonutils.logger.b.d(str);
                } catch (iw | Exception e2) {
                    com.xiaomi.channel.commonutils.logger.b.a(e2);
                }
            }
        }
        return null;
    }

    public List<String> a(TimeZone timeZone, TimeZone timeZone2, List<String> list) {
        if (timeZone.equals(timeZone2)) {
            return list;
        }
        long rawOffset = ((timeZone.getRawOffset() - timeZone2.getRawOffset()) / 1000) / 60;
        long j = ((((Long.parseLong(list.get(0).split(Constants.COLON_SEPARATOR)[0]) * 60) + Long.parseLong(list.get(0).split(Constants.COLON_SEPARATOR)[1])) - rawOffset) + 1440) % 1440;
        long j2 = ((((Long.parseLong(list.get(1).split(Constants.COLON_SEPARATOR)[0]) * 60) + Long.parseLong(list.get(1).split(Constants.COLON_SEPARATOR)[1])) - rawOffset) + 1440) % 1440;
        ArrayList arrayList = new ArrayList();
        arrayList.add(String.format("%1$02d:%2$02d", Long.valueOf(j / 60), Long.valueOf(j % 60)));
        arrayList.add(String.format("%1$02d:%2$02d", Long.valueOf(j2 / 60), Long.valueOf(j2 % 60)));
        return arrayList;
    }
}
