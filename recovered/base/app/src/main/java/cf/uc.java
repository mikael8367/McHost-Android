package cf;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class uc {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f5013a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final tc f5014b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f5015c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f5016d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f5017e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f5018f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Map f5019g;

    public uc(String serverId, tc phase, long j, long j10, String str, String str2, Map map) {
        kotlin.jvm.internal.m.f(serverId, "serverId");
        kotlin.jvm.internal.m.f(phase, "phase");
        this.f5013a = serverId;
        this.f5014b = phase;
        this.f5015c = j;
        this.f5016d = j10;
        this.f5017e = str;
        this.f5018f = str2;
        this.f5019g = map;
    }

    public final tc a() {
        return this.f5014b;
    }

    public final long b() {
        return this.f5016d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof uc)) {
            return false;
        }
        uc ucVar = (uc) obj;
        return kotlin.jvm.internal.m.a(this.f5013a, ucVar.f5013a) && this.f5014b == ucVar.f5014b && this.f5015c == ucVar.f5015c && this.f5016d == ucVar.f5016d && kotlin.jvm.internal.m.a(this.f5017e, ucVar.f5017e) && kotlin.jvm.internal.m.a(this.f5018f, ucVar.f5018f) && kotlin.jvm.internal.m.a(this.f5019g, ucVar.f5019g);
    }

    public final int hashCode() {
        int iG = s.f0.g(s.f0.g((this.f5014b.hashCode() + (this.f5013a.hashCode() * 31)) * 31, this.f5015c, 31), this.f5016d, 31);
        String str = this.f5017e;
        int iHashCode = (iG + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f5018f;
        return this.f5019g.hashCode() + ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31);
    }

    public final String toString() {
        return "PackProgress(serverId=" + this.f5013a + ", phase=" + this.f5014b + ", bytes=" + this.f5015c + ", total=" + this.f5016d + ", message=" + this.f5017e + ", failureCode=" + this.f5018f + ", failureDetails=" + this.f5019g + ')';
    }

    public /* synthetic */ uc(String str, tc tcVar, String str2) {
        this(str, tcVar, 0L, 0L, str2, null, wf.u.f35061a);
    }
}
