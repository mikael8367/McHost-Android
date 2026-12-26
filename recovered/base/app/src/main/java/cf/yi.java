package cf;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class yi {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f5380a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f5381b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f5382c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f5383d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f5384e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f5385f;

    public yi(boolean z2, String str, boolean z8, boolean z10, boolean z11, String str2) {
        this.f5380a = z2;
        this.f5381b = str;
        this.f5382c = z8;
        this.f5383d = z10;
        this.f5384e = z11;
        this.f5385f = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof yi)) {
            return false;
        }
        yi yiVar = (yi) obj;
        return this.f5380a == yiVar.f5380a && kotlin.jvm.internal.m.a(this.f5381b, yiVar.f5381b) && this.f5382c == yiVar.f5382c && this.f5383d == yiVar.f5383d && this.f5384e == yiVar.f5384e && kotlin.jvm.internal.m.a(this.f5385f, yiVar.f5385f);
    }

    public final int hashCode() {
        int iHashCode = Boolean.hashCode(this.f5380a) * 31;
        String str = this.f5381b;
        int iF = s.f0.f(s.f0.f(s.f0.f((iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31, this.f5382c), 31, this.f5383d), 31, this.f5384e);
        String str2 = this.f5385f;
        return iF + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("ServerPackCreatorStartScriptAnalysis(isRecognizedBootstrapScript=");
        sb2.append(this.f5380a);
        sb2.append(", generatorVersion=");
        sb2.append(this.f5381b);
        sb2.append(", referencesVariablesFile=");
        sb2.append(this.f5382c);
        sb2.append(", downloadsOrInstallsServer=");
        sb2.append(this.f5383d);
        sb2.append(", mayInstallJava=");
        sb2.append(this.f5384e);
        sb2.append(", reason=");
        return l.c.m(sb2, this.f5385f, ')');
    }
}
