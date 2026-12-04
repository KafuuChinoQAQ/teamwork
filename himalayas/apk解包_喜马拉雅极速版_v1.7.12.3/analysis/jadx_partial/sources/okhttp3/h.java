package okhttp3;

import com.tencent.smtt.sdk.TbsListener;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class h {
    final String dKb;
    static final Comparator<String> dHK = new Comparator<String>() { // from class: okhttp3.h.1
        @Override // java.util.Comparator
        public int compare(String str, String str2) {
            int iMin = Math.min(str.length(), str2.length());
            for (int i = 4; i < iMin; i++) {
                char cCharAt = str.charAt(i);
                char cCharAt2 = str2.charAt(i);
                if (cCharAt != cCharAt2) {
                    return cCharAt < cCharAt2 ? -1 : 1;
                }
            }
            int length = str.length();
            int length2 = str2.length();
            if (length != length2) {
                return length < length2 ? -1 : 1;
            }
            return 0;
        }
    };
    private static final Map<String, h> dHL = new LinkedHashMap();
    public static final h dHM = z("SSL_RSA_WITH_NULL_MD5", 1);
    public static final h dHN = z("SSL_RSA_WITH_NULL_SHA", 2);
    public static final h dHO = z("SSL_RSA_EXPORT_WITH_RC4_40_MD5", 3);
    public static final h dHP = z("SSL_RSA_WITH_RC4_128_MD5", 4);
    public static final h dHQ = z("SSL_RSA_WITH_RC4_128_SHA", 5);
    public static final h dHR = z("SSL_RSA_EXPORT_WITH_DES40_CBC_SHA", 8);
    public static final h dHS = z("SSL_RSA_WITH_DES_CBC_SHA", 9);
    public static final h dHT = z("SSL_RSA_WITH_3DES_EDE_CBC_SHA", 10);
    public static final h dHU = z("SSL_DHE_DSS_EXPORT_WITH_DES40_CBC_SHA", 17);
    public static final h dHV = z("SSL_DHE_DSS_WITH_DES_CBC_SHA", 18);
    public static final h dHW = z("SSL_DHE_DSS_WITH_3DES_EDE_CBC_SHA", 19);
    public static final h dHX = z("SSL_DHE_RSA_EXPORT_WITH_DES40_CBC_SHA", 20);
    public static final h dHY = z("SSL_DHE_RSA_WITH_DES_CBC_SHA", 21);
    public static final h dHZ = z("SSL_DHE_RSA_WITH_3DES_EDE_CBC_SHA", 22);
    public static final h dIa = z("SSL_DH_anon_EXPORT_WITH_RC4_40_MD5", 23);
    public static final h dIb = z("SSL_DH_anon_WITH_RC4_128_MD5", 24);
    public static final h dIc = z("SSL_DH_anon_EXPORT_WITH_DES40_CBC_SHA", 25);
    public static final h dId = z("SSL_DH_anon_WITH_DES_CBC_SHA", 26);
    public static final h dIe = z("SSL_DH_anon_WITH_3DES_EDE_CBC_SHA", 27);
    public static final h dIf = z("TLS_KRB5_WITH_DES_CBC_SHA", 30);
    public static final h dIg = z("TLS_KRB5_WITH_3DES_EDE_CBC_SHA", 31);
    public static final h dIh = z("TLS_KRB5_WITH_RC4_128_SHA", 32);
    public static final h dIi = z("TLS_KRB5_WITH_DES_CBC_MD5", 34);
    public static final h dIj = z("TLS_KRB5_WITH_3DES_EDE_CBC_MD5", 35);
    public static final h dIk = z("TLS_KRB5_WITH_RC4_128_MD5", 36);
    public static final h dIl = z("TLS_KRB5_EXPORT_WITH_DES_CBC_40_SHA", 38);
    public static final h dIm = z("TLS_KRB5_EXPORT_WITH_RC4_40_SHA", 40);
    public static final h dIn = z("TLS_KRB5_EXPORT_WITH_DES_CBC_40_MD5", 41);
    public static final h dIo = z("TLS_KRB5_EXPORT_WITH_RC4_40_MD5", 43);
    public static final h dIp = z("TLS_RSA_WITH_AES_128_CBC_SHA", 47);
    public static final h dIq = z("TLS_DHE_DSS_WITH_AES_128_CBC_SHA", 50);
    public static final h dIr = z("TLS_DHE_RSA_WITH_AES_128_CBC_SHA", 51);
    public static final h dIs = z("TLS_DH_anon_WITH_AES_128_CBC_SHA", 52);
    public static final h dIt = z("TLS_RSA_WITH_AES_256_CBC_SHA", 53);
    public static final h dIu = z("TLS_DHE_DSS_WITH_AES_256_CBC_SHA", 56);
    public static final h dIv = z("TLS_DHE_RSA_WITH_AES_256_CBC_SHA", 57);
    public static final h dIw = z("TLS_DH_anon_WITH_AES_256_CBC_SHA", 58);
    public static final h dIx = z("TLS_RSA_WITH_NULL_SHA256", 59);
    public static final h dIy = z("TLS_RSA_WITH_AES_128_CBC_SHA256", 60);
    public static final h dIz = z("TLS_RSA_WITH_AES_256_CBC_SHA256", 61);
    public static final h dIA = z("TLS_DHE_DSS_WITH_AES_128_CBC_SHA256", 64);
    public static final h dIB = z("TLS_RSA_WITH_CAMELLIA_128_CBC_SHA", 65);
    public static final h dIC = z("TLS_DHE_DSS_WITH_CAMELLIA_128_CBC_SHA", 68);
    public static final h dID = z("TLS_DHE_RSA_WITH_CAMELLIA_128_CBC_SHA", 69);
    public static final h dIE = z("TLS_DHE_RSA_WITH_AES_128_CBC_SHA256", 103);
    public static final h dIF = z("TLS_DHE_DSS_WITH_AES_256_CBC_SHA256", 106);
    public static final h dIG = z("TLS_DHE_RSA_WITH_AES_256_CBC_SHA256", 107);
    public static final h dIH = z("TLS_DH_anon_WITH_AES_128_CBC_SHA256", 108);
    public static final h dII = z("TLS_DH_anon_WITH_AES_256_CBC_SHA256", 109);
    public static final h dIJ = z("TLS_RSA_WITH_CAMELLIA_256_CBC_SHA", 132);
    public static final h dIK = z("TLS_DHE_DSS_WITH_CAMELLIA_256_CBC_SHA", 135);
    public static final h dIL = z("TLS_DHE_RSA_WITH_CAMELLIA_256_CBC_SHA", 136);
    public static final h dIM = z("TLS_PSK_WITH_RC4_128_SHA", 138);
    public static final h dIN = z("TLS_PSK_WITH_3DES_EDE_CBC_SHA", 139);
    public static final h dIO = z("TLS_PSK_WITH_AES_128_CBC_SHA", TbsListener.ErrorCode.NEEDDOWNLOAD_1);
    public static final h dIP = z("TLS_PSK_WITH_AES_256_CBC_SHA", TbsListener.ErrorCode.NEEDDOWNLOAD_2);
    public static final h dIQ = z("TLS_RSA_WITH_SEED_CBC_SHA", 150);
    public static final h dIR = z("TLS_RSA_WITH_AES_128_GCM_SHA256", 156);
    public static final h dIS = z("TLS_RSA_WITH_AES_256_GCM_SHA384", 157);
    public static final h dIT = z("TLS_DHE_RSA_WITH_AES_128_GCM_SHA256", 158);
    public static final h dIU = z("TLS_DHE_RSA_WITH_AES_256_GCM_SHA384", 159);
    public static final h dIV = z("TLS_DHE_DSS_WITH_AES_128_GCM_SHA256", TbsListener.ErrorCode.STARTDOWNLOAD_3);
    public static final h dIW = z("TLS_DHE_DSS_WITH_AES_256_GCM_SHA384", TbsListener.ErrorCode.STARTDOWNLOAD_4);
    public static final h dIX = z("TLS_DH_anon_WITH_AES_128_GCM_SHA256", TbsListener.ErrorCode.STARTDOWNLOAD_7);
    public static final h dIY = z("TLS_DH_anon_WITH_AES_256_GCM_SHA384", TbsListener.ErrorCode.STARTDOWNLOAD_8);
    public static final h dIZ = z("TLS_EMPTY_RENEGOTIATION_INFO_SCSV", 255);
    public static final h dJa = z("TLS_FALLBACK_SCSV", 22016);
    public static final h dJb = z("TLS_ECDH_ECDSA_WITH_NULL_SHA", 49153);
    public static final h dJc = z("TLS_ECDH_ECDSA_WITH_RC4_128_SHA", 49154);
    public static final h dJd = z("TLS_ECDH_ECDSA_WITH_3DES_EDE_CBC_SHA", 49155);
    public static final h dJe = z("TLS_ECDH_ECDSA_WITH_AES_128_CBC_SHA", 49156);
    public static final h dJf = z("TLS_ECDH_ECDSA_WITH_AES_256_CBC_SHA", 49157);
    public static final h dJg = z("TLS_ECDHE_ECDSA_WITH_NULL_SHA", 49158);
    public static final h dJh = z("TLS_ECDHE_ECDSA_WITH_RC4_128_SHA", 49159);
    public static final h dJi = z("TLS_ECDHE_ECDSA_WITH_3DES_EDE_CBC_SHA", 49160);
    public static final h dJj = z("TLS_ECDHE_ECDSA_WITH_AES_128_CBC_SHA", 49161);
    public static final h dJk = z("TLS_ECDHE_ECDSA_WITH_AES_256_CBC_SHA", 49162);
    public static final h dJl = z("TLS_ECDH_RSA_WITH_NULL_SHA", 49163);
    public static final h dJm = z("TLS_ECDH_RSA_WITH_RC4_128_SHA", 49164);
    public static final h dJn = z("TLS_ECDH_RSA_WITH_3DES_EDE_CBC_SHA", 49165);
    public static final h dJo = z("TLS_ECDH_RSA_WITH_AES_128_CBC_SHA", 49166);
    public static final h dJp = z("TLS_ECDH_RSA_WITH_AES_256_CBC_SHA", 49167);
    public static final h dJq = z("TLS_ECDHE_RSA_WITH_NULL_SHA", 49168);
    public static final h dJr = z("TLS_ECDHE_RSA_WITH_RC4_128_SHA", 49169);
    public static final h dJs = z("TLS_ECDHE_RSA_WITH_3DES_EDE_CBC_SHA", 49170);
    public static final h dJt = z("TLS_ECDHE_RSA_WITH_AES_128_CBC_SHA", 49171);
    public static final h dJu = z("TLS_ECDHE_RSA_WITH_AES_256_CBC_SHA", 49172);
    public static final h dJv = z("TLS_ECDH_anon_WITH_NULL_SHA", 49173);
    public static final h dJw = z("TLS_ECDH_anon_WITH_RC4_128_SHA", 49174);
    public static final h dJx = z("TLS_ECDH_anon_WITH_3DES_EDE_CBC_SHA", 49175);
    public static final h dJy = z("TLS_ECDH_anon_WITH_AES_128_CBC_SHA", 49176);
    public static final h dJz = z("TLS_ECDH_anon_WITH_AES_256_CBC_SHA", 49177);
    public static final h dJA = z("TLS_ECDHE_ECDSA_WITH_AES_128_CBC_SHA256", 49187);
    public static final h dJB = z("TLS_ECDHE_ECDSA_WITH_AES_256_CBC_SHA384", 49188);
    public static final h dJC = z("TLS_ECDH_ECDSA_WITH_AES_128_CBC_SHA256", 49189);
    public static final h dJD = z("TLS_ECDH_ECDSA_WITH_AES_256_CBC_SHA384", 49190);
    public static final h dJE = z("TLS_ECDHE_RSA_WITH_AES_128_CBC_SHA256", 49191);
    public static final h dJF = z("TLS_ECDHE_RSA_WITH_AES_256_CBC_SHA384", 49192);
    public static final h dJG = z("TLS_ECDH_RSA_WITH_AES_128_CBC_SHA256", 49193);
    public static final h dJH = z("TLS_ECDH_RSA_WITH_AES_256_CBC_SHA384", 49194);
    public static final h dJI = z("TLS_ECDHE_ECDSA_WITH_AES_128_GCM_SHA256", 49195);
    public static final h dJJ = z("TLS_ECDHE_ECDSA_WITH_AES_256_GCM_SHA384", 49196);
    public static final h dJK = z("TLS_ECDH_ECDSA_WITH_AES_128_GCM_SHA256", 49197);
    public static final h dJL = z("TLS_ECDH_ECDSA_WITH_AES_256_GCM_SHA384", 49198);
    public static final h dJM = z("TLS_ECDHE_RSA_WITH_AES_128_GCM_SHA256", 49199);
    public static final h dJN = z("TLS_ECDHE_RSA_WITH_AES_256_GCM_SHA384", 49200);
    public static final h dJO = z("TLS_ECDH_RSA_WITH_AES_128_GCM_SHA256", 49201);
    public static final h dJP = z("TLS_ECDH_RSA_WITH_AES_256_GCM_SHA384", 49202);
    public static final h dJQ = z("TLS_ECDHE_PSK_WITH_AES_128_CBC_SHA", 49205);
    public static final h dJR = z("TLS_ECDHE_PSK_WITH_AES_256_CBC_SHA", 49206);
    public static final h dJS = z("TLS_ECDHE_RSA_WITH_CHACHA20_POLY1305_SHA256", 52392);
    public static final h dJT = z("TLS_ECDHE_ECDSA_WITH_CHACHA20_POLY1305_SHA256", 52393);
    public static final h dJU = z("TLS_DHE_RSA_WITH_CHACHA20_POLY1305_SHA256", 52394);
    public static final h dJV = z("TLS_ECDHE_PSK_WITH_CHACHA20_POLY1305_SHA256", 52396);
    public static final h dJW = z("TLS_AES_128_GCM_SHA256", 4865);
    public static final h dJX = z("TLS_AES_256_GCM_SHA384", 4866);
    public static final h dJY = z("TLS_CHACHA20_POLY1305_SHA256", 4867);
    public static final h dJZ = z("TLS_AES_128_CCM_SHA256", 4868);
    public static final h dKa = z("TLS_AES_256_CCM_8_SHA256", 4869);

    public static synchronized h nY(String str) {
        h hVar;
        hVar = dHL.get(str);
        if (hVar == null) {
            hVar = dHL.get(nZ(str));
            if (hVar == null) {
                hVar = new h(str);
            }
            dHL.put(str, hVar);
        }
        return hVar;
    }

    private static String nZ(String str) {
        if (str.startsWith("TLS_")) {
            return "SSL_" + str.substring(4);
        }
        if (!str.startsWith("SSL_")) {
            return str;
        }
        return "TLS_" + str.substring(4);
    }

    static List<h> k(String... strArr) {
        ArrayList arrayList = new ArrayList(strArr.length);
        for (String str : strArr) {
            arrayList.add(nY(str));
        }
        return Collections.unmodifiableList(arrayList);
    }

    private h(String str) {
        if (str == null) {
            throw new NullPointerException();
        }
        this.dKb = str;
    }

    private static h z(String str, int i) {
        h hVar = new h(str);
        dHL.put(str, hVar);
        return hVar;
    }

    public String aCd() {
        return this.dKb;
    }

    public String toString() {
        return this.dKb;
    }
}
