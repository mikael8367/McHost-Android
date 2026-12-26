package cf;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class wk {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f5223a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f5224b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final vk f5225c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List f5226d;

    public wk(int i4, long j, vk vkVar, List list) {
        this.f5223a = i4;
        this.f5224b = j;
        this.f5225c = vkVar;
        this.f5226d = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wk)) {
            return false;
        }
        wk wkVar = (wk) obj;
        return this.f5223a == wkVar.f5223a && this.f5224b == wkVar.f5224b && kotlin.jvm.internal.m.a(this.f5225c, wkVar.f5225c) && kotlin.jvm.internal.m.a(this.f5226d, wkVar.f5226d);
    }

    public final int hashCode() {
        int iG = s.f0.g(Integer.hashCode(this.f5223a) * 31, this.f5224b, 31);
        vk vkVar = this.f5225c;
        int iHashCode = (iG + (vkVar == null ? 0 : vkVar.hashCode())) * 31;
        List list = this.f5226d;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        return "Summary(files=" + this.f5223a + ", bytes=" + this.f5224b + ", origin=" + this.f5225c + ", worlds=" + this.f5226d + ')';
    }
}
