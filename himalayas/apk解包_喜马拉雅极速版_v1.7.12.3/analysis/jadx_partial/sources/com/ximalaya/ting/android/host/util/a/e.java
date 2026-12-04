package com.ximalaya.ting.android.host.util.a;

import android.graphics.Bitmap;

/* JADX INFO: loaded from: classes2.dex */
public class e {
    private int cmV;
    private int cmW;
    private int cmX;
    private int cmY;
    private boolean cmZ;
    private boolean cna;
    private String cnb;

    public int ZK() {
        return this.cmV;
    }

    public void kP(int i) {
        this.cmV = i;
    }

    public int ZL() {
        return this.cmW;
    }

    public void kQ(int i) {
        this.cmW = i;
    }

    public int ZM() {
        return this.cmX;
    }

    public void kR(int i) {
        this.cmX = i;
    }

    public int ZN() {
        return this.cmY;
    }

    public void kS(int i) {
        this.cmY = i;
    }

    public boolean ZO() {
        return this.cmZ;
    }

    public void et(boolean z) {
        this.cmZ = z;
    }

    public boolean ZP() {
        return this.cna;
    }

    public void eu(boolean z) {
        this.cna = z;
    }

    public String ZQ() {
        return this.cnb;
    }

    public void jH(String str) {
        this.cnb = str;
    }

    public void a(a aVar) {
        kP(aVar.ZK());
        kQ(aVar.ZL());
        kR(aVar.ZM());
        kS(aVar.ZN());
        et(aVar.ZO());
        eu(aVar.ZP());
        jH(aVar.ZQ());
    }

    public static class a {
        private int cmV = 1;
        private int cmW = 1;
        private int cmX = 640;
        private int cmY = 640;
        private boolean cmZ = true;
        private boolean cna = true;
        private String cnb = Bitmap.CompressFormat.JPEG.toString();

        public int ZK() {
            return this.cmV;
        }

        public int ZL() {
            return this.cmW;
        }

        public int ZM() {
            return this.cmX;
        }

        public a kT(int i) {
            this.cmX = i;
            return this;
        }

        public int ZN() {
            return this.cmY;
        }

        public a kU(int i) {
            this.cmY = i;
            return this;
        }

        public boolean ZO() {
            return this.cmZ;
        }

        public boolean ZP() {
            return this.cna;
        }

        public String ZQ() {
            return this.cnb;
        }

        public e ZR() {
            e eVar = new e();
            eVar.a(this);
            return eVar;
        }
    }
}
