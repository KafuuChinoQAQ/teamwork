package com.ximalaya.ting.android.player;

import android.net.Uri;
import android.text.TextUtils;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import com.ximalaya.ting.android.opensdk.model.xdcs.CdnConfigModel;
import java.io.BufferedReader;
import java.io.ByteArrayOutputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.MalformedURLException;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import java.util.UUID;
import okhttp3.ac;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class h {
    long bth;
    long bti;
    private String cUu;
    private d cUv;

    public h(String str, d dVar) {
        this.cUu = str;
        this.cUv = dVar;
    }

    /* JADX WARN: Code duplicated, block: B:1003:0x11d9 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:1005:0x1377 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:1009:0x1370 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:1015:0x1094 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:1021:0x12a6 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:1023:0x129f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:1025:0x109b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:1027:0x1133 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:1032:0x0e46 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:1034:0x113a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:1038:0x0e4d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:1072:0x0e72 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:139:0x03ac A[Catch: all -> 0x048c, Throwable -> 0x048f, IOException -> 0x0492, FileNotFoundException -> 0x0495, IllegalArgumentException -> 0x0498, UnknownHostException -> 0x049b, SocketTimeoutException -> 0x049e, MalformedURLException -> 0x04a1, TryCatch #52 {FileNotFoundException -> 0x0495, IllegalArgumentException -> 0x0498, MalformedURLException -> 0x04a1, SocketTimeoutException -> 0x049e, UnknownHostException -> 0x049b, IOException -> 0x0492, Throwable -> 0x048f, all -> 0x048c, blocks: (B:134:0x039a, B:137:0x03a4, B:139:0x03ac, B:143:0x03bc, B:167:0x03ea, B:168:0x0403, B:170:0x0409, B:171:0x040d, B:173:0x0413, B:174:0x0433, B:175:0x0434, B:180:0x043d, B:181:0x0453, B:182:0x0454, B:183:0x0480, B:179:0x043a, B:184:0x0481, B:206:0x04ad, B:213:0x04c2, B:215:0x04cc, B:512:0x0b15, B:204:0x04a6), top: B:1062:0x039a }] */
    /* JADX WARN: Code duplicated, block: B:140:0x03b1  */
    /* JADX WARN: Code duplicated, block: B:627:0x0d62  */
    /* JADX WARN: Code duplicated, block: B:628:0x0d64 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:646:0x0dfe  */
    /* JADX WARN: Code duplicated, block: B:648:0x0e02 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:651:0x0e0e  */
    /* JADX WARN: Code duplicated, block: B:654:0x0e1c  */
    /* JADX WARN: Code duplicated, block: B:657:0x0e2e  */
    /* JADX WARN: Code duplicated, block: B:659:0x0e3a  */
    /* JADX WARN: Code duplicated, block: B:661:0x0e41  */
    /* JADX WARN: Code duplicated, block: B:682:0x0e8f A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:711:0x0f60  */
    /* JADX WARN: Code duplicated, block: B:714:0x0f80 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:717:0x0f8c  */
    /* JADX WARN: Code duplicated, block: B:720:0x0f9a  */
    /* JADX WARN: Code duplicated, block: B:723:0x0fac  */
    /* JADX WARN: Code duplicated, block: B:725:0x0fb8  */
    /* JADX WARN: Code duplicated, block: B:727:0x0fbf  */
    /* JADX WARN: Code duplicated, block: B:741:0x0ffa A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:744:0x1005 A[Catch: all -> 0x13b9, TryCatch #79 {all -> 0x13b9, blocks: (B:642:0x0de0, B:644:0x0dea, B:696:0x0f0b, B:698:0x0f15, B:700:0x0f1b, B:702:0x0f27, B:704:0x0f33, B:706:0x0f48, B:712:0x0f64, B:705:0x0f43, B:742:0x0ffc, B:744:0x1005, B:745:0x1014, B:746:0x1034, B:776:0x10b5, B:778:0x10be, B:779:0x10cd, B:809:0x1154, B:811:0x115d, B:812:0x116c, B:842:0x11f3, B:844:0x1201, B:845:0x1210, B:847:0x121a, B:849:0x1246, B:848:0x123a, B:881:0x12d6, B:883:0x12df, B:884:0x12ee, B:886:0x1310), top: B:1013:0x0de0 }] */
    /* JADX WARN: Code duplicated, block: B:748:0x1050 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:751:0x105c  */
    /* JADX WARN: Code duplicated, block: B:754:0x106a  */
    /* JADX WARN: Code duplicated, block: B:757:0x107c  */
    /* JADX WARN: Code duplicated, block: B:759:0x1088  */
    /* JADX WARN: Code duplicated, block: B:761:0x108f  */
    /* JADX WARN: Code duplicated, block: B:775:0x10b3 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:778:0x10be A[Catch: all -> 0x13b9, TryCatch #79 {all -> 0x13b9, blocks: (B:642:0x0de0, B:644:0x0dea, B:696:0x0f0b, B:698:0x0f15, B:700:0x0f1b, B:702:0x0f27, B:704:0x0f33, B:706:0x0f48, B:712:0x0f64, B:705:0x0f43, B:742:0x0ffc, B:744:0x1005, B:745:0x1014, B:746:0x1034, B:776:0x10b5, B:778:0x10be, B:779:0x10cd, B:809:0x1154, B:811:0x115d, B:812:0x116c, B:842:0x11f3, B:844:0x1201, B:845:0x1210, B:847:0x121a, B:849:0x1246, B:848:0x123a, B:881:0x12d6, B:883:0x12df, B:884:0x12ee, B:886:0x1310), top: B:1013:0x0de0 }] */
    /* JADX WARN: Code duplicated, block: B:781:0x10ef A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:784:0x10fb  */
    /* JADX WARN: Code duplicated, block: B:787:0x1109  */
    /* JADX WARN: Code duplicated, block: B:790:0x111b  */
    /* JADX WARN: Code duplicated, block: B:792:0x1127  */
    /* JADX WARN: Code duplicated, block: B:794:0x112e  */
    /* JADX WARN: Code duplicated, block: B:808:0x1152 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:811:0x115d A[Catch: all -> 0x13b9, TryCatch #79 {all -> 0x13b9, blocks: (B:642:0x0de0, B:644:0x0dea, B:696:0x0f0b, B:698:0x0f15, B:700:0x0f1b, B:702:0x0f27, B:704:0x0f33, B:706:0x0f48, B:712:0x0f64, B:705:0x0f43, B:742:0x0ffc, B:744:0x1005, B:745:0x1014, B:746:0x1034, B:776:0x10b5, B:778:0x10be, B:779:0x10cd, B:809:0x1154, B:811:0x115d, B:812:0x116c, B:842:0x11f3, B:844:0x1201, B:845:0x1210, B:847:0x121a, B:849:0x1246, B:848:0x123a, B:881:0x12d6, B:883:0x12df, B:884:0x12ee, B:886:0x1310), top: B:1013:0x0de0 }] */
    /* JADX WARN: Code duplicated, block: B:814:0x118e A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:817:0x119a  */
    /* JADX WARN: Code duplicated, block: B:820:0x11a8  */
    /* JADX WARN: Code duplicated, block: B:823:0x11ba  */
    /* JADX WARN: Code duplicated, block: B:825:0x11c6  */
    /* JADX WARN: Code duplicated, block: B:827:0x11cd  */
    /* JADX WARN: Code duplicated, block: B:841:0x11f1 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:844:0x1201 A[Catch: all -> 0x13b9, TryCatch #79 {all -> 0x13b9, blocks: (B:642:0x0de0, B:644:0x0dea, B:696:0x0f0b, B:698:0x0f15, B:700:0x0f1b, B:702:0x0f27, B:704:0x0f33, B:706:0x0f48, B:712:0x0f64, B:705:0x0f43, B:742:0x0ffc, B:744:0x1005, B:745:0x1014, B:746:0x1034, B:776:0x10b5, B:778:0x10be, B:779:0x10cd, B:809:0x1154, B:811:0x115d, B:812:0x116c, B:842:0x11f3, B:844:0x1201, B:845:0x1210, B:847:0x121a, B:849:0x1246, B:848:0x123a, B:881:0x12d6, B:883:0x12df, B:884:0x12ee, B:886:0x1310), top: B:1013:0x0de0 }] */
    /* JADX WARN: Code duplicated, block: B:847:0x121a A[Catch: all -> 0x13b9, TryCatch #79 {all -> 0x13b9, blocks: (B:642:0x0de0, B:644:0x0dea, B:696:0x0f0b, B:698:0x0f15, B:700:0x0f1b, B:702:0x0f27, B:704:0x0f33, B:706:0x0f48, B:712:0x0f64, B:705:0x0f43, B:742:0x0ffc, B:744:0x1005, B:745:0x1014, B:746:0x1034, B:776:0x10b5, B:778:0x10be, B:779:0x10cd, B:809:0x1154, B:811:0x115d, B:812:0x116c, B:842:0x11f3, B:844:0x1201, B:845:0x1210, B:847:0x121a, B:849:0x1246, B:848:0x123a, B:881:0x12d6, B:883:0x12df, B:884:0x12ee, B:886:0x1310), top: B:1013:0x0de0 }] */
    /* JADX WARN: Code duplicated, block: B:848:0x123a A[Catch: all -> 0x13b9, TryCatch #79 {all -> 0x13b9, blocks: (B:642:0x0de0, B:644:0x0dea, B:696:0x0f0b, B:698:0x0f15, B:700:0x0f1b, B:702:0x0f27, B:704:0x0f33, B:706:0x0f48, B:712:0x0f64, B:705:0x0f43, B:742:0x0ffc, B:744:0x1005, B:745:0x1014, B:746:0x1034, B:776:0x10b5, B:778:0x10be, B:779:0x10cd, B:809:0x1154, B:811:0x115d, B:812:0x116c, B:842:0x11f3, B:844:0x1201, B:845:0x1210, B:847:0x121a, B:849:0x1246, B:848:0x123a, B:881:0x12d6, B:883:0x12df, B:884:0x12ee, B:886:0x1310), top: B:1013:0x0de0 }] */
    /* JADX WARN: Code duplicated, block: B:851:0x125b A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:854:0x1267  */
    /* JADX WARN: Code duplicated, block: B:857:0x1275  */
    /* JADX WARN: Code duplicated, block: B:860:0x1287  */
    /* JADX WARN: Code duplicated, block: B:862:0x1293  */
    /* JADX WARN: Code duplicated, block: B:864:0x129a  */
    /* JADX WARN: Code duplicated, block: B:880:0x12d4 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:885:0x130f  */
    /* JADX WARN: Code duplicated, block: B:888:0x132c A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:891:0x1338  */
    /* JADX WARN: Code duplicated, block: B:894:0x1346  */
    /* JADX WARN: Code duplicated, block: B:897:0x1358  */
    /* JADX WARN: Code duplicated, block: B:899:0x1364  */
    /* JADX WARN: Code duplicated, block: B:901:0x136b  */
    /* JADX WARN: Code duplicated, block: B:910:0x1398 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:921:0x13be A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:924:0x13ca  */
    /* JADX WARN: Code duplicated, block: B:927:0x13d8  */
    /* JADX WARN: Code duplicated, block: B:930:0x13ea  */
    /* JADX WARN: Code duplicated, block: B:932:0x13f6  */
    /* JADX WARN: Code duplicated, block: B:934:0x13fd  */
    /* JADX WARN: Code duplicated, block: B:938:0x1408  */
    /* JADX WARN: Code duplicated, block: B:940:0x141e  */
    /* JADX WARN: Code duplicated, block: B:941:0x144e  */
    /* JADX WARN: Code duplicated, block: B:943:0x1455  */
    /* JADX WARN: Code duplicated, block: B:944:0x1484  */
    /* JADX WARN: Code duplicated, block: B:946:0x1487  */
    /* JADX WARN: Code duplicated, block: B:948:0x14a1  */
    /* JADX WARN: Code duplicated, block: B:949:0x14d0  */
    /* JADX WARN: Code duplicated, block: B:951:0x14d7  */
    /* JADX WARN: Code duplicated, block: B:953:0x1506  */
    /* JADX WARN: Code duplicated, block: B:975:0x1512 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:979:0x150b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:985:0x0fc4 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:991:0x11d2 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:993:0x0fcb A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:847:0x121a, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:940:0x141e, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:943:0x1455, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:948:0x14a1, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:951:0x14d7, please report this as an issue */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 3 */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 4 */
    public int aqo() throws Throwable {
        long jCurrentTimeMillis;
        String str;
        Throwable th;
        ByteArrayOutputStream byteArrayOutputStream;
        ac acVarA;
        Throwable th2;
        IOException iOException;
        ByteArrayOutputStream byteArrayOutputStream2;
        UnknownHostException unknownHostException;
        ByteArrayOutputStream byteArrayOutputStream3;
        SocketTimeoutException socketTimeoutException;
        ByteArrayOutputStream byteArrayOutputStream4;
        MalformedURLException malformedURLException;
        ByteArrayOutputStream byteArrayOutputStream5;
        IllegalArgumentException illegalArgumentException;
        ByteArrayOutputStream byteArrayOutputStream6;
        FileNotFoundException fileNotFoundException;
        ByteArrayOutputStream byteArrayOutputStream7;
        InputStream inputStreamByteStream;
        Throwable th3;
        long j;
        long j2;
        int netType;
        String str2;
        StringBuilder sb;
        String str3;
        long j3;
        long j4;
        String str4;
        StringBuilder sb2;
        ByteArrayOutputStream byteArrayOutputStream8;
        int i;
        int netType2;
        int netType3;
        String str5;
        String str6;
        char c;
        CdnConfigModel cdnConfigModelArh = com.ximalaya.ting.android.player.a.d.arh();
        int i2 = 1;
        boolean z = cdnConfigModelArh == null;
        int i3 = 3;
        String string = UUID.randomUUID().toString();
        float f = 0.0f;
        com.ximalaya.ting.android.player.a.a aVar = null;
        boolean z2 = false;
        long jCurrentTimeMillis2 = 0;
        int i4 = 0;
        long jCurrentTimeMillis3 = 0;
        while (true) {
            i3--;
            if (i3 <= 0) {
                return -1;
            }
            jCurrentTimeMillis = System.currentTimeMillis();
            m.f(XMediaplayerJNI.ckV, "DownloadThread hls readData start:" + jCurrentTimeMillis);
            m.f(XMediaplayerJNI.ckV, "DownloadThread hls readData mCurrentDownloadUrl:" + this.cUu);
            if (!z) {
                aVar = new com.ximalaya.ting.android.player.a.a();
            }
            try {
                try {
                    m.f(XMediaplayerJNI.ckV, "HlsDownloadThread mPlayUrl:" + this.cUu);
                    String[] strArr = new String[i2];
                    strArr[0] = this.cUu;
                    String host = TextUtils.isEmpty(this.cUu) ? "" : Uri.parse(this.cUu).getHost();
                    String str7 = string;
                    try {
                        acVarA = p.a(strArr, null, 4, false, "GET");
                        try {
                            try {
                                this.cUu = strArr[0];
                                if (acVarA == null) {
                                    if (!z && aVar != null) {
                                        if (TextUtils.isEmpty(aVar.arf())) {
                                            aVar.mt(null);
                                        }
                                        if (TextUtils.isEmpty(aVar.are())) {
                                            aVar.ms("");
                                        }
                                        aVar.setTimestamp(System.currentTimeMillis());
                                        if (aVar.aqW() == null || !aVar.aqW().contains("success")) {
                                            aVar.mk("failed");
                                        }
                                        if (!z2) {
                                            int netType4 = cdnConfigModelArh.getNetType();
                                            if (netType4 == -1) {
                                                z = true;
                                            } else if (netType4 == 0) {
                                                this.bth = cdnConfigModelArh.getCdnNotWifiConnectTimeout();
                                                this.bti = cdnConfigModelArh.getCdnNotWifiAlertRate();
                                                if (jCurrentTimeMillis2 > this.bth * 1000) {
                                                    aVar.mr("cdn_connected_too_slow");
                                                    aVar.mq("connected_time=" + com.ximalaya.ting.android.player.a.d.a(jCurrentTimeMillis2, false) + "s, connected_time_threshold=" + this.bth + com.umeng.commonsdk.proguard.e.ap);
                                                } else if (this.bti > f) {
                                                    aVar.mr("cdn_download_too_slow");
                                                    aVar.mq("download_speed=" + com.ximalaya.ting.android.player.a.d.a(f, true) + "KB/s, download_speed_threshold=" + this.bti + "KB/s");
                                                }
                                            } else if (netType4 == 1) {
                                                this.bth = cdnConfigModelArh.getCdnWifiConnectTimeout();
                                                this.bti = cdnConfigModelArh.getCdnWifiAlertRate();
                                                this.bth = 0L;
                                                if (jCurrentTimeMillis2 > this.bth * 1000) {
                                                    aVar.mr("cdn_connected_too_slow");
                                                    aVar.mq("connected_time=" + com.ximalaya.ting.android.player.a.d.a(jCurrentTimeMillis2, false) + "s, connected_time_threshold=" + this.bth + com.umeng.commonsdk.proguard.e.ap);
                                                } else if (this.bti > f) {
                                                    aVar.mr("cdn_download_too_slow");
                                                    aVar.mq("download_speed=" + com.ximalaya.ting.android.player.a.d.a(f, true) + "KB/s, download_speed_threshold=" + this.bti + "KB/s");
                                                }
                                            }
                                        }
                                    }
                                    if (acVarA != null) {
                                        acVarA.close();
                                    }
                                    m.f(XMediaplayerJNI.ckV, "DownloadThread hls readData end:" + (System.currentTimeMillis() - jCurrentTimeMillis));
                                    string = str7;
                                } else {
                                    if (aVar != null) {
                                        try {
                                            try {
                                                jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                                                aVar.al(com.ximalaya.ting.android.player.a.d.a(jCurrentTimeMillis2, false));
                                                aVar.mn(this.cUu);
                                                aVar.mo(com.ximalaya.ting.android.player.a.d.co(this.cUu));
                                                aVar.setCdnDomain(host);
                                                aVar.setType("play_hls");
                                                aVar.mt(acVarA.ov("via"));
                                                str3 = str7;
                                                try {
                                                    aVar.mu(str3);
                                                } catch (FileNotFoundException e) {
                                                    e = e;
                                                    str = str3;
                                                    acVarA = acVarA;
                                                    jCurrentTimeMillis = jCurrentTimeMillis;
                                                    byteArrayOutputStream7 = null;
                                                    inputStreamByteStream = null;
                                                    fileNotFoundException = e;
                                                    if (!z) {
                                                        if (aVar.arg() <= 0.0f) {
                                                            jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                                                            aVar.al(com.ximalaya.ting.android.player.a.d.a(jCurrentTimeMillis2, false));
                                                        }
                                                        aVar.mr("system_exception");
                                                        aVar.mq(com.ximalaya.ting.android.player.a.d.r(fileNotFoundException));
                                                        aVar.mp("0.0");
                                                        aVar.mi(com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT);
                                                        aVar.mj(com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT);
                                                        aVar.mk("failed");
                                                    }
                                                    m.f(XMediaplayerJNI.ckV, "DownloadThread IOException:" + fileNotFoundException.toString());
                                                    if (!z) {
                                                        if (TextUtils.isEmpty(aVar.arf())) {
                                                            aVar.mt(null);
                                                        }
                                                        if (TextUtils.isEmpty(aVar.are())) {
                                                            aVar.ms("");
                                                        }
                                                        aVar.setTimestamp(System.currentTimeMillis());
                                                        if (aVar.aqW() != null) {
                                                            aVar.mk("failed");
                                                        } else {
                                                            aVar.mk("failed");
                                                        }
                                                    }
                                                    if (acVarA != null) {
                                                        acVarA.close();
                                                    }
                                                    if (inputStreamByteStream != null) {
                                                        try {
                                                            inputStreamByteStream.close();
                                                        } catch (IOException unused) {
                                                        }
                                                    }
                                                    if (byteArrayOutputStream7 != null) {
                                                        try {
                                                            byteArrayOutputStream7.close();
                                                        } catch (IOException unused2) {
                                                        }
                                                    }
                                                    str2 = XMediaplayerJNI.ckV;
                                                    sb = new StringBuilder();
                                                    sb.append("DownloadThread hls readData end:");
                                                    sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
                                                    m.f(str2, sb.toString());
                                                    if (aVar != null) {
                                                        com.ximalaya.ting.android.player.a.d.a(aVar, cdnConfigModelArh);
                                                    }
                                                    i3 = i3;
                                                    string = str;
                                                    i2 = 1;
                                                    z2 = true;
                                                } catch (SocketTimeoutException e2) {
                                                    e = e2;
                                                    str = str3;
                                                    acVarA = acVarA;
                                                    jCurrentTimeMillis = jCurrentTimeMillis;
                                                    byteArrayOutputStream4 = null;
                                                    inputStreamByteStream = null;
                                                    socketTimeoutException = e;
                                                    if (!z) {
                                                        aVar.mp("0.0");
                                                        if (aVar.arg() <= 0.0f) {
                                                            jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                                                            aVar.al(com.ximalaya.ting.android.player.a.d.a(jCurrentTimeMillis2, false));
                                                        }
                                                        if (TextUtils.isEmpty(socketTimeoutException.getMessage())) {
                                                            aVar.mr("cdn_socket_timeout");
                                                            aVar.mq(String.valueOf(socketTimeoutException) + com.ximalaya.ting.android.player.a.d.r(socketTimeoutException));
                                                        } else {
                                                            aVar.mr("cdn_connect_timeout");
                                                            aVar.mq(com.ximalaya.ting.android.player.a.d.r(socketTimeoutException));
                                                        }
                                                        aVar.mi(com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT);
                                                        aVar.mj(com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT);
                                                        aVar.mk("failed");
                                                        aVar.fB(true);
                                                    }
                                                    if (!z) {
                                                        if (TextUtils.isEmpty(aVar.arf())) {
                                                            aVar.mt(null);
                                                        }
                                                        if (TextUtils.isEmpty(aVar.are())) {
                                                            aVar.ms("");
                                                        }
                                                        aVar.setTimestamp(System.currentTimeMillis());
                                                        if (aVar.aqW() != null) {
                                                            aVar.mk("failed");
                                                        } else {
                                                            aVar.mk("failed");
                                                        }
                                                    }
                                                    if (acVarA != null) {
                                                        acVarA.close();
                                                    }
                                                    if (inputStreamByteStream != null) {
                                                        try {
                                                            inputStreamByteStream.close();
                                                        } catch (IOException unused3) {
                                                        }
                                                    }
                                                    if (byteArrayOutputStream4 != null) {
                                                        try {
                                                            byteArrayOutputStream4.close();
                                                        } catch (IOException unused4) {
                                                        }
                                                    }
                                                    str2 = XMediaplayerJNI.ckV;
                                                    sb = new StringBuilder();
                                                    sb.append("DownloadThread hls readData end:");
                                                    sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
                                                    m.f(str2, sb.toString());
                                                    if (aVar != null) {
                                                        com.ximalaya.ting.android.player.a.d.a(aVar, cdnConfigModelArh);
                                                    }
                                                    i3 = i3;
                                                    string = str;
                                                    i2 = 1;
                                                    z2 = true;
                                                } catch (IOException e3) {
                                                    e = e3;
                                                    str = str3;
                                                    acVarA = acVarA;
                                                    jCurrentTimeMillis = jCurrentTimeMillis;
                                                    i4 = i4;
                                                    byteArrayOutputStream2 = null;
                                                    inputStreamByteStream = null;
                                                    iOException = e;
                                                    if (z) {
                                                        jCurrentTimeMillis2 = jCurrentTimeMillis2;
                                                    } else {
                                                        jCurrentTimeMillis2 = jCurrentTimeMillis2;
                                                    }
                                                    m.f(XMediaplayerJNI.ckV, "HlsDownloadThread IOException:" + iOException.toString());
                                                    if (!z) {
                                                        if (TextUtils.isEmpty(aVar.arf())) {
                                                            aVar.mt(null);
                                                        }
                                                        if (TextUtils.isEmpty(aVar.are())) {
                                                            aVar.ms("");
                                                        }
                                                        aVar.setTimestamp(System.currentTimeMillis());
                                                        if (aVar.aqW() != null) {
                                                            aVar.mk("failed");
                                                        } else {
                                                            aVar.mk("failed");
                                                        }
                                                    }
                                                    if (acVarA != null) {
                                                        acVarA.close();
                                                    }
                                                    if (inputStreamByteStream != null) {
                                                        try {
                                                            inputStreamByteStream.close();
                                                        } catch (IOException unused5) {
                                                        }
                                                    }
                                                    if (byteArrayOutputStream2 != null) {
                                                        try {
                                                            byteArrayOutputStream2.close();
                                                        } catch (IOException unused6) {
                                                        }
                                                    }
                                                    m.f(XMediaplayerJNI.ckV, "DownloadThread hls readData end:" + (System.currentTimeMillis() - jCurrentTimeMillis));
                                                    i4 = i4;
                                                    if (aVar != null) {
                                                        com.ximalaya.ting.android.player.a.d.a(aVar, cdnConfigModelArh);
                                                    }
                                                    i3 = i3;
                                                    string = str;
                                                    i2 = 1;
                                                    z2 = true;
                                                } catch (IllegalArgumentException e4) {
                                                    e = e4;
                                                    str = str3;
                                                    acVarA = acVarA;
                                                    jCurrentTimeMillis = jCurrentTimeMillis;
                                                    byteArrayOutputStream6 = null;
                                                    inputStreamByteStream = null;
                                                    illegalArgumentException = e;
                                                    if (!z) {
                                                        if (aVar.arg() <= 0.0f) {
                                                            jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                                                            aVar.al(com.ximalaya.ting.android.player.a.d.a(jCurrentTimeMillis2, false));
                                                        }
                                                        aVar.mr("dns_fail");
                                                        aVar.mq(com.ximalaya.ting.android.player.a.d.r(illegalArgumentException));
                                                        aVar.mp("0.0");
                                                        aVar.mi(com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT);
                                                        aVar.mj(com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT);
                                                        aVar.mk("failed");
                                                    }
                                                    if (!z) {
                                                        if (TextUtils.isEmpty(aVar.arf())) {
                                                            aVar.mt(null);
                                                        }
                                                        if (TextUtils.isEmpty(aVar.are())) {
                                                            aVar.ms("");
                                                        }
                                                        aVar.setTimestamp(System.currentTimeMillis());
                                                        if (aVar.aqW() != null) {
                                                            aVar.mk("failed");
                                                        } else {
                                                            aVar.mk("failed");
                                                        }
                                                    }
                                                    if (acVarA != null) {
                                                        acVarA.close();
                                                    }
                                                    if (inputStreamByteStream != null) {
                                                        try {
                                                            inputStreamByteStream.close();
                                                        } catch (IOException unused7) {
                                                        }
                                                    }
                                                    if (byteArrayOutputStream6 != null) {
                                                        try {
                                                            byteArrayOutputStream6.close();
                                                        } catch (IOException unused8) {
                                                        }
                                                    }
                                                    str2 = XMediaplayerJNI.ckV;
                                                    sb = new StringBuilder();
                                                    sb.append("DownloadThread hls readData end:");
                                                    sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
                                                    m.f(str2, sb.toString());
                                                    if (aVar != null) {
                                                        com.ximalaya.ting.android.player.a.d.a(aVar, cdnConfigModelArh);
                                                    }
                                                    i3 = i3;
                                                    string = str;
                                                    i2 = 1;
                                                    z2 = true;
                                                } catch (MalformedURLException e5) {
                                                    e = e5;
                                                    str = str3;
                                                    acVarA = acVarA;
                                                    jCurrentTimeMillis = jCurrentTimeMillis;
                                                    byteArrayOutputStream5 = null;
                                                    inputStreamByteStream = null;
                                                    malformedURLException = e;
                                                    if (z) {
                                                    }
                                                    m.f(XMediaplayerJNI.ckV, "HlsDownloadThread MalformedURLException:" + malformedURLException.toString());
                                                    if (!z) {
                                                        if (TextUtils.isEmpty(aVar.arf())) {
                                                            aVar.mt(null);
                                                        }
                                                        if (TextUtils.isEmpty(aVar.are())) {
                                                            aVar.ms("");
                                                        }
                                                        aVar.setTimestamp(System.currentTimeMillis());
                                                        if (aVar.aqW() != null) {
                                                            aVar.mk("failed");
                                                        } else {
                                                            aVar.mk("failed");
                                                        }
                                                    }
                                                    if (acVarA != null) {
                                                        acVarA.close();
                                                    }
                                                    if (inputStreamByteStream != null) {
                                                        try {
                                                            inputStreamByteStream.close();
                                                        } catch (IOException unused9) {
                                                        }
                                                    }
                                                    if (byteArrayOutputStream5 != null) {
                                                        try {
                                                            byteArrayOutputStream5.close();
                                                        } catch (IOException unused10) {
                                                        }
                                                    }
                                                    m.f(XMediaplayerJNI.ckV, "DownloadThread hls readData end:" + (System.currentTimeMillis() - jCurrentTimeMillis));
                                                    if (aVar != null) {
                                                        com.ximalaya.ting.android.player.a.d.a(aVar, cdnConfigModelArh);
                                                    }
                                                    i3 = i3;
                                                    string = str;
                                                    i2 = 1;
                                                    z2 = true;
                                                } catch (UnknownHostException e6) {
                                                    e = e6;
                                                    str = str3;
                                                    acVarA = acVarA;
                                                    jCurrentTimeMillis = jCurrentTimeMillis;
                                                    byteArrayOutputStream3 = null;
                                                    inputStreamByteStream = null;
                                                    unknownHostException = e;
                                                    if (!z) {
                                                        if (aVar.arg() <= 0.0f) {
                                                            jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                                                            aVar.al(com.ximalaya.ting.android.player.a.d.a(jCurrentTimeMillis2, false));
                                                        }
                                                        aVar.mr("dns_fail");
                                                        aVar.mq(com.ximalaya.ting.android.player.a.d.r(unknownHostException));
                                                        aVar.mp("0.0");
                                                        aVar.mi(com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT);
                                                        aVar.mj(com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT);
                                                        aVar.mk("failed");
                                                    }
                                                    if (!z) {
                                                        if (TextUtils.isEmpty(aVar.arf())) {
                                                            aVar.mt(null);
                                                        }
                                                        if (TextUtils.isEmpty(aVar.are())) {
                                                            aVar.ms("");
                                                        }
                                                        aVar.setTimestamp(System.currentTimeMillis());
                                                        if (aVar.aqW() != null) {
                                                            aVar.mk("failed");
                                                        } else {
                                                            aVar.mk("failed");
                                                        }
                                                    }
                                                    if (acVarA != null) {
                                                        acVarA.close();
                                                    }
                                                    if (inputStreamByteStream != null) {
                                                        try {
                                                            inputStreamByteStream.close();
                                                        } catch (IOException unused11) {
                                                        }
                                                    }
                                                    if (byteArrayOutputStream3 != null) {
                                                        try {
                                                            byteArrayOutputStream3.close();
                                                        } catch (IOException unused12) {
                                                        }
                                                    }
                                                    str2 = XMediaplayerJNI.ckV;
                                                    sb = new StringBuilder();
                                                    sb.append("DownloadThread hls readData end:");
                                                    sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
                                                    m.f(str2, sb.toString());
                                                    if (aVar != null) {
                                                        com.ximalaya.ting.android.player.a.d.a(aVar, cdnConfigModelArh);
                                                    }
                                                    i3 = i3;
                                                    string = str;
                                                    i2 = 1;
                                                    z2 = true;
                                                } catch (Throwable th4) {
                                                    th = th4;
                                                    str = str3;
                                                    acVarA = acVarA;
                                                    jCurrentTimeMillis = jCurrentTimeMillis;
                                                    i4 = i4;
                                                    byteArrayOutputStream = null;
                                                    inputStreamByteStream = null;
                                                    th2 = th;
                                                    try {
                                                        if (!(th2 instanceof i)) {
                                                            long j5 = jCurrentTimeMillis2;
                                                            try {
                                                                throw th2;
                                                            } catch (Throwable th5) {
                                                                th = th5;
                                                                jCurrentTimeMillis2 = j5;
                                                                if (!z) {
                                                                    if (TextUtils.isEmpty(aVar.arf())) {
                                                                        aVar.mt(null);
                                                                    }
                                                                    if (TextUtils.isEmpty(aVar.are())) {
                                                                        aVar.ms("");
                                                                    }
                                                                    aVar.setTimestamp(System.currentTimeMillis());
                                                                    if (aVar.aqW() != null) {
                                                                        aVar.mk("failed");
                                                                    } else {
                                                                        aVar.mk("failed");
                                                                    }
                                                                    if (!z2) {
                                                                        if (netType == 0) {
                                                                            this.bth = cdnConfigModelArh.getCdnNotWifiConnectTimeout();
                                                                            this.bti = cdnConfigModelArh.getCdnNotWifiAlertRate();
                                                                            if (jCurrentTimeMillis2 > this.bth * 1000) {
                                                                                aVar.mr("cdn_connected_too_slow");
                                                                                aVar.mq("connected_time=" + com.ximalaya.ting.android.player.a.d.a(jCurrentTimeMillis2, false) + "s, connected_time_threshold=" + this.bth + com.umeng.commonsdk.proguard.e.ap);
                                                                            } else if (this.bti > f) {
                                                                                aVar.mr("cdn_download_too_slow");
                                                                                aVar.mq("download_speed=" + com.ximalaya.ting.android.player.a.d.a(f, true) + "KB/s, download_speed_threshold=" + this.bti + "KB/s");
                                                                            }
                                                                        } else if (netType == 1) {
                                                                            this.bth = cdnConfigModelArh.getCdnWifiConnectTimeout();
                                                                            this.bti = cdnConfigModelArh.getCdnWifiAlertRate();
                                                                            this.bth = 0L;
                                                                            if (jCurrentTimeMillis2 > this.bth * 1000) {
                                                                                aVar.mr("cdn_connected_too_slow");
                                                                                aVar.mq("connected_time=" + com.ximalaya.ting.android.player.a.d.a(jCurrentTimeMillis2, false) + "s, connected_time_threshold=" + this.bth + com.umeng.commonsdk.proguard.e.ap);
                                                                            } else if (this.bti > f) {
                                                                                aVar.mr("cdn_download_too_slow");
                                                                                aVar.mq("download_speed=" + com.ximalaya.ting.android.player.a.d.a(f, true) + "KB/s, download_speed_threshold=" + this.bti + "KB/s");
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                                if (acVarA != null) {
                                                                    acVarA.close();
                                                                }
                                                                if (inputStreamByteStream != null) {
                                                                    try {
                                                                        inputStreamByteStream.close();
                                                                    } catch (IOException unused13) {
                                                                    }
                                                                }
                                                                if (byteArrayOutputStream != null) {
                                                                    try {
                                                                        byteArrayOutputStream.close();
                                                                    } catch (IOException unused14) {
                                                                    }
                                                                }
                                                                m.f(XMediaplayerJNI.ckV, "DownloadThread hls readData end:" + (System.currentTimeMillis() - jCurrentTimeMillis));
                                                                throw th;
                                                            }
                                                        }
                                                        if (z) {
                                                            j = jCurrentTimeMillis2;
                                                        } else {
                                                            j = jCurrentTimeMillis2;
                                                        }
                                                        if (!z) {
                                                            if (TextUtils.isEmpty(aVar.arf())) {
                                                                aVar.mt(null);
                                                            }
                                                            if (TextUtils.isEmpty(aVar.are())) {
                                                                aVar.ms("");
                                                            }
                                                            aVar.setTimestamp(System.currentTimeMillis());
                                                            if (aVar.aqW() != null) {
                                                                aVar.mk("failed");
                                                            } else {
                                                                aVar.mk("failed");
                                                            }
                                                        }
                                                        if (acVarA != null) {
                                                            acVarA.close();
                                                        }
                                                        if (inputStreamByteStream != null) {
                                                            try {
                                                                inputStreamByteStream.close();
                                                            } catch (IOException unused15) {
                                                            }
                                                        }
                                                        if (byteArrayOutputStream != null) {
                                                            try {
                                                                byteArrayOutputStream.close();
                                                            } catch (IOException unused16) {
                                                            }
                                                        }
                                                        m.f(XMediaplayerJNI.ckV, "DownloadThread hls readData end:" + (System.currentTimeMillis() - jCurrentTimeMillis));
                                                        i4 = i4;
                                                        jCurrentTimeMillis2 = j;
                                                        if (aVar != null) {
                                                            com.ximalaya.ting.android.player.a.d.a(aVar, cdnConfigModelArh);
                                                        }
                                                        i3 = i3;
                                                        string = str;
                                                        i2 = 1;
                                                        z2 = true;
                                                    } catch (Throwable th6) {
                                                        th3 = th6;
                                                        th = th3;
                                                        if (!z) {
                                                            if (TextUtils.isEmpty(aVar.arf())) {
                                                                aVar.mt(null);
                                                            }
                                                            if (TextUtils.isEmpty(aVar.are())) {
                                                                aVar.ms("");
                                                            }
                                                            aVar.setTimestamp(System.currentTimeMillis());
                                                            if (aVar.aqW() != null) {
                                                                aVar.mk("failed");
                                                            } else {
                                                                aVar.mk("failed");
                                                            }
                                                            if (!z2) {
                                                                if (netType == 0) {
                                                                    this.bth = cdnConfigModelArh.getCdnNotWifiConnectTimeout();
                                                                    this.bti = cdnConfigModelArh.getCdnNotWifiAlertRate();
                                                                    if (jCurrentTimeMillis2 > this.bth * 1000) {
                                                                        aVar.mr("cdn_connected_too_slow");
                                                                        aVar.mq("connected_time=" + com.ximalaya.ting.android.player.a.d.a(jCurrentTimeMillis2, false) + "s, connected_time_threshold=" + this.bth + com.umeng.commonsdk.proguard.e.ap);
                                                                    } else if (this.bti > f) {
                                                                        aVar.mr("cdn_download_too_slow");
                                                                        aVar.mq("download_speed=" + com.ximalaya.ting.android.player.a.d.a(f, true) + "KB/s, download_speed_threshold=" + this.bti + "KB/s");
                                                                    }
                                                                } else if (netType == 1) {
                                                                    this.bth = cdnConfigModelArh.getCdnWifiConnectTimeout();
                                                                    this.bti = cdnConfigModelArh.getCdnWifiAlertRate();
                                                                    this.bth = 0L;
                                                                    if (jCurrentTimeMillis2 > this.bth * 1000) {
                                                                        aVar.mr("cdn_connected_too_slow");
                                                                        aVar.mq("connected_time=" + com.ximalaya.ting.android.player.a.d.a(jCurrentTimeMillis2, false) + "s, connected_time_threshold=" + this.bth + com.umeng.commonsdk.proguard.e.ap);
                                                                    } else if (this.bti > f) {
                                                                        aVar.mr("cdn_download_too_slow");
                                                                        aVar.mq("download_speed=" + com.ximalaya.ting.android.player.a.d.a(f, true) + "KB/s, download_speed_threshold=" + this.bti + "KB/s");
                                                                    }
                                                                }
                                                            }
                                                        }
                                                        if (acVarA != null) {
                                                            acVarA.close();
                                                        }
                                                        if (inputStreamByteStream != null) {
                                                            inputStreamByteStream.close();
                                                        }
                                                        if (byteArrayOutputStream != null) {
                                                            byteArrayOutputStream.close();
                                                        }
                                                        m.f(XMediaplayerJNI.ckV, "DownloadThread hls readData end:" + (System.currentTimeMillis() - jCurrentTimeMillis));
                                                        throw th;
                                                    }
                                                    if (!z) {
                                                        if (TextUtils.isEmpty(aVar.arf())) {
                                                            aVar.mt(null);
                                                        }
                                                        if (TextUtils.isEmpty(aVar.are())) {
                                                            aVar.ms("");
                                                        }
                                                        aVar.setTimestamp(System.currentTimeMillis());
                                                        if (aVar.aqW() != null) {
                                                            aVar.mk("failed");
                                                        } else {
                                                            aVar.mk("failed");
                                                        }
                                                        if (!z2) {
                                                            if (netType == 0) {
                                                                this.bth = cdnConfigModelArh.getCdnNotWifiConnectTimeout();
                                                                this.bti = cdnConfigModelArh.getCdnNotWifiAlertRate();
                                                                if (jCurrentTimeMillis2 > this.bth * 1000) {
                                                                    aVar.mr("cdn_connected_too_slow");
                                                                    aVar.mq("connected_time=" + com.ximalaya.ting.android.player.a.d.a(jCurrentTimeMillis2, false) + "s, connected_time_threshold=" + this.bth + com.umeng.commonsdk.proguard.e.ap);
                                                                } else if (this.bti > f) {
                                                                    aVar.mr("cdn_download_too_slow");
                                                                    aVar.mq("download_speed=" + com.ximalaya.ting.android.player.a.d.a(f, true) + "KB/s, download_speed_threshold=" + this.bti + "KB/s");
                                                                }
                                                            } else if (netType == 1) {
                                                                this.bth = cdnConfigModelArh.getCdnWifiConnectTimeout();
                                                                this.bti = cdnConfigModelArh.getCdnWifiAlertRate();
                                                                this.bth = 0L;
                                                                if (jCurrentTimeMillis2 > this.bth * 1000) {
                                                                    aVar.mr("cdn_connected_too_slow");
                                                                    aVar.mq("connected_time=" + com.ximalaya.ting.android.player.a.d.a(jCurrentTimeMillis2, false) + "s, connected_time_threshold=" + this.bth + com.umeng.commonsdk.proguard.e.ap);
                                                                } else if (this.bti > f) {
                                                                    aVar.mr("cdn_download_too_slow");
                                                                    aVar.mq("download_speed=" + com.ximalaya.ting.android.player.a.d.a(f, true) + "KB/s, download_speed_threshold=" + this.bti + "KB/s");
                                                                }
                                                            }
                                                        }
                                                    }
                                                    if (acVarA != null) {
                                                        acVarA.close();
                                                    }
                                                    if (inputStreamByteStream != null) {
                                                        inputStreamByteStream.close();
                                                    }
                                                    if (byteArrayOutputStream != null) {
                                                        byteArrayOutputStream.close();
                                                    }
                                                    m.f(XMediaplayerJNI.ckV, "DownloadThread hls readData end:" + (System.currentTimeMillis() - jCurrentTimeMillis));
                                                    throw th;
                                                }
                                            } catch (Throwable th7) {
                                                th = th7;
                                                jCurrentTimeMillis = jCurrentTimeMillis;
                                                byteArrayOutputStream = null;
                                                inputStreamByteStream = null;
                                                if (!z) {
                                                    if (TextUtils.isEmpty(aVar.arf())) {
                                                        aVar.mt(null);
                                                    }
                                                    if (TextUtils.isEmpty(aVar.are())) {
                                                        aVar.ms("");
                                                    }
                                                    aVar.setTimestamp(System.currentTimeMillis());
                                                    if (aVar.aqW() != null) {
                                                        aVar.mk("failed");
                                                    } else {
                                                        aVar.mk("failed");
                                                    }
                                                    if (!z2) {
                                                        if (netType == 0) {
                                                            this.bth = cdnConfigModelArh.getCdnNotWifiConnectTimeout();
                                                            this.bti = cdnConfigModelArh.getCdnNotWifiAlertRate();
                                                            if (jCurrentTimeMillis2 > this.bth * 1000) {
                                                                aVar.mr("cdn_connected_too_slow");
                                                                aVar.mq("connected_time=" + com.ximalaya.ting.android.player.a.d.a(jCurrentTimeMillis2, false) + "s, connected_time_threshold=" + this.bth + com.umeng.commonsdk.proguard.e.ap);
                                                            } else if (this.bti > f) {
                                                                aVar.mr("cdn_download_too_slow");
                                                                aVar.mq("download_speed=" + com.ximalaya.ting.android.player.a.d.a(f, true) + "KB/s, download_speed_threshold=" + this.bti + "KB/s");
                                                            }
                                                        } else if (netType == 1) {
                                                            this.bth = cdnConfigModelArh.getCdnWifiConnectTimeout();
                                                            this.bti = cdnConfigModelArh.getCdnWifiAlertRate();
                                                            this.bth = 0L;
                                                            if (jCurrentTimeMillis2 > this.bth * 1000) {
                                                                aVar.mr("cdn_connected_too_slow");
                                                                aVar.mq("connected_time=" + com.ximalaya.ting.android.player.a.d.a(jCurrentTimeMillis2, false) + "s, connected_time_threshold=" + this.bth + com.umeng.commonsdk.proguard.e.ap);
                                                            } else if (this.bti > f) {
                                                                aVar.mr("cdn_download_too_slow");
                                                                aVar.mq("download_speed=" + com.ximalaya.ting.android.player.a.d.a(f, true) + "KB/s, download_speed_threshold=" + this.bti + "KB/s");
                                                            }
                                                        }
                                                    }
                                                }
                                                if (acVarA != null) {
                                                    acVarA.close();
                                                }
                                                if (inputStreamByteStream != null) {
                                                    inputStreamByteStream.close();
                                                }
                                                if (byteArrayOutputStream != null) {
                                                    byteArrayOutputStream.close();
                                                }
                                                m.f(XMediaplayerJNI.ckV, "DownloadThread hls readData end:" + (System.currentTimeMillis() - jCurrentTimeMillis));
                                                throw th;
                                            }
                                        } catch (FileNotFoundException e7) {
                                            fileNotFoundException = e7;
                                            jCurrentTimeMillis = jCurrentTimeMillis;
                                            str = str7;
                                            byteArrayOutputStream7 = null;
                                            inputStreamByteStream = null;
                                            if (!z) {
                                                if (aVar.arg() <= 0.0f) {
                                                    jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                                                    aVar.al(com.ximalaya.ting.android.player.a.d.a(jCurrentTimeMillis2, false));
                                                }
                                                aVar.mr("system_exception");
                                                aVar.mq(com.ximalaya.ting.android.player.a.d.r(fileNotFoundException));
                                                aVar.mp("0.0");
                                                aVar.mi(com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT);
                                                aVar.mj(com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT);
                                                aVar.mk("failed");
                                            }
                                            m.f(XMediaplayerJNI.ckV, "DownloadThread IOException:" + fileNotFoundException.toString());
                                            if (!z) {
                                                if (TextUtils.isEmpty(aVar.arf())) {
                                                    aVar.mt(null);
                                                }
                                                if (TextUtils.isEmpty(aVar.are())) {
                                                    aVar.ms("");
                                                }
                                                aVar.setTimestamp(System.currentTimeMillis());
                                                if (aVar.aqW() != null) {
                                                    aVar.mk("failed");
                                                } else {
                                                    aVar.mk("failed");
                                                }
                                            }
                                            if (acVarA != null) {
                                                acVarA.close();
                                            }
                                            if (inputStreamByteStream != null) {
                                                inputStreamByteStream.close();
                                            }
                                            if (byteArrayOutputStream7 != null) {
                                                byteArrayOutputStream7.close();
                                            }
                                            str2 = XMediaplayerJNI.ckV;
                                            sb = new StringBuilder();
                                            sb.append("DownloadThread hls readData end:");
                                            sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
                                            m.f(str2, sb.toString());
                                            if (aVar != null) {
                                                com.ximalaya.ting.android.player.a.d.a(aVar, cdnConfigModelArh);
                                            }
                                            i3 = i3;
                                            string = str;
                                            i2 = 1;
                                            z2 = true;
                                        } catch (IllegalArgumentException e8) {
                                            illegalArgumentException = e8;
                                            jCurrentTimeMillis = jCurrentTimeMillis;
                                            str = str7;
                                            byteArrayOutputStream6 = null;
                                            inputStreamByteStream = null;
                                            if (!z) {
                                                if (aVar.arg() <= 0.0f) {
                                                    jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                                                    aVar.al(com.ximalaya.ting.android.player.a.d.a(jCurrentTimeMillis2, false));
                                                }
                                                aVar.mr("dns_fail");
                                                aVar.mq(com.ximalaya.ting.android.player.a.d.r(illegalArgumentException));
                                                aVar.mp("0.0");
                                                aVar.mi(com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT);
                                                aVar.mj(com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT);
                                                aVar.mk("failed");
                                            }
                                            if (!z) {
                                                if (TextUtils.isEmpty(aVar.arf())) {
                                                    aVar.mt(null);
                                                }
                                                if (TextUtils.isEmpty(aVar.are())) {
                                                    aVar.ms("");
                                                }
                                                aVar.setTimestamp(System.currentTimeMillis());
                                                if (aVar.aqW() != null) {
                                                    aVar.mk("failed");
                                                } else {
                                                    aVar.mk("failed");
                                                }
                                            }
                                            if (acVarA != null) {
                                                acVarA.close();
                                            }
                                            if (inputStreamByteStream != null) {
                                                inputStreamByteStream.close();
                                            }
                                            if (byteArrayOutputStream6 != null) {
                                                byteArrayOutputStream6.close();
                                            }
                                            str2 = XMediaplayerJNI.ckV;
                                            sb = new StringBuilder();
                                            sb.append("DownloadThread hls readData end:");
                                            sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
                                            m.f(str2, sb.toString());
                                            if (aVar != null) {
                                                com.ximalaya.ting.android.player.a.d.a(aVar, cdnConfigModelArh);
                                            }
                                            i3 = i3;
                                            string = str;
                                            i2 = 1;
                                            z2 = true;
                                        } catch (MalformedURLException e9) {
                                            malformedURLException = e9;
                                            jCurrentTimeMillis = jCurrentTimeMillis;
                                            str = str7;
                                            byteArrayOutputStream5 = null;
                                            inputStreamByteStream = null;
                                            if (z) {
                                            }
                                            m.f(XMediaplayerJNI.ckV, "HlsDownloadThread MalformedURLException:" + malformedURLException.toString());
                                            if (!z) {
                                                if (TextUtils.isEmpty(aVar.arf())) {
                                                    aVar.mt(null);
                                                }
                                                if (TextUtils.isEmpty(aVar.are())) {
                                                    aVar.ms("");
                                                }
                                                aVar.setTimestamp(System.currentTimeMillis());
                                                if (aVar.aqW() != null) {
                                                    aVar.mk("failed");
                                                } else {
                                                    aVar.mk("failed");
                                                }
                                            }
                                            if (acVarA != null) {
                                                acVarA.close();
                                            }
                                            if (inputStreamByteStream != null) {
                                                inputStreamByteStream.close();
                                            }
                                            if (byteArrayOutputStream5 != null) {
                                                byteArrayOutputStream5.close();
                                            }
                                            m.f(XMediaplayerJNI.ckV, "DownloadThread hls readData end:" + (System.currentTimeMillis() - jCurrentTimeMillis));
                                            if (aVar != null) {
                                                com.ximalaya.ting.android.player.a.d.a(aVar, cdnConfigModelArh);
                                            }
                                            i3 = i3;
                                            string = str;
                                            i2 = 1;
                                            z2 = true;
                                        } catch (SocketTimeoutException e10) {
                                            socketTimeoutException = e10;
                                            jCurrentTimeMillis = jCurrentTimeMillis;
                                            str = str7;
                                            byteArrayOutputStream4 = null;
                                            inputStreamByteStream = null;
                                            if (!z) {
                                                aVar.mp("0.0");
                                                if (aVar.arg() <= 0.0f) {
                                                    jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                                                    aVar.al(com.ximalaya.ting.android.player.a.d.a(jCurrentTimeMillis2, false));
                                                }
                                                if (TextUtils.isEmpty(socketTimeoutException.getMessage())) {
                                                    aVar.mr("cdn_socket_timeout");
                                                    aVar.mq(String.valueOf(socketTimeoutException) + com.ximalaya.ting.android.player.a.d.r(socketTimeoutException));
                                                } else {
                                                    aVar.mr("cdn_connect_timeout");
                                                    aVar.mq(com.ximalaya.ting.android.player.a.d.r(socketTimeoutException));
                                                }
                                                aVar.mi(com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT);
                                                aVar.mj(com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT);
                                                aVar.mk("failed");
                                                aVar.fB(true);
                                            }
                                            if (!z) {
                                                if (TextUtils.isEmpty(aVar.arf())) {
                                                    aVar.mt(null);
                                                }
                                                if (TextUtils.isEmpty(aVar.are())) {
                                                    aVar.ms("");
                                                }
                                                aVar.setTimestamp(System.currentTimeMillis());
                                                if (aVar.aqW() != null) {
                                                    aVar.mk("failed");
                                                } else {
                                                    aVar.mk("failed");
                                                }
                                            }
                                            if (acVarA != null) {
                                                acVarA.close();
                                            }
                                            if (inputStreamByteStream != null) {
                                                inputStreamByteStream.close();
                                            }
                                            if (byteArrayOutputStream4 != null) {
                                                byteArrayOutputStream4.close();
                                            }
                                            str2 = XMediaplayerJNI.ckV;
                                            sb = new StringBuilder();
                                            sb.append("DownloadThread hls readData end:");
                                            sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
                                            m.f(str2, sb.toString());
                                            if (aVar != null) {
                                                com.ximalaya.ting.android.player.a.d.a(aVar, cdnConfigModelArh);
                                            }
                                            i3 = i3;
                                            string = str;
                                            i2 = 1;
                                            z2 = true;
                                        } catch (UnknownHostException e11) {
                                            unknownHostException = e11;
                                            jCurrentTimeMillis = jCurrentTimeMillis;
                                            str = str7;
                                            byteArrayOutputStream3 = null;
                                            inputStreamByteStream = null;
                                            if (!z) {
                                                if (aVar.arg() <= 0.0f) {
                                                    jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                                                    aVar.al(com.ximalaya.ting.android.player.a.d.a(jCurrentTimeMillis2, false));
                                                }
                                                aVar.mr("dns_fail");
                                                aVar.mq(com.ximalaya.ting.android.player.a.d.r(unknownHostException));
                                                aVar.mp("0.0");
                                                aVar.mi(com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT);
                                                aVar.mj(com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT);
                                                aVar.mk("failed");
                                            }
                                            if (!z) {
                                                if (TextUtils.isEmpty(aVar.arf())) {
                                                    aVar.mt(null);
                                                }
                                                if (TextUtils.isEmpty(aVar.are())) {
                                                    aVar.ms("");
                                                }
                                                aVar.setTimestamp(System.currentTimeMillis());
                                                if (aVar.aqW() != null) {
                                                    aVar.mk("failed");
                                                } else {
                                                    aVar.mk("failed");
                                                }
                                            }
                                            if (acVarA != null) {
                                                acVarA.close();
                                            }
                                            if (inputStreamByteStream != null) {
                                                inputStreamByteStream.close();
                                            }
                                            if (byteArrayOutputStream3 != null) {
                                                byteArrayOutputStream3.close();
                                            }
                                            str2 = XMediaplayerJNI.ckV;
                                            sb = new StringBuilder();
                                            sb.append("DownloadThread hls readData end:");
                                            sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
                                            m.f(str2, sb.toString());
                                            if (aVar != null) {
                                                com.ximalaya.ting.android.player.a.d.a(aVar, cdnConfigModelArh);
                                            }
                                            i3 = i3;
                                            string = str;
                                            i2 = 1;
                                            z2 = true;
                                        } catch (IOException e12) {
                                            iOException = e12;
                                            jCurrentTimeMillis = jCurrentTimeMillis;
                                            str = str7;
                                            byteArrayOutputStream2 = null;
                                            inputStreamByteStream = null;
                                            if (z) {
                                                jCurrentTimeMillis2 = jCurrentTimeMillis2;
                                            } else {
                                                jCurrentTimeMillis2 = jCurrentTimeMillis2;
                                            }
                                            m.f(XMediaplayerJNI.ckV, "HlsDownloadThread IOException:" + iOException.toString());
                                            if (!z) {
                                                if (TextUtils.isEmpty(aVar.arf())) {
                                                    aVar.mt(null);
                                                }
                                                if (TextUtils.isEmpty(aVar.are())) {
                                                    aVar.ms("");
                                                }
                                                aVar.setTimestamp(System.currentTimeMillis());
                                                if (aVar.aqW() != null) {
                                                    aVar.mk("failed");
                                                } else {
                                                    aVar.mk("failed");
                                                }
                                            }
                                            if (acVarA != null) {
                                                acVarA.close();
                                            }
                                            if (inputStreamByteStream != null) {
                                                inputStreamByteStream.close();
                                            }
                                            if (byteArrayOutputStream2 != null) {
                                                byteArrayOutputStream2.close();
                                            }
                                            m.f(XMediaplayerJNI.ckV, "DownloadThread hls readData end:" + (System.currentTimeMillis() - jCurrentTimeMillis));
                                            i4 = i4;
                                            if (aVar != null) {
                                                com.ximalaya.ting.android.player.a.d.a(aVar, cdnConfigModelArh);
                                            }
                                            i3 = i3;
                                            string = str;
                                            i2 = 1;
                                            z2 = true;
                                        } catch (Throwable th8) {
                                            th2 = th8;
                                            jCurrentTimeMillis = jCurrentTimeMillis;
                                            str = str7;
                                            byteArrayOutputStream = null;
                                            inputStreamByteStream = null;
                                            if (!(th2 instanceof i)) {
                                                long j6 = jCurrentTimeMillis2;
                                                throw th2;
                                            }
                                            if (z) {
                                                j = jCurrentTimeMillis2;
                                            } else {
                                                j = jCurrentTimeMillis2;
                                            }
                                            if (!z) {
                                                if (TextUtils.isEmpty(aVar.arf())) {
                                                    aVar.mt(null);
                                                }
                                                if (TextUtils.isEmpty(aVar.are())) {
                                                    aVar.ms("");
                                                }
                                                aVar.setTimestamp(System.currentTimeMillis());
                                                if (aVar.aqW() != null) {
                                                    aVar.mk("failed");
                                                } else {
                                                    aVar.mk("failed");
                                                }
                                            }
                                            if (acVarA != null) {
                                                acVarA.close();
                                            }
                                            if (inputStreamByteStream != null) {
                                                inputStreamByteStream.close();
                                            }
                                            if (byteArrayOutputStream != null) {
                                                byteArrayOutputStream.close();
                                            }
                                            m.f(XMediaplayerJNI.ckV, "DownloadThread hls readData end:" + (System.currentTimeMillis() - jCurrentTimeMillis));
                                            i4 = i4;
                                            jCurrentTimeMillis2 = j;
                                            if (aVar != null) {
                                                com.ximalaya.ting.android.player.a.d.a(aVar, cdnConfigModelArh);
                                            }
                                            i3 = i3;
                                            string = str;
                                            i2 = 1;
                                            z2 = true;
                                            if (!z) {
                                                if (TextUtils.isEmpty(aVar.arf())) {
                                                    aVar.mt(null);
                                                }
                                                if (TextUtils.isEmpty(aVar.are())) {
                                                    aVar.ms("");
                                                }
                                                aVar.setTimestamp(System.currentTimeMillis());
                                                if (aVar.aqW() != null) {
                                                    aVar.mk("failed");
                                                } else {
                                                    aVar.mk("failed");
                                                }
                                                if (!z2) {
                                                    if (netType == 0) {
                                                        this.bth = cdnConfigModelArh.getCdnNotWifiConnectTimeout();
                                                        this.bti = cdnConfigModelArh.getCdnNotWifiAlertRate();
                                                        if (jCurrentTimeMillis2 > this.bth * 1000) {
                                                            aVar.mr("cdn_connected_too_slow");
                                                            aVar.mq("connected_time=" + com.ximalaya.ting.android.player.a.d.a(jCurrentTimeMillis2, false) + "s, connected_time_threshold=" + this.bth + com.umeng.commonsdk.proguard.e.ap);
                                                        } else if (this.bti > f) {
                                                            aVar.mr("cdn_download_too_slow");
                                                            aVar.mq("download_speed=" + com.ximalaya.ting.android.player.a.d.a(f, true) + "KB/s, download_speed_threshold=" + this.bti + "KB/s");
                                                        }
                                                    } else if (netType == 1) {
                                                        this.bth = cdnConfigModelArh.getCdnWifiConnectTimeout();
                                                        this.bti = cdnConfigModelArh.getCdnWifiAlertRate();
                                                        this.bth = 0L;
                                                        if (jCurrentTimeMillis2 > this.bth * 1000) {
                                                            aVar.mr("cdn_connected_too_slow");
                                                            aVar.mq("connected_time=" + com.ximalaya.ting.android.player.a.d.a(jCurrentTimeMillis2, false) + "s, connected_time_threshold=" + this.bth + com.umeng.commonsdk.proguard.e.ap);
                                                        } else if (this.bti > f) {
                                                            aVar.mr("cdn_download_too_slow");
                                                            aVar.mq("download_speed=" + com.ximalaya.ting.android.player.a.d.a(f, true) + "KB/s, download_speed_threshold=" + this.bti + "KB/s");
                                                        }
                                                    }
                                                }
                                            }
                                            if (acVarA != null) {
                                                acVarA.close();
                                            }
                                            if (inputStreamByteStream != null) {
                                                inputStreamByteStream.close();
                                            }
                                            if (byteArrayOutputStream != null) {
                                                byteArrayOutputStream.close();
                                            }
                                            m.f(XMediaplayerJNI.ckV, "DownloadThread hls readData end:" + (System.currentTimeMillis() - jCurrentTimeMillis));
                                            throw th;
                                        }
                                    } else {
                                        str3 = str7;
                                    }
                                    try {
                                        int iADD = acVarA.aDD();
                                        if (aVar != null) {
                                            jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                                            aVar.al(com.ximalaya.ting.android.player.a.d.a(jCurrentTimeMillis2, false));
                                            aVar.mt(acVarA.ov("via"));
                                            aVar.ms(iADD + "");
                                        }
                                        String strOv = acVarA.ov("Content-Range");
                                        if (TextUtils.isEmpty(strOv)) {
                                            str = str3;
                                            jCurrentTimeMillis = jCurrentTimeMillis;
                                        } else {
                                            String[] strArrSplit = strOv.split("/");
                                            str = str3;
                                            try {
                                                if (strArrSplit.length >= 2) {
                                                    if (TextUtils.isEmpty(strArrSplit[0])) {
                                                        jCurrentTimeMillis = jCurrentTimeMillis;
                                                    } else {
                                                        String[] strArrSplit2 = strArrSplit[0].split(" ");
                                                        jCurrentTimeMillis = jCurrentTimeMillis;
                                                        if (strArrSplit2.length >= 2) {
                                                            try {
                                                                str6 = strArrSplit2[1];
                                                                c = 1;
                                                            } catch (FileNotFoundException e13) {
                                                                e = e13;
                                                                fileNotFoundException = e;
                                                                byteArrayOutputStream7 = null;
                                                                inputStreamByteStream = null;
                                                                if (!z) {
                                                                    if (aVar.arg() <= 0.0f) {
                                                                        jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                                                                        aVar.al(com.ximalaya.ting.android.player.a.d.a(jCurrentTimeMillis2, false));
                                                                    }
                                                                    aVar.mr("system_exception");
                                                                    aVar.mq(com.ximalaya.ting.android.player.a.d.r(fileNotFoundException));
                                                                    aVar.mp("0.0");
                                                                    aVar.mi(com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT);
                                                                    aVar.mj(com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT);
                                                                    aVar.mk("failed");
                                                                }
                                                                m.f(XMediaplayerJNI.ckV, "DownloadThread IOException:" + fileNotFoundException.toString());
                                                                if (!z) {
                                                                    if (TextUtils.isEmpty(aVar.arf())) {
                                                                        aVar.mt(null);
                                                                    }
                                                                    if (TextUtils.isEmpty(aVar.are())) {
                                                                        aVar.ms("");
                                                                    }
                                                                    aVar.setTimestamp(System.currentTimeMillis());
                                                                    if (aVar.aqW() != null) {
                                                                        aVar.mk("failed");
                                                                    } else {
                                                                        aVar.mk("failed");
                                                                    }
                                                                }
                                                                if (acVarA != null) {
                                                                    acVarA.close();
                                                                }
                                                                if (inputStreamByteStream != null) {
                                                                    inputStreamByteStream.close();
                                                                }
                                                                if (byteArrayOutputStream7 != null) {
                                                                    byteArrayOutputStream7.close();
                                                                }
                                                                str2 = XMediaplayerJNI.ckV;
                                                                sb = new StringBuilder();
                                                                sb.append("DownloadThread hls readData end:");
                                                                sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
                                                                m.f(str2, sb.toString());
                                                                if (aVar != null) {
                                                                    com.ximalaya.ting.android.player.a.d.a(aVar, cdnConfigModelArh);
                                                                }
                                                                i3 = i3;
                                                                string = str;
                                                                i2 = 1;
                                                                z2 = true;
                                                            } catch (IllegalArgumentException e14) {
                                                                e = e14;
                                                                illegalArgumentException = e;
                                                                byteArrayOutputStream6 = null;
                                                                inputStreamByteStream = null;
                                                                if (!z) {
                                                                    if (aVar.arg() <= 0.0f) {
                                                                        jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                                                                        aVar.al(com.ximalaya.ting.android.player.a.d.a(jCurrentTimeMillis2, false));
                                                                    }
                                                                    aVar.mr("dns_fail");
                                                                    aVar.mq(com.ximalaya.ting.android.player.a.d.r(illegalArgumentException));
                                                                    aVar.mp("0.0");
                                                                    aVar.mi(com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT);
                                                                    aVar.mj(com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT);
                                                                    aVar.mk("failed");
                                                                }
                                                                if (!z) {
                                                                    if (TextUtils.isEmpty(aVar.arf())) {
                                                                        aVar.mt(null);
                                                                    }
                                                                    if (TextUtils.isEmpty(aVar.are())) {
                                                                        aVar.ms("");
                                                                    }
                                                                    aVar.setTimestamp(System.currentTimeMillis());
                                                                    if (aVar.aqW() != null) {
                                                                        aVar.mk("failed");
                                                                    } else {
                                                                        aVar.mk("failed");
                                                                    }
                                                                }
                                                                if (acVarA != null) {
                                                                    acVarA.close();
                                                                }
                                                                if (inputStreamByteStream != null) {
                                                                    inputStreamByteStream.close();
                                                                }
                                                                if (byteArrayOutputStream6 != null) {
                                                                    byteArrayOutputStream6.close();
                                                                }
                                                                str2 = XMediaplayerJNI.ckV;
                                                                sb = new StringBuilder();
                                                                sb.append("DownloadThread hls readData end:");
                                                                sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
                                                                m.f(str2, sb.toString());
                                                                if (aVar != null) {
                                                                    com.ximalaya.ting.android.player.a.d.a(aVar, cdnConfigModelArh);
                                                                }
                                                                i3 = i3;
                                                                string = str;
                                                                i2 = 1;
                                                                z2 = true;
                                                            } catch (MalformedURLException e15) {
                                                                e = e15;
                                                                malformedURLException = e;
                                                                byteArrayOutputStream5 = null;
                                                                inputStreamByteStream = null;
                                                                if (z) {
                                                                }
                                                                m.f(XMediaplayerJNI.ckV, "HlsDownloadThread MalformedURLException:" + malformedURLException.toString());
                                                                if (!z) {
                                                                    if (TextUtils.isEmpty(aVar.arf())) {
                                                                        aVar.mt(null);
                                                                    }
                                                                    if (TextUtils.isEmpty(aVar.are())) {
                                                                        aVar.ms("");
                                                                    }
                                                                    aVar.setTimestamp(System.currentTimeMillis());
                                                                    if (aVar.aqW() != null) {
                                                                        aVar.mk("failed");
                                                                    } else {
                                                                        aVar.mk("failed");
                                                                    }
                                                                }
                                                                if (acVarA != null) {
                                                                    acVarA.close();
                                                                }
                                                                if (inputStreamByteStream != null) {
                                                                    inputStreamByteStream.close();
                                                                }
                                                                if (byteArrayOutputStream5 != null) {
                                                                    byteArrayOutputStream5.close();
                                                                }
                                                                m.f(XMediaplayerJNI.ckV, "DownloadThread hls readData end:" + (System.currentTimeMillis() - jCurrentTimeMillis));
                                                                if (aVar != null) {
                                                                    com.ximalaya.ting.android.player.a.d.a(aVar, cdnConfigModelArh);
                                                                }
                                                                i3 = i3;
                                                                string = str;
                                                                i2 = 1;
                                                                z2 = true;
                                                            } catch (SocketTimeoutException e16) {
                                                                e = e16;
                                                                socketTimeoutException = e;
                                                                byteArrayOutputStream4 = null;
                                                                inputStreamByteStream = null;
                                                                if (!z) {
                                                                    aVar.mp("0.0");
                                                                    if (aVar.arg() <= 0.0f) {
                                                                        jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                                                                        aVar.al(com.ximalaya.ting.android.player.a.d.a(jCurrentTimeMillis2, false));
                                                                    }
                                                                    if (TextUtils.isEmpty(socketTimeoutException.getMessage())) {
                                                                        aVar.mr("cdn_socket_timeout");
                                                                        aVar.mq(String.valueOf(socketTimeoutException) + com.ximalaya.ting.android.player.a.d.r(socketTimeoutException));
                                                                    } else {
                                                                        aVar.mr("cdn_connect_timeout");
                                                                        aVar.mq(com.ximalaya.ting.android.player.a.d.r(socketTimeoutException));
                                                                    }
                                                                    aVar.mi(com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT);
                                                                    aVar.mj(com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT);
                                                                    aVar.mk("failed");
                                                                    aVar.fB(true);
                                                                }
                                                                if (!z) {
                                                                    if (TextUtils.isEmpty(aVar.arf())) {
                                                                        aVar.mt(null);
                                                                    }
                                                                    if (TextUtils.isEmpty(aVar.are())) {
                                                                        aVar.ms("");
                                                                    }
                                                                    aVar.setTimestamp(System.currentTimeMillis());
                                                                    if (aVar.aqW() != null) {
                                                                        aVar.mk("failed");
                                                                    } else {
                                                                        aVar.mk("failed");
                                                                    }
                                                                }
                                                                if (acVarA != null) {
                                                                    acVarA.close();
                                                                }
                                                                if (inputStreamByteStream != null) {
                                                                    inputStreamByteStream.close();
                                                                }
                                                                if (byteArrayOutputStream4 != null) {
                                                                    byteArrayOutputStream4.close();
                                                                }
                                                                str2 = XMediaplayerJNI.ckV;
                                                                sb = new StringBuilder();
                                                                sb.append("DownloadThread hls readData end:");
                                                                sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
                                                                m.f(str2, sb.toString());
                                                                if (aVar != null) {
                                                                    com.ximalaya.ting.android.player.a.d.a(aVar, cdnConfigModelArh);
                                                                }
                                                                i3 = i3;
                                                                string = str;
                                                                i2 = 1;
                                                                z2 = true;
                                                            } catch (UnknownHostException e17) {
                                                                e = e17;
                                                                unknownHostException = e;
                                                                byteArrayOutputStream3 = null;
                                                                inputStreamByteStream = null;
                                                                if (!z) {
                                                                    if (aVar.arg() <= 0.0f) {
                                                                        jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                                                                        aVar.al(com.ximalaya.ting.android.player.a.d.a(jCurrentTimeMillis2, false));
                                                                    }
                                                                    aVar.mr("dns_fail");
                                                                    aVar.mq(com.ximalaya.ting.android.player.a.d.r(unknownHostException));
                                                                    aVar.mp("0.0");
                                                                    aVar.mi(com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT);
                                                                    aVar.mj(com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT);
                                                                    aVar.mk("failed");
                                                                }
                                                                if (!z) {
                                                                    if (TextUtils.isEmpty(aVar.arf())) {
                                                                        aVar.mt(null);
                                                                    }
                                                                    if (TextUtils.isEmpty(aVar.are())) {
                                                                        aVar.ms("");
                                                                    }
                                                                    aVar.setTimestamp(System.currentTimeMillis());
                                                                    if (aVar.aqW() != null) {
                                                                        aVar.mk("failed");
                                                                    } else {
                                                                        aVar.mk("failed");
                                                                    }
                                                                }
                                                                if (acVarA != null) {
                                                                    acVarA.close();
                                                                }
                                                                if (inputStreamByteStream != null) {
                                                                    inputStreamByteStream.close();
                                                                }
                                                                if (byteArrayOutputStream3 != null) {
                                                                    byteArrayOutputStream3.close();
                                                                }
                                                                str2 = XMediaplayerJNI.ckV;
                                                                sb = new StringBuilder();
                                                                sb.append("DownloadThread hls readData end:");
                                                                sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
                                                                m.f(str2, sb.toString());
                                                                if (aVar != null) {
                                                                    com.ximalaya.ting.android.player.a.d.a(aVar, cdnConfigModelArh);
                                                                }
                                                                i3 = i3;
                                                                string = str;
                                                                i2 = 1;
                                                                z2 = true;
                                                            } catch (IOException e18) {
                                                                e = e18;
                                                                iOException = e;
                                                                byteArrayOutputStream2 = null;
                                                                inputStreamByteStream = null;
                                                                if (z) {
                                                                    jCurrentTimeMillis2 = jCurrentTimeMillis2;
                                                                } else {
                                                                    jCurrentTimeMillis2 = jCurrentTimeMillis2;
                                                                }
                                                                m.f(XMediaplayerJNI.ckV, "HlsDownloadThread IOException:" + iOException.toString());
                                                                if (!z) {
                                                                    if (TextUtils.isEmpty(aVar.arf())) {
                                                                        aVar.mt(null);
                                                                    }
                                                                    if (TextUtils.isEmpty(aVar.are())) {
                                                                        aVar.ms("");
                                                                    }
                                                                    aVar.setTimestamp(System.currentTimeMillis());
                                                                    if (aVar.aqW() != null) {
                                                                        aVar.mk("failed");
                                                                    } else {
                                                                        aVar.mk("failed");
                                                                    }
                                                                }
                                                                if (acVarA != null) {
                                                                    acVarA.close();
                                                                }
                                                                if (inputStreamByteStream != null) {
                                                                    inputStreamByteStream.close();
                                                                }
                                                                if (byteArrayOutputStream2 != null) {
                                                                    byteArrayOutputStream2.close();
                                                                }
                                                                m.f(XMediaplayerJNI.ckV, "DownloadThread hls readData end:" + (System.currentTimeMillis() - jCurrentTimeMillis));
                                                                i4 = i4;
                                                                if (aVar != null) {
                                                                    com.ximalaya.ting.android.player.a.d.a(aVar, cdnConfigModelArh);
                                                                }
                                                                i3 = i3;
                                                                string = str;
                                                                i2 = 1;
                                                                z2 = true;
                                                            } catch (Throwable th9) {
                                                                th = th9;
                                                                th = th;
                                                                byteArrayOutputStream = null;
                                                                inputStreamByteStream = null;
                                                                if (!z) {
                                                                    if (TextUtils.isEmpty(aVar.arf())) {
                                                                        aVar.mt(null);
                                                                    }
                                                                    if (TextUtils.isEmpty(aVar.are())) {
                                                                        aVar.ms("");
                                                                    }
                                                                    aVar.setTimestamp(System.currentTimeMillis());
                                                                    if (aVar.aqW() != null) {
                                                                        aVar.mk("failed");
                                                                    } else {
                                                                        aVar.mk("failed");
                                                                    }
                                                                    if (!z2) {
                                                                        if (netType == 0) {
                                                                            this.bth = cdnConfigModelArh.getCdnNotWifiConnectTimeout();
                                                                            this.bti = cdnConfigModelArh.getCdnNotWifiAlertRate();
                                                                            if (jCurrentTimeMillis2 > this.bth * 1000) {
                                                                                aVar.mr("cdn_connected_too_slow");
                                                                                aVar.mq("connected_time=" + com.ximalaya.ting.android.player.a.d.a(jCurrentTimeMillis2, false) + "s, connected_time_threshold=" + this.bth + com.umeng.commonsdk.proguard.e.ap);
                                                                            } else if (this.bti > f) {
                                                                                aVar.mr("cdn_download_too_slow");
                                                                                aVar.mq("download_speed=" + com.ximalaya.ting.android.player.a.d.a(f, true) + "KB/s, download_speed_threshold=" + this.bti + "KB/s");
                                                                            }
                                                                        } else if (netType == 1) {
                                                                            this.bth = cdnConfigModelArh.getCdnWifiConnectTimeout();
                                                                            this.bti = cdnConfigModelArh.getCdnWifiAlertRate();
                                                                            this.bth = 0L;
                                                                            if (jCurrentTimeMillis2 > this.bth * 1000) {
                                                                                aVar.mr("cdn_connected_too_slow");
                                                                                aVar.mq("connected_time=" + com.ximalaya.ting.android.player.a.d.a(jCurrentTimeMillis2, false) + "s, connected_time_threshold=" + this.bth + com.umeng.commonsdk.proguard.e.ap);
                                                                            } else if (this.bti > f) {
                                                                                aVar.mr("cdn_download_too_slow");
                                                                                aVar.mq("download_speed=" + com.ximalaya.ting.android.player.a.d.a(f, true) + "KB/s, download_speed_threshold=" + this.bti + "KB/s");
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                                if (acVarA != null) {
                                                                    acVarA.close();
                                                                }
                                                                if (inputStreamByteStream != null) {
                                                                    inputStreamByteStream.close();
                                                                }
                                                                if (byteArrayOutputStream != null) {
                                                                    byteArrayOutputStream.close();
                                                                }
                                                                m.f(XMediaplayerJNI.ckV, "DownloadThread hls readData end:" + (System.currentTimeMillis() - jCurrentTimeMillis));
                                                                throw th;
                                                            }
                                                        }
                                                        if (TextUtils.isEmpty(strArrSplit[c])) {
                                                            str5 = "";
                                                        } else {
                                                            str5 = strArrSplit[c];
                                                        }
                                                    }
                                                    str6 = "";
                                                    c = 1;
                                                    if (TextUtils.isEmpty(strArrSplit[c])) {
                                                        str5 = strArrSplit[c];
                                                    } else {
                                                        str5 = "";
                                                    }
                                                } else {
                                                    jCurrentTimeMillis = jCurrentTimeMillis;
                                                    str5 = "";
                                                    str6 = "";
                                                }
                                                if (aVar != null) {
                                                    aVar.ml(str6);
                                                    aVar.mm(str5);
                                                }
                                            } catch (FileNotFoundException e19) {
                                                e = e19;
                                                jCurrentTimeMillis = jCurrentTimeMillis;
                                                fileNotFoundException = e;
                                                byteArrayOutputStream7 = null;
                                                inputStreamByteStream = null;
                                                if (!z) {
                                                    if (aVar.arg() <= 0.0f) {
                                                        jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                                                        aVar.al(com.ximalaya.ting.android.player.a.d.a(jCurrentTimeMillis2, false));
                                                    }
                                                    aVar.mr("system_exception");
                                                    aVar.mq(com.ximalaya.ting.android.player.a.d.r(fileNotFoundException));
                                                    aVar.mp("0.0");
                                                    aVar.mi(com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT);
                                                    aVar.mj(com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT);
                                                    aVar.mk("failed");
                                                }
                                                m.f(XMediaplayerJNI.ckV, "DownloadThread IOException:" + fileNotFoundException.toString());
                                                if (!z) {
                                                    if (TextUtils.isEmpty(aVar.arf())) {
                                                        aVar.mt(null);
                                                    }
                                                    if (TextUtils.isEmpty(aVar.are())) {
                                                        aVar.ms("");
                                                    }
                                                    aVar.setTimestamp(System.currentTimeMillis());
                                                    if (aVar.aqW() != null) {
                                                        aVar.mk("failed");
                                                    } else {
                                                        aVar.mk("failed");
                                                    }
                                                }
                                                if (acVarA != null) {
                                                    acVarA.close();
                                                }
                                                if (inputStreamByteStream != null) {
                                                    inputStreamByteStream.close();
                                                }
                                                if (byteArrayOutputStream7 != null) {
                                                    byteArrayOutputStream7.close();
                                                }
                                                str2 = XMediaplayerJNI.ckV;
                                                sb = new StringBuilder();
                                                sb.append("DownloadThread hls readData end:");
                                                sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
                                                m.f(str2, sb.toString());
                                                if (aVar != null) {
                                                    com.ximalaya.ting.android.player.a.d.a(aVar, cdnConfigModelArh);
                                                }
                                                i3 = i3;
                                                string = str;
                                                i2 = 1;
                                                z2 = true;
                                            } catch (IllegalArgumentException e20) {
                                                e = e20;
                                                jCurrentTimeMillis = jCurrentTimeMillis;
                                                illegalArgumentException = e;
                                                byteArrayOutputStream6 = null;
                                                inputStreamByteStream = null;
                                                if (!z) {
                                                    if (aVar.arg() <= 0.0f) {
                                                        jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                                                        aVar.al(com.ximalaya.ting.android.player.a.d.a(jCurrentTimeMillis2, false));
                                                    }
                                                    aVar.mr("dns_fail");
                                                    aVar.mq(com.ximalaya.ting.android.player.a.d.r(illegalArgumentException));
                                                    aVar.mp("0.0");
                                                    aVar.mi(com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT);
                                                    aVar.mj(com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT);
                                                    aVar.mk("failed");
                                                }
                                                if (!z) {
                                                    if (TextUtils.isEmpty(aVar.arf())) {
                                                        aVar.mt(null);
                                                    }
                                                    if (TextUtils.isEmpty(aVar.are())) {
                                                        aVar.ms("");
                                                    }
                                                    aVar.setTimestamp(System.currentTimeMillis());
                                                    if (aVar.aqW() != null) {
                                                        aVar.mk("failed");
                                                    } else {
                                                        aVar.mk("failed");
                                                    }
                                                }
                                                if (acVarA != null) {
                                                    acVarA.close();
                                                }
                                                if (inputStreamByteStream != null) {
                                                    inputStreamByteStream.close();
                                                }
                                                if (byteArrayOutputStream6 != null) {
                                                    byteArrayOutputStream6.close();
                                                }
                                                str2 = XMediaplayerJNI.ckV;
                                                sb = new StringBuilder();
                                                sb.append("DownloadThread hls readData end:");
                                                sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
                                                m.f(str2, sb.toString());
                                                if (aVar != null) {
                                                    com.ximalaya.ting.android.player.a.d.a(aVar, cdnConfigModelArh);
                                                }
                                                i3 = i3;
                                                string = str;
                                                i2 = 1;
                                                z2 = true;
                                            } catch (MalformedURLException e21) {
                                                e = e21;
                                                jCurrentTimeMillis = jCurrentTimeMillis;
                                                malformedURLException = e;
                                                byteArrayOutputStream5 = null;
                                                inputStreamByteStream = null;
                                                if (z) {
                                                }
                                                m.f(XMediaplayerJNI.ckV, "HlsDownloadThread MalformedURLException:" + malformedURLException.toString());
                                                if (!z) {
                                                    if (TextUtils.isEmpty(aVar.arf())) {
                                                        aVar.mt(null);
                                                    }
                                                    if (TextUtils.isEmpty(aVar.are())) {
                                                        aVar.ms("");
                                                    }
                                                    aVar.setTimestamp(System.currentTimeMillis());
                                                    if (aVar.aqW() != null) {
                                                        aVar.mk("failed");
                                                    } else {
                                                        aVar.mk("failed");
                                                    }
                                                }
                                                if (acVarA != null) {
                                                    acVarA.close();
                                                }
                                                if (inputStreamByteStream != null) {
                                                    inputStreamByteStream.close();
                                                }
                                                if (byteArrayOutputStream5 != null) {
                                                    byteArrayOutputStream5.close();
                                                }
                                                m.f(XMediaplayerJNI.ckV, "DownloadThread hls readData end:" + (System.currentTimeMillis() - jCurrentTimeMillis));
                                                if (aVar != null) {
                                                    com.ximalaya.ting.android.player.a.d.a(aVar, cdnConfigModelArh);
                                                }
                                                i3 = i3;
                                                string = str;
                                                i2 = 1;
                                                z2 = true;
                                            } catch (SocketTimeoutException e22) {
                                                e = e22;
                                                jCurrentTimeMillis = jCurrentTimeMillis;
                                                socketTimeoutException = e;
                                                byteArrayOutputStream4 = null;
                                                inputStreamByteStream = null;
                                                if (!z) {
                                                    aVar.mp("0.0");
                                                    if (aVar.arg() <= 0.0f) {
                                                        jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                                                        aVar.al(com.ximalaya.ting.android.player.a.d.a(jCurrentTimeMillis2, false));
                                                    }
                                                    if (TextUtils.isEmpty(socketTimeoutException.getMessage())) {
                                                        aVar.mr("cdn_socket_timeout");
                                                        aVar.mq(String.valueOf(socketTimeoutException) + com.ximalaya.ting.android.player.a.d.r(socketTimeoutException));
                                                    } else {
                                                        aVar.mr("cdn_connect_timeout");
                                                        aVar.mq(com.ximalaya.ting.android.player.a.d.r(socketTimeoutException));
                                                    }
                                                    aVar.mi(com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT);
                                                    aVar.mj(com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT);
                                                    aVar.mk("failed");
                                                    aVar.fB(true);
                                                }
                                                if (!z) {
                                                    if (TextUtils.isEmpty(aVar.arf())) {
                                                        aVar.mt(null);
                                                    }
                                                    if (TextUtils.isEmpty(aVar.are())) {
                                                        aVar.ms("");
                                                    }
                                                    aVar.setTimestamp(System.currentTimeMillis());
                                                    if (aVar.aqW() != null) {
                                                        aVar.mk("failed");
                                                    } else {
                                                        aVar.mk("failed");
                                                    }
                                                }
                                                if (acVarA != null) {
                                                    acVarA.close();
                                                }
                                                if (inputStreamByteStream != null) {
                                                    inputStreamByteStream.close();
                                                }
                                                if (byteArrayOutputStream4 != null) {
                                                    byteArrayOutputStream4.close();
                                                }
                                                str2 = XMediaplayerJNI.ckV;
                                                sb = new StringBuilder();
                                                sb.append("DownloadThread hls readData end:");
                                                sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
                                                m.f(str2, sb.toString());
                                                if (aVar != null) {
                                                    com.ximalaya.ting.android.player.a.d.a(aVar, cdnConfigModelArh);
                                                }
                                                i3 = i3;
                                                string = str;
                                                i2 = 1;
                                                z2 = true;
                                            } catch (UnknownHostException e23) {
                                                e = e23;
                                                jCurrentTimeMillis = jCurrentTimeMillis;
                                                unknownHostException = e;
                                                byteArrayOutputStream3 = null;
                                                inputStreamByteStream = null;
                                                if (!z) {
                                                    if (aVar.arg() <= 0.0f) {
                                                        jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                                                        aVar.al(com.ximalaya.ting.android.player.a.d.a(jCurrentTimeMillis2, false));
                                                    }
                                                    aVar.mr("dns_fail");
                                                    aVar.mq(com.ximalaya.ting.android.player.a.d.r(unknownHostException));
                                                    aVar.mp("0.0");
                                                    aVar.mi(com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT);
                                                    aVar.mj(com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT);
                                                    aVar.mk("failed");
                                                }
                                                if (!z) {
                                                    if (TextUtils.isEmpty(aVar.arf())) {
                                                        aVar.mt(null);
                                                    }
                                                    if (TextUtils.isEmpty(aVar.are())) {
                                                        aVar.ms("");
                                                    }
                                                    aVar.setTimestamp(System.currentTimeMillis());
                                                    if (aVar.aqW() != null) {
                                                        aVar.mk("failed");
                                                    } else {
                                                        aVar.mk("failed");
                                                    }
                                                }
                                                if (acVarA != null) {
                                                    acVarA.close();
                                                }
                                                if (inputStreamByteStream != null) {
                                                    inputStreamByteStream.close();
                                                }
                                                if (byteArrayOutputStream3 != null) {
                                                    byteArrayOutputStream3.close();
                                                }
                                                str2 = XMediaplayerJNI.ckV;
                                                sb = new StringBuilder();
                                                sb.append("DownloadThread hls readData end:");
                                                sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
                                                m.f(str2, sb.toString());
                                                if (aVar != null) {
                                                    com.ximalaya.ting.android.player.a.d.a(aVar, cdnConfigModelArh);
                                                }
                                                i3 = i3;
                                                string = str;
                                                i2 = 1;
                                                z2 = true;
                                            } catch (IOException e24) {
                                                e = e24;
                                                jCurrentTimeMillis = jCurrentTimeMillis;
                                                iOException = e;
                                                byteArrayOutputStream2 = null;
                                                inputStreamByteStream = null;
                                                if (z) {
                                                    jCurrentTimeMillis2 = jCurrentTimeMillis2;
                                                } else {
                                                    jCurrentTimeMillis2 = jCurrentTimeMillis2;
                                                }
                                                m.f(XMediaplayerJNI.ckV, "HlsDownloadThread IOException:" + iOException.toString());
                                                if (!z) {
                                                    if (TextUtils.isEmpty(aVar.arf())) {
                                                        aVar.mt(null);
                                                    }
                                                    if (TextUtils.isEmpty(aVar.are())) {
                                                        aVar.ms("");
                                                    }
                                                    aVar.setTimestamp(System.currentTimeMillis());
                                                    if (aVar.aqW() != null) {
                                                        aVar.mk("failed");
                                                    } else {
                                                        aVar.mk("failed");
                                                    }
                                                }
                                                if (acVarA != null) {
                                                    acVarA.close();
                                                }
                                                if (inputStreamByteStream != null) {
                                                    inputStreamByteStream.close();
                                                }
                                                if (byteArrayOutputStream2 != null) {
                                                    byteArrayOutputStream2.close();
                                                }
                                                m.f(XMediaplayerJNI.ckV, "DownloadThread hls readData end:" + (System.currentTimeMillis() - jCurrentTimeMillis));
                                                i4 = i4;
                                                if (aVar != null) {
                                                    com.ximalaya.ting.android.player.a.d.a(aVar, cdnConfigModelArh);
                                                }
                                                i3 = i3;
                                                string = str;
                                                i2 = 1;
                                                z2 = true;
                                            } catch (Throwable th10) {
                                                th = th10;
                                                jCurrentTimeMillis = jCurrentTimeMillis;
                                                th2 = th;
                                                byteArrayOutputStream = null;
                                                inputStreamByteStream = null;
                                                if (!(th2 instanceof i)) {
                                                    long j7 = jCurrentTimeMillis2;
                                                    throw th2;
                                                }
                                                if (z) {
                                                    j = jCurrentTimeMillis2;
                                                } else {
                                                    j = jCurrentTimeMillis2;
                                                }
                                                if (!z) {
                                                    if (TextUtils.isEmpty(aVar.arf())) {
                                                        aVar.mt(null);
                                                    }
                                                    if (TextUtils.isEmpty(aVar.are())) {
                                                        aVar.ms("");
                                                    }
                                                    aVar.setTimestamp(System.currentTimeMillis());
                                                    if (aVar.aqW() != null) {
                                                        aVar.mk("failed");
                                                    } else {
                                                        aVar.mk("failed");
                                                    }
                                                }
                                                if (acVarA != null) {
                                                    acVarA.close();
                                                }
                                                if (inputStreamByteStream != null) {
                                                    inputStreamByteStream.close();
                                                }
                                                if (byteArrayOutputStream != null) {
                                                    byteArrayOutputStream.close();
                                                }
                                                m.f(XMediaplayerJNI.ckV, "DownloadThread hls readData end:" + (System.currentTimeMillis() - jCurrentTimeMillis));
                                                i4 = i4;
                                                jCurrentTimeMillis2 = j;
                                                if (aVar != null) {
                                                    com.ximalaya.ting.android.player.a.d.a(aVar, cdnConfigModelArh);
                                                }
                                                i3 = i3;
                                                string = str;
                                                i2 = 1;
                                                z2 = true;
                                                if (!z) {
                                                    if (TextUtils.isEmpty(aVar.arf())) {
                                                        aVar.mt(null);
                                                    }
                                                    if (TextUtils.isEmpty(aVar.are())) {
                                                        aVar.ms("");
                                                    }
                                                    aVar.setTimestamp(System.currentTimeMillis());
                                                    if (aVar.aqW() != null) {
                                                        aVar.mk("failed");
                                                    } else {
                                                        aVar.mk("failed");
                                                    }
                                                    if (!z2) {
                                                        if (netType == 0) {
                                                            this.bth = cdnConfigModelArh.getCdnNotWifiConnectTimeout();
                                                            this.bti = cdnConfigModelArh.getCdnNotWifiAlertRate();
                                                            if (jCurrentTimeMillis2 > this.bth * 1000) {
                                                                aVar.mr("cdn_connected_too_slow");
                                                                aVar.mq("connected_time=" + com.ximalaya.ting.android.player.a.d.a(jCurrentTimeMillis2, false) + "s, connected_time_threshold=" + this.bth + com.umeng.commonsdk.proguard.e.ap);
                                                            } else if (this.bti > f) {
                                                                aVar.mr("cdn_download_too_slow");
                                                                aVar.mq("download_speed=" + com.ximalaya.ting.android.player.a.d.a(f, true) + "KB/s, download_speed_threshold=" + this.bti + "KB/s");
                                                            }
                                                        } else if (netType == 1) {
                                                            this.bth = cdnConfigModelArh.getCdnWifiConnectTimeout();
                                                            this.bti = cdnConfigModelArh.getCdnWifiAlertRate();
                                                            this.bth = 0L;
                                                            if (jCurrentTimeMillis2 > this.bth * 1000) {
                                                                aVar.mr("cdn_connected_too_slow");
                                                                aVar.mq("connected_time=" + com.ximalaya.ting.android.player.a.d.a(jCurrentTimeMillis2, false) + "s, connected_time_threshold=" + this.bth + com.umeng.commonsdk.proguard.e.ap);
                                                            } else if (this.bti > f) {
                                                                aVar.mr("cdn_download_too_slow");
                                                                aVar.mq("download_speed=" + com.ximalaya.ting.android.player.a.d.a(f, true) + "KB/s, download_speed_threshold=" + this.bti + "KB/s");
                                                            }
                                                        }
                                                    }
                                                }
                                                if (acVarA != null) {
                                                    acVarA.close();
                                                }
                                                if (inputStreamByteStream != null) {
                                                    inputStreamByteStream.close();
                                                }
                                                if (byteArrayOutputStream != null) {
                                                    byteArrayOutputStream.close();
                                                }
                                                m.f(XMediaplayerJNI.ckV, "DownloadThread hls readData end:" + (System.currentTimeMillis() - jCurrentTimeMillis));
                                                throw th;
                                            }
                                        }
                                        if (iADD == 200 || iADD == 206) {
                                            try {
                                                j3 = Long.parseLong(acVarA.ov("content-length"));
                                            } catch (NumberFormatException e25) {
                                                e25.printStackTrace();
                                                j3 = 0;
                                            }
                                            if (aVar != null) {
                                                aVar.bo(j3);
                                                j4 = 0;
                                            } else {
                                                j4 = 0;
                                            }
                                            if (j3 <= j4 || j3 > 262144) {
                                                m.f(XMediaplayerJNI.ckV, "HlsDownloadThread fail contentLength:" + j3);
                                                if (!z && aVar != null) {
                                                    if (TextUtils.isEmpty(aVar.arf())) {
                                                        aVar.mt(null);
                                                    }
                                                    if (TextUtils.isEmpty(aVar.are())) {
                                                        aVar.ms("");
                                                    }
                                                    aVar.setTimestamp(System.currentTimeMillis());
                                                    if (aVar.aqW() == null || !aVar.aqW().contains("success")) {
                                                        aVar.mk("failed");
                                                    }
                                                    if (!z2) {
                                                        int netType5 = cdnConfigModelArh.getNetType();
                                                        if (netType5 == -1) {
                                                            z = true;
                                                        } else if (netType5 == 0) {
                                                            this.bth = cdnConfigModelArh.getCdnNotWifiConnectTimeout();
                                                            this.bti = cdnConfigModelArh.getCdnNotWifiAlertRate();
                                                            if (jCurrentTimeMillis2 > this.bth * 1000) {
                                                                aVar.mr("cdn_connected_too_slow");
                                                                aVar.mq("connected_time=" + com.ximalaya.ting.android.player.a.d.a(jCurrentTimeMillis2, false) + "s, connected_time_threshold=" + this.bth + com.umeng.commonsdk.proguard.e.ap);
                                                            } else if (this.bti > f) {
                                                                aVar.mr("cdn_download_too_slow");
                                                                aVar.mq("download_speed=" + com.ximalaya.ting.android.player.a.d.a(f, true) + "KB/s, download_speed_threshold=" + this.bti + "KB/s");
                                                            }
                                                        } else if (netType5 == 1) {
                                                            this.bth = cdnConfigModelArh.getCdnWifiConnectTimeout();
                                                            this.bti = cdnConfigModelArh.getCdnWifiAlertRate();
                                                            this.bth = 0L;
                                                            if (jCurrentTimeMillis2 > this.bth * 1000) {
                                                                aVar.mr("cdn_connected_too_slow");
                                                                aVar.mq("connected_time=" + com.ximalaya.ting.android.player.a.d.a(jCurrentTimeMillis2, false) + "s, connected_time_threshold=" + this.bth + com.umeng.commonsdk.proguard.e.ap);
                                                            } else if (this.bti > f) {
                                                                aVar.mr("cdn_download_too_slow");
                                                                aVar.mq("download_speed=" + com.ximalaya.ting.android.player.a.d.a(f, true) + "KB/s, download_speed_threshold=" + this.bti + "KB/s");
                                                            }
                                                        }
                                                    }
                                                }
                                                if (acVarA != null) {
                                                    acVarA.close();
                                                }
                                                str4 = XMediaplayerJNI.ckV;
                                                sb2 = new StringBuilder();
                                            } else {
                                                jCurrentTimeMillis3 = System.currentTimeMillis();
                                                inputStreamByteStream = acVarA.aDE() != null ? acVarA.aDE().byteStream() : null;
                                                if (inputStreamByteStream == null) {
                                                    try {
                                                        m.f(XMediaplayerJNI.ckV, "HlsDownloadThread fail in is null");
                                                        if (!z && aVar != null) {
                                                            if (TextUtils.isEmpty(aVar.arf())) {
                                                                aVar.mt(null);
                                                            }
                                                            if (TextUtils.isEmpty(aVar.are())) {
                                                                aVar.ms("");
                                                            }
                                                            aVar.setTimestamp(System.currentTimeMillis());
                                                            if (aVar.aqW() == null || !aVar.aqW().contains("success")) {
                                                                aVar.mk("failed");
                                                            }
                                                            if (!z2) {
                                                                int netType6 = cdnConfigModelArh.getNetType();
                                                                if (netType6 == -1) {
                                                                    z = true;
                                                                } else if (netType6 == 0) {
                                                                    this.bth = cdnConfigModelArh.getCdnNotWifiConnectTimeout();
                                                                    this.bti = cdnConfigModelArh.getCdnNotWifiAlertRate();
                                                                    if (jCurrentTimeMillis2 > this.bth * 1000) {
                                                                        aVar.mr("cdn_connected_too_slow");
                                                                        aVar.mq("connected_time=" + com.ximalaya.ting.android.player.a.d.a(jCurrentTimeMillis2, false) + "s, connected_time_threshold=" + this.bth + com.umeng.commonsdk.proguard.e.ap);
                                                                    } else if (this.bti > f) {
                                                                        aVar.mr("cdn_download_too_slow");
                                                                        aVar.mq("download_speed=" + com.ximalaya.ting.android.player.a.d.a(f, true) + "KB/s, download_speed_threshold=" + this.bti + "KB/s");
                                                                    }
                                                                } else if (netType6 == 1) {
                                                                    this.bth = cdnConfigModelArh.getCdnWifiConnectTimeout();
                                                                    this.bti = cdnConfigModelArh.getCdnWifiAlertRate();
                                                                    this.bth = 0L;
                                                                    if (jCurrentTimeMillis2 > this.bth * 1000) {
                                                                        aVar.mr("cdn_connected_too_slow");
                                                                        aVar.mq("connected_time=" + com.ximalaya.ting.android.player.a.d.a(jCurrentTimeMillis2, false) + "s, connected_time_threshold=" + this.bth + com.umeng.commonsdk.proguard.e.ap);
                                                                    } else if (this.bti > f) {
                                                                        aVar.mr("cdn_download_too_slow");
                                                                        aVar.mq("download_speed=" + com.ximalaya.ting.android.player.a.d.a(f, true) + "KB/s, download_speed_threshold=" + this.bti + "KB/s");
                                                                    }
                                                                }
                                                            }
                                                        }
                                                        if (acVarA != null) {
                                                            acVarA.close();
                                                        }
                                                        if (inputStreamByteStream != null) {
                                                            try {
                                                                inputStreamByteStream.close();
                                                            } catch (IOException unused17) {
                                                            }
                                                        }
                                                        str4 = XMediaplayerJNI.ckV;
                                                        sb2 = new StringBuilder();
                                                    } catch (FileNotFoundException e26) {
                                                        fileNotFoundException = e26;
                                                        acVarA = acVarA;
                                                        byteArrayOutputStream7 = null;
                                                        if (!z) {
                                                            if (aVar.arg() <= 0.0f) {
                                                                jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                                                                aVar.al(com.ximalaya.ting.android.player.a.d.a(jCurrentTimeMillis2, false));
                                                            }
                                                            aVar.mr("system_exception");
                                                            aVar.mq(com.ximalaya.ting.android.player.a.d.r(fileNotFoundException));
                                                            aVar.mp("0.0");
                                                            aVar.mi(com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT);
                                                            aVar.mj(com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT);
                                                            aVar.mk("failed");
                                                        }
                                                        m.f(XMediaplayerJNI.ckV, "DownloadThread IOException:" + fileNotFoundException.toString());
                                                        if (!z) {
                                                            if (TextUtils.isEmpty(aVar.arf())) {
                                                                aVar.mt(null);
                                                            }
                                                            if (TextUtils.isEmpty(aVar.are())) {
                                                                aVar.ms("");
                                                            }
                                                            aVar.setTimestamp(System.currentTimeMillis());
                                                            if (aVar.aqW() != null) {
                                                                aVar.mk("failed");
                                                            } else {
                                                                aVar.mk("failed");
                                                            }
                                                        }
                                                        if (acVarA != null) {
                                                            acVarA.close();
                                                        }
                                                        if (inputStreamByteStream != null) {
                                                            inputStreamByteStream.close();
                                                        }
                                                        if (byteArrayOutputStream7 != null) {
                                                            byteArrayOutputStream7.close();
                                                        }
                                                        str2 = XMediaplayerJNI.ckV;
                                                        sb = new StringBuilder();
                                                        sb.append("DownloadThread hls readData end:");
                                                        sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
                                                        m.f(str2, sb.toString());
                                                        if (aVar != null) {
                                                            com.ximalaya.ting.android.player.a.d.a(aVar, cdnConfigModelArh);
                                                        }
                                                        i3 = i3;
                                                        string = str;
                                                        i2 = 1;
                                                        z2 = true;
                                                    } catch (IllegalArgumentException e27) {
                                                        illegalArgumentException = e27;
                                                        acVarA = acVarA;
                                                        byteArrayOutputStream6 = null;
                                                        if (!z) {
                                                            if (aVar.arg() <= 0.0f) {
                                                                jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                                                                aVar.al(com.ximalaya.ting.android.player.a.d.a(jCurrentTimeMillis2, false));
                                                            }
                                                            aVar.mr("dns_fail");
                                                            aVar.mq(com.ximalaya.ting.android.player.a.d.r(illegalArgumentException));
                                                            aVar.mp("0.0");
                                                            aVar.mi(com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT);
                                                            aVar.mj(com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT);
                                                            aVar.mk("failed");
                                                        }
                                                        if (!z) {
                                                            if (TextUtils.isEmpty(aVar.arf())) {
                                                                aVar.mt(null);
                                                            }
                                                            if (TextUtils.isEmpty(aVar.are())) {
                                                                aVar.ms("");
                                                            }
                                                            aVar.setTimestamp(System.currentTimeMillis());
                                                            if (aVar.aqW() != null) {
                                                                aVar.mk("failed");
                                                            } else {
                                                                aVar.mk("failed");
                                                            }
                                                        }
                                                        if (acVarA != null) {
                                                            acVarA.close();
                                                        }
                                                        if (inputStreamByteStream != null) {
                                                            inputStreamByteStream.close();
                                                        }
                                                        if (byteArrayOutputStream6 != null) {
                                                            byteArrayOutputStream6.close();
                                                        }
                                                        str2 = XMediaplayerJNI.ckV;
                                                        sb = new StringBuilder();
                                                        sb.append("DownloadThread hls readData end:");
                                                        sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
                                                        m.f(str2, sb.toString());
                                                        if (aVar != null) {
                                                            com.ximalaya.ting.android.player.a.d.a(aVar, cdnConfigModelArh);
                                                        }
                                                        i3 = i3;
                                                        string = str;
                                                        i2 = 1;
                                                        z2 = true;
                                                    } catch (MalformedURLException e28) {
                                                        malformedURLException = e28;
                                                        acVarA = acVarA;
                                                        byteArrayOutputStream5 = null;
                                                        if (z) {
                                                        }
                                                        m.f(XMediaplayerJNI.ckV, "HlsDownloadThread MalformedURLException:" + malformedURLException.toString());
                                                        if (!z) {
                                                            if (TextUtils.isEmpty(aVar.arf())) {
                                                                aVar.mt(null);
                                                            }
                                                            if (TextUtils.isEmpty(aVar.are())) {
                                                                aVar.ms("");
                                                            }
                                                            aVar.setTimestamp(System.currentTimeMillis());
                                                            if (aVar.aqW() != null) {
                                                                aVar.mk("failed");
                                                            } else {
                                                                aVar.mk("failed");
                                                            }
                                                        }
                                                        if (acVarA != null) {
                                                            acVarA.close();
                                                        }
                                                        if (inputStreamByteStream != null) {
                                                            inputStreamByteStream.close();
                                                        }
                                                        if (byteArrayOutputStream5 != null) {
                                                            byteArrayOutputStream5.close();
                                                        }
                                                        m.f(XMediaplayerJNI.ckV, "DownloadThread hls readData end:" + (System.currentTimeMillis() - jCurrentTimeMillis));
                                                        if (aVar != null) {
                                                            com.ximalaya.ting.android.player.a.d.a(aVar, cdnConfigModelArh);
                                                        }
                                                        i3 = i3;
                                                        string = str;
                                                        i2 = 1;
                                                        z2 = true;
                                                    } catch (SocketTimeoutException e29) {
                                                        socketTimeoutException = e29;
                                                        acVarA = acVarA;
                                                        byteArrayOutputStream4 = null;
                                                        if (!z) {
                                                            aVar.mp("0.0");
                                                            if (aVar.arg() <= 0.0f) {
                                                                jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                                                                aVar.al(com.ximalaya.ting.android.player.a.d.a(jCurrentTimeMillis2, false));
                                                            }
                                                            if (TextUtils.isEmpty(socketTimeoutException.getMessage())) {
                                                                aVar.mr("cdn_socket_timeout");
                                                                aVar.mq(String.valueOf(socketTimeoutException) + com.ximalaya.ting.android.player.a.d.r(socketTimeoutException));
                                                            } else {
                                                                aVar.mr("cdn_connect_timeout");
                                                                aVar.mq(com.ximalaya.ting.android.player.a.d.r(socketTimeoutException));
                                                            }
                                                            aVar.mi(com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT);
                                                            aVar.mj(com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT);
                                                            aVar.mk("failed");
                                                            aVar.fB(true);
                                                        }
                                                        if (!z) {
                                                            if (TextUtils.isEmpty(aVar.arf())) {
                                                                aVar.mt(null);
                                                            }
                                                            if (TextUtils.isEmpty(aVar.are())) {
                                                                aVar.ms("");
                                                            }
                                                            aVar.setTimestamp(System.currentTimeMillis());
                                                            if (aVar.aqW() != null) {
                                                                aVar.mk("failed");
                                                            } else {
                                                                aVar.mk("failed");
                                                            }
                                                        }
                                                        if (acVarA != null) {
                                                            acVarA.close();
                                                        }
                                                        if (inputStreamByteStream != null) {
                                                            inputStreamByteStream.close();
                                                        }
                                                        if (byteArrayOutputStream4 != null) {
                                                            byteArrayOutputStream4.close();
                                                        }
                                                        str2 = XMediaplayerJNI.ckV;
                                                        sb = new StringBuilder();
                                                        sb.append("DownloadThread hls readData end:");
                                                        sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
                                                        m.f(str2, sb.toString());
                                                        if (aVar != null) {
                                                            com.ximalaya.ting.android.player.a.d.a(aVar, cdnConfigModelArh);
                                                        }
                                                        i3 = i3;
                                                        string = str;
                                                        i2 = 1;
                                                        z2 = true;
                                                    } catch (UnknownHostException e30) {
                                                        unknownHostException = e30;
                                                        acVarA = acVarA;
                                                        byteArrayOutputStream3 = null;
                                                        if (!z) {
                                                            if (aVar.arg() <= 0.0f) {
                                                                jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                                                                aVar.al(com.ximalaya.ting.android.player.a.d.a(jCurrentTimeMillis2, false));
                                                            }
                                                            aVar.mr("dns_fail");
                                                            aVar.mq(com.ximalaya.ting.android.player.a.d.r(unknownHostException));
                                                            aVar.mp("0.0");
                                                            aVar.mi(com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT);
                                                            aVar.mj(com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT);
                                                            aVar.mk("failed");
                                                        }
                                                        if (!z) {
                                                            if (TextUtils.isEmpty(aVar.arf())) {
                                                                aVar.mt(null);
                                                            }
                                                            if (TextUtils.isEmpty(aVar.are())) {
                                                                aVar.ms("");
                                                            }
                                                            aVar.setTimestamp(System.currentTimeMillis());
                                                            if (aVar.aqW() != null) {
                                                                aVar.mk("failed");
                                                            } else {
                                                                aVar.mk("failed");
                                                            }
                                                        }
                                                        if (acVarA != null) {
                                                            acVarA.close();
                                                        }
                                                        if (inputStreamByteStream != null) {
                                                            inputStreamByteStream.close();
                                                        }
                                                        if (byteArrayOutputStream3 != null) {
                                                            byteArrayOutputStream3.close();
                                                        }
                                                        str2 = XMediaplayerJNI.ckV;
                                                        sb = new StringBuilder();
                                                        sb.append("DownloadThread hls readData end:");
                                                        sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
                                                        m.f(str2, sb.toString());
                                                        if (aVar != null) {
                                                            com.ximalaya.ting.android.player.a.d.a(aVar, cdnConfigModelArh);
                                                        }
                                                        i3 = i3;
                                                        string = str;
                                                        i2 = 1;
                                                        z2 = true;
                                                    } catch (IOException e31) {
                                                        iOException = e31;
                                                        byteArrayOutputStream2 = null;
                                                        if (z) {
                                                            jCurrentTimeMillis2 = jCurrentTimeMillis2;
                                                        } else {
                                                            jCurrentTimeMillis2 = jCurrentTimeMillis2;
                                                        }
                                                        m.f(XMediaplayerJNI.ckV, "HlsDownloadThread IOException:" + iOException.toString());
                                                        if (!z) {
                                                            if (TextUtils.isEmpty(aVar.arf())) {
                                                                aVar.mt(null);
                                                            }
                                                            if (TextUtils.isEmpty(aVar.are())) {
                                                                aVar.ms("");
                                                            }
                                                            aVar.setTimestamp(System.currentTimeMillis());
                                                            if (aVar.aqW() != null) {
                                                                aVar.mk("failed");
                                                            } else {
                                                                aVar.mk("failed");
                                                            }
                                                        }
                                                        if (acVarA != null) {
                                                            acVarA.close();
                                                        }
                                                        if (inputStreamByteStream != null) {
                                                            inputStreamByteStream.close();
                                                        }
                                                        if (byteArrayOutputStream2 != null) {
                                                            byteArrayOutputStream2.close();
                                                        }
                                                        m.f(XMediaplayerJNI.ckV, "DownloadThread hls readData end:" + (System.currentTimeMillis() - jCurrentTimeMillis));
                                                        i4 = i4;
                                                        if (aVar != null) {
                                                            com.ximalaya.ting.android.player.a.d.a(aVar, cdnConfigModelArh);
                                                        }
                                                        i3 = i3;
                                                        string = str;
                                                        i2 = 1;
                                                        z2 = true;
                                                    } catch (Throwable th11) {
                                                        th2 = th11;
                                                        byteArrayOutputStream = null;
                                                        if (!(th2 instanceof i)) {
                                                            long j8 = jCurrentTimeMillis2;
                                                            throw th2;
                                                        }
                                                        if (z) {
                                                            j = jCurrentTimeMillis2;
                                                        } else {
                                                            j = jCurrentTimeMillis2;
                                                        }
                                                        if (!z) {
                                                            if (TextUtils.isEmpty(aVar.arf())) {
                                                                aVar.mt(null);
                                                            }
                                                            if (TextUtils.isEmpty(aVar.are())) {
                                                                aVar.ms("");
                                                            }
                                                            aVar.setTimestamp(System.currentTimeMillis());
                                                            if (aVar.aqW() != null) {
                                                                aVar.mk("failed");
                                                            } else {
                                                                aVar.mk("failed");
                                                            }
                                                        }
                                                        if (acVarA != null) {
                                                            acVarA.close();
                                                        }
                                                        if (inputStreamByteStream != null) {
                                                            inputStreamByteStream.close();
                                                        }
                                                        if (byteArrayOutputStream != null) {
                                                            byteArrayOutputStream.close();
                                                        }
                                                        m.f(XMediaplayerJNI.ckV, "DownloadThread hls readData end:" + (System.currentTimeMillis() - jCurrentTimeMillis));
                                                        i4 = i4;
                                                        jCurrentTimeMillis2 = j;
                                                        if (aVar != null) {
                                                            com.ximalaya.ting.android.player.a.d.a(aVar, cdnConfigModelArh);
                                                        }
                                                        i3 = i3;
                                                        string = str;
                                                        i2 = 1;
                                                        z2 = true;
                                                        if (!z) {
                                                            if (TextUtils.isEmpty(aVar.arf())) {
                                                                aVar.mt(null);
                                                            }
                                                            if (TextUtils.isEmpty(aVar.are())) {
                                                                aVar.ms("");
                                                            }
                                                            aVar.setTimestamp(System.currentTimeMillis());
                                                            if (aVar.aqW() != null) {
                                                                aVar.mk("failed");
                                                            } else {
                                                                aVar.mk("failed");
                                                            }
                                                            if (!z2) {
                                                                if (netType == 0) {
                                                                    this.bth = cdnConfigModelArh.getCdnNotWifiConnectTimeout();
                                                                    this.bti = cdnConfigModelArh.getCdnNotWifiAlertRate();
                                                                    if (jCurrentTimeMillis2 > this.bth * 1000) {
                                                                        aVar.mr("cdn_connected_too_slow");
                                                                        aVar.mq("connected_time=" + com.ximalaya.ting.android.player.a.d.a(jCurrentTimeMillis2, false) + "s, connected_time_threshold=" + this.bth + com.umeng.commonsdk.proguard.e.ap);
                                                                    } else if (this.bti > f) {
                                                                        aVar.mr("cdn_download_too_slow");
                                                                        aVar.mq("download_speed=" + com.ximalaya.ting.android.player.a.d.a(f, true) + "KB/s, download_speed_threshold=" + this.bti + "KB/s");
                                                                    }
                                                                } else if (netType == 1) {
                                                                    this.bth = cdnConfigModelArh.getCdnWifiConnectTimeout();
                                                                    this.bti = cdnConfigModelArh.getCdnWifiAlertRate();
                                                                    this.bth = 0L;
                                                                    if (jCurrentTimeMillis2 > this.bth * 1000) {
                                                                        aVar.mr("cdn_connected_too_slow");
                                                                        aVar.mq("connected_time=" + com.ximalaya.ting.android.player.a.d.a(jCurrentTimeMillis2, false) + "s, connected_time_threshold=" + this.bth + com.umeng.commonsdk.proguard.e.ap);
                                                                    } else if (this.bti > f) {
                                                                        aVar.mr("cdn_download_too_slow");
                                                                        aVar.mq("download_speed=" + com.ximalaya.ting.android.player.a.d.a(f, true) + "KB/s, download_speed_threshold=" + this.bti + "KB/s");
                                                                    }
                                                                }
                                                            }
                                                        }
                                                        if (acVarA != null) {
                                                            acVarA.close();
                                                        }
                                                        if (inputStreamByteStream != null) {
                                                            inputStreamByteStream.close();
                                                        }
                                                        if (byteArrayOutputStream != null) {
                                                            byteArrayOutputStream.close();
                                                        }
                                                        m.f(XMediaplayerJNI.ckV, "DownloadThread hls readData end:" + (System.currentTimeMillis() - jCurrentTimeMillis));
                                                        throw th;
                                                    }
                                                } else {
                                                    try {
                                                        m.f(XMediaplayerJNI.ckV, "HlsDownloadThread 0");
                                                        byteArrayOutputStream8 = this.cUv != null ? new ByteArrayOutputStream() : null;
                                                        try {
                                                            try {
                                                                try {
                                                                    byte[] bArr = new byte[WXMediaMessage.DESCRIPTION_LENGTH_LIMIT];
                                                                    i4 = 0;
                                                                    while (true) {
                                                                        i = inputStreamByteStream.read(bArr);
                                                                        if (i == -1) {
                                                                            break;
                                                                        }
                                                                        i4 += i;
                                                                        if (byteArrayOutputStream8 != null) {
                                                                            try {
                                                                                byteArrayOutputStream8.write(bArr, 0, i);
                                                                            } catch (IOException e32) {
                                                                                e = e32;
                                                                                inputStreamByteStream = inputStreamByteStream;
                                                                                i4 = i4;
                                                                                byteArrayOutputStream2 = byteArrayOutputStream8;
                                                                                iOException = e;
                                                                                if (z || aVar == null) {
                                                                                    jCurrentTimeMillis2 = jCurrentTimeMillis2;
                                                                                } else {
                                                                                    if (TextUtils.isEmpty(aVar.arb())) {
                                                                                        long jCurrentTimeMillis4 = System.currentTimeMillis() - jCurrentTimeMillis3;
                                                                                        if (jCurrentTimeMillis4 != 0) {
                                                                                            f = ((i4 + 0.0f) / 1024.0f) / ((jCurrentTimeMillis4 + 0.0f) / 1000.0f);
                                                                                        }
                                                                                        StringBuilder sb3 = new StringBuilder();
                                                                                        sb3.append(com.ximalaya.ting.android.player.a.d.a(f, true));
                                                                                        sb3.append("");
                                                                                        aVar.mp(sb3.toString());
                                                                                        aVar.mi(i4 + "");
                                                                                        aVar.mj(jCurrentTimeMillis4 + "");
                                                                                    }
                                                                                    if (aVar.arg() <= 0.0f) {
                                                                                        jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                                                                                        aVar.al(com.ximalaya.ting.android.player.a.d.a(jCurrentTimeMillis2, false));
                                                                                    } else {
                                                                                        jCurrentTimeMillis2 = jCurrentTimeMillis2;
                                                                                    }
                                                                                    if (iOException.getMessage() == null || !(iOException.getMessage().contains("ENOSPC") || iOException.getMessage().contains("EACCES"))) {
                                                                                        aVar.mr("cdn_io_exception");
                                                                                    } else {
                                                                                        aVar.mi(com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT);
                                                                                        aVar.mj(com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT);
                                                                                        aVar.mr("system_exception");
                                                                                    }
                                                                                    aVar.mq(com.ximalaya.ting.android.player.a.d.r(iOException));
                                                                                    aVar.mk("failed");
                                                                                }
                                                                                m.f(XMediaplayerJNI.ckV, "HlsDownloadThread IOException:" + iOException.toString());
                                                                                if (!z && aVar != null) {
                                                                                    if (TextUtils.isEmpty(aVar.arf())) {
                                                                                        aVar.mt(null);
                                                                                    }
                                                                                    if (TextUtils.isEmpty(aVar.are())) {
                                                                                        aVar.ms("");
                                                                                    }
                                                                                    aVar.setTimestamp(System.currentTimeMillis());
                                                                                    if (aVar.aqW() != null || !aVar.aqW().contains("success")) {
                                                                                        aVar.mk("failed");
                                                                                    }
                                                                                }
                                                                                if (acVarA != null) {
                                                                                    acVarA.close();
                                                                                }
                                                                                if (inputStreamByteStream != null) {
                                                                                    inputStreamByteStream.close();
                                                                                }
                                                                                if (byteArrayOutputStream2 != null) {
                                                                                    byteArrayOutputStream2.close();
                                                                                }
                                                                                m.f(XMediaplayerJNI.ckV, "DownloadThread hls readData end:" + (System.currentTimeMillis() - jCurrentTimeMillis));
                                                                                i4 = i4;
                                                                                if (aVar != null && !z && !TextUtils.isEmpty(aVar.ard()) && !TextUtils.isEmpty(aVar.arc())) {
                                                                                    com.ximalaya.ting.android.player.a.d.a(aVar, cdnConfigModelArh);
                                                                                }
                                                                                i3 = i3;
                                                                                string = str;
                                                                                i2 = 1;
                                                                                z2 = true;
                                                                            } catch (Throwable th12) {
                                                                                th = th12;
                                                                                inputStreamByteStream = inputStreamByteStream;
                                                                                i4 = i4;
                                                                                byteArrayOutputStream = byteArrayOutputStream8;
                                                                                th2 = th;
                                                                                if (!(th2 instanceof i)) {
                                                                                    long j9 = jCurrentTimeMillis2;
                                                                                    throw th2;
                                                                                }
                                                                                if (z || aVar == null) {
                                                                                    j = jCurrentTimeMillis2;
                                                                                } else {
                                                                                    try {
                                                                                        if (TextUtils.isEmpty(aVar.arb())) {
                                                                                            long jCurrentTimeMillis5 = System.currentTimeMillis() - jCurrentTimeMillis3;
                                                                                            if (jCurrentTimeMillis5 != 0) {
                                                                                                f = ((i4 + 0.0f) / 1024.0f) / ((jCurrentTimeMillis5 + 0.0f) / 1000.0f);
                                                                                            }
                                                                                            StringBuilder sb4 = new StringBuilder();
                                                                                            j2 = jCurrentTimeMillis2;
                                                                                            try {
                                                                                                sb4.append(com.ximalaya.ting.android.player.a.d.a(f, true));
                                                                                                sb4.append("");
                                                                                                aVar.mp(sb4.toString());
                                                                                                aVar.mi(i4 + "");
                                                                                                aVar.mj(jCurrentTimeMillis5 + "");
                                                                                            } catch (Throwable th13) {
                                                                                                th = th13;
                                                                                                jCurrentTimeMillis2 = j2;
                                                                                                z2 = true;
                                                                                                if (!z && aVar != null) {
                                                                                                    if (TextUtils.isEmpty(aVar.arf())) {
                                                                                                        aVar.mt(null);
                                                                                                    }
                                                                                                    if (TextUtils.isEmpty(aVar.are())) {
                                                                                                        aVar.ms("");
                                                                                                    }
                                                                                                    aVar.setTimestamp(System.currentTimeMillis());
                                                                                                    if (aVar.aqW() != null || !aVar.aqW().contains("success")) {
                                                                                                        aVar.mk("failed");
                                                                                                    }
                                                                                                    if (!z2 && (netType = cdnConfigModelArh.getNetType()) != -1) {
                                                                                                        if (netType == 0) {
                                                                                                            this.bth = cdnConfigModelArh.getCdnNotWifiConnectTimeout();
                                                                                                            this.bti = cdnConfigModelArh.getCdnNotWifiAlertRate();
                                                                                                            if (jCurrentTimeMillis2 > this.bth * 1000) {
                                                                                                                aVar.mr("cdn_connected_too_slow");
                                                                                                                aVar.mq("connected_time=" + com.ximalaya.ting.android.player.a.d.a(jCurrentTimeMillis2, false) + "s, connected_time_threshold=" + this.bth + com.umeng.commonsdk.proguard.e.ap);
                                                                                                            } else if (this.bti > f) {
                                                                                                                aVar.mr("cdn_download_too_slow");
                                                                                                                aVar.mq("download_speed=" + com.ximalaya.ting.android.player.a.d.a(f, true) + "KB/s, download_speed_threshold=" + this.bti + "KB/s");
                                                                                                            }
                                                                                                        } else if (netType == 1) {
                                                                                                            this.bth = cdnConfigModelArh.getCdnWifiConnectTimeout();
                                                                                                            this.bti = cdnConfigModelArh.getCdnWifiAlertRate();
                                                                                                            this.bth = 0L;
                                                                                                            if (jCurrentTimeMillis2 > this.bth * 1000) {
                                                                                                                aVar.mr("cdn_connected_too_slow");
                                                                                                                aVar.mq("connected_time=" + com.ximalaya.ting.android.player.a.d.a(jCurrentTimeMillis2, false) + "s, connected_time_threshold=" + this.bth + com.umeng.commonsdk.proguard.e.ap);
                                                                                                            } else if (this.bti > f) {
                                                                                                                aVar.mr("cdn_download_too_slow");
                                                                                                                aVar.mq("download_speed=" + com.ximalaya.ting.android.player.a.d.a(f, true) + "KB/s, download_speed_threshold=" + this.bti + "KB/s");
                                                                                                            }
                                                                                                        }
                                                                                                    }
                                                                                                }
                                                                                                if (acVarA != null) {
                                                                                                    acVarA.close();
                                                                                                }
                                                                                                if (inputStreamByteStream != null) {
                                                                                                    inputStreamByteStream.close();
                                                                                                }
                                                                                                if (byteArrayOutputStream != null) {
                                                                                                    byteArrayOutputStream.close();
                                                                                                }
                                                                                                m.f(XMediaplayerJNI.ckV, "DownloadThread hls readData end:" + (System.currentTimeMillis() - jCurrentTimeMillis));
                                                                                                throw th;
                                                                                            }
                                                                                        } else {
                                                                                            j2 = jCurrentTimeMillis2;
                                                                                        }
                                                                                        if (aVar.arg() <= 0.0f) {
                                                                                            jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                                                                                            try {
                                                                                                aVar.al(com.ximalaya.ting.android.player.a.d.a(jCurrentTimeMillis2, false));
                                                                                            } catch (Throwable th14) {
                                                                                                th = th14;
                                                                                                th = th;
                                                                                                z2 = true;
                                                                                                if (!z) {
                                                                                                    if (TextUtils.isEmpty(aVar.arf())) {
                                                                                                        aVar.mt(null);
                                                                                                    }
                                                                                                    if (TextUtils.isEmpty(aVar.are())) {
                                                                                                        aVar.ms("");
                                                                                                    }
                                                                                                    aVar.setTimestamp(System.currentTimeMillis());
                                                                                                    if (aVar.aqW() != null) {
                                                                                                        aVar.mk("failed");
                                                                                                    } else {
                                                                                                        aVar.mk("failed");
                                                                                                    }
                                                                                                    if (!z2) {
                                                                                                        if (netType == 0) {
                                                                                                            this.bth = cdnConfigModelArh.getCdnNotWifiConnectTimeout();
                                                                                                            this.bti = cdnConfigModelArh.getCdnNotWifiAlertRate();
                                                                                                            if (jCurrentTimeMillis2 > this.bth * 1000) {
                                                                                                                aVar.mr("cdn_connected_too_slow");
                                                                                                                aVar.mq("connected_time=" + com.ximalaya.ting.android.player.a.d.a(jCurrentTimeMillis2, false) + "s, connected_time_threshold=" + this.bth + com.umeng.commonsdk.proguard.e.ap);
                                                                                                            } else if (this.bti > f) {
                                                                                                                aVar.mr("cdn_download_too_slow");
                                                                                                                aVar.mq("download_speed=" + com.ximalaya.ting.android.player.a.d.a(f, true) + "KB/s, download_speed_threshold=" + this.bti + "KB/s");
                                                                                                            }
                                                                                                        } else if (netType == 1) {
                                                                                                            this.bth = cdnConfigModelArh.getCdnWifiConnectTimeout();
                                                                                                            this.bti = cdnConfigModelArh.getCdnWifiAlertRate();
                                                                                                            this.bth = 0L;
                                                                                                            if (jCurrentTimeMillis2 > this.bth * 1000) {
                                                                                                                aVar.mr("cdn_connected_too_slow");
                                                                                                                aVar.mq("connected_time=" + com.ximalaya.ting.android.player.a.d.a(jCurrentTimeMillis2, false) + "s, connected_time_threshold=" + this.bth + com.umeng.commonsdk.proguard.e.ap);
                                                                                                            } else if (this.bti > f) {
                                                                                                                aVar.mr("cdn_download_too_slow");
                                                                                                                aVar.mq("download_speed=" + com.ximalaya.ting.android.player.a.d.a(f, true) + "KB/s, download_speed_threshold=" + this.bti + "KB/s");
                                                                                                            }
                                                                                                        }
                                                                                                    }
                                                                                                }
                                                                                                if (acVarA != null) {
                                                                                                    acVarA.close();
                                                                                                }
                                                                                                if (inputStreamByteStream != null) {
                                                                                                    inputStreamByteStream.close();
                                                                                                }
                                                                                                if (byteArrayOutputStream != null) {
                                                                                                    byteArrayOutputStream.close();
                                                                                                }
                                                                                                m.f(XMediaplayerJNI.ckV, "DownloadThread hls readData end:" + (System.currentTimeMillis() - jCurrentTimeMillis));
                                                                                                throw th;
                                                                                            }
                                                                                        } else {
                                                                                            jCurrentTimeMillis2 = j2;
                                                                                        }
                                                                                        aVar.mi("failed");
                                                                                        aVar.mr("cdn_unknown_exception");
                                                                                        aVar.mq(com.ximalaya.ting.android.player.a.d.r(th2));
                                                                                        j = jCurrentTimeMillis2;
                                                                                    } catch (Throwable th15) {
                                                                                        th = th15;
                                                                                    }
                                                                                }
                                                                                if (!z && aVar != null) {
                                                                                    if (TextUtils.isEmpty(aVar.arf())) {
                                                                                        aVar.mt(null);
                                                                                    }
                                                                                    if (TextUtils.isEmpty(aVar.are())) {
                                                                                        aVar.ms("");
                                                                                    }
                                                                                    aVar.setTimestamp(System.currentTimeMillis());
                                                                                    if (aVar.aqW() != null || !aVar.aqW().contains("success")) {
                                                                                        aVar.mk("failed");
                                                                                    }
                                                                                }
                                                                                if (acVarA != null) {
                                                                                    acVarA.close();
                                                                                }
                                                                                if (inputStreamByteStream != null) {
                                                                                    inputStreamByteStream.close();
                                                                                }
                                                                                if (byteArrayOutputStream != null) {
                                                                                    byteArrayOutputStream.close();
                                                                                }
                                                                                m.f(XMediaplayerJNI.ckV, "DownloadThread hls readData end:" + (System.currentTimeMillis() - jCurrentTimeMillis));
                                                                                i4 = i4;
                                                                                jCurrentTimeMillis2 = j;
                                                                                if (aVar != null) {
                                                                                    com.ximalaya.ting.android.player.a.d.a(aVar, cdnConfigModelArh);
                                                                                }
                                                                                i3 = i3;
                                                                                string = str;
                                                                                i2 = 1;
                                                                                z2 = true;
                                                                                if (!z) {
                                                                                    if (TextUtils.isEmpty(aVar.arf())) {
                                                                                        aVar.mt(null);
                                                                                    }
                                                                                    if (TextUtils.isEmpty(aVar.are())) {
                                                                                        aVar.ms("");
                                                                                    }
                                                                                    aVar.setTimestamp(System.currentTimeMillis());
                                                                                    if (aVar.aqW() != null) {
                                                                                        aVar.mk("failed");
                                                                                    } else {
                                                                                        aVar.mk("failed");
                                                                                    }
                                                                                    if (!z2) {
                                                                                        if (netType == 0) {
                                                                                            this.bth = cdnConfigModelArh.getCdnNotWifiConnectTimeout();
                                                                                            this.bti = cdnConfigModelArh.getCdnNotWifiAlertRate();
                                                                                            if (jCurrentTimeMillis2 > this.bth * 1000) {
                                                                                                aVar.mr("cdn_connected_too_slow");
                                                                                                aVar.mq("connected_time=" + com.ximalaya.ting.android.player.a.d.a(jCurrentTimeMillis2, false) + "s, connected_time_threshold=" + this.bth + com.umeng.commonsdk.proguard.e.ap);
                                                                                            } else if (this.bti > f) {
                                                                                                aVar.mr("cdn_download_too_slow");
                                                                                                aVar.mq("download_speed=" + com.ximalaya.ting.android.player.a.d.a(f, true) + "KB/s, download_speed_threshold=" + this.bti + "KB/s");
                                                                                            }
                                                                                        } else if (netType == 1) {
                                                                                            this.bth = cdnConfigModelArh.getCdnWifiConnectTimeout();
                                                                                            this.bti = cdnConfigModelArh.getCdnWifiAlertRate();
                                                                                            this.bth = 0L;
                                                                                            if (jCurrentTimeMillis2 > this.bth * 1000) {
                                                                                                aVar.mr("cdn_connected_too_slow");
                                                                                                aVar.mq("connected_time=" + com.ximalaya.ting.android.player.a.d.a(jCurrentTimeMillis2, false) + "s, connected_time_threshold=" + this.bth + com.umeng.commonsdk.proguard.e.ap);
                                                                                            } else if (this.bti > f) {
                                                                                                aVar.mr("cdn_download_too_slow");
                                                                                                aVar.mq("download_speed=" + com.ximalaya.ting.android.player.a.d.a(f, true) + "KB/s, download_speed_threshold=" + this.bti + "KB/s");
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                }
                                                                                if (acVarA != null) {
                                                                                    acVarA.close();
                                                                                }
                                                                                if (inputStreamByteStream != null) {
                                                                                    inputStreamByteStream.close();
                                                                                }
                                                                                if (byteArrayOutputStream != null) {
                                                                                    byteArrayOutputStream.close();
                                                                                }
                                                                                m.f(XMediaplayerJNI.ckV, "DownloadThread hls readData end:" + (System.currentTimeMillis() - jCurrentTimeMillis));
                                                                                throw th;
                                                                            }
                                                                        }
                                                                        i4 = i4;
                                                                    }
                                                                    if (aVar != null) {
                                                                        try {
                                                                            if (i4 <= 0 || i != -1) {
                                                                                aVar.mk("failed");
                                                                            } else {
                                                                                try {
                                                                                    aVar.mk("success");
                                                                                } catch (FileNotFoundException e33) {
                                                                                    e = e33;
                                                                                    i4 = i4;
                                                                                    inputStreamByteStream = inputStreamByteStream;
                                                                                    byteArrayOutputStream7 = byteArrayOutputStream8;
                                                                                    fileNotFoundException = e;
                                                                                    if (!z && aVar != null) {
                                                                                        if (aVar.arg() <= 0.0f) {
                                                                                            jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                                                                                            aVar.al(com.ximalaya.ting.android.player.a.d.a(jCurrentTimeMillis2, false));
                                                                                        }
                                                                                        aVar.mr("system_exception");
                                                                                        aVar.mq(com.ximalaya.ting.android.player.a.d.r(fileNotFoundException));
                                                                                        aVar.mp("0.0");
                                                                                        aVar.mi(com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT);
                                                                                        aVar.mj(com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT);
                                                                                        aVar.mk("failed");
                                                                                    }
                                                                                    m.f(XMediaplayerJNI.ckV, "DownloadThread IOException:" + fileNotFoundException.toString());
                                                                                    if (!z && aVar != null) {
                                                                                        if (TextUtils.isEmpty(aVar.arf())) {
                                                                                            aVar.mt(null);
                                                                                        }
                                                                                        if (TextUtils.isEmpty(aVar.are())) {
                                                                                            aVar.ms("");
                                                                                        }
                                                                                        aVar.setTimestamp(System.currentTimeMillis());
                                                                                        if (aVar.aqW() != null || !aVar.aqW().contains("success")) {
                                                                                            aVar.mk("failed");
                                                                                        }
                                                                                    }
                                                                                    if (acVarA != null) {
                                                                                        acVarA.close();
                                                                                    }
                                                                                    if (inputStreamByteStream != null) {
                                                                                        inputStreamByteStream.close();
                                                                                    }
                                                                                    if (byteArrayOutputStream7 != null) {
                                                                                        byteArrayOutputStream7.close();
                                                                                    }
                                                                                    str2 = XMediaplayerJNI.ckV;
                                                                                    sb = new StringBuilder();
                                                                                    sb.append("DownloadThread hls readData end:");
                                                                                    sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
                                                                                    m.f(str2, sb.toString());
                                                                                    if (aVar != null) {
                                                                                        com.ximalaya.ting.android.player.a.d.a(aVar, cdnConfigModelArh);
                                                                                    }
                                                                                    i3 = i3;
                                                                                    string = str;
                                                                                    i2 = 1;
                                                                                    z2 = true;
                                                                                } catch (IllegalArgumentException e34) {
                                                                                    e = e34;
                                                                                    i4 = i4;
                                                                                    inputStreamByteStream = inputStreamByteStream;
                                                                                    byteArrayOutputStream6 = byteArrayOutputStream8;
                                                                                    illegalArgumentException = e;
                                                                                    if (!z && aVar != null) {
                                                                                        if (aVar.arg() <= 0.0f) {
                                                                                            jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                                                                                            aVar.al(com.ximalaya.ting.android.player.a.d.a(jCurrentTimeMillis2, false));
                                                                                        }
                                                                                        aVar.mr("dns_fail");
                                                                                        aVar.mq(com.ximalaya.ting.android.player.a.d.r(illegalArgumentException));
                                                                                        aVar.mp("0.0");
                                                                                        aVar.mi(com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT);
                                                                                        aVar.mj(com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT);
                                                                                        aVar.mk("failed");
                                                                                    }
                                                                                    if (!z && aVar != null) {
                                                                                        if (TextUtils.isEmpty(aVar.arf())) {
                                                                                            aVar.mt(null);
                                                                                        }
                                                                                        if (TextUtils.isEmpty(aVar.are())) {
                                                                                            aVar.ms("");
                                                                                        }
                                                                                        aVar.setTimestamp(System.currentTimeMillis());
                                                                                        if (aVar.aqW() != null || !aVar.aqW().contains("success")) {
                                                                                            aVar.mk("failed");
                                                                                        }
                                                                                    }
                                                                                    if (acVarA != null) {
                                                                                        acVarA.close();
                                                                                    }
                                                                                    if (inputStreamByteStream != null) {
                                                                                        inputStreamByteStream.close();
                                                                                    }
                                                                                    if (byteArrayOutputStream6 != null) {
                                                                                        byteArrayOutputStream6.close();
                                                                                    }
                                                                                    str2 = XMediaplayerJNI.ckV;
                                                                                    sb = new StringBuilder();
                                                                                    sb.append("DownloadThread hls readData end:");
                                                                                    sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
                                                                                    m.f(str2, sb.toString());
                                                                                    if (aVar != null) {
                                                                                        com.ximalaya.ting.android.player.a.d.a(aVar, cdnConfigModelArh);
                                                                                    }
                                                                                    i3 = i3;
                                                                                    string = str;
                                                                                    i2 = 1;
                                                                                    z2 = true;
                                                                                } catch (MalformedURLException e35) {
                                                                                    e = e35;
                                                                                    i4 = i4;
                                                                                    inputStreamByteStream = inputStreamByteStream;
                                                                                    byteArrayOutputStream5 = byteArrayOutputStream8;
                                                                                    malformedURLException = e;
                                                                                    if (z && aVar != null) {
                                                                                        if (aVar.arg() <= 0.0f) {
                                                                                            jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                                                                                            aVar.al(com.ximalaya.ting.android.player.a.d.a(jCurrentTimeMillis2, false));
                                                                                        }
                                                                                        aVar.mr("cdn_connect_fail ");
                                                                                        aVar.mq(com.ximalaya.ting.android.player.a.d.r(malformedURLException));
                                                                                        aVar.mp("0.0");
                                                                                        aVar.mi(com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT);
                                                                                        aVar.mj(com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT);
                                                                                        aVar.mk("failed");
                                                                                    }
                                                                                    m.f(XMediaplayerJNI.ckV, "HlsDownloadThread MalformedURLException:" + malformedURLException.toString());
                                                                                    if (!z && aVar != null) {
                                                                                        if (TextUtils.isEmpty(aVar.arf())) {
                                                                                            aVar.mt(null);
                                                                                        }
                                                                                        if (TextUtils.isEmpty(aVar.are())) {
                                                                                            aVar.ms("");
                                                                                        }
                                                                                        aVar.setTimestamp(System.currentTimeMillis());
                                                                                        if (aVar.aqW() != null || !aVar.aqW().contains("success")) {
                                                                                            aVar.mk("failed");
                                                                                        }
                                                                                    }
                                                                                    if (acVarA != null) {
                                                                                        acVarA.close();
                                                                                    }
                                                                                    if (inputStreamByteStream != null) {
                                                                                        inputStreamByteStream.close();
                                                                                    }
                                                                                    if (byteArrayOutputStream5 != null) {
                                                                                        byteArrayOutputStream5.close();
                                                                                    }
                                                                                    m.f(XMediaplayerJNI.ckV, "DownloadThread hls readData end:" + (System.currentTimeMillis() - jCurrentTimeMillis));
                                                                                    if (aVar != null) {
                                                                                        com.ximalaya.ting.android.player.a.d.a(aVar, cdnConfigModelArh);
                                                                                    }
                                                                                    i3 = i3;
                                                                                    string = str;
                                                                                    i2 = 1;
                                                                                    z2 = true;
                                                                                } catch (SocketTimeoutException e36) {
                                                                                    e = e36;
                                                                                    i4 = i4;
                                                                                    inputStreamByteStream = inputStreamByteStream;
                                                                                    byteArrayOutputStream4 = byteArrayOutputStream8;
                                                                                    socketTimeoutException = e;
                                                                                    if (!z && aVar != null) {
                                                                                        aVar.mp("0.0");
                                                                                        if (aVar.arg() <= 0.0f) {
                                                                                            jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                                                                                            aVar.al(com.ximalaya.ting.android.player.a.d.a(jCurrentTimeMillis2, false));
                                                                                        }
                                                                                        if (TextUtils.isEmpty(socketTimeoutException.getMessage())) {
                                                                                            aVar.mr("cdn_socket_timeout");
                                                                                            aVar.mq(String.valueOf(socketTimeoutException) + com.ximalaya.ting.android.player.a.d.r(socketTimeoutException));
                                                                                        } else {
                                                                                            aVar.mr("cdn_connect_timeout");
                                                                                            aVar.mq(com.ximalaya.ting.android.player.a.d.r(socketTimeoutException));
                                                                                        }
                                                                                        aVar.mi(com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT);
                                                                                        aVar.mj(com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT);
                                                                                        aVar.mk("failed");
                                                                                        aVar.fB(true);
                                                                                    }
                                                                                    if (!z && aVar != null) {
                                                                                        if (TextUtils.isEmpty(aVar.arf())) {
                                                                                            aVar.mt(null);
                                                                                        }
                                                                                        if (TextUtils.isEmpty(aVar.are())) {
                                                                                            aVar.ms("");
                                                                                        }
                                                                                        aVar.setTimestamp(System.currentTimeMillis());
                                                                                        if (aVar.aqW() != null || !aVar.aqW().contains("success")) {
                                                                                            aVar.mk("failed");
                                                                                        }
                                                                                    }
                                                                                    if (acVarA != null) {
                                                                                        acVarA.close();
                                                                                    }
                                                                                    if (inputStreamByteStream != null) {
                                                                                        inputStreamByteStream.close();
                                                                                    }
                                                                                    if (byteArrayOutputStream4 != null) {
                                                                                        byteArrayOutputStream4.close();
                                                                                    }
                                                                                    str2 = XMediaplayerJNI.ckV;
                                                                                    sb = new StringBuilder();
                                                                                    sb.append("DownloadThread hls readData end:");
                                                                                    sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
                                                                                    m.f(str2, sb.toString());
                                                                                    if (aVar != null) {
                                                                                        com.ximalaya.ting.android.player.a.d.a(aVar, cdnConfigModelArh);
                                                                                    }
                                                                                    i3 = i3;
                                                                                    string = str;
                                                                                    i2 = 1;
                                                                                    z2 = true;
                                                                                } catch (UnknownHostException e37) {
                                                                                    e = e37;
                                                                                    i4 = i4;
                                                                                    inputStreamByteStream = inputStreamByteStream;
                                                                                    byteArrayOutputStream3 = byteArrayOutputStream8;
                                                                                    unknownHostException = e;
                                                                                    if (!z && aVar != null) {
                                                                                        if (aVar.arg() <= 0.0f) {
                                                                                            jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                                                                                            aVar.al(com.ximalaya.ting.android.player.a.d.a(jCurrentTimeMillis2, false));
                                                                                        }
                                                                                        aVar.mr("dns_fail");
                                                                                        aVar.mq(com.ximalaya.ting.android.player.a.d.r(unknownHostException));
                                                                                        aVar.mp("0.0");
                                                                                        aVar.mi(com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT);
                                                                                        aVar.mj(com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT);
                                                                                        aVar.mk("failed");
                                                                                    }
                                                                                    if (!z && aVar != null) {
                                                                                        if (TextUtils.isEmpty(aVar.arf())) {
                                                                                            aVar.mt(null);
                                                                                        }
                                                                                        if (TextUtils.isEmpty(aVar.are())) {
                                                                                            aVar.ms("");
                                                                                        }
                                                                                        aVar.setTimestamp(System.currentTimeMillis());
                                                                                        if (aVar.aqW() != null || !aVar.aqW().contains("success")) {
                                                                                            aVar.mk("failed");
                                                                                        }
                                                                                    }
                                                                                    if (acVarA != null) {
                                                                                        acVarA.close();
                                                                                    }
                                                                                    if (inputStreamByteStream != null) {
                                                                                        inputStreamByteStream.close();
                                                                                    }
                                                                                    if (byteArrayOutputStream3 != null) {
                                                                                        byteArrayOutputStream3.close();
                                                                                    }
                                                                                    str2 = XMediaplayerJNI.ckV;
                                                                                    sb = new StringBuilder();
                                                                                    sb.append("DownloadThread hls readData end:");
                                                                                    sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
                                                                                    m.f(str2, sb.toString());
                                                                                    if (aVar != null) {
                                                                                        com.ximalaya.ting.android.player.a.d.a(aVar, cdnConfigModelArh);
                                                                                    }
                                                                                    i3 = i3;
                                                                                    string = str;
                                                                                    i2 = 1;
                                                                                    z2 = true;
                                                                                }
                                                                            }
                                                                            try {
                                                                                long jCurrentTimeMillis6 = System.currentTimeMillis() - jCurrentTimeMillis3;
                                                                                if (jCurrentTimeMillis6 != 0) {
                                                                                    f = ((i4 + 0.0f) / 1024.0f) / ((jCurrentTimeMillis6 + 0.0f) / 1000.0f);
                                                                                }
                                                                                try {
                                                                                    try {
                                                                                        aVar.mi(i4 + "");
                                                                                        aVar.mj(jCurrentTimeMillis6 + "");
                                                                                        aVar.mp(com.ximalaya.ting.android.player.a.d.a(f, true) + "");
                                                                                        i4 = i4;
                                                                                    } catch (Throwable th16) {
                                                                                        th3 = th16;
                                                                                        acVarA = acVarA;
                                                                                        byteArrayOutputStream = byteArrayOutputStream8;
                                                                                        th = th3;
                                                                                        if (!z) {
                                                                                            if (TextUtils.isEmpty(aVar.arf())) {
                                                                                                aVar.mt(null);
                                                                                            }
                                                                                            if (TextUtils.isEmpty(aVar.are())) {
                                                                                                aVar.ms("");
                                                                                            }
                                                                                            aVar.setTimestamp(System.currentTimeMillis());
                                                                                            if (aVar.aqW() != null) {
                                                                                                aVar.mk("failed");
                                                                                            } else {
                                                                                                aVar.mk("failed");
                                                                                            }
                                                                                            if (!z2) {
                                                                                                if (netType == 0) {
                                                                                                    this.bth = cdnConfigModelArh.getCdnNotWifiConnectTimeout();
                                                                                                    this.bti = cdnConfigModelArh.getCdnNotWifiAlertRate();
                                                                                                    if (jCurrentTimeMillis2 > this.bth * 1000) {
                                                                                                        aVar.mr("cdn_connected_too_slow");
                                                                                                        aVar.mq("connected_time=" + com.ximalaya.ting.android.player.a.d.a(jCurrentTimeMillis2, false) + "s, connected_time_threshold=" + this.bth + com.umeng.commonsdk.proguard.e.ap);
                                                                                                    } else if (this.bti > f) {
                                                                                                        aVar.mr("cdn_download_too_slow");
                                                                                                        aVar.mq("download_speed=" + com.ximalaya.ting.android.player.a.d.a(f, true) + "KB/s, download_speed_threshold=" + this.bti + "KB/s");
                                                                                                    }
                                                                                                } else if (netType == 1) {
                                                                                                    this.bth = cdnConfigModelArh.getCdnWifiConnectTimeout();
                                                                                                    this.bti = cdnConfigModelArh.getCdnWifiAlertRate();
                                                                                                    this.bth = 0L;
                                                                                                    if (jCurrentTimeMillis2 > this.bth * 1000) {
                                                                                                        aVar.mr("cdn_connected_too_slow");
                                                                                                        aVar.mq("connected_time=" + com.ximalaya.ting.android.player.a.d.a(jCurrentTimeMillis2, false) + "s, connected_time_threshold=" + this.bth + com.umeng.commonsdk.proguard.e.ap);
                                                                                                    } else if (this.bti > f) {
                                                                                                        aVar.mr("cdn_download_too_slow");
                                                                                                        aVar.mq("download_speed=" + com.ximalaya.ting.android.player.a.d.a(f, true) + "KB/s, download_speed_threshold=" + this.bti + "KB/s");
                                                                                                    }
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                        if (acVarA != null) {
                                                                                            acVarA.close();
                                                                                        }
                                                                                        if (inputStreamByteStream != null) {
                                                                                            inputStreamByteStream.close();
                                                                                        }
                                                                                        if (byteArrayOutputStream != null) {
                                                                                            byteArrayOutputStream.close();
                                                                                        }
                                                                                        m.f(XMediaplayerJNI.ckV, "DownloadThread hls readData end:" + (System.currentTimeMillis() - jCurrentTimeMillis));
                                                                                        throw th;
                                                                                    }
                                                                                } catch (FileNotFoundException e38) {
                                                                                    e = e38;
                                                                                    i4 = i4;
                                                                                    byteArrayOutputStream7 = byteArrayOutputStream8;
                                                                                    fileNotFoundException = e;
                                                                                    if (!z) {
                                                                                        if (aVar.arg() <= 0.0f) {
                                                                                            jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                                                                                            aVar.al(com.ximalaya.ting.android.player.a.d.a(jCurrentTimeMillis2, false));
                                                                                        }
                                                                                        aVar.mr("system_exception");
                                                                                        aVar.mq(com.ximalaya.ting.android.player.a.d.r(fileNotFoundException));
                                                                                        aVar.mp("0.0");
                                                                                        aVar.mi(com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT);
                                                                                        aVar.mj(com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT);
                                                                                        aVar.mk("failed");
                                                                                    }
                                                                                    m.f(XMediaplayerJNI.ckV, "DownloadThread IOException:" + fileNotFoundException.toString());
                                                                                    if (!z) {
                                                                                        if (TextUtils.isEmpty(aVar.arf())) {
                                                                                            aVar.mt(null);
                                                                                        }
                                                                                        if (TextUtils.isEmpty(aVar.are())) {
                                                                                            aVar.ms("");
                                                                                        }
                                                                                        aVar.setTimestamp(System.currentTimeMillis());
                                                                                        if (aVar.aqW() != null) {
                                                                                            aVar.mk("failed");
                                                                                        } else {
                                                                                            aVar.mk("failed");
                                                                                        }
                                                                                    }
                                                                                    if (acVarA != null) {
                                                                                        acVarA.close();
                                                                                    }
                                                                                    if (inputStreamByteStream != null) {
                                                                                        inputStreamByteStream.close();
                                                                                    }
                                                                                    if (byteArrayOutputStream7 != null) {
                                                                                        byteArrayOutputStream7.close();
                                                                                    }
                                                                                    str2 = XMediaplayerJNI.ckV;
                                                                                    sb = new StringBuilder();
                                                                                    sb.append("DownloadThread hls readData end:");
                                                                                    sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
                                                                                    m.f(str2, sb.toString());
                                                                                    if (aVar != null) {
                                                                                        com.ximalaya.ting.android.player.a.d.a(aVar, cdnConfigModelArh);
                                                                                    }
                                                                                    i3 = i3;
                                                                                    string = str;
                                                                                    i2 = 1;
                                                                                    z2 = true;
                                                                                } catch (IllegalArgumentException e39) {
                                                                                    e = e39;
                                                                                    i4 = i4;
                                                                                    byteArrayOutputStream6 = byteArrayOutputStream8;
                                                                                    illegalArgumentException = e;
                                                                                    if (!z) {
                                                                                        if (aVar.arg() <= 0.0f) {
                                                                                            jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                                                                                            aVar.al(com.ximalaya.ting.android.player.a.d.a(jCurrentTimeMillis2, false));
                                                                                        }
                                                                                        aVar.mr("dns_fail");
                                                                                        aVar.mq(com.ximalaya.ting.android.player.a.d.r(illegalArgumentException));
                                                                                        aVar.mp("0.0");
                                                                                        aVar.mi(com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT);
                                                                                        aVar.mj(com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT);
                                                                                        aVar.mk("failed");
                                                                                    }
                                                                                    if (!z) {
                                                                                        if (TextUtils.isEmpty(aVar.arf())) {
                                                                                            aVar.mt(null);
                                                                                        }
                                                                                        if (TextUtils.isEmpty(aVar.are())) {
                                                                                            aVar.ms("");
                                                                                        }
                                                                                        aVar.setTimestamp(System.currentTimeMillis());
                                                                                        if (aVar.aqW() != null) {
                                                                                            aVar.mk("failed");
                                                                                        } else {
                                                                                            aVar.mk("failed");
                                                                                        }
                                                                                    }
                                                                                    if (acVarA != null) {
                                                                                        acVarA.close();
                                                                                    }
                                                                                    if (inputStreamByteStream != null) {
                                                                                        inputStreamByteStream.close();
                                                                                    }
                                                                                    if (byteArrayOutputStream6 != null) {
                                                                                        byteArrayOutputStream6.close();
                                                                                    }
                                                                                    str2 = XMediaplayerJNI.ckV;
                                                                                    sb = new StringBuilder();
                                                                                    sb.append("DownloadThread hls readData end:");
                                                                                    sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
                                                                                    m.f(str2, sb.toString());
                                                                                    if (aVar != null) {
                                                                                        com.ximalaya.ting.android.player.a.d.a(aVar, cdnConfigModelArh);
                                                                                    }
                                                                                    i3 = i3;
                                                                                    string = str;
                                                                                    i2 = 1;
                                                                                    z2 = true;
                                                                                } catch (MalformedURLException e40) {
                                                                                    e = e40;
                                                                                    i4 = i4;
                                                                                    byteArrayOutputStream5 = byteArrayOutputStream8;
                                                                                    malformedURLException = e;
                                                                                    if (z) {
                                                                                    }
                                                                                    m.f(XMediaplayerJNI.ckV, "HlsDownloadThread MalformedURLException:" + malformedURLException.toString());
                                                                                    if (!z) {
                                                                                        if (TextUtils.isEmpty(aVar.arf())) {
                                                                                            aVar.mt(null);
                                                                                        }
                                                                                        if (TextUtils.isEmpty(aVar.are())) {
                                                                                            aVar.ms("");
                                                                                        }
                                                                                        aVar.setTimestamp(System.currentTimeMillis());
                                                                                        if (aVar.aqW() != null) {
                                                                                            aVar.mk("failed");
                                                                                        } else {
                                                                                            aVar.mk("failed");
                                                                                        }
                                                                                    }
                                                                                    if (acVarA != null) {
                                                                                        acVarA.close();
                                                                                    }
                                                                                    if (inputStreamByteStream != null) {
                                                                                        inputStreamByteStream.close();
                                                                                    }
                                                                                    if (byteArrayOutputStream5 != null) {
                                                                                        byteArrayOutputStream5.close();
                                                                                    }
                                                                                    m.f(XMediaplayerJNI.ckV, "DownloadThread hls readData end:" + (System.currentTimeMillis() - jCurrentTimeMillis));
                                                                                    if (aVar != null) {
                                                                                        com.ximalaya.ting.android.player.a.d.a(aVar, cdnConfigModelArh);
                                                                                    }
                                                                                    i3 = i3;
                                                                                    string = str;
                                                                                    i2 = 1;
                                                                                    z2 = true;
                                                                                } catch (SocketTimeoutException e41) {
                                                                                    e = e41;
                                                                                    i4 = i4;
                                                                                    byteArrayOutputStream4 = byteArrayOutputStream8;
                                                                                    socketTimeoutException = e;
                                                                                    if (!z) {
                                                                                        aVar.mp("0.0");
                                                                                        if (aVar.arg() <= 0.0f) {
                                                                                            jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                                                                                            aVar.al(com.ximalaya.ting.android.player.a.d.a(jCurrentTimeMillis2, false));
                                                                                        }
                                                                                        if (TextUtils.isEmpty(socketTimeoutException.getMessage())) {
                                                                                            aVar.mr("cdn_socket_timeout");
                                                                                            aVar.mq(String.valueOf(socketTimeoutException) + com.ximalaya.ting.android.player.a.d.r(socketTimeoutException));
                                                                                        } else {
                                                                                            aVar.mr("cdn_connect_timeout");
                                                                                            aVar.mq(com.ximalaya.ting.android.player.a.d.r(socketTimeoutException));
                                                                                        }
                                                                                        aVar.mi(com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT);
                                                                                        aVar.mj(com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT);
                                                                                        aVar.mk("failed");
                                                                                        aVar.fB(true);
                                                                                    }
                                                                                    if (!z) {
                                                                                        if (TextUtils.isEmpty(aVar.arf())) {
                                                                                            aVar.mt(null);
                                                                                        }
                                                                                        if (TextUtils.isEmpty(aVar.are())) {
                                                                                            aVar.ms("");
                                                                                        }
                                                                                        aVar.setTimestamp(System.currentTimeMillis());
                                                                                        if (aVar.aqW() != null) {
                                                                                            aVar.mk("failed");
                                                                                        } else {
                                                                                            aVar.mk("failed");
                                                                                        }
                                                                                    }
                                                                                    if (acVarA != null) {
                                                                                        acVarA.close();
                                                                                    }
                                                                                    if (inputStreamByteStream != null) {
                                                                                        inputStreamByteStream.close();
                                                                                    }
                                                                                    if (byteArrayOutputStream4 != null) {
                                                                                        byteArrayOutputStream4.close();
                                                                                    }
                                                                                    str2 = XMediaplayerJNI.ckV;
                                                                                    sb = new StringBuilder();
                                                                                    sb.append("DownloadThread hls readData end:");
                                                                                    sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
                                                                                    m.f(str2, sb.toString());
                                                                                    if (aVar != null) {
                                                                                        com.ximalaya.ting.android.player.a.d.a(aVar, cdnConfigModelArh);
                                                                                    }
                                                                                    i3 = i3;
                                                                                    string = str;
                                                                                    i2 = 1;
                                                                                    z2 = true;
                                                                                } catch (UnknownHostException e42) {
                                                                                    e = e42;
                                                                                    i4 = i4;
                                                                                    byteArrayOutputStream3 = byteArrayOutputStream8;
                                                                                    unknownHostException = e;
                                                                                    if (!z) {
                                                                                        if (aVar.arg() <= 0.0f) {
                                                                                            jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                                                                                            aVar.al(com.ximalaya.ting.android.player.a.d.a(jCurrentTimeMillis2, false));
                                                                                        }
                                                                                        aVar.mr("dns_fail");
                                                                                        aVar.mq(com.ximalaya.ting.android.player.a.d.r(unknownHostException));
                                                                                        aVar.mp("0.0");
                                                                                        aVar.mi(com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT);
                                                                                        aVar.mj(com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT);
                                                                                        aVar.mk("failed");
                                                                                    }
                                                                                    if (!z) {
                                                                                        if (TextUtils.isEmpty(aVar.arf())) {
                                                                                            aVar.mt(null);
                                                                                        }
                                                                                        if (TextUtils.isEmpty(aVar.are())) {
                                                                                            aVar.ms("");
                                                                                        }
                                                                                        aVar.setTimestamp(System.currentTimeMillis());
                                                                                        if (aVar.aqW() != null) {
                                                                                            aVar.mk("failed");
                                                                                        } else {
                                                                                            aVar.mk("failed");
                                                                                        }
                                                                                    }
                                                                                    if (acVarA != null) {
                                                                                        acVarA.close();
                                                                                    }
                                                                                    if (inputStreamByteStream != null) {
                                                                                        inputStreamByteStream.close();
                                                                                    }
                                                                                    if (byteArrayOutputStream3 != null) {
                                                                                        byteArrayOutputStream3.close();
                                                                                    }
                                                                                    str2 = XMediaplayerJNI.ckV;
                                                                                    sb = new StringBuilder();
                                                                                    sb.append("DownloadThread hls readData end:");
                                                                                    sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
                                                                                    m.f(str2, sb.toString());
                                                                                    if (aVar != null) {
                                                                                        com.ximalaya.ting.android.player.a.d.a(aVar, cdnConfigModelArh);
                                                                                    }
                                                                                    i3 = i3;
                                                                                    string = str;
                                                                                    i2 = 1;
                                                                                    z2 = true;
                                                                                } catch (IOException e43) {
                                                                                    e = e43;
                                                                                    byteArrayOutputStream2 = byteArrayOutputStream8;
                                                                                    iOException = e;
                                                                                    if (z) {
                                                                                        jCurrentTimeMillis2 = jCurrentTimeMillis2;
                                                                                    } else {
                                                                                        jCurrentTimeMillis2 = jCurrentTimeMillis2;
                                                                                    }
                                                                                    m.f(XMediaplayerJNI.ckV, "HlsDownloadThread IOException:" + iOException.toString());
                                                                                    if (!z) {
                                                                                        if (TextUtils.isEmpty(aVar.arf())) {
                                                                                            aVar.mt(null);
                                                                                        }
                                                                                        if (TextUtils.isEmpty(aVar.are())) {
                                                                                            aVar.ms("");
                                                                                        }
                                                                                        aVar.setTimestamp(System.currentTimeMillis());
                                                                                        if (aVar.aqW() != null) {
                                                                                            aVar.mk("failed");
                                                                                        } else {
                                                                                            aVar.mk("failed");
                                                                                        }
                                                                                    }
                                                                                    if (acVarA != null) {
                                                                                        acVarA.close();
                                                                                    }
                                                                                    if (inputStreamByteStream != null) {
                                                                                        inputStreamByteStream.close();
                                                                                    }
                                                                                    if (byteArrayOutputStream2 != null) {
                                                                                        byteArrayOutputStream2.close();
                                                                                    }
                                                                                    m.f(XMediaplayerJNI.ckV, "DownloadThread hls readData end:" + (System.currentTimeMillis() - jCurrentTimeMillis));
                                                                                    i4 = i4;
                                                                                    if (aVar != null) {
                                                                                        com.ximalaya.ting.android.player.a.d.a(aVar, cdnConfigModelArh);
                                                                                    }
                                                                                    i3 = i3;
                                                                                    string = str;
                                                                                    i2 = 1;
                                                                                    z2 = true;
                                                                                } catch (Throwable th17) {
                                                                                    th = th17;
                                                                                    byteArrayOutputStream = byteArrayOutputStream8;
                                                                                    th2 = th;
                                                                                    if (!(th2 instanceof i)) {
                                                                                        long j10 = jCurrentTimeMillis2;
                                                                                        throw th2;
                                                                                    }
                                                                                    if (z) {
                                                                                        j = jCurrentTimeMillis2;
                                                                                    } else {
                                                                                        j = jCurrentTimeMillis2;
                                                                                    }
                                                                                    if (!z) {
                                                                                        if (TextUtils.isEmpty(aVar.arf())) {
                                                                                            aVar.mt(null);
                                                                                        }
                                                                                        if (TextUtils.isEmpty(aVar.are())) {
                                                                                            aVar.ms("");
                                                                                        }
                                                                                        aVar.setTimestamp(System.currentTimeMillis());
                                                                                        if (aVar.aqW() != null) {
                                                                                            aVar.mk("failed");
                                                                                        } else {
                                                                                            aVar.mk("failed");
                                                                                        }
                                                                                    }
                                                                                    if (acVarA != null) {
                                                                                        acVarA.close();
                                                                                    }
                                                                                    if (inputStreamByteStream != null) {
                                                                                        inputStreamByteStream.close();
                                                                                    }
                                                                                    if (byteArrayOutputStream != null) {
                                                                                        byteArrayOutputStream.close();
                                                                                    }
                                                                                    m.f(XMediaplayerJNI.ckV, "DownloadThread hls readData end:" + (System.currentTimeMillis() - jCurrentTimeMillis));
                                                                                    i4 = i4;
                                                                                    jCurrentTimeMillis2 = j;
                                                                                    if (aVar != null) {
                                                                                        com.ximalaya.ting.android.player.a.d.a(aVar, cdnConfigModelArh);
                                                                                    }
                                                                                    i3 = i3;
                                                                                    string = str;
                                                                                    i2 = 1;
                                                                                    z2 = true;
                                                                                    if (!z) {
                                                                                        if (TextUtils.isEmpty(aVar.arf())) {
                                                                                            aVar.mt(null);
                                                                                        }
                                                                                        if (TextUtils.isEmpty(aVar.are())) {
                                                                                            aVar.ms("");
                                                                                        }
                                                                                        aVar.setTimestamp(System.currentTimeMillis());
                                                                                        if (aVar.aqW() != null) {
                                                                                            aVar.mk("failed");
                                                                                        } else {
                                                                                            aVar.mk("failed");
                                                                                        }
                                                                                        if (!z2) {
                                                                                            if (netType == 0) {
                                                                                                this.bth = cdnConfigModelArh.getCdnNotWifiConnectTimeout();
                                                                                                this.bti = cdnConfigModelArh.getCdnNotWifiAlertRate();
                                                                                                if (jCurrentTimeMillis2 > this.bth * 1000) {
                                                                                                    aVar.mr("cdn_connected_too_slow");
                                                                                                    aVar.mq("connected_time=" + com.ximalaya.ting.android.player.a.d.a(jCurrentTimeMillis2, false) + "s, connected_time_threshold=" + this.bth + com.umeng.commonsdk.proguard.e.ap);
                                                                                                } else if (this.bti > f) {
                                                                                                    aVar.mr("cdn_download_too_slow");
                                                                                                    aVar.mq("download_speed=" + com.ximalaya.ting.android.player.a.d.a(f, true) + "KB/s, download_speed_threshold=" + this.bti + "KB/s");
                                                                                                }
                                                                                            } else if (netType == 1) {
                                                                                                this.bth = cdnConfigModelArh.getCdnWifiConnectTimeout();
                                                                                                this.bti = cdnConfigModelArh.getCdnWifiAlertRate();
                                                                                                this.bth = 0L;
                                                                                                if (jCurrentTimeMillis2 > this.bth * 1000) {
                                                                                                    aVar.mr("cdn_connected_too_slow");
                                                                                                    aVar.mq("connected_time=" + com.ximalaya.ting.android.player.a.d.a(jCurrentTimeMillis2, false) + "s, connected_time_threshold=" + this.bth + com.umeng.commonsdk.proguard.e.ap);
                                                                                                } else if (this.bti > f) {
                                                                                                    aVar.mr("cdn_download_too_slow");
                                                                                                    aVar.mq("download_speed=" + com.ximalaya.ting.android.player.a.d.a(f, true) + "KB/s, download_speed_threshold=" + this.bti + "KB/s");
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                    if (acVarA != null) {
                                                                                        acVarA.close();
                                                                                    }
                                                                                    if (inputStreamByteStream != null) {
                                                                                        inputStreamByteStream.close();
                                                                                    }
                                                                                    if (byteArrayOutputStream != null) {
                                                                                        byteArrayOutputStream.close();
                                                                                    }
                                                                                    m.f(XMediaplayerJNI.ckV, "DownloadThread hls readData end:" + (System.currentTimeMillis() - jCurrentTimeMillis));
                                                                                    throw th;
                                                                                }
                                                                            } catch (FileNotFoundException e44) {
                                                                                e = e44;
                                                                                inputStreamByteStream = inputStreamByteStream;
                                                                            } catch (IllegalArgumentException e45) {
                                                                                e = e45;
                                                                                inputStreamByteStream = inputStreamByteStream;
                                                                            } catch (MalformedURLException e46) {
                                                                                e = e46;
                                                                                inputStreamByteStream = inputStreamByteStream;
                                                                            } catch (SocketTimeoutException e47) {
                                                                                e = e47;
                                                                                inputStreamByteStream = inputStreamByteStream;
                                                                            } catch (UnknownHostException e48) {
                                                                                e = e48;
                                                                                inputStreamByteStream = inputStreamByteStream;
                                                                            }
                                                                        } catch (IOException e49) {
                                                                            e = e49;
                                                                            inputStreamByteStream = inputStreamByteStream;
                                                                        } catch (Throwable th18) {
                                                                            th = th18;
                                                                            inputStreamByteStream = inputStreamByteStream;
                                                                        }
                                                                    } else {
                                                                        inputStreamByteStream = inputStreamByteStream;
                                                                    }
                                                                    if (byteArrayOutputStream8 == null) {
                                                                        break;
                                                                    }
                                                                    try {
                                                                        if (this.cUv == null) {
                                                                            break;
                                                                        }
                                                                        this.cUv.s(byteArrayOutputStream8.toByteArray());
                                                                        int dataSize = this.cUv.getDataSize();
                                                                        if (!z && aVar != null) {
                                                                            if (TextUtils.isEmpty(aVar.arf())) {
                                                                                aVar.mt(null);
                                                                            }
                                                                            if (TextUtils.isEmpty(aVar.are())) {
                                                                                aVar.ms("");
                                                                            }
                                                                            aVar.setTimestamp(System.currentTimeMillis());
                                                                            if (aVar.aqW() == null || !aVar.aqW().contains("success")) {
                                                                                aVar.mk("failed");
                                                                            }
                                                                            if (!z2 && (netType3 = cdnConfigModelArh.getNetType()) != -1) {
                                                                                if (netType3 == 0) {
                                                                                    this.bth = cdnConfigModelArh.getCdnNotWifiConnectTimeout();
                                                                                    this.bti = cdnConfigModelArh.getCdnNotWifiAlertRate();
                                                                                    if (jCurrentTimeMillis2 > this.bth * 1000) {
                                                                                        aVar.mr("cdn_connected_too_slow");
                                                                                        aVar.mq("connected_time=" + com.ximalaya.ting.android.player.a.d.a(jCurrentTimeMillis2, false) + "s, connected_time_threshold=" + this.bth + com.umeng.commonsdk.proguard.e.ap);
                                                                                    } else if (this.bti > f) {
                                                                                        aVar.mr("cdn_download_too_slow");
                                                                                        aVar.mq("download_speed=" + com.ximalaya.ting.android.player.a.d.a(f, true) + "KB/s, download_speed_threshold=" + this.bti + "KB/s");
                                                                                    }
                                                                                } else if (netType3 == 1) {
                                                                                    this.bth = cdnConfigModelArh.getCdnWifiConnectTimeout();
                                                                                    this.bti = cdnConfigModelArh.getCdnWifiAlertRate();
                                                                                    this.bth = 0L;
                                                                                    if (jCurrentTimeMillis2 > this.bth * 1000) {
                                                                                        aVar.mr("cdn_connected_too_slow");
                                                                                        aVar.mq("connected_time=" + com.ximalaya.ting.android.player.a.d.a(jCurrentTimeMillis2, false) + "s, connected_time_threshold=" + this.bth + com.umeng.commonsdk.proguard.e.ap);
                                                                                    } else if (this.bti > f) {
                                                                                        aVar.mr("cdn_download_too_slow");
                                                                                        aVar.mq("download_speed=" + com.ximalaya.ting.android.player.a.d.a(f, true) + "KB/s, download_speed_threshold=" + this.bti + "KB/s");
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                        if (acVarA != null) {
                                                                            acVarA.close();
                                                                        }
                                                                        if (inputStreamByteStream != null) {
                                                                            try {
                                                                                inputStreamByteStream.close();
                                                                            } catch (IOException unused18) {
                                                                            }
                                                                        }
                                                                        if (byteArrayOutputStream8 != null) {
                                                                            try {
                                                                                byteArrayOutputStream8.close();
                                                                            } catch (IOException unused19) {
                                                                            }
                                                                        }
                                                                        m.f(XMediaplayerJNI.ckV, "DownloadThread hls readData end:" + (System.currentTimeMillis() - jCurrentTimeMillis));
                                                                        return dataSize;
                                                                    } catch (FileNotFoundException e50) {
                                                                        e = e50;
                                                                        byteArrayOutputStream7 = byteArrayOutputStream8;
                                                                        fileNotFoundException = e;
                                                                        if (!z) {
                                                                            if (aVar.arg() <= 0.0f) {
                                                                                jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                                                                                aVar.al(com.ximalaya.ting.android.player.a.d.a(jCurrentTimeMillis2, false));
                                                                            }
                                                                            aVar.mr("system_exception");
                                                                            aVar.mq(com.ximalaya.ting.android.player.a.d.r(fileNotFoundException));
                                                                            aVar.mp("0.0");
                                                                            aVar.mi(com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT);
                                                                            aVar.mj(com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT);
                                                                            aVar.mk("failed");
                                                                        }
                                                                        m.f(XMediaplayerJNI.ckV, "DownloadThread IOException:" + fileNotFoundException.toString());
                                                                        if (!z) {
                                                                            if (TextUtils.isEmpty(aVar.arf())) {
                                                                                aVar.mt(null);
                                                                            }
                                                                            if (TextUtils.isEmpty(aVar.are())) {
                                                                                aVar.ms("");
                                                                            }
                                                                            aVar.setTimestamp(System.currentTimeMillis());
                                                                            if (aVar.aqW() != null) {
                                                                                aVar.mk("failed");
                                                                            } else {
                                                                                aVar.mk("failed");
                                                                            }
                                                                        }
                                                                        if (acVarA != null) {
                                                                            acVarA.close();
                                                                        }
                                                                        if (inputStreamByteStream != null) {
                                                                            inputStreamByteStream.close();
                                                                        }
                                                                        if (byteArrayOutputStream7 != null) {
                                                                            byteArrayOutputStream7.close();
                                                                        }
                                                                        str2 = XMediaplayerJNI.ckV;
                                                                        sb = new StringBuilder();
                                                                        sb.append("DownloadThread hls readData end:");
                                                                        sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
                                                                        m.f(str2, sb.toString());
                                                                        if (aVar != null) {
                                                                            com.ximalaya.ting.android.player.a.d.a(aVar, cdnConfigModelArh);
                                                                        }
                                                                        i3 = i3;
                                                                        string = str;
                                                                        i2 = 1;
                                                                        z2 = true;
                                                                    } catch (IllegalArgumentException e51) {
                                                                        e = e51;
                                                                        byteArrayOutputStream6 = byteArrayOutputStream8;
                                                                        illegalArgumentException = e;
                                                                        if (!z) {
                                                                            if (aVar.arg() <= 0.0f) {
                                                                                jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                                                                                aVar.al(com.ximalaya.ting.android.player.a.d.a(jCurrentTimeMillis2, false));
                                                                            }
                                                                            aVar.mr("dns_fail");
                                                                            aVar.mq(com.ximalaya.ting.android.player.a.d.r(illegalArgumentException));
                                                                            aVar.mp("0.0");
                                                                            aVar.mi(com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT);
                                                                            aVar.mj(com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT);
                                                                            aVar.mk("failed");
                                                                        }
                                                                        if (!z) {
                                                                            if (TextUtils.isEmpty(aVar.arf())) {
                                                                                aVar.mt(null);
                                                                            }
                                                                            if (TextUtils.isEmpty(aVar.are())) {
                                                                                aVar.ms("");
                                                                            }
                                                                            aVar.setTimestamp(System.currentTimeMillis());
                                                                            if (aVar.aqW() != null) {
                                                                                aVar.mk("failed");
                                                                            } else {
                                                                                aVar.mk("failed");
                                                                            }
                                                                        }
                                                                        if (acVarA != null) {
                                                                            acVarA.close();
                                                                        }
                                                                        if (inputStreamByteStream != null) {
                                                                            inputStreamByteStream.close();
                                                                        }
                                                                        if (byteArrayOutputStream6 != null) {
                                                                            byteArrayOutputStream6.close();
                                                                        }
                                                                        str2 = XMediaplayerJNI.ckV;
                                                                        sb = new StringBuilder();
                                                                        sb.append("DownloadThread hls readData end:");
                                                                        sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
                                                                        m.f(str2, sb.toString());
                                                                        if (aVar != null) {
                                                                            com.ximalaya.ting.android.player.a.d.a(aVar, cdnConfigModelArh);
                                                                        }
                                                                        i3 = i3;
                                                                        string = str;
                                                                        i2 = 1;
                                                                        z2 = true;
                                                                    } catch (MalformedURLException e52) {
                                                                        e = e52;
                                                                        byteArrayOutputStream5 = byteArrayOutputStream8;
                                                                        malformedURLException = e;
                                                                        if (z) {
                                                                        }
                                                                        m.f(XMediaplayerJNI.ckV, "HlsDownloadThread MalformedURLException:" + malformedURLException.toString());
                                                                        if (!z) {
                                                                            if (TextUtils.isEmpty(aVar.arf())) {
                                                                                aVar.mt(null);
                                                                            }
                                                                            if (TextUtils.isEmpty(aVar.are())) {
                                                                                aVar.ms("");
                                                                            }
                                                                            aVar.setTimestamp(System.currentTimeMillis());
                                                                            if (aVar.aqW() != null) {
                                                                                aVar.mk("failed");
                                                                            } else {
                                                                                aVar.mk("failed");
                                                                            }
                                                                        }
                                                                        if (acVarA != null) {
                                                                            acVarA.close();
                                                                        }
                                                                        if (inputStreamByteStream != null) {
                                                                            inputStreamByteStream.close();
                                                                        }
                                                                        if (byteArrayOutputStream5 != null) {
                                                                            byteArrayOutputStream5.close();
                                                                        }
                                                                        m.f(XMediaplayerJNI.ckV, "DownloadThread hls readData end:" + (System.currentTimeMillis() - jCurrentTimeMillis));
                                                                        if (aVar != null) {
                                                                            com.ximalaya.ting.android.player.a.d.a(aVar, cdnConfigModelArh);
                                                                        }
                                                                        i3 = i3;
                                                                        string = str;
                                                                        i2 = 1;
                                                                        z2 = true;
                                                                    } catch (SocketTimeoutException e53) {
                                                                        e = e53;
                                                                        byteArrayOutputStream4 = byteArrayOutputStream8;
                                                                        socketTimeoutException = e;
                                                                        if (!z) {
                                                                            aVar.mp("0.0");
                                                                            if (aVar.arg() <= 0.0f) {
                                                                                jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                                                                                aVar.al(com.ximalaya.ting.android.player.a.d.a(jCurrentTimeMillis2, false));
                                                                            }
                                                                            if (TextUtils.isEmpty(socketTimeoutException.getMessage())) {
                                                                                aVar.mr("cdn_socket_timeout");
                                                                                aVar.mq(String.valueOf(socketTimeoutException) + com.ximalaya.ting.android.player.a.d.r(socketTimeoutException));
                                                                            } else {
                                                                                aVar.mr("cdn_connect_timeout");
                                                                                aVar.mq(com.ximalaya.ting.android.player.a.d.r(socketTimeoutException));
                                                                            }
                                                                            aVar.mi(com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT);
                                                                            aVar.mj(com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT);
                                                                            aVar.mk("failed");
                                                                            aVar.fB(true);
                                                                        }
                                                                        if (!z) {
                                                                            if (TextUtils.isEmpty(aVar.arf())) {
                                                                                aVar.mt(null);
                                                                            }
                                                                            if (TextUtils.isEmpty(aVar.are())) {
                                                                                aVar.ms("");
                                                                            }
                                                                            aVar.setTimestamp(System.currentTimeMillis());
                                                                            if (aVar.aqW() != null) {
                                                                                aVar.mk("failed");
                                                                            } else {
                                                                                aVar.mk("failed");
                                                                            }
                                                                        }
                                                                        if (acVarA != null) {
                                                                            acVarA.close();
                                                                        }
                                                                        if (inputStreamByteStream != null) {
                                                                            inputStreamByteStream.close();
                                                                        }
                                                                        if (byteArrayOutputStream4 != null) {
                                                                            byteArrayOutputStream4.close();
                                                                        }
                                                                        str2 = XMediaplayerJNI.ckV;
                                                                        sb = new StringBuilder();
                                                                        sb.append("DownloadThread hls readData end:");
                                                                        sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
                                                                        m.f(str2, sb.toString());
                                                                        if (aVar != null) {
                                                                            com.ximalaya.ting.android.player.a.d.a(aVar, cdnConfigModelArh);
                                                                        }
                                                                        i3 = i3;
                                                                        string = str;
                                                                        i2 = 1;
                                                                        z2 = true;
                                                                    } catch (UnknownHostException e54) {
                                                                        e = e54;
                                                                        byteArrayOutputStream3 = byteArrayOutputStream8;
                                                                        unknownHostException = e;
                                                                        if (!z) {
                                                                            if (aVar.arg() <= 0.0f) {
                                                                                jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                                                                                aVar.al(com.ximalaya.ting.android.player.a.d.a(jCurrentTimeMillis2, false));
                                                                            }
                                                                            aVar.mr("dns_fail");
                                                                            aVar.mq(com.ximalaya.ting.android.player.a.d.r(unknownHostException));
                                                                            aVar.mp("0.0");
                                                                            aVar.mi(com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT);
                                                                            aVar.mj(com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT);
                                                                            aVar.mk("failed");
                                                                        }
                                                                        if (!z) {
                                                                            if (TextUtils.isEmpty(aVar.arf())) {
                                                                                aVar.mt(null);
                                                                            }
                                                                            if (TextUtils.isEmpty(aVar.are())) {
                                                                                aVar.ms("");
                                                                            }
                                                                            aVar.setTimestamp(System.currentTimeMillis());
                                                                            if (aVar.aqW() != null) {
                                                                                aVar.mk("failed");
                                                                            } else {
                                                                                aVar.mk("failed");
                                                                            }
                                                                        }
                                                                        if (acVarA != null) {
                                                                            acVarA.close();
                                                                        }
                                                                        if (inputStreamByteStream != null) {
                                                                            inputStreamByteStream.close();
                                                                        }
                                                                        if (byteArrayOutputStream3 != null) {
                                                                            byteArrayOutputStream3.close();
                                                                        }
                                                                        str2 = XMediaplayerJNI.ckV;
                                                                        sb = new StringBuilder();
                                                                        sb.append("DownloadThread hls readData end:");
                                                                        sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
                                                                        m.f(str2, sb.toString());
                                                                        if (aVar != null) {
                                                                            com.ximalaya.ting.android.player.a.d.a(aVar, cdnConfigModelArh);
                                                                        }
                                                                        i3 = i3;
                                                                        string = str;
                                                                        i2 = 1;
                                                                        z2 = true;
                                                                    } catch (IOException e55) {
                                                                        e = e55;
                                                                        i4 = i4;
                                                                        byteArrayOutputStream2 = byteArrayOutputStream8;
                                                                        iOException = e;
                                                                        if (z) {
                                                                            jCurrentTimeMillis2 = jCurrentTimeMillis2;
                                                                        } else {
                                                                            jCurrentTimeMillis2 = jCurrentTimeMillis2;
                                                                        }
                                                                        m.f(XMediaplayerJNI.ckV, "HlsDownloadThread IOException:" + iOException.toString());
                                                                        if (!z) {
                                                                            if (TextUtils.isEmpty(aVar.arf())) {
                                                                                aVar.mt(null);
                                                                            }
                                                                            if (TextUtils.isEmpty(aVar.are())) {
                                                                                aVar.ms("");
                                                                            }
                                                                            aVar.setTimestamp(System.currentTimeMillis());
                                                                            if (aVar.aqW() != null) {
                                                                                aVar.mk("failed");
                                                                            } else {
                                                                                aVar.mk("failed");
                                                                            }
                                                                        }
                                                                        if (acVarA != null) {
                                                                            acVarA.close();
                                                                        }
                                                                        if (inputStreamByteStream != null) {
                                                                            inputStreamByteStream.close();
                                                                        }
                                                                        if (byteArrayOutputStream2 != null) {
                                                                            byteArrayOutputStream2.close();
                                                                        }
                                                                        m.f(XMediaplayerJNI.ckV, "DownloadThread hls readData end:" + (System.currentTimeMillis() - jCurrentTimeMillis));
                                                                        i4 = i4;
                                                                        if (aVar != null) {
                                                                            com.ximalaya.ting.android.player.a.d.a(aVar, cdnConfigModelArh);
                                                                        }
                                                                        i3 = i3;
                                                                        string = str;
                                                                        i2 = 1;
                                                                        z2 = true;
                                                                    } catch (Throwable th19) {
                                                                        th = th19;
                                                                        i4 = i4;
                                                                        byteArrayOutputStream = byteArrayOutputStream8;
                                                                        th2 = th;
                                                                        if (!(th2 instanceof i)) {
                                                                            long j11 = jCurrentTimeMillis2;
                                                                            throw th2;
                                                                        }
                                                                        if (z) {
                                                                            j = jCurrentTimeMillis2;
                                                                        } else {
                                                                            j = jCurrentTimeMillis2;
                                                                        }
                                                                        if (!z) {
                                                                            if (TextUtils.isEmpty(aVar.arf())) {
                                                                                aVar.mt(null);
                                                                            }
                                                                            if (TextUtils.isEmpty(aVar.are())) {
                                                                                aVar.ms("");
                                                                            }
                                                                            aVar.setTimestamp(System.currentTimeMillis());
                                                                            if (aVar.aqW() != null) {
                                                                                aVar.mk("failed");
                                                                            } else {
                                                                                aVar.mk("failed");
                                                                            }
                                                                        }
                                                                        if (acVarA != null) {
                                                                            acVarA.close();
                                                                        }
                                                                        if (inputStreamByteStream != null) {
                                                                            inputStreamByteStream.close();
                                                                        }
                                                                        if (byteArrayOutputStream != null) {
                                                                            byteArrayOutputStream.close();
                                                                        }
                                                                        m.f(XMediaplayerJNI.ckV, "DownloadThread hls readData end:" + (System.currentTimeMillis() - jCurrentTimeMillis));
                                                                        i4 = i4;
                                                                        jCurrentTimeMillis2 = j;
                                                                        if (aVar != null) {
                                                                            com.ximalaya.ting.android.player.a.d.a(aVar, cdnConfigModelArh);
                                                                        }
                                                                        i3 = i3;
                                                                        string = str;
                                                                        i2 = 1;
                                                                        z2 = true;
                                                                        if (!z) {
                                                                            if (TextUtils.isEmpty(aVar.arf())) {
                                                                                aVar.mt(null);
                                                                            }
                                                                            if (TextUtils.isEmpty(aVar.are())) {
                                                                                aVar.ms("");
                                                                            }
                                                                            aVar.setTimestamp(System.currentTimeMillis());
                                                                            if (aVar.aqW() != null) {
                                                                                aVar.mk("failed");
                                                                            } else {
                                                                                aVar.mk("failed");
                                                                            }
                                                                            if (!z2) {
                                                                                if (netType == 0) {
                                                                                    this.bth = cdnConfigModelArh.getCdnNotWifiConnectTimeout();
                                                                                    this.bti = cdnConfigModelArh.getCdnNotWifiAlertRate();
                                                                                    if (jCurrentTimeMillis2 > this.bth * 1000) {
                                                                                        aVar.mr("cdn_connected_too_slow");
                                                                                        aVar.mq("connected_time=" + com.ximalaya.ting.android.player.a.d.a(jCurrentTimeMillis2, false) + "s, connected_time_threshold=" + this.bth + com.umeng.commonsdk.proguard.e.ap);
                                                                                    } else if (this.bti > f) {
                                                                                        aVar.mr("cdn_download_too_slow");
                                                                                        aVar.mq("download_speed=" + com.ximalaya.ting.android.player.a.d.a(f, true) + "KB/s, download_speed_threshold=" + this.bti + "KB/s");
                                                                                    }
                                                                                } else if (netType == 1) {
                                                                                    this.bth = cdnConfigModelArh.getCdnWifiConnectTimeout();
                                                                                    this.bti = cdnConfigModelArh.getCdnWifiAlertRate();
                                                                                    this.bth = 0L;
                                                                                    if (jCurrentTimeMillis2 > this.bth * 1000) {
                                                                                        aVar.mr("cdn_connected_too_slow");
                                                                                        aVar.mq("connected_time=" + com.ximalaya.ting.android.player.a.d.a(jCurrentTimeMillis2, false) + "s, connected_time_threshold=" + this.bth + com.umeng.commonsdk.proguard.e.ap);
                                                                                    } else if (this.bti > f) {
                                                                                        aVar.mr("cdn_download_too_slow");
                                                                                        aVar.mq("download_speed=" + com.ximalaya.ting.android.player.a.d.a(f, true) + "KB/s, download_speed_threshold=" + this.bti + "KB/s");
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                        if (acVarA != null) {
                                                                            acVarA.close();
                                                                        }
                                                                        if (inputStreamByteStream != null) {
                                                                            inputStreamByteStream.close();
                                                                        }
                                                                        if (byteArrayOutputStream != null) {
                                                                            byteArrayOutputStream.close();
                                                                        }
                                                                        m.f(XMediaplayerJNI.ckV, "DownloadThread hls readData end:" + (System.currentTimeMillis() - jCurrentTimeMillis));
                                                                        throw th;
                                                                    }
                                                                } catch (Throwable th20) {
                                                                    th3 = th20;
                                                                    inputStreamByteStream = inputStreamByteStream;
                                                                }
                                                            } catch (IOException e56) {
                                                                e = e56;
                                                                inputStreamByteStream = inputStreamByteStream;
                                                            } catch (Throwable th21) {
                                                                th = th21;
                                                                inputStreamByteStream = inputStreamByteStream;
                                                            }
                                                        } catch (FileNotFoundException e57) {
                                                            e = e57;
                                                        } catch (IllegalArgumentException e58) {
                                                            e = e58;
                                                        } catch (MalformedURLException e59) {
                                                            e = e59;
                                                        } catch (SocketTimeoutException e60) {
                                                            e = e60;
                                                        } catch (UnknownHostException e61) {
                                                            e = e61;
                                                        }
                                                    } catch (FileNotFoundException e62) {
                                                        fileNotFoundException = e62;
                                                        acVarA = acVarA;
                                                        byteArrayOutputStream7 = null;
                                                        if (!z) {
                                                            if (aVar.arg() <= 0.0f) {
                                                                jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                                                                aVar.al(com.ximalaya.ting.android.player.a.d.a(jCurrentTimeMillis2, false));
                                                            }
                                                            aVar.mr("system_exception");
                                                            aVar.mq(com.ximalaya.ting.android.player.a.d.r(fileNotFoundException));
                                                            aVar.mp("0.0");
                                                            aVar.mi(com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT);
                                                            aVar.mj(com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT);
                                                            aVar.mk("failed");
                                                        }
                                                        m.f(XMediaplayerJNI.ckV, "DownloadThread IOException:" + fileNotFoundException.toString());
                                                        if (!z) {
                                                            if (TextUtils.isEmpty(aVar.arf())) {
                                                                aVar.mt(null);
                                                            }
                                                            if (TextUtils.isEmpty(aVar.are())) {
                                                                aVar.ms("");
                                                            }
                                                            aVar.setTimestamp(System.currentTimeMillis());
                                                            if (aVar.aqW() != null) {
                                                                aVar.mk("failed");
                                                            } else {
                                                                aVar.mk("failed");
                                                            }
                                                        }
                                                        if (acVarA != null) {
                                                            acVarA.close();
                                                        }
                                                        if (inputStreamByteStream != null) {
                                                            inputStreamByteStream.close();
                                                        }
                                                        if (byteArrayOutputStream7 != null) {
                                                            byteArrayOutputStream7.close();
                                                        }
                                                        str2 = XMediaplayerJNI.ckV;
                                                        sb = new StringBuilder();
                                                        sb.append("DownloadThread hls readData end:");
                                                        sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
                                                        m.f(str2, sb.toString());
                                                        if (aVar != null) {
                                                            com.ximalaya.ting.android.player.a.d.a(aVar, cdnConfigModelArh);
                                                        }
                                                        i3 = i3;
                                                        string = str;
                                                        i2 = 1;
                                                        z2 = true;
                                                    } catch (MalformedURLException e63) {
                                                        malformedURLException = e63;
                                                        acVarA = acVarA;
                                                        byteArrayOutputStream5 = null;
                                                        if (z) {
                                                        }
                                                        m.f(XMediaplayerJNI.ckV, "HlsDownloadThread MalformedURLException:" + malformedURLException.toString());
                                                        if (!z) {
                                                            if (TextUtils.isEmpty(aVar.arf())) {
                                                                aVar.mt(null);
                                                            }
                                                            if (TextUtils.isEmpty(aVar.are())) {
                                                                aVar.ms("");
                                                            }
                                                            aVar.setTimestamp(System.currentTimeMillis());
                                                            if (aVar.aqW() != null) {
                                                                aVar.mk("failed");
                                                            } else {
                                                                aVar.mk("failed");
                                                            }
                                                        }
                                                        if (acVarA != null) {
                                                            acVarA.close();
                                                        }
                                                        if (inputStreamByteStream != null) {
                                                            inputStreamByteStream.close();
                                                        }
                                                        if (byteArrayOutputStream5 != null) {
                                                            byteArrayOutputStream5.close();
                                                        }
                                                        m.f(XMediaplayerJNI.ckV, "DownloadThread hls readData end:" + (System.currentTimeMillis() - jCurrentTimeMillis));
                                                        if (aVar != null) {
                                                            com.ximalaya.ting.android.player.a.d.a(aVar, cdnConfigModelArh);
                                                        }
                                                        i3 = i3;
                                                        string = str;
                                                        i2 = 1;
                                                        z2 = true;
                                                    } catch (SocketTimeoutException e64) {
                                                        socketTimeoutException = e64;
                                                        acVarA = acVarA;
                                                        byteArrayOutputStream4 = null;
                                                        if (!z) {
                                                            aVar.mp("0.0");
                                                            if (aVar.arg() <= 0.0f) {
                                                                jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                                                                aVar.al(com.ximalaya.ting.android.player.a.d.a(jCurrentTimeMillis2, false));
                                                            }
                                                            if (TextUtils.isEmpty(socketTimeoutException.getMessage())) {
                                                                aVar.mr("cdn_socket_timeout");
                                                                aVar.mq(String.valueOf(socketTimeoutException) + com.ximalaya.ting.android.player.a.d.r(socketTimeoutException));
                                                            } else {
                                                                aVar.mr("cdn_connect_timeout");
                                                                aVar.mq(com.ximalaya.ting.android.player.a.d.r(socketTimeoutException));
                                                            }
                                                            aVar.mi(com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT);
                                                            aVar.mj(com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT);
                                                            aVar.mk("failed");
                                                            aVar.fB(true);
                                                        }
                                                        if (!z) {
                                                            if (TextUtils.isEmpty(aVar.arf())) {
                                                                aVar.mt(null);
                                                            }
                                                            if (TextUtils.isEmpty(aVar.are())) {
                                                                aVar.ms("");
                                                            }
                                                            aVar.setTimestamp(System.currentTimeMillis());
                                                            if (aVar.aqW() != null) {
                                                                aVar.mk("failed");
                                                            } else {
                                                                aVar.mk("failed");
                                                            }
                                                        }
                                                        if (acVarA != null) {
                                                            acVarA.close();
                                                        }
                                                        if (inputStreamByteStream != null) {
                                                            inputStreamByteStream.close();
                                                        }
                                                        if (byteArrayOutputStream4 != null) {
                                                            byteArrayOutputStream4.close();
                                                        }
                                                        str2 = XMediaplayerJNI.ckV;
                                                        sb = new StringBuilder();
                                                        sb.append("DownloadThread hls readData end:");
                                                        sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
                                                        m.f(str2, sb.toString());
                                                        if (aVar != null) {
                                                            com.ximalaya.ting.android.player.a.d.a(aVar, cdnConfigModelArh);
                                                        }
                                                        i3 = i3;
                                                        string = str;
                                                        i2 = 1;
                                                        z2 = true;
                                                    } catch (UnknownHostException e65) {
                                                        unknownHostException = e65;
                                                        acVarA = acVarA;
                                                        byteArrayOutputStream3 = null;
                                                        if (!z) {
                                                            if (aVar.arg() <= 0.0f) {
                                                                jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                                                                aVar.al(com.ximalaya.ting.android.player.a.d.a(jCurrentTimeMillis2, false));
                                                            }
                                                            aVar.mr("dns_fail");
                                                            aVar.mq(com.ximalaya.ting.android.player.a.d.r(unknownHostException));
                                                            aVar.mp("0.0");
                                                            aVar.mi(com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT);
                                                            aVar.mj(com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT);
                                                            aVar.mk("failed");
                                                        }
                                                        if (!z) {
                                                            if (TextUtils.isEmpty(aVar.arf())) {
                                                                aVar.mt(null);
                                                            }
                                                            if (TextUtils.isEmpty(aVar.are())) {
                                                                aVar.ms("");
                                                            }
                                                            aVar.setTimestamp(System.currentTimeMillis());
                                                            if (aVar.aqW() != null) {
                                                                aVar.mk("failed");
                                                            } else {
                                                                aVar.mk("failed");
                                                            }
                                                        }
                                                        if (acVarA != null) {
                                                            acVarA.close();
                                                        }
                                                        if (inputStreamByteStream != null) {
                                                            inputStreamByteStream.close();
                                                        }
                                                        if (byteArrayOutputStream3 != null) {
                                                            byteArrayOutputStream3.close();
                                                        }
                                                        str2 = XMediaplayerJNI.ckV;
                                                        sb = new StringBuilder();
                                                        sb.append("DownloadThread hls readData end:");
                                                        sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
                                                        m.f(str2, sb.toString());
                                                        if (aVar != null) {
                                                            com.ximalaya.ting.android.player.a.d.a(aVar, cdnConfigModelArh);
                                                        }
                                                        i3 = i3;
                                                        string = str;
                                                        i2 = 1;
                                                        z2 = true;
                                                    } catch (IOException e66) {
                                                        iOException = e66;
                                                        byteArrayOutputStream2 = null;
                                                        if (z) {
                                                            jCurrentTimeMillis2 = jCurrentTimeMillis2;
                                                        } else {
                                                            jCurrentTimeMillis2 = jCurrentTimeMillis2;
                                                        }
                                                        m.f(XMediaplayerJNI.ckV, "HlsDownloadThread IOException:" + iOException.toString());
                                                        if (!z) {
                                                            if (TextUtils.isEmpty(aVar.arf())) {
                                                                aVar.mt(null);
                                                            }
                                                            if (TextUtils.isEmpty(aVar.are())) {
                                                                aVar.ms("");
                                                            }
                                                            aVar.setTimestamp(System.currentTimeMillis());
                                                            if (aVar.aqW() != null) {
                                                                aVar.mk("failed");
                                                            } else {
                                                                aVar.mk("failed");
                                                            }
                                                        }
                                                        if (acVarA != null) {
                                                            acVarA.close();
                                                        }
                                                        if (inputStreamByteStream != null) {
                                                            inputStreamByteStream.close();
                                                        }
                                                        if (byteArrayOutputStream2 != null) {
                                                            byteArrayOutputStream2.close();
                                                        }
                                                        m.f(XMediaplayerJNI.ckV, "DownloadThread hls readData end:" + (System.currentTimeMillis() - jCurrentTimeMillis));
                                                        i4 = i4;
                                                        if (aVar != null) {
                                                            com.ximalaya.ting.android.player.a.d.a(aVar, cdnConfigModelArh);
                                                        }
                                                        i3 = i3;
                                                        string = str;
                                                        i2 = 1;
                                                        z2 = true;
                                                    } catch (IllegalArgumentException e67) {
                                                        illegalArgumentException = e67;
                                                        acVarA = acVarA;
                                                        byteArrayOutputStream6 = null;
                                                        if (!z) {
                                                            if (aVar.arg() <= 0.0f) {
                                                                jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                                                                aVar.al(com.ximalaya.ting.android.player.a.d.a(jCurrentTimeMillis2, false));
                                                            }
                                                            aVar.mr("dns_fail");
                                                            aVar.mq(com.ximalaya.ting.android.player.a.d.r(illegalArgumentException));
                                                            aVar.mp("0.0");
                                                            aVar.mi(com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT);
                                                            aVar.mj(com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT);
                                                            aVar.mk("failed");
                                                        }
                                                        if (!z) {
                                                            if (TextUtils.isEmpty(aVar.arf())) {
                                                                aVar.mt(null);
                                                            }
                                                            if (TextUtils.isEmpty(aVar.are())) {
                                                                aVar.ms("");
                                                            }
                                                            aVar.setTimestamp(System.currentTimeMillis());
                                                            if (aVar.aqW() != null) {
                                                                aVar.mk("failed");
                                                            } else {
                                                                aVar.mk("failed");
                                                            }
                                                        }
                                                        if (acVarA != null) {
                                                            acVarA.close();
                                                        }
                                                        if (inputStreamByteStream != null) {
                                                            inputStreamByteStream.close();
                                                        }
                                                        if (byteArrayOutputStream6 != null) {
                                                            byteArrayOutputStream6.close();
                                                        }
                                                        str2 = XMediaplayerJNI.ckV;
                                                        sb = new StringBuilder();
                                                        sb.append("DownloadThread hls readData end:");
                                                        sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
                                                        m.f(str2, sb.toString());
                                                        if (aVar != null) {
                                                            com.ximalaya.ting.android.player.a.d.a(aVar, cdnConfigModelArh);
                                                        }
                                                        i3 = i3;
                                                        string = str;
                                                        i2 = 1;
                                                        z2 = true;
                                                    } catch (Throwable th22) {
                                                        th = th22;
                                                        acVarA = acVarA;
                                                        byteArrayOutputStream = null;
                                                        if (!z) {
                                                            if (TextUtils.isEmpty(aVar.arf())) {
                                                                aVar.mt(null);
                                                            }
                                                            if (TextUtils.isEmpty(aVar.are())) {
                                                                aVar.ms("");
                                                            }
                                                            aVar.setTimestamp(System.currentTimeMillis());
                                                            if (aVar.aqW() != null) {
                                                                aVar.mk("failed");
                                                            } else {
                                                                aVar.mk("failed");
                                                            }
                                                            if (!z2) {
                                                                if (netType == 0) {
                                                                    this.bth = cdnConfigModelArh.getCdnNotWifiConnectTimeout();
                                                                    this.bti = cdnConfigModelArh.getCdnNotWifiAlertRate();
                                                                    if (jCurrentTimeMillis2 > this.bth * 1000) {
                                                                        aVar.mr("cdn_connected_too_slow");
                                                                        aVar.mq("connected_time=" + com.ximalaya.ting.android.player.a.d.a(jCurrentTimeMillis2, false) + "s, connected_time_threshold=" + this.bth + com.umeng.commonsdk.proguard.e.ap);
                                                                    } else if (this.bti > f) {
                                                                        aVar.mr("cdn_download_too_slow");
                                                                        aVar.mq("download_speed=" + com.ximalaya.ting.android.player.a.d.a(f, true) + "KB/s, download_speed_threshold=" + this.bti + "KB/s");
                                                                    }
                                                                } else if (netType == 1) {
                                                                    this.bth = cdnConfigModelArh.getCdnWifiConnectTimeout();
                                                                    this.bti = cdnConfigModelArh.getCdnWifiAlertRate();
                                                                    this.bth = 0L;
                                                                    if (jCurrentTimeMillis2 > this.bth * 1000) {
                                                                        aVar.mr("cdn_connected_too_slow");
                                                                        aVar.mq("connected_time=" + com.ximalaya.ting.android.player.a.d.a(jCurrentTimeMillis2, false) + "s, connected_time_threshold=" + this.bth + com.umeng.commonsdk.proguard.e.ap);
                                                                    } else if (this.bti > f) {
                                                                        aVar.mr("cdn_download_too_slow");
                                                                        aVar.mq("download_speed=" + com.ximalaya.ting.android.player.a.d.a(f, true) + "KB/s, download_speed_threshold=" + this.bti + "KB/s");
                                                                    }
                                                                }
                                                            }
                                                        }
                                                        if (acVarA != null) {
                                                            acVarA.close();
                                                        }
                                                        if (inputStreamByteStream != null) {
                                                            inputStreamByteStream.close();
                                                        }
                                                        if (byteArrayOutputStream != null) {
                                                            byteArrayOutputStream.close();
                                                        }
                                                        m.f(XMediaplayerJNI.ckV, "DownloadThread hls readData end:" + (System.currentTimeMillis() - jCurrentTimeMillis));
                                                        throw th;
                                                    }
                                                }
                                            }
                                            sb2.append("DownloadThread hls readData end:");
                                            sb2.append(System.currentTimeMillis() - jCurrentTimeMillis);
                                            m.f(str4, sb2.toString());
                                            string = str;
                                        } else {
                                            if (iADD != 404) {
                                                m.f(XMediaplayerJNI.ckV, "HlsDownloadThread fail responseCode:" + iADD);
                                                throw new IOException("HlsDownloadThread fail responseCode:" + iADD);
                                            }
                                            try {
                                                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(acVarA.aDE().byteStream(), "utf-8"));
                                                StringBuilder sb5 = new StringBuilder();
                                                while (true) {
                                                    String line = bufferedReader.readLine();
                                                    if (line == null) {
                                                        break;
                                                    }
                                                    sb5.append(line);
                                                }
                                                if (sb5.length() <= 0) {
                                                    bufferedReader.close();
                                                    throw new IOException("HlsDownloadThread fail responseCode:" + iADD);
                                                }
                                                JSONObject jSONObject = new JSONObject(sb5.toString());
                                                int iOptInt = jSONObject.optInt("ret");
                                                String strOptString = jSONObject.optString("msg");
                                                i iVar = new i();
                                                iVar.setMsg(strOptString);
                                                iVar.setRet(iOptInt);
                                                throw iVar;
                                            } catch (Exception e68) {
                                                e68.printStackTrace();
                                            }
                                        }
                                    } catch (FileNotFoundException e69) {
                                        e = e69;
                                        str = str3;
                                    } catch (IllegalArgumentException e70) {
                                        e = e70;
                                        str = str3;
                                    } catch (MalformedURLException e71) {
                                        e = e71;
                                        str = str3;
                                    } catch (SocketTimeoutException e72) {
                                        e = e72;
                                        str = str3;
                                    } catch (UnknownHostException e73) {
                                        e = e73;
                                        str = str3;
                                    } catch (IOException e74) {
                                        e = e74;
                                        str = str3;
                                    } catch (Throwable th23) {
                                        th = th23;
                                        str = str3;
                                    }
                                }
                                i2 = 1;
                            } catch (Throwable th24) {
                                th = th24;
                                jCurrentTimeMillis = jCurrentTimeMillis;
                            }
                        } catch (FileNotFoundException e75) {
                            e = e75;
                            jCurrentTimeMillis = jCurrentTimeMillis;
                            str = str7;
                        } catch (IllegalArgumentException e76) {
                            e = e76;
                            jCurrentTimeMillis = jCurrentTimeMillis;
                            str = str7;
                        } catch (MalformedURLException e77) {
                            e = e77;
                            jCurrentTimeMillis = jCurrentTimeMillis;
                            str = str7;
                        } catch (SocketTimeoutException e78) {
                            e = e78;
                            jCurrentTimeMillis = jCurrentTimeMillis;
                            str = str7;
                        } catch (UnknownHostException e79) {
                            e = e79;
                            jCurrentTimeMillis = jCurrentTimeMillis;
                            str = str7;
                        } catch (IOException e80) {
                            e = e80;
                            jCurrentTimeMillis = jCurrentTimeMillis;
                            str = str7;
                        } catch (Throwable th25) {
                            th = th25;
                            jCurrentTimeMillis = jCurrentTimeMillis;
                            str = str7;
                        }
                    } catch (FileNotFoundException e81) {
                        e = e81;
                        str = str7;
                        fileNotFoundException = e;
                        byteArrayOutputStream7 = null;
                        acVarA = null;
                        inputStreamByteStream = null;
                        if (!z) {
                            if (aVar.arg() <= 0.0f) {
                                jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                                aVar.al(com.ximalaya.ting.android.player.a.d.a(jCurrentTimeMillis2, false));
                            }
                            aVar.mr("system_exception");
                            aVar.mq(com.ximalaya.ting.android.player.a.d.r(fileNotFoundException));
                            aVar.mp("0.0");
                            aVar.mi(com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT);
                            aVar.mj(com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT);
                            aVar.mk("failed");
                        }
                        m.f(XMediaplayerJNI.ckV, "DownloadThread IOException:" + fileNotFoundException.toString());
                        if (!z) {
                            if (TextUtils.isEmpty(aVar.arf())) {
                                aVar.mt(null);
                            }
                            if (TextUtils.isEmpty(aVar.are())) {
                                aVar.ms("");
                            }
                            aVar.setTimestamp(System.currentTimeMillis());
                            if (aVar.aqW() != null) {
                                aVar.mk("failed");
                            } else {
                                aVar.mk("failed");
                            }
                        }
                        if (acVarA != null) {
                            acVarA.close();
                        }
                        if (inputStreamByteStream != null) {
                            inputStreamByteStream.close();
                        }
                        if (byteArrayOutputStream7 != null) {
                            byteArrayOutputStream7.close();
                        }
                        str2 = XMediaplayerJNI.ckV;
                        sb = new StringBuilder();
                        sb.append("DownloadThread hls readData end:");
                        sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
                        m.f(str2, sb.toString());
                        if (aVar != null) {
                            com.ximalaya.ting.android.player.a.d.a(aVar, cdnConfigModelArh);
                        }
                        i3 = i3;
                        string = str;
                        i2 = 1;
                        z2 = true;
                    } catch (IllegalArgumentException e82) {
                        e = e82;
                        str = str7;
                        illegalArgumentException = e;
                        byteArrayOutputStream6 = null;
                        acVarA = null;
                        inputStreamByteStream = null;
                        if (!z) {
                            if (aVar.arg() <= 0.0f) {
                                jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                                aVar.al(com.ximalaya.ting.android.player.a.d.a(jCurrentTimeMillis2, false));
                            }
                            aVar.mr("dns_fail");
                            aVar.mq(com.ximalaya.ting.android.player.a.d.r(illegalArgumentException));
                            aVar.mp("0.0");
                            aVar.mi(com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT);
                            aVar.mj(com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT);
                            aVar.mk("failed");
                        }
                        if (!z) {
                            if (TextUtils.isEmpty(aVar.arf())) {
                                aVar.mt(null);
                            }
                            if (TextUtils.isEmpty(aVar.are())) {
                                aVar.ms("");
                            }
                            aVar.setTimestamp(System.currentTimeMillis());
                            if (aVar.aqW() != null) {
                                aVar.mk("failed");
                            } else {
                                aVar.mk("failed");
                            }
                        }
                        if (acVarA != null) {
                            acVarA.close();
                        }
                        if (inputStreamByteStream != null) {
                            inputStreamByteStream.close();
                        }
                        if (byteArrayOutputStream6 != null) {
                            byteArrayOutputStream6.close();
                        }
                        str2 = XMediaplayerJNI.ckV;
                        sb = new StringBuilder();
                        sb.append("DownloadThread hls readData end:");
                        sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
                        m.f(str2, sb.toString());
                        if (aVar != null) {
                            com.ximalaya.ting.android.player.a.d.a(aVar, cdnConfigModelArh);
                        }
                        i3 = i3;
                        string = str;
                        i2 = 1;
                        z2 = true;
                    } catch (MalformedURLException e83) {
                        e = e83;
                        str = str7;
                        malformedURLException = e;
                        byteArrayOutputStream5 = null;
                        acVarA = null;
                        inputStreamByteStream = null;
                        if (z) {
                        }
                        m.f(XMediaplayerJNI.ckV, "HlsDownloadThread MalformedURLException:" + malformedURLException.toString());
                        if (!z) {
                            if (TextUtils.isEmpty(aVar.arf())) {
                                aVar.mt(null);
                            }
                            if (TextUtils.isEmpty(aVar.are())) {
                                aVar.ms("");
                            }
                            aVar.setTimestamp(System.currentTimeMillis());
                            if (aVar.aqW() != null) {
                                aVar.mk("failed");
                            } else {
                                aVar.mk("failed");
                            }
                        }
                        if (acVarA != null) {
                            acVarA.close();
                        }
                        if (inputStreamByteStream != null) {
                            inputStreamByteStream.close();
                        }
                        if (byteArrayOutputStream5 != null) {
                            byteArrayOutputStream5.close();
                        }
                        m.f(XMediaplayerJNI.ckV, "DownloadThread hls readData end:" + (System.currentTimeMillis() - jCurrentTimeMillis));
                        if (aVar != null) {
                            com.ximalaya.ting.android.player.a.d.a(aVar, cdnConfigModelArh);
                        }
                        i3 = i3;
                        string = str;
                        i2 = 1;
                        z2 = true;
                    } catch (SocketTimeoutException e84) {
                        e = e84;
                        str = str7;
                        socketTimeoutException = e;
                        byteArrayOutputStream4 = null;
                        acVarA = null;
                        inputStreamByteStream = null;
                        if (!z) {
                            aVar.mp("0.0");
                            if (aVar.arg() <= 0.0f) {
                                jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                                aVar.al(com.ximalaya.ting.android.player.a.d.a(jCurrentTimeMillis2, false));
                            }
                            if (TextUtils.isEmpty(socketTimeoutException.getMessage())) {
                                aVar.mr("cdn_socket_timeout");
                                aVar.mq(String.valueOf(socketTimeoutException) + com.ximalaya.ting.android.player.a.d.r(socketTimeoutException));
                            } else {
                                aVar.mr("cdn_connect_timeout");
                                aVar.mq(com.ximalaya.ting.android.player.a.d.r(socketTimeoutException));
                            }
                            aVar.mi(com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT);
                            aVar.mj(com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT);
                            aVar.mk("failed");
                            aVar.fB(true);
                        }
                        if (!z) {
                            if (TextUtils.isEmpty(aVar.arf())) {
                                aVar.mt(null);
                            }
                            if (TextUtils.isEmpty(aVar.are())) {
                                aVar.ms("");
                            }
                            aVar.setTimestamp(System.currentTimeMillis());
                            if (aVar.aqW() != null) {
                                aVar.mk("failed");
                            } else {
                                aVar.mk("failed");
                            }
                        }
                        if (acVarA != null) {
                            acVarA.close();
                        }
                        if (inputStreamByteStream != null) {
                            inputStreamByteStream.close();
                        }
                        if (byteArrayOutputStream4 != null) {
                            byteArrayOutputStream4.close();
                        }
                        str2 = XMediaplayerJNI.ckV;
                        sb = new StringBuilder();
                        sb.append("DownloadThread hls readData end:");
                        sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
                        m.f(str2, sb.toString());
                        if (aVar != null) {
                            com.ximalaya.ting.android.player.a.d.a(aVar, cdnConfigModelArh);
                        }
                        i3 = i3;
                        string = str;
                        i2 = 1;
                        z2 = true;
                    } catch (UnknownHostException e85) {
                        e = e85;
                        str = str7;
                        unknownHostException = e;
                        byteArrayOutputStream3 = null;
                        acVarA = null;
                        inputStreamByteStream = null;
                        if (!z) {
                            if (aVar.arg() <= 0.0f) {
                                jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                                aVar.al(com.ximalaya.ting.android.player.a.d.a(jCurrentTimeMillis2, false));
                            }
                            aVar.mr("dns_fail");
                            aVar.mq(com.ximalaya.ting.android.player.a.d.r(unknownHostException));
                            aVar.mp("0.0");
                            aVar.mi(com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT);
                            aVar.mj(com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT);
                            aVar.mk("failed");
                        }
                        if (!z) {
                            if (TextUtils.isEmpty(aVar.arf())) {
                                aVar.mt(null);
                            }
                            if (TextUtils.isEmpty(aVar.are())) {
                                aVar.ms("");
                            }
                            aVar.setTimestamp(System.currentTimeMillis());
                            if (aVar.aqW() != null) {
                                aVar.mk("failed");
                            } else {
                                aVar.mk("failed");
                            }
                        }
                        if (acVarA != null) {
                            acVarA.close();
                        }
                        if (inputStreamByteStream != null) {
                            inputStreamByteStream.close();
                        }
                        if (byteArrayOutputStream3 != null) {
                            byteArrayOutputStream3.close();
                        }
                        str2 = XMediaplayerJNI.ckV;
                        sb = new StringBuilder();
                        sb.append("DownloadThread hls readData end:");
                        sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
                        m.f(str2, sb.toString());
                        if (aVar != null) {
                            com.ximalaya.ting.android.player.a.d.a(aVar, cdnConfigModelArh);
                        }
                        i3 = i3;
                        string = str;
                        i2 = 1;
                        z2 = true;
                    } catch (IOException e86) {
                        e = e86;
                        str = str7;
                        iOException = e;
                        i4 = i4;
                        byteArrayOutputStream2 = null;
                        acVarA = null;
                        inputStreamByteStream = null;
                        if (z) {
                            jCurrentTimeMillis2 = jCurrentTimeMillis2;
                        } else {
                            jCurrentTimeMillis2 = jCurrentTimeMillis2;
                        }
                        m.f(XMediaplayerJNI.ckV, "HlsDownloadThread IOException:" + iOException.toString());
                        if (!z) {
                            if (TextUtils.isEmpty(aVar.arf())) {
                                aVar.mt(null);
                            }
                            if (TextUtils.isEmpty(aVar.are())) {
                                aVar.ms("");
                            }
                            aVar.setTimestamp(System.currentTimeMillis());
                            if (aVar.aqW() != null) {
                                aVar.mk("failed");
                            } else {
                                aVar.mk("failed");
                            }
                        }
                        if (acVarA != null) {
                            acVarA.close();
                        }
                        if (inputStreamByteStream != null) {
                            inputStreamByteStream.close();
                        }
                        if (byteArrayOutputStream2 != null) {
                            byteArrayOutputStream2.close();
                        }
                        m.f(XMediaplayerJNI.ckV, "DownloadThread hls readData end:" + (System.currentTimeMillis() - jCurrentTimeMillis));
                        i4 = i4;
                        if (aVar != null) {
                            com.ximalaya.ting.android.player.a.d.a(aVar, cdnConfigModelArh);
                        }
                        i3 = i3;
                        string = str;
                        i2 = 1;
                        z2 = true;
                    } catch (Throwable th26) {
                        th = th26;
                        str = str7;
                        th2 = th;
                        i4 = i4;
                        byteArrayOutputStream = null;
                        acVarA = null;
                        inputStreamByteStream = null;
                        if (!(th2 instanceof i)) {
                            long j12 = jCurrentTimeMillis2;
                            throw th2;
                        }
                        if (z) {
                            j = jCurrentTimeMillis2;
                        } else {
                            j = jCurrentTimeMillis2;
                        }
                        if (!z) {
                            if (TextUtils.isEmpty(aVar.arf())) {
                                aVar.mt(null);
                            }
                            if (TextUtils.isEmpty(aVar.are())) {
                                aVar.ms("");
                            }
                            aVar.setTimestamp(System.currentTimeMillis());
                            if (aVar.aqW() != null) {
                                aVar.mk("failed");
                            } else {
                                aVar.mk("failed");
                            }
                        }
                        if (acVarA != null) {
                            acVarA.close();
                        }
                        if (inputStreamByteStream != null) {
                            inputStreamByteStream.close();
                        }
                        if (byteArrayOutputStream != null) {
                            byteArrayOutputStream.close();
                        }
                        m.f(XMediaplayerJNI.ckV, "DownloadThread hls readData end:" + (System.currentTimeMillis() - jCurrentTimeMillis));
                        i4 = i4;
                        jCurrentTimeMillis2 = j;
                        if (aVar != null) {
                            com.ximalaya.ting.android.player.a.d.a(aVar, cdnConfigModelArh);
                        }
                        i3 = i3;
                        string = str;
                        i2 = 1;
                        z2 = true;
                        if (!z) {
                            if (TextUtils.isEmpty(aVar.arf())) {
                                aVar.mt(null);
                            }
                            if (TextUtils.isEmpty(aVar.are())) {
                                aVar.ms("");
                            }
                            aVar.setTimestamp(System.currentTimeMillis());
                            if (aVar.aqW() != null) {
                                aVar.mk("failed");
                            } else {
                                aVar.mk("failed");
                            }
                            if (!z2) {
                                if (netType == 0) {
                                    this.bth = cdnConfigModelArh.getCdnNotWifiConnectTimeout();
                                    this.bti = cdnConfigModelArh.getCdnNotWifiAlertRate();
                                    if (jCurrentTimeMillis2 > this.bth * 1000) {
                                        aVar.mr("cdn_connected_too_slow");
                                        aVar.mq("connected_time=" + com.ximalaya.ting.android.player.a.d.a(jCurrentTimeMillis2, false) + "s, connected_time_threshold=" + this.bth + com.umeng.commonsdk.proguard.e.ap);
                                    } else if (this.bti > f) {
                                        aVar.mr("cdn_download_too_slow");
                                        aVar.mq("download_speed=" + com.ximalaya.ting.android.player.a.d.a(f, true) + "KB/s, download_speed_threshold=" + this.bti + "KB/s");
                                    }
                                } else if (netType == 1) {
                                    this.bth = cdnConfigModelArh.getCdnWifiConnectTimeout();
                                    this.bti = cdnConfigModelArh.getCdnWifiAlertRate();
                                    this.bth = 0L;
                                    if (jCurrentTimeMillis2 > this.bth * 1000) {
                                        aVar.mr("cdn_connected_too_slow");
                                        aVar.mq("connected_time=" + com.ximalaya.ting.android.player.a.d.a(jCurrentTimeMillis2, false) + "s, connected_time_threshold=" + this.bth + com.umeng.commonsdk.proguard.e.ap);
                                    } else if (this.bti > f) {
                                        aVar.mr("cdn_download_too_slow");
                                        aVar.mq("download_speed=" + com.ximalaya.ting.android.player.a.d.a(f, true) + "KB/s, download_speed_threshold=" + this.bti + "KB/s");
                                    }
                                }
                            }
                        }
                        if (acVarA != null) {
                            acVarA.close();
                        }
                        if (inputStreamByteStream != null) {
                            inputStreamByteStream.close();
                        }
                        if (byteArrayOutputStream != null) {
                            byteArrayOutputStream.close();
                        }
                        m.f(XMediaplayerJNI.ckV, "DownloadThread hls readData end:" + (System.currentTimeMillis() - jCurrentTimeMillis));
                        throw th;
                    }
                } catch (Throwable th27) {
                    jCurrentTimeMillis = jCurrentTimeMillis;
                    th = th27;
                    byteArrayOutputStream = null;
                    acVarA = null;
                }
            } catch (FileNotFoundException e87) {
                e = e87;
                str = string;
            } catch (IllegalArgumentException e88) {
                e = e88;
                str = string;
            } catch (MalformedURLException e89) {
                e = e89;
                str = string;
            } catch (SocketTimeoutException e90) {
                e = e90;
                str = string;
            } catch (UnknownHostException e91) {
                e = e91;
                str = string;
            } catch (IOException e92) {
                e = e92;
                str = string;
            } catch (Throwable th28) {
                th = th28;
                str = string;
            }
        }
        if (!z && aVar != null) {
            if (TextUtils.isEmpty(aVar.arf())) {
                aVar.mt(null);
            }
            if (TextUtils.isEmpty(aVar.are())) {
                aVar.ms("");
            }
            aVar.setTimestamp(System.currentTimeMillis());
            if (aVar.aqW() == null || !aVar.aqW().contains("success")) {
                aVar.mk("failed");
            }
            if (!z2 && (netType2 = cdnConfigModelArh.getNetType()) != -1) {
                if (netType2 == 0) {
                    this.bth = cdnConfigModelArh.getCdnNotWifiConnectTimeout();
                    this.bti = cdnConfigModelArh.getCdnNotWifiAlertRate();
                    if (jCurrentTimeMillis2 > this.bth * 1000) {
                        aVar.mr("cdn_connected_too_slow");
                        aVar.mq("connected_time=" + com.ximalaya.ting.android.player.a.d.a(jCurrentTimeMillis2, false) + "s, connected_time_threshold=" + this.bth + com.umeng.commonsdk.proguard.e.ap);
                    } else if (this.bti > f) {
                        aVar.mr("cdn_download_too_slow");
                        aVar.mq("download_speed=" + com.ximalaya.ting.android.player.a.d.a(f, true) + "KB/s, download_speed_threshold=" + this.bti + "KB/s");
                    }
                } else if (netType2 == 1) {
                    this.bth = cdnConfigModelArh.getCdnWifiConnectTimeout();
                    this.bti = cdnConfigModelArh.getCdnWifiAlertRate();
                    this.bth = 0L;
                    if (jCurrentTimeMillis2 > this.bth * 1000) {
                        aVar.mr("cdn_connected_too_slow");
                        aVar.mq("connected_time=" + com.ximalaya.ting.android.player.a.d.a(jCurrentTimeMillis2, false) + "s, connected_time_threshold=" + this.bth + com.umeng.commonsdk.proguard.e.ap);
                    } else if (this.bti > f) {
                        aVar.mr("cdn_download_too_slow");
                        aVar.mq("download_speed=" + com.ximalaya.ting.android.player.a.d.a(f, true) + "KB/s, download_speed_threshold=" + this.bti + "KB/s");
                    }
                }
            }
        }
        if (acVarA != null) {
            acVarA.close();
        }
        if (inputStreamByteStream != null) {
            try {
                inputStreamByteStream.close();
            } catch (IOException unused20) {
            }
        }
        if (byteArrayOutputStream8 != null) {
            try {
                byteArrayOutputStream8.close();
            } catch (IOException unused21) {
            }
        }
        m.f(XMediaplayerJNI.ckV, "DownloadThread hls readData end:" + (System.currentTimeMillis() - jCurrentTimeMillis));
        return i4;
    }
}
