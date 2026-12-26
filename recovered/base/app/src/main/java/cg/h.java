package cg;

import kotlin.jvm.internal.d0;
import kotlin.jvm.internal.e0;
import kotlin.jvm.internal.m;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public abstract class h extends g implements kotlin.jvm.internal.i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f5470a;

    public h(int i4, ag.c cVar) {
        super(cVar);
        this.f5470a = i4;
    }

    @Override // kotlin.jvm.internal.i
    public final int getArity() {
        return this.f5470a;
    }

    @Override // cg.a
    public final String toString() {
        if (getCompletion() != null) {
            return super.toString();
        }
        d0.f26127a.getClass();
        String strA = e0.a(this);
        m.e(strA, "renderLambdaToString(...)");
        return strA;
    }
}
