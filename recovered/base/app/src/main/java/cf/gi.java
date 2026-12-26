package cf;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class gi {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final ei f3821b = new ei();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final sg.i f3822c = new sg.i("[A-Za-z0-9_-]{1,128}");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final sg.i f3823d = new sg.i("[0-9a-fA-F]{128}");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final xf.g f3824a;

    public gi(JSONObject jSONObject) throws JSONException {
        if (jSONObject.optInt("schema") != 2) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("records");
        if (jSONArrayOptJSONArray == null) {
            throw new IllegalStateException("Runtime plugin receipts are missing");
        }
        int length = jSONArrayOptJSONArray.length();
        if (1 > length || length >= 100001) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        xf.g gVar = new xf.g(new xf.e(jSONArrayOptJSONArray.length()));
        int length2 = jSONArrayOptJSONArray.length();
        for (int i4 = 0; i4 < length2; i4++) {
            JSONObject jSONObject2 = jSONArrayOptJSONArray.getJSONObject(i4);
            String string = jSONObject2.getString("project");
            String string2 = jSONObject2.getString("version");
            String string3 = jSONObject2.getString("sha512");
            kotlin.jvm.internal.m.c(string);
            sg.i iVar = f3822c;
            if (iVar.e(string)) {
                kotlin.jvm.internal.m.c(string2);
                if (iVar.e(string2)) {
                    kotlin.jvm.internal.m.c(string3);
                    if (f3823d.e(string3)) {
                        String lowerCase = string3.toLowerCase(Locale.ROOT);
                        String strI = a4.a.i(lowerCase, "toLowerCase(...)", jSONObject2, "minecraft", "getString(...)");
                        int i10 = jSONObject2.getInt("paperBuild");
                        int i11 = jSONObject2.getInt("java");
                        boolean z2 = jSONObject2.getBoolean("loadedAndRestarted");
                        String string4 = jSONObject2.getString("abi");
                        kotlin.jvm.internal.m.e(string4, "getString(...)");
                        gVar.add(new fi(string, string2, lowerCase, strI, i10, i11, z2, string4, jSONObject2.getLong("pageSize"), jSONObject2.getInt("androidApi")));
                    }
                }
            }
            throw new IllegalArgumentException("Failed requirement.");
        }
        xf.g gVarC = hj.c(gVar);
        this.f3824a = gVarC;
        if (gVarC.a() != jSONArrayOptJSONArray.length()) {
            throw new IllegalArgumentException("Failed requirement.");
        }
    }

    public final List a(String minecraft) {
        kotlin.jvm.internal.m.f(minecraft, "minecraft");
        ArrayList arrayList = new ArrayList();
        Object it = this.f3824a.iterator();
        while (((c4.c) it).hasNext()) {
            Object next = ((xf.c) it).next();
            fi fiVar = (fi) next;
            if (fiVar.f3721d.equals(minecraft) && fiVar.f3724g && fiVar.f3725h.equals("arm64-v8a") && wf.l.W(new Long[]{4096L, 16384L}).contains(Long.valueOf(fiVar.f3726i)) && fiVar.j > 0) {
                arrayList.add(next);
            }
        }
        ArrayList arrayList2 = new ArrayList(wf.n.T(arrayList, 10));
        int size = arrayList.size();
        int i4 = 0;
        while (i4 < size) {
            Object obj = arrayList.get(i4);
            i4++;
            arrayList2.add(((fi) obj).f3718a);
        }
        return wf.m.G0(wf.m.f0(arrayList2));
    }

    public final boolean b(String str, String str2, String str3, String minecraft) {
        kotlin.jvm.internal.m.f(minecraft, "minecraft");
        xf.g gVar = this.f3824a;
        if (gVar != null && gVar.f36036a.isEmpty()) {
            return false;
        }
        Object it = gVar.iterator();
        while (((c4.c) it).hasNext()) {
            fi fiVar = (fi) ((xf.c) it).next();
            if (fiVar.f3718a.equals(str) && fiVar.f3719b.equals(str2) && fiVar.f3720c.equalsIgnoreCase(str3) && fiVar.f3721d.equals(minecraft) && fiVar.f3724g && fiVar.f3725h.equals("arm64-v8a") && wf.l.W(new Long[]{4096L, 16384L}).contains(Long.valueOf(fiVar.f3726i)) && fiVar.j > 0) {
                return true;
            }
        }
        return false;
    }
}
