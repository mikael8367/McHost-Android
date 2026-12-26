package yg;

import xg.f1;
import xg.w0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class x extends w0 implements f1 {
    @Override // xg.f1
    public final Object getValue() {
        Integer numValueOf;
        synchronized (this) {
            Object[] objArr = this.D;
            kotlin.jvm.internal.m.c(objArr);
            numValueOf = Integer.valueOf(((Number) objArr[((int) ((this.E + ((long) ((int) ((o() + ((long) this.G)) - this.E)))) - 1)) & (objArr.length - 1)]).intValue());
        }
        return numValueOf;
    }

    public final void v(int i4) {
        synchronized (this) {
            Object[] objArr = this.D;
            kotlin.jvm.internal.m.c(objArr);
            e(Integer.valueOf(((Number) objArr[((int) ((this.E + ((long) ((int) ((o() + ((long) this.G)) - this.E)))) - 1)) & (objArr.length - 1)]).intValue() + i4));
        }
    }
}
