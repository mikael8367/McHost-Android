package ef;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f21016a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List f21017b;

    public l(ArrayList arrayList, List list, int i4) {
        int i10 = i4 & 1;
        wf.t tVar = wf.t.f35060a;
        List list2 = i10 != 0 ? tVar : arrayList;
        list = (i4 & 2) != 0 ? tVar : list;
        this.f21016a = list2;
        this.f21017b = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        return kotlin.jvm.internal.m.a(this.f21016a, lVar.f21016a) && kotlin.jvm.internal.m.a(this.f21017b, lVar.f21017b);
    }

    public final int hashCode() {
        return this.f21017b.hashCode() + (this.f21016a.hashCode() * 31);
    }

    public final String toString() {
        return "PassOffer(mainPasses=" + this.f21016a + ", extraPasses=" + this.f21017b + ')';
    }
}
