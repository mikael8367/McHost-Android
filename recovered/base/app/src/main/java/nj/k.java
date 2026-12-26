package nj;

import bb.m;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public abstract class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final bj.a f28500a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final bj.a f28501b;

    public k(bj.a aVar, bj.a aVar2) {
        if (aVar == null || aVar2 == null) {
            throw new m("Token requires marks.", 1);
        }
        this.f28500a = aVar;
        this.f28501b = aVar2;
    }

    public abstract int a();
}
