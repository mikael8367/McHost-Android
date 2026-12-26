package rg;

import java.util.Iterator;
import lf.e4;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class i implements j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final j f31613a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final kg.c f31614b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final e4 f31615c;

    public i(j sequence, kg.c cVar, e4 e4Var) {
        kotlin.jvm.internal.m.f(sequence, "sequence");
        this.f31613a = sequence;
        this.f31614b = cVar;
        this.f31615c = e4Var;
    }

    @Override // rg.j
    public final Iterator iterator() {
        return new g(this);
    }
}
