package ug;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f33606a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final k f33607b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final kg.f f33608c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f33609d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Throwable f33610e;

    public v(Object obj, k kVar, kg.f fVar, Object obj2, Throwable th2) {
        this.f33606a = obj;
        this.f33607b = kVar;
        this.f33608c = fVar;
        this.f33609d = obj2;
        this.f33610e = th2;
    }

    public static v a(v vVar, k kVar, Throwable th2, int i4) {
        Object obj = vVar.f33606a;
        if ((i4 & 2) != 0) {
            kVar = vVar.f33607b;
        }
        k kVar2 = kVar;
        kg.f fVar = vVar.f33608c;
        Object obj2 = vVar.f33609d;
        if ((i4 & 16) != 0) {
            th2 = vVar.f33610e;
        }
        return new v(obj, kVar2, fVar, obj2, th2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v)) {
            return false;
        }
        v vVar = (v) obj;
        return kotlin.jvm.internal.m.a(this.f33606a, vVar.f33606a) && kotlin.jvm.internal.m.a(this.f33607b, vVar.f33607b) && kotlin.jvm.internal.m.a(this.f33608c, vVar.f33608c) && kotlin.jvm.internal.m.a(this.f33609d, vVar.f33609d) && kotlin.jvm.internal.m.a(this.f33610e, vVar.f33610e);
    }

    public final int hashCode() {
        Object obj = this.f33606a;
        int iHashCode = (obj == null ? 0 : obj.hashCode()) * 31;
        k kVar = this.f33607b;
        int iHashCode2 = (iHashCode + (kVar == null ? 0 : kVar.hashCode())) * 31;
        kg.f fVar = this.f33608c;
        int iHashCode3 = (iHashCode2 + (fVar == null ? 0 : fVar.hashCode())) * 31;
        Object obj2 = this.f33609d;
        int iHashCode4 = (iHashCode3 + (obj2 == null ? 0 : obj2.hashCode())) * 31;
        Throwable th2 = this.f33610e;
        return iHashCode4 + (th2 != null ? th2.hashCode() : 0);
    }

    public final String toString() {
        return "CompletedContinuation(result=" + this.f33606a + ", cancelHandler=" + this.f33607b + ", onCancellation=" + this.f33608c + ", idempotentResume=" + this.f33609d + ", cancelCause=" + this.f33610e + ')';
    }

    public /* synthetic */ v(Object obj, k kVar, kg.f fVar, Throwable th2, int i4) {
        this(obj, (i4 & 2) != 0 ? null : kVar, (i4 & 4) != 0 ? null : fVar, (Object) null, (i4 & 16) != 0 ? null : th2);
    }
}
