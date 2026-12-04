package com.xiaomi.push.service;

import android.text.TextUtils;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import com.xiaomi.push.cq;
import com.xiaomi.push.cu;
import com.xiaomi.push.dd;
import com.xiaomi.push.ee;
import com.xiaomi.push.fb;
import com.xiaomi.push.ff;
import com.xiaomi.push.fn;
import com.xiaomi.push.ga;
import com.xiaomi.push.gb;
import com.xiaomi.push.gc;
import com.xiaomi.push.gd;
import com.xiaomi.push.gr;
import com.xiaomi.push.ha;
import java.util.Date;

/* JADX INFO: loaded from: classes.dex */
public class ak {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private XMPushService f4869a;

    ak(XMPushService xMPushService) {
        this.f4869a = xMPushService;
    }

    private void a(ga gaVar) {
        String strC = gaVar.c();
        if (TextUtils.isEmpty(strC)) {
            return;
        }
        String[] strArrSplit = strC.split(";");
        cq cqVarA = cu.a().a(fn.a(), false);
        if (cqVarA == null || strArrSplit.length <= 0) {
            return;
        }
        cqVarA.a(strArrSplit);
        this.f4869a.a(20, (Exception) null);
        this.f4869a.a(true);
    }

    private void b(gd gdVar) {
        al.b bVarA;
        String strL = gdVar.l();
        String strK = gdVar.k();
        if (TextUtils.isEmpty(strL) || TextUtils.isEmpty(strK) || (bVarA = al.a().a(strK, strL)) == null) {
            return;
        }
        gr.a(this.f4869a, bVarA.f882a, gr.a(gdVar.mo330a()), true, true, System.currentTimeMillis());
    }

    private void c(ff ffVar) {
        al.b bVarA;
        String strG = ffVar.g();
        String string = Integer.toString(ffVar.a());
        if (TextUtils.isEmpty(strG) || TextUtils.isEmpty(string) || (bVarA = al.a().a(string, strG)) == null) {
            return;
        }
        gr.a(this.f4869a, bVarA.f882a, ffVar.c(), true, true, System.currentTimeMillis());
    }

    public void a(ff ffVar) {
        if (5 != ffVar.a()) {
            c(ffVar);
        }
        try {
            b(ffVar);
        } catch (Exception e) {
            com.xiaomi.channel.commonutils.logger.b.a("handle Blob chid = " + ffVar.a() + " cmd = " + ffVar.m292a() + " packetid = " + ffVar.e() + " failure ", e);
        }
    }

    public void a(gd gdVar) {
        if (!"5".equals(gdVar.k())) {
            b(gdVar);
        }
        String strK = gdVar.k();
        if (TextUtils.isEmpty(strK)) {
            strK = "1";
            gdVar.l("1");
        }
        if (strK.equals(com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT)) {
            com.xiaomi.channel.commonutils.logger.b.m17a("Received wrong packet with chid = 0 : " + gdVar.mo330a());
        }
        if (gdVar instanceof gb) {
            ga gaVarA = gdVar.a("kick");
            if (gaVarA != null) {
                String strL = gdVar.l();
                String strA = gaVarA.a("type");
                String strA2 = gaVarA.a("reason");
                com.xiaomi.channel.commonutils.logger.b.m17a("kicked by server, chid=" + strK + " res=" + al.b.a(strL) + " type=" + strA + " reason=" + strA2);
                if (!"wait".equals(strA)) {
                    this.f4869a.a(strK, strL, 3, strA2, strA);
                    al.a().m543a(strK, strL);
                    return;
                }
                al.b bVarA = al.a().a(strK, strL);
                if (bVarA != null) {
                    this.f4869a.a(bVarA);
                    bVarA.a(al.c.unbind, 3, 0, strA2, strA);
                    return;
                }
                return;
            }
        } else if (gdVar instanceof gc) {
            gc gcVar = (gc) gdVar;
            if ("redir".equals(gcVar.b())) {
                ga gaVarA2 = gcVar.a("hosts");
                if (gaVarA2 != null) {
                    a(gaVarA2);
                    return;
                }
                return;
            }
        }
        this.f4869a.b().a(this.f4869a, strK, gdVar);
    }

    public void b(ff ffVar) {
        StringBuilder sb;
        String strM263a;
        String string;
        al.c cVar;
        int i;
        int i2;
        String strM292a = ffVar.m292a();
        if (ffVar.a() != 0) {
            String string2 = Integer.toString(ffVar.a());
            if ("SECMSG".equals(ffVar.m292a())) {
                if (!ffVar.m295a()) {
                    this.f4869a.b().a(this.f4869a, string2, ffVar);
                    return;
                }
                sb = new StringBuilder();
                sb.append("Recv SECMSG errCode = ");
                sb.append(ffVar.b());
                sb.append(" errStr = ");
                strM263a = ffVar.m299c();
            } else {
                if (!"BIND".equals(strM292a)) {
                    if ("KICK".equals(strM292a)) {
                        ee.g gVarA = ee.g.a(ffVar.m296a());
                        String strG = ffVar.g();
                        String strM258a = gVarA.m258a();
                        String strM260b = gVarA.m260b();
                        com.xiaomi.channel.commonutils.logger.b.m17a("kicked by server, chid=" + string2 + " res= " + al.b.a(strG) + " type=" + strM258a + " reason=" + strM260b);
                        if (!"wait".equals(strM258a)) {
                            this.f4869a.a(string2, strG, 3, strM260b, strM258a);
                            al.a().m543a(string2, strG);
                            return;
                        }
                        al.b bVarA = al.a().a(string2, strG);
                        if (bVarA != null) {
                            this.f4869a.a(bVarA);
                            bVarA.a(al.c.unbind, 3, 0, strM260b, strM258a);
                            return;
                        }
                        return;
                    }
                    return;
                }
                ee.d dVarA = ee.d.a(ffVar.m296a());
                String strG2 = ffVar.g();
                al.b bVarA2 = al.a().a(string2, strG2);
                if (bVarA2 == null) {
                    return;
                }
                if (dVarA.m237a()) {
                    com.xiaomi.channel.commonutils.logger.b.m17a("SMACK: channel bind succeeded, chid=" + ffVar.a());
                    bVarA2.a(al.c.binded, 1, 0, (String) null, (String) null);
                    return;
                }
                String strM236a = dVarA.m236a();
                if ("auth".equals(strM236a)) {
                    if ("invalid-sig".equals(dVarA.m238b())) {
                        com.xiaomi.channel.commonutils.logger.b.m17a("SMACK: bind error invalid-sig token = " + bVarA2.c + " sec = " + bVarA2.h);
                        ha.a(0, fb.BIND_INVALID_SIG.a(), 1, null, 0);
                    }
                    cVar = al.c.unbind;
                    i = 1;
                    i2 = 5;
                } else {
                    if ("cancel".equals(strM236a)) {
                        cVar = al.c.unbind;
                        i = 1;
                        i2 = 7;
                    } else if ("wait".equals(strM236a)) {
                        this.f4869a.a(bVarA2);
                        bVarA2.a(al.c.unbind, 1, 7, dVarA.m238b(), strM236a);
                    }
                    string = "SMACK: channel bind failed, chid=" + string2 + " reason=" + dVarA.m238b();
                }
                bVarA2.a(cVar, i, i2, dVarA.m238b(), strM236a);
                al.a().m543a(string2, strG2);
                string = "SMACK: channel bind failed, chid=" + string2 + " reason=" + dVarA.m238b();
            }
            com.xiaomi.channel.commonutils.logger.b.m17a(string);
        }
        if ("PING".equals(strM292a)) {
            byte[] bArrM296a = ffVar.m296a();
            if (bArrM296a != null && bArrM296a.length > 0) {
                ee.j jVarA = ee.j.a(bArrM296a);
                if (jVarA.m271b()) {
                    ba.a().a(jVarA.m269a());
                }
            }
            if (!"com.xiaomi.xmsf".equals(this.f4869a.getPackageName())) {
                this.f4869a.m529a();
            }
            if ("1".equals(ffVar.e())) {
                com.xiaomi.channel.commonutils.logger.b.m17a("received a server ping");
            } else {
                ha.b();
            }
            this.f4869a.m532b();
            return;
        }
        if ("SYNC".equals(strM292a)) {
            if ("CONF".equals(ffVar.m298b())) {
                ba.a().a(ee.b.a(ffVar.m296a()));
                return;
            }
            if (TextUtils.equals("U", ffVar.m298b())) {
                ee.k kVarA = ee.k.a(ffVar.m296a());
                dd.a(this.f4869a).a(kVarA.m273a(), kVarA.m276b(), new Date(kVarA.m272a()), new Date(kVarA.m275b()), kVarA.c() * WXMediaMessage.DESCRIPTION_LENGTH_LIMIT, kVarA.e());
                ff ffVar2 = new ff();
                ffVar2.a(0);
                ffVar2.a(ffVar.m292a(), "UCA");
                ffVar2.a(ffVar.e());
                XMPushService xMPushService = this.f4869a;
                xMPushService.a(new aw(xMPushService, ffVar2));
                return;
            }
            if (!TextUtils.equals("P", ffVar.m298b())) {
                return;
            }
            ee.i iVarA = ee.i.a(ffVar.m296a());
            ff ffVar3 = new ff();
            ffVar3.a(0);
            ffVar3.a(ffVar.m292a(), "PCA");
            ffVar3.a(ffVar.e());
            ee.i iVar = new ee.i();
            if (iVarA.m267a()) {
                iVar.a(iVarA.m266a());
            }
            ffVar3.a(iVar.a(), (String) null);
            XMPushService xMPushService2 = this.f4869a;
            xMPushService2.a(new aw(xMPushService2, ffVar3));
            sb = new StringBuilder();
            sb.append("ACK msgP: id = ");
            strM263a = ffVar.e();
        } else {
            if (!"NOTIFY".equals(ffVar.m292a())) {
                return;
            }
            ee.h hVarA = ee.h.a(ffVar.m296a());
            sb = new StringBuilder();
            sb.append("notify by server err = ");
            sb.append(hVarA.c());
            sb.append(" desc = ");
            strM263a = hVarA.m263a();
        }
        sb.append(strM263a);
        string = sb.toString();
        com.xiaomi.channel.commonutils.logger.b.m17a(string);
    }
}
