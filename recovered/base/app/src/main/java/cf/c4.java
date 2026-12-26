package cf;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class c4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Set f3357a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final LinkedHashSet f3358b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final LinkedHashSet f3359c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Set f3360d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final LinkedHashSet f3361e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ArrayList f3362f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f3363g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Object f3364h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final LinkedHashMap f3365i;
    public final LinkedHashMap j;

    public c4(Set set, LinkedHashSet linkedHashSet, LinkedHashSet linkedHashSet2, Set set2, LinkedHashSet linkedHashSet3, ArrayList arrayList, long j, Set set3, LinkedHashMap linkedHashMap, LinkedHashMap linkedHashMap2) {
        this.f3357a = set;
        this.f3358b = linkedHashSet;
        this.f3359c = linkedHashSet2;
        this.f3360d = set2;
        this.f3361e = linkedHashSet3;
        this.f3362f = arrayList;
        this.f3363g = j;
        this.f3364h = set3;
        this.f3365i = linkedHashMap;
        this.j = linkedHashMap2;
    }

    public final Set a() {
        return this.f3359c;
    }

    public final Set b() {
        return this.f3360d;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, java.util.Set] */
    public final Set c() {
        return this.f3364h;
    }

    public final Set d() {
        return this.f3358b;
    }

    public final Map e() {
        return this.f3365i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c4)) {
            return false;
        }
        c4 c4Var = (c4) obj;
        return this.f3357a.equals(c4Var.f3357a) && this.f3358b.equals(c4Var.f3358b) && this.f3359c.equals(c4Var.f3359c) && this.f3360d.equals(c4Var.f3360d) && this.f3361e.equals(c4Var.f3361e) && this.f3362f.equals(c4Var.f3362f) && this.f3363g == c4Var.f3363g && this.f3364h.equals(c4Var.f3364h) && this.f3365i.equals(c4Var.f3365i) && this.j.equals(c4Var.j);
    }

    public final Set f() {
        return this.f3357a;
    }

    public final Map g() {
        return this.j;
    }

    public final Set h() {
        return this.f3361e;
    }

    public final int hashCode() {
        return this.j.hashCode() + ((this.f3365i.hashCode() + ((this.f3364h.hashCode() + s.f0.g((this.f3362f.hashCode() + ((this.f3361e.hashCode() + ((this.f3360d.hashCode() + ((this.f3359c.hashCode() + ((this.f3358b.hashCode() + (this.f3357a.hashCode() * 31)) * 31)) * 31)) * 31)) * 31)) * 31, this.f3363g, 31)) * 31)) * 31);
    }

    public final String toString() {
        return "Graph(required=" + this.f3357a + ", provided=" + this.f3358b + ", declared=" + this.f3359c + ", disabledIds=" + this.f3360d + ", wildcardRequired=" + this.f3361e + ", javaRequirements=" + this.f3362f + ", expandedBytes=" + this.f3363g + ", matchedDisabledRequired=" + this.f3364h + ", providedVersions=" + this.f3365i + ", requiredPredicates=" + this.j + ')';
    }
}
