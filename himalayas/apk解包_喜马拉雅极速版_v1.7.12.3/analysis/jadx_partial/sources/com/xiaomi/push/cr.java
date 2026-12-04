package com.xiaomi.push;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
class cr {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f4564a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private final ArrayList<cq> f221a = new ArrayList<>();

    public cr() {
    }

    public cr(String str) {
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("the host is empty");
        }
        this.f4564a = str;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public synchronized cq a() {
        for (int size = this.f221a.size() - 1; size >= 0; size--) {
            cq cqVar = this.f221a.get(size);
            if (cqVar.m171a()) {
                cu.a().m181a(cqVar.a());
                return cqVar;
            }
        }
        return null;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public synchronized cr a(JSONObject jSONObject) {
        this.f4564a = jSONObject.getString("host");
        JSONArray jSONArray = jSONObject.getJSONArray("fbs");
        for (int i = 0; i < jSONArray.length(); i++) {
            this.f221a.add(new cq(this.f4564a).a(jSONArray.getJSONObject(i)));
        }
        return this;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public String m172a() {
        return this.f4564a;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public ArrayList<cq> m173a() {
        return this.f221a;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public synchronized JSONObject m174a() {
        JSONObject jSONObject;
        jSONObject = new JSONObject();
        jSONObject.put("host", this.f4564a);
        JSONArray jSONArray = new JSONArray();
        Iterator<cq> it = this.f221a.iterator();
        while (it.hasNext()) {
            jSONArray.put(it.next().m169a());
        }
        jSONObject.put("fbs", jSONArray);
        return jSONObject;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public synchronized void a(cq cqVar) {
        int i = 0;
        while (i < this.f221a.size()) {
            if (this.f221a.get(i).a(cqVar)) {
                this.f221a.set(i, cqVar);
                break;
            }
            i++;
        }
        if (i >= this.f221a.size()) {
            this.f221a.add(cqVar);
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public synchronized void a(boolean z) {
        ArrayList<cq> arrayList;
        for (int size = this.f221a.size() - 1; size >= 0; size--) {
            cq cqVar = this.f221a.get(size);
            if (z) {
                if (cqVar.c()) {
                    arrayList = this.f221a;
                    arrayList.remove(size);
                }
            } else if (!cqVar.b()) {
                arrayList = this.f221a;
                arrayList.remove(size);
            }
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f4564a);
        sb.append("\n");
        Iterator<cq> it = this.f221a.iterator();
        while (it.hasNext()) {
            sb.append(it.next());
        }
        return sb.toString();
    }
}
