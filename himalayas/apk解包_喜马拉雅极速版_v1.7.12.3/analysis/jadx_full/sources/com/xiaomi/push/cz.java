package com.xiaomi.push;

import com.xiaomi.mipush.sdk.Constants;
import java.util.Iterator;
import java.util.LinkedList;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
class cz implements Comparable<cz> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected int f4572a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private long f235a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    String f236a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private final LinkedList<cp> f237a;

    public cz() {
        this(null, 0);
    }

    public cz(String str) {
        this(str, 0);
    }

    public cz(String str, int i) {
        this.f237a = new LinkedList<>();
        this.f235a = 0L;
        this.f236a = str;
        this.f4572a = i;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(cz czVar) {
        if (czVar == null) {
            return 1;
        }
        return czVar.f4572a - this.f4572a;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public synchronized cz a(JSONObject jSONObject) {
        this.f235a = jSONObject.getLong("tt");
        this.f4572a = jSONObject.getInt("wt");
        this.f236a = jSONObject.getString("host");
        JSONArray jSONArray = jSONObject.getJSONArray("ah");
        for (int i = 0; i < jSONArray.length(); i++) {
            this.f237a.add(new cp().a(jSONArray.getJSONObject(i)));
        }
        return this;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public synchronized JSONObject a() {
        JSONObject jSONObject;
        jSONObject = new JSONObject();
        jSONObject.put("tt", this.f235a);
        jSONObject.put("wt", this.f4572a);
        jSONObject.put("host", this.f236a);
        JSONArray jSONArray = new JSONArray();
        Iterator<cp> it = this.f237a.iterator();
        while (it.hasNext()) {
            jSONArray.put(it.next().m167a());
        }
        jSONObject.put("ah", jSONArray);
        return jSONObject;
    }

    protected synchronized void a(cp cpVar) {
        if (cpVar != null) {
            this.f237a.add(cpVar);
            int iA = cpVar.a();
            if (iA > 0) {
                this.f4572a += cpVar.a();
            } else {
                int i = 0;
                for (int size = this.f237a.size() - 1; size >= 0 && this.f237a.get(size).a() < 0; size--) {
                    i++;
                }
                this.f4572a += iA * i;
            }
            if (this.f237a.size() > 30) {
                this.f4572a -= this.f237a.remove().a();
            }
        }
    }

    public String toString() {
        return this.f236a + Constants.COLON_SEPARATOR + this.f4572a;
    }
}
