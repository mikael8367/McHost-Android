package yg;

import af.d0;
import ug.e0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class s extends cg.c implements xg.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final xg.h f36646a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ag.h f36647b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f36648c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ag.h f36649d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ag.c f36650e;

    public s(xg.h hVar, ag.h hVar2) {
        super(q.f36644a, ag.i.f965a);
        this.f36646a = hVar;
        this.f36647b = hVar2;
        this.f36648c = ((Number) hVar2.fold(0, new p3.b(8))).intValue();
    }

    @Override // xg.h
    public final Object emit(Object obj, ag.c cVar) {
        try {
            Object objJ = j(cVar, obj);
            return objJ == bg.a.f2840a ? objJ : vf.r.f34459a;
        } catch (Throwable th2) {
            this.f36649d = new n(cVar.getContext(), th2);
            throw th2;
        }
    }

    @Override // cg.a, cg.d
    public final cg.d getCallerFrame() {
        ag.c cVar = this.f36650e;
        if (cVar instanceof cg.d) {
            return (cg.d) cVar;
        }
        return null;
    }

    @Override // cg.c, ag.c
    public final ag.h getContext() {
        ag.h hVar = this.f36649d;
        return hVar == null ? ag.i.f965a : hVar;
    }

    @Override // cg.a
    public final StackTraceElement getStackTraceElement() {
        return null;
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        Throwable thB = vf.i.b(obj);
        if (thB != null) {
            this.f36649d = new n(getContext(), thB);
        }
        ag.c cVar = this.f36650e;
        if (cVar != null) {
            cVar.resumeWith(obj);
        }
        return bg.a.f2840a;
    }

    public final Object j(ag.c cVar, Object obj) {
        ag.h context = cVar.getContext();
        e0.o(context);
        ag.h hVar = this.f36649d;
        if (hVar != context) {
            if (hVar instanceof n) {
                throw new IllegalStateException(sg.l.I("\n            Flow exception transparency is violated:\n                Previous 'emit' call has thrown exception " + ((n) hVar).f36643b + ", but then emission attempt of value '" + obj + "' has been detected.\n                Emissions from 'catch' blocks are prohibited in order to avoid unspecified behaviour, 'Flow.catch' operator can be used instead.\n                For a more detailed explanation, please refer to Flow documentation.\n            ").toString());
            }
            if (((Number) context.fold(0, new d0(this, 17))).intValue() != this.f36648c) {
                throw new IllegalStateException(("Flow invariant is violated:\n\t\tFlow was collected in " + this.f36647b + ",\n\t\tbut emission happened in " + context + ".\n\t\tPlease refer to 'flow' documentation or use 'flowOn' instead").toString());
            }
            this.f36649d = context;
        }
        this.f36650e = cVar;
        kg.f fVar = u.f36652a;
        xg.h hVar2 = this.f36646a;
        kotlin.jvm.internal.m.d(hVar2, "null cannot be cast to non-null type kotlinx.coroutines.flow.FlowCollector<kotlin.Any?>");
        Object objInvoke = fVar.invoke(hVar2, obj, this);
        if (!kotlin.jvm.internal.m.a(objInvoke, bg.a.f2840a)) {
            this.f36650e = null;
        }
        return objInvoke;
    }
}
