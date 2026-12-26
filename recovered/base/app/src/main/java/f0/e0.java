package f0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class e0 implements p, kotlin.jvm.internal.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ kg.a f21296a;

    public e0(kg.a aVar) {
        this.f21296a = aVar;
    }

    @Override // f0.p
    public final /* synthetic */ long a() {
        return ((c1.c) this.f21296a.invoke()).f2940a;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof p) || !(obj instanceof kotlin.jvm.internal.h)) {
            return false;
        }
        return kotlin.jvm.internal.m.a(this.f21296a, ((kotlin.jvm.internal.h) obj).getFunctionDelegate());
    }

    @Override // kotlin.jvm.internal.h
    public final vf.a getFunctionDelegate() {
        return this.f21296a;
    }

    public final int hashCode() {
        return this.f21296a.hashCode();
    }
}
