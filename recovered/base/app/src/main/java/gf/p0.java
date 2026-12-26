package gf;

import cf.n5;
import cf.yk;
import cf.z3;
import java.io.File;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class p0 extends cg.i implements kg.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f22690a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ xe.g f22691b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ File f22692c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p0(boolean z2, xe.g gVar, File file, ag.c cVar) {
        super(2, cVar);
        this.f22690a = z2;
        this.f22691b = gVar;
        this.f22692c = file;
    }

    @Override // cg.a
    public final ag.c create(Object obj, ag.c cVar) {
        return new p0(this.f22690a, this.f22691b, this.f22692c, cVar);
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) {
        return ((p0) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        bg.a aVar = bg.a.f2840a;
        n5.y(obj);
        ag.h context = getContext();
        boolean z2 = this.f22690a;
        File file = this.f22692c;
        xe.g gVar = this.f22691b;
        if (z2) {
            return cf.d.F0(gVar, file, new z3(18, context));
        }
        sg.i iVar = yk.f5393a;
        z7.e0.o(gVar, yk.h(file, new z3(19, context)));
        return vf.r.f34459a;
    }
}
