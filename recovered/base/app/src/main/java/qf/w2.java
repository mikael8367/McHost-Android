package qf;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class w2 implements z2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f31087a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f31088b;

    public w2(int i4, String debugMessage) {
        kotlin.jvm.internal.m.f(debugMessage, "debugMessage");
        this.f31087a = i4;
        this.f31088b = debugMessage;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w2)) {
            return false;
        }
        w2 w2Var = (w2) obj;
        return this.f31087a == w2Var.f31087a && kotlin.jvm.internal.m.a(this.f31088b, w2Var.f31088b);
    }

    public final int hashCode() {
        return this.f31088b.hashCode() + (Integer.hashCode(this.f31087a) * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Failed(code=");
        sb2.append(this.f31087a);
        sb2.append(", debugMessage=");
        return l.c.m(sb2, this.f31088b, ')');
    }
}
