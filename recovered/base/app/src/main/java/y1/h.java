package y1;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final kotlin.jvm.internal.n f36395a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final kotlin.jvm.internal.n f36396b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f36397c;

    /* JADX WARN: Multi-variable type inference failed */
    public h(kg.a aVar, kg.a aVar2, boolean z2) {
        this.f36395a = (kotlin.jvm.internal.n) aVar;
        this.f36396b = (kotlin.jvm.internal.n) aVar2;
        this.f36397c = z2;
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [kg.a, kotlin.jvm.internal.n] */
    /* JADX WARN: Type inference failed for: r1v6, types: [kg.a, kotlin.jvm.internal.n] */
    public final String toString() {
        StringBuilder sb2 = new StringBuilder("ScrollAxisRange(value=");
        sb2.append(((Number) this.f36395a.invoke()).floatValue());
        sb2.append(", maxValue=");
        sb2.append(((Number) this.f36396b.invoke()).floatValue());
        sb2.append(", reverseScrolling=");
        return l.c.o(sb2, this.f36397c, ')');
    }
}
