package rg;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class r implements j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final j f31631a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final kg.c f31632b;

    public r(j sequence, kg.c cVar) {
        kotlin.jvm.internal.m.f(sequence, "sequence");
        this.f31631a = sequence;
        this.f31632b = cVar;
    }

    @Override // rg.j
    public final Iterator iterator() {
        return new q(this);
    }
}
