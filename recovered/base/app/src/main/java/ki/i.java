package ki;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class i {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final i f26094e = new i(null, false, null, false);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final h f26095a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f26096b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final h f26097c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f26098d;

    public i(h hVar, boolean z2, h hVar2, boolean z8) {
        this.f26095a = hVar;
        this.f26096b = z2;
        this.f26097c = hVar2;
        this.f26098d = z8;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        h hVar = iVar.f26097c;
        h hVar2 = iVar.f26095a;
        h hVar3 = this.f26095a;
        if (hVar3 != null) {
            if (!hVar3.equals(hVar2)) {
                return false;
            }
        } else if (hVar2 != null) {
            return false;
        }
        if (this.f26096b != iVar.f26096b) {
            return false;
        }
        h hVar4 = this.f26097c;
        if (hVar4 != null) {
            if (!hVar4.equals(hVar)) {
                return false;
            }
        } else if (hVar != null) {
            return false;
        }
        return this.f26098d == iVar.f26098d;
    }

    public final int hashCode() {
        h hVar = this.f26095a;
        int iHashCode = (hVar == null ? 14 : hVar.hashCode() + 13) * (this.f26096b ? 1 : 2);
        h hVar2 = this.f26097c;
        return (hVar2 == null ? iHashCode - 3 : iHashCode - hVar2.hashCode()) * (this.f26098d ? 2 : 3);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f26096b ? '[' : '(');
        h hVar = this.f26095a;
        if (hVar != null) {
            sb2.append(hVar.toString());
        }
        sb2.append(',');
        h hVar2 = this.f26097c;
        if (hVar2 != null) {
            sb2.append(hVar2.toString());
        }
        sb2.append(this.f26098d ? ']' : ')');
        return sb2.toString();
    }
}
