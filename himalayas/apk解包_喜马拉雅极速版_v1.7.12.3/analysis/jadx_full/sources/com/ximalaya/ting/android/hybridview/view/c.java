package com.ximalaya.ting.android.hybridview.view;

import android.view.View;

/* JADX INFO: loaded from: classes2.dex */
public class c {
    public int bIc;
    public String cJr;
    public View cJs;
    public CrossFadeIcon cJt;
    private a cJu;
    public String icon;
    public int textColor = -1;
    public CharSequence title;

    public interface a {
        void NT();
    }

    public a akJ() {
        return this.cJu;
    }

    public void a(a aVar) {
        this.cJu = aVar;
    }

    public c(String str, CharSequence charSequence, String str2, int i) {
        this.cJr = str;
        this.title = charSequence;
        this.icon = str2;
        this.bIc = i;
    }

    public c(String str, CharSequence charSequence, String str2, int i, a aVar) {
        this.cJr = str;
        this.title = charSequence;
        this.icon = str2;
        this.bIc = i;
        this.cJu = aVar;
    }

    public c(String str, View view) {
        this.cJr = str;
        this.cJs = view;
    }

    public void kX(String str) {
        this.icon = str;
    }

    public void NT() {
        a aVar = this.cJu;
        if (aVar != null) {
            aVar.NT();
        }
    }

    public int getTextColor() {
        return this.textColor;
    }

    public void setTextColor(int i) {
        this.textColor = i;
    }
}
