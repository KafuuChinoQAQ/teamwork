package com.ximalaya.ting.android.configurecenter.b;

/* JADX INFO: loaded from: classes.dex */
public class g {
    public static long MAX_ID = 0;
    private static final int PLAN_STATUS_ON = 1;
    public b action;
    public int bucketId;
    public int id;
    public String name;
    public String signature;
    public int status;

    public void update(g gVar) {
        if (gVar == null) {
            return;
        }
        this.name = gVar.name;
        this.status = gVar.status;
        this.bucketId = gVar.bucketId;
        this.signature = gVar.signature;
        this.action = gVar.action;
    }

    public boolean isOn() {
        return this.status == 1;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("planId=");
        sb.append(this.id);
        sb.append(" name=");
        sb.append(this.name);
        sb.append(" statues=");
        sb.append(this.status);
        sb.append(" bucketId=");
        sb.append(this.bucketId);
        sb.append(" action=");
        b bVar = this.action;
        sb.append(bVar == null ? "null" : bVar.toString());
        return sb.toString();
    }
}
