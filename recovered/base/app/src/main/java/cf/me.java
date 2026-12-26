package cf;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class me {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ek f4337a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f4338b;

    public me(ek ekVar) {
        this.f4337a = ekVar;
        this.f4338b = null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof me)) {
            return false;
        }
        me meVar = (me) obj;
        return this.f4337a == meVar.f4337a && kotlin.jvm.internal.m.a(this.f4338b, meVar.f4338b);
    }

    public final int hashCode() {
        int iHashCode = this.f4337a.hashCode() * 31;
        String str = this.f4338b;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("PluginUpdate(status=");
        sb2.append(this.f4337a);
        sb2.append(", version=");
        return l.c.m(sb2, this.f4338b, ')');
    }

    public me(ek ekVar, String str) {
        this.f4337a = ekVar;
        this.f4338b = str;
    }
}
