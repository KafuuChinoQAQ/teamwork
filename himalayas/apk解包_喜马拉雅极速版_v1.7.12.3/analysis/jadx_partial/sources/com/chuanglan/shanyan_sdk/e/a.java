package com.chuanglan.shanyan_sdk.e;

import android.graphics.drawable.Drawable;
import android.view.View;
import com.cmic.sso.sdk.AuthThemeConfig;
import com.tencent.smtt.sdk.TbsListener;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class a {
    private int A;
    private int B;
    private int D;
    private int E;
    private int F;
    private int G;
    private int I;
    private boolean J;
    private int K;
    private String L;
    private int M;
    private int N;
    private int O;
    private int P;
    private boolean W;
    private int aIA;
    private int aIB;
    private int aIC;
    private boolean aID;
    private boolean aIE;
    private int aIF;
    private int aIG;
    private int aIH;
    private int aII;
    private View aIJ;
    private boolean aIK;
    private AuthThemeConfig.Builder aIL;
    private ArrayList<com.chuanglan.shanyan_sdk.view.g> aIM;
    private Drawable aIk;
    private Drawable aIl;
    private Drawable aIm;
    private int aIn;
    private int aIo;
    private Drawable aIp;
    private int aIq;
    private int aIr;
    private Drawable aIs;
    private Drawable aIt;
    private boolean aIu;
    private int aIv;
    private int aIw;
    private int aIx;
    private int aIy;
    private int aIz;
    private boolean aa;
    private String ab;
    private String ac;
    private String ad;
    private String ae;
    private String af;
    private int ag;
    private String ah;
    private String ai;
    private String aj;
    private String ak;
    private String al;
    private String am;
    private int an;
    private int ao;
    private int as;
    private boolean ax;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f2443b;
    private String c;
    private int d;
    private String e;
    private int f;
    private int g;
    private boolean h;
    private boolean i;
    private int j;
    private int l;
    private int m;
    private int n;
    private int o;
    private boolean p;
    private int q;
    private int r;
    private int s;
    private int t;
    private int u;
    private boolean v;
    private int x;
    private int y;
    private int z;

    /* JADX INFO: renamed from: com.chuanglan.shanyan_sdk.e.a$a, reason: collision with other inner class name */
    public static class C0082a {
        private Drawable aIk = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f2444b = null;
        private String c = null;
        private int d = -1;
        private String e = "免密登录";
        private int f = -16250872;
        private int g = 16;
        private boolean h = true;
        private boolean i = false;
        private int j = 25;
        private Drawable aIl = null;
        private int l = 0;
        private int m = -1;
        private int n = -1;
        private int o = 25;
        private boolean p = false;
        private int q = 50;
        private int r = -1;
        private int s = -1;
        private int t = 75;
        private int u = 75;
        private boolean v = false;
        private Drawable aIm = null;
        private int x = -1;
        private int y = -1;
        private int z = -13421773;
        private int A = TbsListener.ErrorCode.NEEDDOWNLOAD_1;
        private int B = -1;
        private int aIn = -1;
        private int D = 18;
        private int E = 195;
        private int F = -1;
        private int G = -1;
        private int aIo = -6710887;
        private int I = 10;
        private boolean J = false;
        private int K = 15;
        private String L = "本机号码一键登录";
        private int M = TbsListener.ErrorCode.COPY_INSTALL_SUCCESS;
        private int N = -1;
        private int O = -1;
        private int P = -1;
        private Drawable aIp = null;
        private int aIq = -1;
        private int aIr = 46;
        private Drawable aIs = null;
        private Drawable aIt = null;
        private boolean aIu = true;
        private boolean W = false;
        private int aIv = -1;
        private int aIw = 30;
        private int aIx = -1;
        private boolean aa = false;
        private String ab = null;
        private String ac = null;
        private String ad = null;
        private String ae = null;
        private String af = null;
        private int ag = 10;
        private String ah = null;
        private String ai = null;
        private String aj = null;
        private String ak = null;
        private String al = null;
        private String am = null;
        private int an = -10066330;
        private int ao = -16742960;
        private int aIy = 13;
        private int aIz = 13;
        private int aIA = 10;
        private int as = 10;
        private int aIB = 0;
        private int aIC = 10;
        private boolean aID = false;
        private boolean aIE = false;
        private boolean ax = false;
        private int aIF = 300;
        private int aIG = 500;
        private int aIH = 0;
        private int aII = 0;
        private View aIJ = null;
        private boolean aIK = false;
        private ArrayList<com.chuanglan.shanyan_sdk.view.g> aIN = null;

        public C0082a A(Drawable drawable) {
            this.aIl = drawable;
            return this;
        }

        public C0082a B(Drawable drawable) {
            this.aIk = drawable;
            return this;
        }

        public C0082a C(Drawable drawable) {
            this.aIp = drawable;
            return this;
        }

        public C0082a a(View view, boolean z, boolean z2, com.chuanglan.shanyan_sdk.d.g gVar) {
            if (view == null) {
                return this;
            }
            if (this.aIN == null) {
                this.aIN = new ArrayList<>();
            }
            com.chuanglan.shanyan_sdk.view.g gVar2 = new com.chuanglan.shanyan_sdk.view.g();
            gVar2.f2493a = z;
            gVar2.f2494b = z2;
            gVar2.aKq = view;
            gVar2.aKr = gVar;
            this.aIN.add(gVar2);
            return this;
        }

        public C0082a a(boolean z, int i, int i2, int i3, int i4, boolean z2) {
            this.aIE = z;
            this.aIF = i;
            this.aIG = i2;
            this.aIH = i3;
            this.aII = i4;
            this.ax = z2;
            return this;
        }

        public C0082a aV(boolean z) {
            this.v = z;
            return this;
        }

        public C0082a aW(boolean z) {
            this.W = z;
            return this;
        }

        public C0082a aX(boolean z) {
            this.J = z;
            return this;
        }

        public C0082a bb(int i, int i2) {
            this.an = i;
            this.ao = i2;
            return this;
        }

        public C0082a bc(String str) {
            this.e = str;
            return this;
        }

        public C0082a bd(String str) {
            this.L = str;
            return this;
        }

        public C0082a cP(View view) {
            this.aIJ = view;
            return this;
        }

        public C0082a fA(int i) {
            this.aIw = i;
            return this;
        }

        public C0082a fB(int i) {
            this.E = i;
            return this;
        }

        public C0082a fC(int i) {
            this.I = i;
            return this;
        }

        public C0082a fD(int i) {
            this.aIo = i;
            return this;
        }

        public C0082a fj(int i) {
            this.d = i;
            return this;
        }

        public C0082a fk(int i) {
            this.f = i;
            return this;
        }

        public C0082a fl(int i) {
            this.g = i;
            return this;
        }

        public C0082a fm(int i) {
            this.t = i;
            return this;
        }

        public C0082a fn(int i) {
            this.j = i;
            return this;
        }

        public C0082a fo(int i) {
            this.o = i;
            return this;
        }

        public C0082a fp(int i) {
            this.n = i;
            return this;
        }

        public C0082a fq(int i) {
            this.u = i;
            return this;
        }

        public C0082a fr(int i) {
            this.q = i;
            return this;
        }

        public C0082a fs(int i) {
            this.z = i;
            return this;
        }

        public C0082a ft(int i) {
            this.A = i;
            return this;
        }

        public C0082a fu(int i) {
            this.D = i;
            return this;
        }

        public C0082a fv(int i) {
            this.K = i;
            return this;
        }

        public C0082a fw(int i) {
            this.M = i;
            return this;
        }

        public C0082a fx(int i) {
            this.P = i;
            return this;
        }

        public C0082a fy(int i) {
            this.aIq = i;
            return this;
        }

        public C0082a fz(int i) {
            this.aIr = i;
            return this;
        }

        public C0082a n(String str, String str2) {
            if (com.chuanglan.shanyan_sdk.c.f.b(str) && com.chuanglan.shanyan_sdk.c.f.b(str2)) {
                this.ah = str;
                this.ai = str2;
                return this;
            }
            this.ai = "";
            this.ah = "";
            return this;
        }

        public C0082a o(String str, String str2) {
            if (com.chuanglan.shanyan_sdk.c.f.b(str) && com.chuanglan.shanyan_sdk.c.f.b(str2)) {
                this.aj = str;
                this.ak = str2;
                return this;
            }
            this.ak = "";
            this.aj = "";
            return this;
        }

        public a wJ() {
            return new a(this);
        }
    }

    private a(C0082a c0082a) {
        this.aIk = c0082a.aIk;
        this.f2443b = c0082a.f2444b;
        this.c = c0082a.c;
        this.d = c0082a.d;
        this.e = c0082a.e;
        this.f = c0082a.f;
        this.g = c0082a.g;
        this.h = c0082a.h;
        this.i = c0082a.i;
        this.j = c0082a.j;
        this.aIl = c0082a.aIl;
        this.l = c0082a.l;
        this.m = c0082a.m;
        this.n = c0082a.n;
        this.o = c0082a.o;
        this.p = c0082a.p;
        this.q = c0082a.q;
        this.r = c0082a.r;
        this.s = c0082a.s;
        this.t = c0082a.t;
        this.u = c0082a.u;
        this.v = c0082a.v;
        this.aIm = c0082a.aIm;
        this.x = c0082a.x;
        this.y = c0082a.y;
        this.z = c0082a.z;
        this.A = c0082a.A;
        this.B = c0082a.B;
        this.aIn = c0082a.aIn;
        this.D = c0082a.D;
        this.E = c0082a.E;
        this.F = c0082a.F;
        this.G = c0082a.G;
        this.aIo = c0082a.aIo;
        this.I = c0082a.I;
        this.J = c0082a.J;
        this.K = c0082a.K;
        this.L = c0082a.L;
        this.M = c0082a.M;
        this.N = c0082a.N;
        this.O = c0082a.O;
        this.P = c0082a.P;
        this.aIp = c0082a.aIp;
        this.aIq = c0082a.aIq;
        this.aIr = c0082a.aIr;
        this.aIs = c0082a.aIs;
        this.aIt = c0082a.aIt;
        this.aIu = c0082a.aIu;
        this.W = c0082a.W;
        this.aIv = c0082a.aIv;
        this.aIw = c0082a.aIw;
        this.aIx = c0082a.aIx;
        this.aa = c0082a.aa;
        this.ab = c0082a.ab;
        this.ac = c0082a.ac;
        this.ad = c0082a.ad;
        this.ae = c0082a.ae;
        this.af = c0082a.af;
        this.ag = c0082a.ag;
        this.ah = c0082a.ah;
        this.ai = c0082a.ai;
        this.aj = c0082a.aj;
        this.ak = c0082a.ak;
        this.al = c0082a.al;
        this.am = c0082a.am;
        this.an = c0082a.an;
        this.ao = c0082a.ao;
        this.aIy = c0082a.aIy;
        this.aIz = c0082a.aIz;
        this.aIA = c0082a.aIA;
        this.as = c0082a.as;
        this.aIB = c0082a.aIB;
        this.aIC = c0082a.aIC;
        this.aID = c0082a.aID;
        this.aIE = c0082a.aIE;
        this.ax = c0082a.ax;
        this.aIF = c0082a.aIF;
        this.aIG = c0082a.aIG;
        this.aIH = c0082a.aIH;
        this.aII = c0082a.aII;
        this.aIJ = c0082a.aIJ;
        this.aIK = c0082a.aIK;
        this.aIL = new AuthThemeConfig.Builder().setNavColor(this.d).setNavText(c0082a.e).setNavTextColor(c0082a.f).setAuthNavTransparent(c0082a.h).setLogoImgPath("umcsdk_return_bg").setLogoWidthDip(c0082a.t).setLogoHeightDip(c0082a.u).setLogoOffsetY(c0082a.q).setLogoHidden(c0082a.v).setNumberColor(c0082a.z).setNumberSize(c0082a.D).setSwitchAccHidden(true).setNumFieldOffsetY(c0082a.A).setNumFieldOffsetY_B(c0082a.B).setLogBtnText(c0082a.L).setLogBtnOffsetY(c0082a.M).setLogBtnOffsetY_B(c0082a.aIw).setLogBtnTextColor(c0082a.P).setPrivacyOffsetY(c0082a.aIv).setPrivacyOffsetY_B(c0082a.aIw).setPrivacyState(c0082a.aIu).setClauseColor(c0082a.an, this.ao).setClauseOne(c0082a.ah, this.ai).setClauseTwo(c0082a.aj, this.ak).setSloganOffsetY(c0082a.E).setSloganOffsetY_B(c0082a.F).setSloganTextColor(c0082a.aIo);
        this.aIM = c0082a.aIN;
    }

    public int getClauseBaseColor() {
        return this.an;
    }

    public int getClauseColor() {
        return this.ao;
    }

    public String getClauseName() {
        return this.ah;
    }

    public String getClauseNameTwo() {
        return this.aj;
    }

    public String getClauseUrl() {
        return this.ai;
    }

    public String getClauseUrlTwo() {
        return this.ak;
    }

    public int getLogBtnHeight() {
        return this.aIr;
    }

    public int getLogBtnOffsetY() {
        return this.M;
    }

    public String getLogBtnText() {
        return this.L;
    }

    public int getLogBtnTextColor() {
        return this.P;
    }

    public int getLogBtnTextSize() {
        return this.K;
    }

    public int getLogBtnWidth() {
        return this.aIq;
    }

    public int getLogoHeight() {
        return this.u;
    }

    public int getLogoOffsetY() {
        return this.q;
    }

    public int getLogoWidth() {
        return this.t;
    }

    public int getNavColor() {
        return this.d;
    }

    public String getNavText() {
        return this.e;
    }

    public int getNavTextColor() {
        return this.f;
    }

    public int getNavTextSize() {
        return this.g;
    }

    public int getNumFieldOffsetY() {
        return this.A;
    }

    public int getNumberColor() {
        return this.z;
    }

    public int getNumberSize() {
        return this.D;
    }

    public int getPrivacyOffsetY() {
        return this.aIv;
    }

    public int getPrivacyTextSize() {
        return this.ag;
    }

    public int getSloganOffsetY() {
        return this.E;
    }

    public int getSloganTextColor() {
        return this.aIo;
    }

    public int getSloganTextSize() {
        return this.I;
    }

    public boolean isAuthNavTransparent() {
        return this.h;
    }

    public boolean isFullScreen() {
        return this.aIK;
    }

    public boolean isLogoHidden() {
        return this.v;
    }

    public boolean isPrivacyState() {
        return this.aIu;
    }

    public Drawable vI() {
        return this.aIl;
    }

    public boolean vJ() {
        return this.i;
    }

    public Drawable vK() {
        return this.aIk;
    }

    public String vL() {
        return this.f2443b;
    }

    public String vM() {
        return this.c;
    }

    public int vN() {
        return this.j;
    }

    public int vO() {
        return this.l;
    }

    public int vP() {
        return this.m;
    }

    public int vQ() {
        return this.n;
    }

    public int vR() {
        return this.o;
    }

    public int vS() {
        return this.x;
    }

    public int vT() {
        return this.y;
    }

    public int vU() {
        return this.r;
    }

    public int vV() {
        return this.s;
    }

    public boolean vW() {
        return this.p;
    }

    public boolean vX() {
        return this.aIE;
    }

    public int vY() {
        return this.B;
    }

    public int vZ() {
        return this.aIn;
    }

    public int wA() {
        return this.aIG;
    }

    public String wB() {
        return this.al;
    }

    public String wC() {
        return this.am;
    }

    public int wD() {
        return this.F;
    }

    public int wE() {
        return this.G;
    }

    public boolean wF() {
        return this.J;
    }

    public AuthThemeConfig.Builder wG() {
        return this.aIL;
    }

    public ArrayList<com.chuanglan.shanyan_sdk.view.g> wH() {
        return this.aIM;
    }

    public View wI() {
        return this.aIJ;
    }

    public int wa() {
        return this.N;
    }

    public int wb() {
        return this.O;
    }

    public Drawable wc() {
        return this.aIp;
    }

    public Drawable wd() {
        return this.aIs;
    }

    public Drawable we() {
        return this.aIt;
    }

    public boolean wf() {
        return this.W;
    }

    public Drawable wg() {
        return this.aIm;
    }

    public boolean wh() {
        return this.aa;
    }

    public String wi() {
        return this.ab;
    }

    public String wj() {
        return this.ac;
    }

    public String wk() {
        return this.ad;
    }

    public String wl() {
        return this.ae;
    }

    public String wm() {
        return this.af;
    }

    public int wn() {
        return this.aIw;
    }

    public int wo() {
        return this.aIx;
    }

    public int wp() {
        return this.aIy;
    }

    public int wq() {
        return this.aIz;
    }

    public int wr() {
        return this.aIA;
    }

    public int ws() {
        return this.as;
    }

    public int wt() {
        return this.aIC;
    }

    public int wu() {
        return this.aIB;
    }

    public boolean wv() {
        return this.aID;
    }

    public int ww() {
        return this.aIF;
    }

    public int wx() {
        return this.aII;
    }

    public int wy() {
        return this.aIH;
    }

    public boolean wz() {
        return this.ax;
    }
}
