package r4;

import android.net.Uri;
import android.os.Bundle;
import cf.j5;
import cf.th;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class t {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final Pattern f31370m = Pattern.compile("^[a-zA-Z]+[+\\w\\-.]*:");

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final Pattern f31371n = Pattern.compile("\\{(.+?)\\}");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f31372a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f31373b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f31374c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final vf.k f31375d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final vf.k f31376e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Object f31377f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f31378g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Object f31379h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Object f31380i;
    public final Object j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final vf.k f31381k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final boolean f31382l;

    public t(String str) {
        this.f31372a = str;
        ArrayList arrayList = new ArrayList();
        this.f31373b = arrayList;
        this.f31375d = j5.z(new r(this, 6));
        this.f31376e = j5.z(new r(this, 4));
        vf.e eVar = vf.e.f34443b;
        this.f31377f = j5.y(eVar, new r(this, 7));
        this.f31379h = j5.y(eVar, new r(this, 1));
        this.f31380i = j5.y(eVar, new r(this, 0));
        this.j = j5.y(eVar, new r(this, 3));
        this.f31381k = j5.z(new r(this, 2));
        j5.z(new r(this, 5));
        StringBuilder sb2 = new StringBuilder("^");
        if (!f31370m.matcher(str).find()) {
            sb2.append("http[s]?://");
        }
        Matcher matcher = Pattern.compile("(\\?|\\#|$)").matcher(str);
        matcher.find();
        boolean z2 = false;
        String strSubstring = str.substring(0, matcher.start());
        kotlin.jvm.internal.m.e(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        a(strSubstring, arrayList, sb2);
        if (!sg.k.e0(sb2, ".*", false) && !sg.k.e0(sb2, "([^/]+?)", false)) {
            z2 = true;
        }
        this.f31382l = z2;
        sb2.append("($|(\\?(.)*)|(\\#(.)*))");
        String string = sb2.toString();
        kotlin.jvm.internal.m.e(string, "uriRegex.toString()");
        this.f31374c = sg.r.V(string, ".*", "\\E.*\\Q");
    }

    public static void a(String str, ArrayList arrayList, StringBuilder sb2) {
        Matcher matcher = f31371n.matcher(str);
        int iEnd = 0;
        while (matcher.find()) {
            String strGroup = matcher.group(1);
            kotlin.jvm.internal.m.d(strGroup, "null cannot be cast to non-null type kotlin.String");
            arrayList.add(strGroup);
            if (matcher.start() > iEnd) {
                String strSubstring = str.substring(iEnd, matcher.start());
                kotlin.jvm.internal.m.e(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
                sb2.append(Pattern.quote(strSubstring));
            }
            sb2.append("([^/]+?)");
            iEnd = matcher.end();
        }
        if (iEnd < str.length()) {
            String strSubstring2 = str.substring(iEnd);
            kotlin.jvm.internal.m.e(strSubstring2, "this as java.lang.String).substring(startIndex)");
            sb2.append(Pattern.quote(strSubstring2));
        }
    }

    public static void d(Bundle bundle, String key, String str, f fVar) {
        if (fVar == null) {
            bundle.putString(key, str);
            return;
        }
        h0 h0Var = fVar.f31324a;
        kotlin.jvm.internal.m.f(key, "key");
        h0Var.e(bundle, key, h0Var.c(str));
    }

    public final boolean b(Matcher matcher, Bundle bundle, LinkedHashMap linkedHashMap) {
        ArrayList arrayList = this.f31373b;
        ArrayList arrayList2 = new ArrayList(wf.n.T(arrayList, 10));
        int size = arrayList.size();
        int i4 = 0;
        int i10 = 0;
        while (i10 < size) {
            Object obj = arrayList.get(i10);
            i10++;
            int i11 = i4 + 1;
            if (i4 < 0) {
                th.N();
                throw null;
            }
            String str = (String) obj;
            String value = Uri.decode(matcher.group(i11));
            f fVar = (f) linkedHashMap.get(str);
            try {
                kotlin.jvm.internal.m.e(value, "value");
                d(bundle, str, value, fVar);
                arrayList2.add(vf.r.f34459a);
                i4 = i11;
            } catch (IllegalArgumentException unused) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.Object, vf.d] */
    public final boolean c(Uri uri, Bundle bundle, LinkedHashMap linkedHashMap) {
        Iterator it;
        q qVar;
        String query;
        t tVar = this;
        Iterator it2 = ((Map) tVar.f31377f.getValue()).entrySet().iterator();
        while (it2.hasNext()) {
            Map.Entry entry = (Map.Entry) it2.next();
            String str = (String) entry.getKey();
            q qVar2 = (q) entry.getValue();
            List<String> queryParameters = uri.getQueryParameters(str);
            if (tVar.f31378g && (query = uri.getQuery()) != null && !query.equals(uri.toString())) {
                queryParameters = th.E(query);
            }
            if (queryParameters != null) {
                for (String str2 : queryParameters) {
                    String str3 = qVar2.f31364a;
                    Matcher matcher = str3 != null ? Pattern.compile(str3, 32).matcher(str2) : null;
                    int i4 = 0;
                    if (matcher == null || !matcher.matches()) {
                        return false;
                    }
                    Bundle bundle2 = new Bundle();
                    try {
                        ArrayList arrayList = qVar2.f31365b;
                        ArrayList arrayList2 = new ArrayList(wf.n.T(arrayList, 10));
                        int size = arrayList.size();
                        int i10 = 0;
                        while (i10 < size) {
                            Object obj = arrayList.get(i10);
                            i10++;
                            int i11 = i4 + 1;
                            if (i4 < 0) {
                                th.N();
                                throw null;
                            }
                            String str4 = (String) obj;
                            String strGroup = matcher.group(i11);
                            if (strGroup == null) {
                                strGroup = "";
                            }
                            try {
                                f fVar = (f) linkedHashMap.get(str4);
                                if (bundle.containsKey(str4)) {
                                    it = it2;
                                    qVar = qVar2;
                                    if (fVar != null) {
                                        h0 h0Var = fVar.f31324a;
                                        Object objA = h0Var.a(bundle, str4);
                                        if (!bundle.containsKey(str4)) {
                                            throw new IllegalArgumentException("There is no previous value in this bundle.");
                                        }
                                        h0Var.e(bundle, str4, h0Var.d(strGroup, objA));
                                    } else {
                                        continue;
                                    }
                                } else {
                                    it = it2;
                                    try {
                                        StringBuilder sb2 = new StringBuilder();
                                        qVar = qVar2;
                                        try {
                                            sb2.append('{');
                                            sb2.append(str4);
                                            sb2.append('}');
                                            if (!strGroup.equals(sb2.toString())) {
                                                d(bundle2, str4, strGroup, fVar);
                                            }
                                        } catch (IllegalArgumentException unused) {
                                        }
                                    } catch (IllegalArgumentException unused2) {
                                        qVar = qVar2;
                                    }
                                }
                                arrayList2.add(vf.r.f34459a);
                                i4 = i11;
                                it2 = it;
                                qVar2 = qVar;
                            } catch (IllegalArgumentException unused3) {
                                it = it2;
                            }
                            it = it2;
                            qVar = qVar2;
                            it2 = it;
                            qVar2 = qVar;
                        }
                        it = it2;
                        qVar = qVar2;
                        bundle.putAll(bundle2);
                    } catch (IllegalArgumentException unused4) {
                    }
                    it2 = it;
                    qVar2 = qVar;
                }
            }
            tVar = this;
            it2 = it2;
        }
        return true;
    }

    public final boolean equals(Object obj) {
        if (obj == null || !(obj instanceof t)) {
            return false;
        }
        return this.f31372a.equals(((t) obj).f31372a);
    }

    public final int hashCode() {
        return this.f31372a.hashCode() * 961;
    }
}
