package cf;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class mi {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f4351a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f4352b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ni f4353c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f4354d;

    public mi(boolean z2, String str, ni niVar, String message) {
        kotlin.jvm.internal.m.f(message, "message");
        this.f4351a = z2;
        this.f4352b = str;
        this.f4353c = niVar;
        this.f4354d = message;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof mi)) {
            return false;
        }
        mi miVar = (mi) obj;
        return this.f4351a == miVar.f4351a && kotlin.jvm.internal.m.a(this.f4352b, miVar.f4352b) && kotlin.jvm.internal.m.a(this.f4353c, miVar.f4353c) && kotlin.jvm.internal.m.a(this.f4354d, miVar.f4354d);
    }

    public final int hashCode() {
        int iHashCode = Boolean.hashCode(this.f4351a) * 31;
        String str = this.f4352b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        ni niVar = this.f4353c;
        return this.f4354d.hashCode() + ((iHashCode2 + (niVar != null ? niVar.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("ServerFolderAnalysis(isSupported=");
        sb2.append(this.f4351a);
        sb2.append(", selectedJarRelativePath=");
        sb2.append(this.f4352b);
        sb2.append(", jarAnalysis=");
        sb2.append(this.f4353c);
        sb2.append(", message=");
        return l.c.m(sb2, this.f4354d, ')');
    }
}
