package cf;

import java.io.File;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class qi {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final File f4714a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final lj f4715b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f4716c;

    public qi(File file, lj ljVar, String str) {
        this.f4714a = file;
        this.f4715b = ljVar;
        this.f4716c = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qi)) {
            return false;
        }
        qi qiVar = (qi) obj;
        return kotlin.jvm.internal.m.a(this.f4714a, qiVar.f4714a) && this.f4715b == qiVar.f4715b && kotlin.jvm.internal.m.a(this.f4716c, qiVar.f4716c);
    }

    public final int hashCode() {
        File file = this.f4714a;
        int iHashCode = (this.f4715b.hashCode() + ((file == null ? 0 : file.hashCode()) * 31)) * 31;
        String str = this.f4716c;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("FileArgFileResolution(file=");
        sb2.append(this.f4714a);
        sb2.append(", software=");
        sb2.append(this.f4715b);
        sb2.append(", unsupportedMessage=");
        return l.c.m(sb2, this.f4716c, ')');
    }
}
