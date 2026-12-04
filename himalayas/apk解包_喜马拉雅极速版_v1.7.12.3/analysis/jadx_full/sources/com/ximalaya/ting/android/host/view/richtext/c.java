package com.ximalaya.ting.android.host.view.richtext;

/* JADX INFO: loaded from: classes2.dex */
public class c {
    private final String cCS;
    private final String cCT;
    private final String cCU;
    private boolean cCX;
    private final int position;
    private final String src;
    private int width = -1;
    private int height = -1;
    private int cCV = 0;
    private int cCW = 0;
    private int scaleType = 0;

    public c(String str, String str2, String str3, String str4, int i, boolean z) {
        this.cCX = false;
        this.src = str;
        this.cCS = str2;
        this.cCT = str3;
        this.cCU = str4;
        this.position = i;
        this.cCX = z;
    }

    public int getHeight() {
        return this.height;
    }

    public int getWidth() {
        return this.width;
    }

    public void setWidth(int i) {
        this.width = i;
    }

    public void setHeight(int i) {
        this.height = i;
    }

    public String aiB() {
        return this.src;
    }

    public String aiC() {
        return this.cCS;
    }

    public boolean aiD() {
        return this.cCX;
    }

    public int aiE() {
        return this.cCV;
    }

    public void lQ(int i) {
        this.cCV = i;
    }

    public int aiF() {
        return this.cCW;
    }

    public void lR(int i) {
        this.cCW = i;
    }

    public String aiG() {
        return this.cCT;
    }

    public String aiH() {
        return this.cCU;
    }
}
