package com.ximalaya.ting.android.configurecenter.b;

import android.text.TextUtils;
import com.google.gson.Gson;
import com.ximalaya.ting.android.configurecenter.base.IVFetch;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class f implements IVFetch {
    public int metaSubType;
    public int metaType;
    public String name;
    public String value;

    @Override // com.ximalaya.ting.android.configurecenter.base.IVFetch
    public Enum getEnum() throws Exception {
        return null;
    }

    @Override // com.ximalaya.ting.android.configurecenter.base.IVFetch
    public void update(f fVar) throws Exception {
        this.value = fVar.value;
        this.metaType = fVar.metaType;
        this.metaSubType = fVar.metaSubType;
    }

    @Override // com.ximalaya.ting.android.configurecenter.base.IVFetch
    public boolean getBool(boolean z) throws Exception {
        try {
            return getBool();
        } catch (Exception unused) {
            return z;
        }
    }

    @Override // com.ximalaya.ting.android.configurecenter.base.IVFetch
    public int getInt(int i) throws Exception {
        try {
            return getInt();
        } catch (Exception unused) {
            return i;
        }
    }

    @Override // com.ximalaya.ting.android.configurecenter.base.IVFetch
    public float getFloat(float f) throws Exception {
        try {
            return getFloat();
        } catch (Exception unused) {
            return f;
        }
    }

    @Override // com.ximalaya.ting.android.configurecenter.base.IVFetch
    public String getString(String str) throws Exception {
        try {
            return getString();
        } catch (Exception unused) {
            return str;
        }
    }

    @Override // com.ximalaya.ting.android.configurecenter.base.IVFetch
    public List getList() throws Exception {
        if (this.metaType != 6) {
            return null;
        }
        return (List) getListOrMap(6);
    }

    @Override // com.ximalaya.ting.android.configurecenter.base.IVFetch
    public Map getMap() throws Exception {
        if (this.metaType != 7) {
            return null;
        }
        return (Map) getListOrMap(7);
    }

    @Override // com.ximalaya.ting.android.configurecenter.base.IVFetch
    public String getJson() throws Exception {
        return this.value;
    }

    @Override // com.ximalaya.ting.android.configurecenter.base.IVFetch
    public boolean getBool() throws Exception {
        if (this.metaType != 1) {
            throw new com.ximalaya.ting.android.configurecenter.a.a();
        }
        return Boolean.valueOf(this.value).booleanValue();
    }

    @Override // com.ximalaya.ting.android.configurecenter.base.IVFetch
    public int getInt() throws Exception {
        if (this.metaType != 2) {
            throw new com.ximalaya.ting.android.configurecenter.a.a();
        }
        return Integer.valueOf(this.value).intValue();
    }

    @Override // com.ximalaya.ting.android.configurecenter.base.IVFetch
    public float getFloat() throws Exception {
        if (this.metaType != 3) {
            throw new com.ximalaya.ting.android.configurecenter.a.a();
        }
        return Float.valueOf(this.value).floatValue();
    }

    @Override // com.ximalaya.ting.android.configurecenter.base.IVFetch
    public String getString() throws Exception {
        if (this.metaType != 4 && TextUtils.isEmpty(this.value)) {
            throw new com.ximalaya.ting.android.configurecenter.a.a();
        }
        return this.value;
    }

    public String getValue() {
        return this.value;
    }

    private Object getListOrMap(int i) {
        Object objFromJson = null;
        try {
            switch (this.metaSubType) {
                case 1:
                    if (i == 6) {
                        objFromJson = new Gson().fromJson(this.value, new com.google.gson.c.a<ArrayList<Boolean>>() { // from class: com.ximalaya.ting.android.configurecenter.b.f.1
                        }.getType());
                    } else if (i == 7) {
                        objFromJson = new Gson().fromJson(this.value, new com.google.gson.c.a<HashMap<String, Boolean>>() { // from class: com.ximalaya.ting.android.configurecenter.b.f.2
                        }.getType());
                    }
                    break;
                case 2:
                    if (i == 6) {
                        objFromJson = new Gson().fromJson(this.value, new com.google.gson.c.a<ArrayList<Integer>>() { // from class: com.ximalaya.ting.android.configurecenter.b.f.3
                        }.getType());
                    } else if (i == 7) {
                        objFromJson = new Gson().fromJson(this.value, new com.google.gson.c.a<HashMap<String, Integer>>() { // from class: com.ximalaya.ting.android.configurecenter.b.f.4
                        }.getType());
                    }
                    break;
                case 3:
                    if (i == 6) {
                        objFromJson = new Gson().fromJson(this.value, new com.google.gson.c.a<ArrayList<Float>>() { // from class: com.ximalaya.ting.android.configurecenter.b.f.5
                        }.getType());
                    } else if (i == 7) {
                        objFromJson = new Gson().fromJson(this.value, new com.google.gson.c.a<HashMap<String, Float>>() { // from class: com.ximalaya.ting.android.configurecenter.b.f.6
                        }.getType());
                    }
                    break;
                case 4:
                    if (i == 6) {
                        objFromJson = new Gson().fromJson(this.value, new com.google.gson.c.a<ArrayList<String>>() { // from class: com.ximalaya.ting.android.configurecenter.b.f.7
                        }.getType());
                    } else if (i == 7) {
                        objFromJson = new Gson().fromJson(this.value, new com.google.gson.c.a<HashMap<String, String>>() { // from class: com.ximalaya.ting.android.configurecenter.b.f.8
                        }.getType());
                    }
                    break;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return objFromJson;
    }
}
