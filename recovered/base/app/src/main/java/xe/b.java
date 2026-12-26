package xe;

import s.f0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f35937a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a f35938b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f35939c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f35940d;

    public b(String text, a aVar) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        long andIncrement = c.f35941a.getAndIncrement();
        kotlin.jvm.internal.m.f(text, "text");
        this.f35937a = text;
        this.f35938b = aVar;
        this.f35939c = jCurrentTimeMillis;
        this.f35940d = andIncrement;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return kotlin.jvm.internal.m.a(this.f35937a, bVar.f35937a) && this.f35938b == bVar.f35938b && this.f35939c == bVar.f35939c && this.f35940d == bVar.f35940d;
    }

    public final int hashCode() {
        return Long.hashCode(this.f35940d) + f0.g((this.f35938b.hashCode() + (this.f35937a.hashCode() * 31)) * 31, this.f35939c, 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("LogLine(text=");
        sb2.append(this.f35937a);
        sb2.append(", level=");
        sb2.append(this.f35938b);
        sb2.append(", timestamp=");
        sb2.append(this.f35939c);
        sb2.append(", id=");
        return f0.p(sb2, this.f35940d, ')');
    }
}
