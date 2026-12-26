package cf;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class yj {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f5386a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f5387b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f5388c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f5389d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f5390e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final xj f5391f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f5392g;

    public yj(String str, String str2, String str3, long j, long j10, xj contentKind, String str4) {
        kotlin.jvm.internal.m.f(contentKind, "contentKind");
        this.f5386a = str;
        this.f5387b = str2;
        this.f5388c = str3;
        this.f5389d = j;
        this.f5390e = j10;
        this.f5391f = contentKind;
        this.f5392g = str4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof yj)) {
            return false;
        }
        yj yjVar = (yj) obj;
        return kotlin.jvm.internal.m.a(this.f5386a, yjVar.f5386a) && kotlin.jvm.internal.m.a(this.f5387b, yjVar.f5387b) && kotlin.jvm.internal.m.a(this.f5388c, yjVar.f5388c) && this.f5389d == yjVar.f5389d && this.f5390e == yjVar.f5390e && this.f5391f == yjVar.f5391f && kotlin.jvm.internal.m.a(this.f5392g, yjVar.f5392g);
    }

    public final int hashCode() {
        return this.f5392g.hashCode() + ((this.f5391f.hashCode() + s.f0.g(s.f0.g(com.google.android.recaptcha.internal.a.d(com.google.android.recaptcha.internal.a.d(this.f5386a.hashCode() * 31, 31, this.f5387b), 31, this.f5388c), this.f5389d, 31), this.f5390e, 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("StoredServerJar(fileName=");
        sb2.append(this.f5386a);
        sb2.append(", displayName=");
        sb2.append(this.f5387b);
        sb2.append(", minecraftVersion=");
        sb2.append(this.f5388c);
        sb2.append(", sizeBytes=");
        sb2.append(this.f5389d);
        sb2.append(", lastModified=");
        sb2.append(this.f5390e);
        sb2.append(", contentKind=");
        sb2.append(this.f5391f);
        sb2.append(", fileExtension=");
        return l.c.m(sb2, this.f5392g, ')');
    }
}
