package cf;

import com.unity3d.ads.BuildConfig;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class di {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f3551a;

    public di(JSONObject jSONObject) throws JSONException {
        if (jSONObject.getInt("schema") != 1) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        JSONArray jSONArray = jSONObject.getJSONArray("records");
        int length = jSONArray.length();
        if (1 > length || length >= 5001) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        int i4 = 0;
        pg.g gVarL = l3.L(0, jSONArray.length());
        ArrayList arrayList = new ArrayList(wf.n.T(gVarL, 10));
        pg.f it = gVarL.iterator();
        while (it.f29952c) {
            JSONObject jSONObject2 = jSONArray.getJSONObject(it.nextInt());
            Iterator it2 = th.F("optional", "installed", "started", "console", "saved", "restarted", "naturalExitZero").iterator();
            while (it2.hasNext()) {
                if (!jSONObject2.getBoolean((String) it2.next())) {
                    throw new IllegalArgumentException("Incomplete ordinary lifecycle receipt");
                }
            }
            if (!kotlin.jvm.internal.m.a(jSONObject2.getString("evidenceIdentity"), "ORIGINAL_FROZEN_RELEASE")) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            String string = jSONObject2.getString("journalRowSha256");
            kotlin.jvm.internal.m.e(string, "getString(...)");
            Pattern patternCompile = Pattern.compile("[0-9a-f]{64}");
            kotlin.jvm.internal.m.e(patternCompile, "compile(...)");
            if (!patternCompile.matcher(string).matches()) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            String string2 = jSONObject2.getString("sha512");
            kotlin.jvm.internal.m.c(string2);
            Pattern patternCompile2 = Pattern.compile("[0-9a-f]{128}");
            kotlin.jvm.internal.m.e(patternCompile2, "compile(...)");
            if (!patternCompile2.matcher(string2).matches()) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            long j = jSONObject2.getLong("bytes");
            if (1 > j || j >= 2147483649L) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            String string3 = jSONObject2.getString("project");
            kotlin.jvm.internal.m.e(string3, "getString(...)");
            Pattern patternCompile3 = Pattern.compile("[A-Za-z0-9_-]{1,128}");
            kotlin.jvm.internal.m.e(patternCompile3, "compile(...)");
            if (!patternCompile3.matcher(string3).matches()) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            String string4 = jSONObject2.getString(BuildConfig.BUILD_TYPE);
            kotlin.jvm.internal.m.e(string4, "getString(...)");
            Pattern patternCompile4 = Pattern.compile("[A-Za-z0-9_-]{1,128}");
            kotlin.jvm.internal.m.e(patternCompile4, "compile(...)");
            if (!patternCompile4.matcher(string4).matches()) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            String string5 = jSONObject2.getString("minecraft");
            kotlin.jvm.internal.m.e(string5, "getString(...)");
            String string6 = jSONObject2.getString("loader");
            kotlin.jvm.internal.m.e(string6, "getString(...)");
            q7 q7VarValueOf = q7.valueOf(string6);
            String string7 = jSONObject2.getString("loaderVersion");
            kotlin.jvm.internal.m.e(string7, "getString(...)");
            int i10 = jSONObject2.getInt("java");
            String string8 = jSONObject2.getString("title");
            String strI = a4.a.i(string8, "getString(...)", jSONObject2, "slug", "getString(...)");
            String string9 = jSONObject2.getString("summary");
            kotlin.jvm.internal.m.e(string9, "getString(...)");
            String strOptString = jSONObject2.optString("icon");
            kotlin.jvm.internal.m.c(strOptString);
            JSONArray jSONArray2 = jSONArray;
            String str = sg.r.Y(strOptString, "https://cdn.modrinth.com/", false) ? strOptString : null;
            long j10 = jSONObject2.getLong("downloads");
            String string10 = jSONObject2.getString("published");
            arrayList.add(new ci(string3, string4, string2, j, string5, q7VarValueOf, string7, i10, string8, strI, string9, str, j10, string10, a4.a.i(string10, "getString(...)", jSONObject2, "updated", "getString(...)")));
            jSONArray = jSONArray2;
        }
        this.f3551a = arrayList;
        ArrayList arrayList2 = new ArrayList(wf.n.T(arrayList, 10));
        int size = arrayList.size();
        int i11 = 0;
        while (i11 < size) {
            Object obj = arrayList.get(i11);
            i11++;
            ci ciVar = (ci) obj;
            arrayList2.add(new vf.g(ciVar.f3429a, ciVar.f3430b));
        }
        if (wf.m.f0(arrayList2).size() != this.f3551a.size()) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        ArrayList arrayList3 = this.f3551a;
        ArrayList arrayList4 = new ArrayList(wf.n.T(arrayList3, 10));
        int size2 = arrayList3.size();
        while (i4 < size2) {
            Object obj2 = arrayList3.get(i4);
            i4++;
            arrayList4.add(((ci) obj2).f3430b);
        }
        if (wf.m.f0(arrayList4).size() != this.f3551a.size()) {
            throw new IllegalArgumentException("Failed requirement.");
        }
    }

    public final ci a(dc release) {
        kotlin.jvm.internal.m.f(release, "release");
        ArrayList arrayList = this.f3551a;
        int size = arrayList.size();
        Object obj = null;
        boolean z2 = false;
        Object obj2 = null;
        int i4 = 0;
        while (i4 < size) {
            Object obj3 = arrayList.get(i4);
            i4++;
            if (((ci) obj3).b(release)) {
                if (z2) {
                    return (ci) obj;
                }
                z2 = true;
                obj2 = obj3;
            }
        }
        if (z2) {
            obj = obj2;
        }
        return (ci) obj;
    }
}
