package cf;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class ti {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f4948a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f4949b;

    public ti(String str, ArrayList arrayList) {
        this.f4948a = str;
        this.f4949b = arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ti)) {
            return false;
        }
        ti tiVar = (ti) obj;
        return this.f4948a.equals(tiVar.f4948a) && this.f4949b.equals(tiVar.f4949b);
    }

    public final int hashCode() {
        return this.f4949b.hashCode() + (this.f4948a.hashCode() * 31);
    }

    public final String toString() {
        return "ScriptLaunchCandidate(argFilePath=" + this.f4948a + ", userJvmArgFilePaths=" + this.f4949b + ')';
    }
}
