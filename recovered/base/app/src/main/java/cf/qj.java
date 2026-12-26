package cf;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class qj {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final u8 f4717a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f4718b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f4719c;

    public qj(u8 source, String projectId, String slug) {
        kotlin.jvm.internal.m.f(source, "source");
        kotlin.jvm.internal.m.f(projectId, "projectId");
        kotlin.jvm.internal.m.f(slug, "slug");
        this.f4717a = source;
        this.f4718b = projectId;
        this.f4719c = slug;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qj)) {
            return false;
        }
        qj qjVar = (qj) obj;
        return this.f4717a == qjVar.f4717a && kotlin.jvm.internal.m.a(this.f4718b, qjVar.f4718b) && kotlin.jvm.internal.m.a(this.f4719c, qjVar.f4719c);
    }

    public final int hashCode() {
        return this.f4719c.hashCode() + com.google.android.recaptcha.internal.a.d(this.f4717a.hashCode() * 31, 31, this.f4718b);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("SourceReference(source=");
        sb2.append(this.f4717a);
        sb2.append(", projectId=");
        sb2.append(this.f4718b);
        sb2.append(", slug=");
        return l.c.m(sb2, this.f4719c, ')');
    }
}
