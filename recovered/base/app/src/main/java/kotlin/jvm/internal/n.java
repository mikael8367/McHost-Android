package kotlin.jvm.internal;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public abstract class n implements i, Serializable {
    private final int arity;

    public n(int i4) {
        this.arity = i4;
    }

    @Override // kotlin.jvm.internal.i
    public int getArity() {
        return this.arity;
    }

    public String toString() {
        d0.f26127a.getClass();
        String strA = e0.a(this);
        m.e(strA, "renderLambdaToString(...)");
        return strA;
    }
}
