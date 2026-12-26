package cf;

import java.io.File;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class ki {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final File f4171a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f4172b;

    public ki(File file, ArrayList arrayList) {
        this.f4171a = file;
        this.f4172b = arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ki)) {
            return false;
        }
        ki kiVar = (ki) obj;
        return this.f4171a.equals(kiVar.f4171a) && this.f4172b.equals(kiVar.f4172b);
    }

    public final int hashCode() {
        return this.f4172b.hashCode() + (this.f4171a.hashCode() * 31);
    }

    public final String toString() {
        return "ServerArgumentFiles(argFile=" + this.f4171a + ", userJvmArgsFiles=" + this.f4172b + ')';
    }
}
