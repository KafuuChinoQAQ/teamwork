package com.ximalaya.ting.android.host.xdcs;

/* JADX INFO: loaded from: classes2.dex */
public class d {
    private String battery_cost;
    private String end_time;
    private String start_time;
    private String traffic_cost;

    public String getStart_time() {
        return this.start_time;
    }

    public void setStart_time(String str) {
        this.start_time = str;
    }

    public String getEnd_time() {
        return this.end_time;
    }

    public void setEnd_time(String str) {
        this.end_time = str;
    }

    public String getBattery_cost() {
        return this.battery_cost;
    }

    public void setBattery_cost(String str) {
        this.battery_cost = str;
    }

    public String getTraffic_cost() {
        return this.traffic_cost;
    }

    public void setTraffic_cost(String str) {
        this.traffic_cost = str;
    }

    public String toString() {
        return "CdnCollectBtData [start_time=" + this.start_time + ", end_time=" + this.end_time + ", battery_cost=" + this.battery_cost + ", traffic_cost=" + this.traffic_cost + "]";
    }
}
