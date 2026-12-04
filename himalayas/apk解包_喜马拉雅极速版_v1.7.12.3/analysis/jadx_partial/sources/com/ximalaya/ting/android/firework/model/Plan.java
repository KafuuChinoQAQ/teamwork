package com.ximalaya.ting.android.firework.model;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class Plan {
    public static final int PLAN_STATUS_CHANGING = 8;
    public static final int PLAN_STATUS_CHECKING = 2;
    public static final int PLAN_STATUS_NORMAL = 3;
    private static boolean changed = false;
    public int appId;
    public String detail;
    public long endAt;
    protected List<Firework> fireworks;
    public int id;
    public String name;
    public long startAt;
    public int status;
    private boolean terminated = false;
    public int type;
    public long updateAt;

    public static boolean isChanged() {
        return changed;
    }

    public static void setChanged(boolean z) {
        changed = z;
    }

    public boolean isTerminated() {
        return this.terminated;
    }

    public void setTerminated(boolean z) {
        if ((!z) == this.terminated) {
            changed = true;
        }
        this.terminated = z;
    }

    public boolean isAdPopup() {
        return this.type == 20;
    }

    public void update(Plan plan) {
        this.appId = plan.appId;
        this.endAt = plan.endAt;
        this.name = plan.name;
        this.startAt = plan.startAt;
        this.status = plan.status;
        this.detail = plan.detail;
        this.updateAt = plan.updateAt;
        List<Firework> list = this.fireworks;
        if (list == null || list.size() == 0) {
            this.fireworks = plan.fireworks;
        }
        List<Firework> list2 = plan.fireworks;
        if (list2 == null || list2.size() == 0) {
            this.fireworks = plan.fireworks;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (Firework firework : this.fireworks) {
            boolean z = false;
            for (Firework firework2 : plan.fireworks) {
                if (firework.getId() == firework2.getId()) {
                    arrayList.add(firework2);
                    z = true;
                    firework.update(firework2);
                    break;
                }
            }
            if (!z) {
                arrayList2.add(firework);
            }
        }
        if (arrayList.size() > 0) {
            plan.fireworks.removeAll(arrayList);
        }
        if (arrayList2.size() > 0) {
            this.fireworks.removeAll(arrayList2);
        }
        if (plan.fireworks.size() > 0) {
            this.fireworks.addAll(plan.fireworks);
        }
    }

    public List<Firework> getFireworks() {
        if (this.fireworks == null) {
            this.fireworks = new ArrayList();
        }
        return this.fireworks;
    }
}
