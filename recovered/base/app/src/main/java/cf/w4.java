package cf;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class w4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LinkedHashMap f5155a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f5156b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final s4 f5157c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List f5158d;

    public w4(LinkedHashMap linkedHashMap, ArrayList arrayList, s4 s4Var, List conditional) {
        kotlin.jvm.internal.m.f(conditional, "conditional");
        this.f5155a = linkedHashMap;
        this.f5156b = arrayList;
        this.f5157c = s4Var;
        this.f5158d = conditional;
    }

    public final List a() {
        return this.f5158d;
    }

    public final Map b() {
        return this.f5155a;
    }

    public final List c() {
        return this.f5156b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w4)) {
            return false;
        }
        w4 w4Var = (w4) obj;
        return kotlin.jvm.internal.m.a(this.f5155a, w4Var.f5155a) && kotlin.jvm.internal.m.a(this.f5156b, w4Var.f5156b) && kotlin.jvm.internal.m.a(this.f5157c, w4Var.f5157c) && kotlin.jvm.internal.m.a(this.f5158d, w4Var.f5158d);
    }

    public final int hashCode() {
        int iHashCode = (this.f5156b.hashCode() + (this.f5155a.hashCode() * 31)) * 31;
        s4 s4Var = this.f5157c;
        return this.f5158d.hashCode() + ((iHashCode + (s4Var == null ? 0 : s4Var.hashCode())) * 31);
    }

    public final String toString() {
        return "Proof(provided=" + this.f5155a + ", required=" + this.f5156b + ", bundledOrigin=" + this.f5157c + ", conditional=" + this.f5158d + ')';
    }

    public /* synthetic */ w4(LinkedHashMap linkedHashMap, ArrayList arrayList, ArrayList arrayList2, int i4) {
        this(linkedHashMap, arrayList, (s4) null, (i4 & 8) != 0 ? wf.t.f35060a : arrayList2);
    }
}
