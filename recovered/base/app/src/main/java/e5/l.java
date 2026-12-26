package e5;

import ea.z;
import java.util.AbstractSet;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.m;
import wf.t;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f20716a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f20717b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Set f20718c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Set f20719d;

    public l(String str, Map map, AbstractSet foreignKeys, AbstractSet abstractSet) {
        m.f(foreignKeys, "foreignKeys");
        this.f20716a = str;
        this.f20717b = map;
        this.f20718c = foreignKeys;
        this.f20719d = abstractSet;
    }

    public static final l a(i5.c cVar, String str) {
        return z.o(new j5.a(cVar), str);
    }

    public final boolean equals(Object obj) {
        Set set;
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        if (!this.f20716a.equals(lVar.f20716a) || !this.f20717b.equals(lVar.f20717b) || !m.a(this.f20718c, lVar.f20718c)) {
            return false;
        }
        Set set2 = this.f20719d;
        if (set2 == null || (set = lVar.f20719d) == null) {
            return true;
        }
        return set2.equals(set);
    }

    public final int hashCode() {
        return this.f20718c.hashCode() + ((this.f20717b.hashCode() + (this.f20716a.hashCode() * 31)) * 31);
    }

    /* JADX WARN: Type inference failed for: r1v3, types: [java.lang.Object, java.util.Map] */
    public final String toString() {
        StringBuilder sb2 = new StringBuilder("\n            |TableInfo {\n            |    name = '");
        sb2.append(this.f20716a);
        sb2.append("',\n            |    columns = {");
        sb2.append(f9.f.i(wf.m.H0(this.f20717b.values(), new a2.f(4))));
        sb2.append("\n            |    foreignKeys = {");
        sb2.append(f9.f.i(this.f20718c));
        sb2.append("\n            |    indices = {");
        Set set = this.f20719d;
        sb2.append(f9.f.i(set != null ? wf.m.H0(set, new a2.f(5)) : t.f35060a));
        sb2.append("\n            |}\n        ");
        return sg.l.J(sb2.toString());
    }
}
