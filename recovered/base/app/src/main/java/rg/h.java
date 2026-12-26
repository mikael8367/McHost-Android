package rg;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class h implements j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final j f31610a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f31611b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final kg.c f31612c;

    public h(j jVar, boolean z2, kg.c predicate) {
        kotlin.jvm.internal.m.f(predicate, "predicate");
        this.f31610a = jVar;
        this.f31611b = z2;
        this.f31612c = predicate;
    }

    @Override // rg.j
    public final Iterator iterator() {
        return new g(this);
    }
}
