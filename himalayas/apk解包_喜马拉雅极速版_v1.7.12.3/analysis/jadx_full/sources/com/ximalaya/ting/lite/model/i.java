package com.ximalaya.ting.lite.model;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class i {

    @com.google.gson.a.c("typeName")
    private String typeName;

    @com.google.gson.a.c("typeValue")
    private String typeValue;

    public i(String str, String str2) {
        this.typeName = str;
        this.typeValue = str2;
    }

    public String getTypeValue() {
        return this.typeValue;
    }

    public void setTypeValue(String str) {
        this.typeValue = str;
    }

    public String getTypeName() {
        return this.typeName;
    }

    public void setTypeName(String str) {
        this.typeName = str;
    }

    public static List<i> createSearchDefaultTypes(boolean z) {
        ArrayList arrayList = new ArrayList();
        i iVar = new i("专辑", "album");
        i iVar2 = new i("声音", "track");
        arrayList.add(iVar);
        arrayList.add(iVar2);
        return arrayList;
    }
}
