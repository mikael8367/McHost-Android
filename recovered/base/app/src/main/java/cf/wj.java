package cf;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class wj {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ni f5221a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f5222b;

    public wj(ni jarAnalysis, String selectedJarRelativePath) {
        kotlin.jvm.internal.m.f(jarAnalysis, "jarAnalysis");
        kotlin.jvm.internal.m.f(selectedJarRelativePath, "selectedJarRelativePath");
        this.f5221a = jarAnalysis;
        this.f5222b = selectedJarRelativePath;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wj)) {
            return false;
        }
        wj wjVar = (wj) obj;
        return kotlin.jvm.internal.m.a(this.f5221a, wjVar.f5221a) && kotlin.jvm.internal.m.a(this.f5222b, wjVar.f5222b);
    }

    public final int hashCode() {
        return this.f5222b.hashCode() + (this.f5221a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("StoredServerContentImport(jarAnalysis=");
        sb2.append(this.f5221a);
        sb2.append(", selectedJarRelativePath=");
        return l.c.m(sb2, this.f5222b, ')');
    }
}
