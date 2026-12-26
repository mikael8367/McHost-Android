package cf;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class wi {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f5217a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final vi f5218b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final yi f5219c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f5220d;

    public wi(boolean z2, vi viVar, yi yiVar, String str) {
        this.f5217a = z2;
        this.f5218b = viVar;
        this.f5219c = yiVar;
        this.f5220d = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wi)) {
            return false;
        }
        wi wiVar = (wi) obj;
        return this.f5217a == wiVar.f5217a && kotlin.jvm.internal.m.a(this.f5218b, wiVar.f5218b) && kotlin.jvm.internal.m.a(this.f5219c, wiVar.f5219c) && kotlin.jvm.internal.m.a(this.f5220d, wiVar.f5220d);
    }

    public final int hashCode() {
        int iHashCode = Boolean.hashCode(this.f5217a) * 31;
        vi viVar = this.f5218b;
        int iHashCode2 = (iHashCode + (viVar == null ? 0 : viVar.hashCode())) * 31;
        yi yiVar = this.f5219c;
        int iHashCode3 = (iHashCode2 + (yiVar == null ? 0 : yiVar.hashCode())) * 31;
        String str = this.f5220d;
        return iHashCode3 + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("ServerPackCreatorBootstrapAnalysis(isSupported=");
        sb2.append(this.f5217a);
        sb2.append(", variablesAnalysis=");
        sb2.append(this.f5218b);
        sb2.append(", startScriptAnalysis=");
        sb2.append(this.f5219c);
        sb2.append(", reason=");
        return l.c.m(sb2, this.f5220d, ')');
    }
}
