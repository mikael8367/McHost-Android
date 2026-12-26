package r4;

import android.net.Uri;
import android.os.Bundle;
import cf.th;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class v {
    public static final /* synthetic */ int D = 0;
    public String C;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f31388a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public x f31389b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList f31390c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final q.v f31391d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final LinkedHashMap f31392e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f31393f;

    static {
        new LinkedHashMap();
    }

    public v(j0 j0Var) {
        LinkedHashMap linkedHashMap = k0.f31344b;
        this.f31388a = g.e(j0Var.getClass());
        this.f31390c = new ArrayList();
        this.f31391d = new q.v(0);
        this.f31392e = new LinkedHashMap();
    }

    public final void a(t navDeepLink) {
        kotlin.jvm.internal.m.f(navDeepLink, "navDeepLink");
        ArrayList arrayListF = g.f(this.f31392e, new b0.d(navDeepLink, 18));
        if (arrayListF.isEmpty()) {
            this.f31390c.add(navDeepLink);
            return;
        }
        throw new IllegalArgumentException(("Deep link " + navDeepLink.f31372a + " can't be used to open destination " + this + ".\nFollowing required arguments are missing: " + arrayListF).toString());
    }

    public final Bundle d(Bundle bundle) {
        LinkedHashMap linkedHashMap = this.f31392e;
        if (bundle == null && (linkedHashMap == null || linkedHashMap.isEmpty())) {
            return null;
        }
        Bundle bundle2 = new Bundle();
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            String name = (String) entry.getKey();
            ((f) entry.getValue()).getClass();
            kotlin.jvm.internal.m.f(name, "name");
        }
        if (bundle != null) {
            bundle2.putAll(bundle);
            for (Map.Entry entry2 : linkedHashMap.entrySet()) {
                String name2 = (String) entry2.getKey();
                f fVar = (f) entry2.getValue();
                fVar.getClass();
                h0 h0Var = fVar.f31324a;
                kotlin.jvm.internal.m.f(name2, "name");
                if (!bundle2.containsKey(name2) || bundle2.get(name2) != null) {
                    try {
                        h0Var.a(bundle2, name2);
                    } catch (ClassCastException unused) {
                    }
                }
                StringBuilder sbO = com.google.android.recaptcha.internal.a.o("Wrong argument type for '", name2, "' in argument bundle. ");
                sbO.append(h0Var.b());
                sbO.append(" expected.");
                throw new IllegalArgumentException(sbO.toString().toString());
            }
        }
        return bundle2;
    }

    public final u e(String route) {
        kotlin.jvm.internal.m.f(route, "route");
        Uri uri = Uri.parse("android-app://androidx.navigation/".concat(route));
        kotlin.jvm.internal.m.b(uri);
        Object obj = null;
        ze.f fVar = new ze.f(13, uri, obj, obj);
        return this instanceof x ? ((x) this).i(fVar) : f(fVar);
    }

    public boolean equals(Object obj) {
        boolean z2;
        boolean z8;
        if (this != obj) {
            if (obj != null && (obj instanceof v)) {
                v vVar = (v) obj;
                q.v vVar2 = vVar.f31391d;
                LinkedHashMap linkedHashMap = vVar.f31392e;
                boolean zA = kotlin.jvm.internal.m.a(this.f31390c, vVar.f31390c);
                q.v vVar3 = this.f31391d;
                if (vVar3.g() != vVar2.g()) {
                    z2 = false;
                    break;
                }
                Iterator it = ((rg.a) rg.l.B(new q.w(vVar3))).iterator();
                while (true) {
                    if (!it.hasNext()) {
                        z2 = true;
                        break;
                    }
                    int iIntValue = ((Number) it.next()).intValue();
                    if (!kotlin.jvm.internal.m.a(vVar3.d(iIntValue), vVar2.d(iIntValue))) {
                        z2 = false;
                        break;
                    }
                }
                LinkedHashMap linkedHashMap2 = this.f31392e;
                if (linkedHashMap2.size() != linkedHashMap.size()) {
                    z8 = false;
                    break;
                }
                Iterator it2 = ((Iterable) wf.m.c0(linkedHashMap2.entrySet()).f23461b).iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        z8 = true;
                        break;
                    }
                    Map.Entry entry = (Map.Entry) it2.next();
                    if (!linkedHashMap.containsKey(entry.getKey()) || !kotlin.jvm.internal.m.a(linkedHashMap.get(entry.getKey()), entry.getValue())) {
                        z8 = false;
                        break;
                    }
                }
                if (this.f31393f != vVar.f31393f || !kotlin.jvm.internal.m.a(this.C, vVar.C) || !zA || !z2 || !z8) {
                }
            }
            return false;
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0044  */
    /* JADX WARN: Code duplicated, block: B:52:0x010f  */
    /* JADX WARN: Code duplicated, block: B:53:0x012e  */
    /* JADX WARN: Code duplicated, block: B:59:0x013f  */
    /* JADX WARN: Code duplicated, block: B:61:0x0142 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:63:0x0145  */
    /* JADX WARN: Code duplicated, block: B:66:0x0150  */
    /* JADX WARN: Code duplicated, block: B:68:0x015a  */
    /* JADX WARN: Code duplicated, block: B:69:0x0163  */
    /* JADX WARN: Code duplicated, block: B:77:0x017f  */
    /* JADX WARN: Code duplicated, block: B:80:0x0192  */
    /* JADX WARN: Code duplicated, block: B:82:0x019f  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v4, types: [java.lang.Object, vf.d] */
    /* JADX WARN: Type inference failed for: r18v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Object, r4.t] */
    /* JADX WARN: Type inference failed for: r2v2, types: [android.os.Bundle] */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11, types: [java.util.regex.Matcher] */
    /* JADX WARN: Type inference failed for: r5v18 */
    /* JADX WARN: Type inference failed for: r5v19, types: [java.util.regex.Matcher] */
    /* JADX WARN: Type inference failed for: r5v20, types: [java.util.regex.Matcher] */
    /* JADX WARN: Type inference failed for: r5v23 */
    /* JADX WARN: Type inference failed for: r5v29 */
    /* JADX WARN: Type inference failed for: r5v30 */
    /* JADX WARN: Type inference failed for: r5v31 */
    /* JADX WARN: Type inference failed for: r8v18 */
    /* JADX WARN: Type inference failed for: r8v7 */
    /* JADX WARN: Type inference failed for: r8v8, types: [java.util.regex.Matcher] */
    public u f(ze.f fVar) throws Throwable {
        ArrayList arrayList;
        Throwable th2;
        Object obj;
        Throwable th3;
        String str;
        int size;
        String str2;
        Throwable th4;
        boolean z2;
        u uVar;
        Bundle bundle;
        Pattern pattern;
        ?? Matcher;
        Throwable th5;
        this = this;
        ArrayList arrayList2 = this.f31390c;
        Throwable th6 = null;
        if (arrayList2.isEmpty()) {
            return null;
        }
        int size2 = arrayList2.size();
        u uVar2 = null;
        int i4 = 0;
        while (i4 < size2) {
            int i10 = i4 + 1;
            ?? r7 = (t) arrayList2.get(i4);
            Uri uri = (Uri) fVar.f37296b;
            LinkedHashMap arguments = this.f31392e;
            if (uri != null) {
                r7.getClass();
                kotlin.jvm.internal.m.f(arguments, "arguments");
                Pattern pattern2 = (Pattern) r7.f31375d.getValue();
                ?? Matcher2 = pattern2 != null ? pattern2.matcher(uri.toString()) : th6;
                if (Matcher2 != 0 && Matcher2.matches()) {
                    Bundle bundle2 = new Bundle();
                    if (r7.b(Matcher2, bundle2, arguments) && (!((Boolean) r7.f31376e.getValue()).booleanValue() || r7.c(uri, bundle2, arguments))) {
                        String fragment = uri.getFragment();
                        Pattern pattern3 = (Pattern) r7.f31381k.getValue();
                        ?? Matcher3 = pattern3 != null ? pattern3.matcher(String.valueOf(fragment)) : th6;
                        if (Matcher3 != 0 && Matcher3.matches()) {
                            List list = (List) r7.f31380i.getValue();
                            ArrayList arrayList3 = new ArrayList(wf.n.T(list, 10));
                            int i11 = 0;
                            ?? r10 = Matcher3;
                            th6 = th6;
                            for (Object obj2 : list) {
                                th5 = th6;
                                int i12 = i11 + 1;
                                if (i11 < 0) {
                                    th.N();
                                    throw th5;
                                }
                                String str3 = (String) obj2;
                                String value = Uri.decode(r10.group(i12));
                                ?? r18 = r10;
                                f fVar2 = (f) arguments.get(str3);
                                arrayList = arrayList2;
                                try {
                                    kotlin.jvm.internal.m.e(value, "value");
                                    t.d(bundle2, str3, value, fVar2);
                                    arrayList3.add(vf.r.f34459a);
                                    i11 = i12;
                                    arrayList2 = arrayList;
                                    th6 = th5;
                                    r10 = r18;
                                } catch (IllegalArgumentException unused) {
                                }
                            }
                            arrayList = arrayList2;
                            th5 = th6;
                        } else {
                            arrayList = arrayList2;
                            th5 = th6;
                        }
                        boolean zIsEmpty = g.f(arguments, new s(0, bundle2)).isEmpty();
                        obj = bundle2;
                        th3 = th5;
                        th2 = th5;
                        if (!zIsEmpty) {
                        }
                    } else {
                        arrayList = arrayList2;
                        Throwable th7 = th6;
                        th3 = th7;
                        obj = th7;
                    }
                } else {
                    arrayList = arrayList2;
                    Throwable th8 = th6;
                    th3 = th8;
                    obj = th8;
                }
                str = r7.f31372a;
                if (uri != null) {
                    List<String> requestedPathSegments = uri.getPathSegments();
                    List<String> uriPathSegments = Uri.parse(str).getPathSegments();
                    kotlin.jvm.internal.m.e(requestedPathSegments, "requestedPathSegments");
                    kotlin.jvm.internal.m.e(uriPathSegments, "uriPathSegments");
                    size = wf.m.p0(requestedPathSegments, uriPathSegments).size();
                } else {
                    size = 0;
                }
                str2 = (String) fVar.f37297c;
                th4 = th3;
                if (str2 == null && str2.equals(th4)) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (obj != null) {
                    uVar = new u(this, obj, r7.f31382l, size, z2);
                    if (uVar2 != null || uVar.compareTo(uVar2) > 0) {
                        uVar2 = uVar;
                    }
                } else if (z2) {
                    kotlin.jvm.internal.m.f(arguments, "arguments");
                    bundle = new Bundle();
                    if (uri != null) {
                        pattern = (Pattern) r7.f31375d.getValue();
                        if (pattern != null) {
                            Matcher = pattern.matcher(uri.toString());
                        } else {
                            Matcher = th4;
                        }
                        if (Matcher != 0 && Matcher.matches()) {
                            r7.b(Matcher, bundle, arguments);
                            if (((Boolean) r7.f31376e.getValue()).booleanValue()) {
                                r7.c(uri, bundle, arguments);
                            }
                        }
                    }
                    if (g.f(arguments, new s(1, bundle)).isEmpty()) {
                        uVar = new u(this, obj, r7.f31382l, size, z2);
                        if (uVar2 != null) {
                        }
                        uVar2 = uVar;
                    }
                }
                th6 = th4;
                i4 = i10;
                arrayList2 = arrayList;
            } else {
                arrayList = arrayList2;
                th2 = th6;
            }
            obj = th2;
            th3 = th2;
            str = r7.f31372a;
            if (uri != null) {
                List<String> requestedPathSegments2 = uri.getPathSegments();
                List<String> uriPathSegments2 = Uri.parse(str).getPathSegments();
                kotlin.jvm.internal.m.e(requestedPathSegments2, "requestedPathSegments");
                kotlin.jvm.internal.m.e(uriPathSegments2, "uriPathSegments");
                size = wf.m.p0(requestedPathSegments2, uriPathSegments2).size();
            } else {
                size = 0;
            }
            str2 = (String) fVar.f37297c;
            th4 = th3;
            if (str2 == null) {
                z2 = false;
            } else {
                z2 = false;
            }
            if (obj != null) {
                uVar = new u(this, obj, r7.f31382l, size, z2);
                if (uVar2 != null) {
                }
                uVar2 = uVar;
            } else if (z2) {
                kotlin.jvm.internal.m.f(arguments, "arguments");
                bundle = new Bundle();
                if (uri != null) {
                    pattern = (Pattern) r7.f31375d.getValue();
                    if (pattern != null) {
                        Matcher = pattern.matcher(uri.toString());
                    } else {
                        Matcher = th4;
                    }
                    if (Matcher != 0) {
                        r7.b(Matcher, bundle, arguments);
                        if (((Boolean) r7.f31376e.getValue()).booleanValue()) {
                            r7.c(uri, bundle, arguments);
                        }
                    }
                }
                if (g.f(arguments, new s(1, bundle)).isEmpty()) {
                    uVar = new u(this, obj, r7.f31382l, size, z2);
                    if (uVar2 != null) {
                    }
                    uVar2 = uVar;
                }
            }
            th6 = th4;
            i4 = i10;
            arrayList2 = arrayList;
        }
        return uVar2;
    }

    public int hashCode() {
        int i4 = this.f31393f * 31;
        String str = this.C;
        int iHashCode = i4 + (str != null ? str.hashCode() : 0);
        ArrayList arrayList = this.f31390c;
        int size = arrayList.size();
        int i10 = 0;
        while (i10 < size) {
            Object obj = arrayList.get(i10);
            i10++;
            iHashCode = (((t) obj).f31372a.hashCode() + (iHashCode * 31)) * 961;
        }
        q.v vVar = this.f31391d;
        kotlin.jvm.internal.m.f(vVar, "<this>");
        if (vVar.g() > 0) {
            vVar.h(0).getClass();
            throw new ClassCastException();
        }
        LinkedHashMap linkedHashMap = this.f31392e;
        for (String str2 : linkedHashMap.keySet()) {
            int iD = com.google.android.recaptcha.internal.a.d(iHashCode * 31, 31, str2);
            Object obj2 = linkedHashMap.get(str2);
            iHashCode = iD + (obj2 != null ? obj2.hashCode() : 0);
        }
        return iHashCode;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(getClass().getSimpleName());
        sb2.append("(0x");
        sb2.append(Integer.toHexString(this.f31393f));
        sb2.append(")");
        String str = this.C;
        if (str != null && !sg.k.s0(str)) {
            sb2.append(" route=");
            sb2.append(this.C);
        }
        String string = sb2.toString();
        kotlin.jvm.internal.m.e(string, "sb.toString()");
        return string;
    }
}
