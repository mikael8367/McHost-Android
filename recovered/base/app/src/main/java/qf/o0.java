package qf;

import android.app.Activity;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class o0 extends cg.i implements kg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f30857a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f30858b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ r0 f30859c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Activity f30860d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ o0(r0 r0Var, Activity activity, ag.c cVar, int i4) {
        super(1, cVar);
        this.f30857a = i4;
        this.f30859c = r0Var;
        this.f30860d = activity;
    }

    @Override // cg.a
    public final ag.c create(ag.c cVar) {
        switch (this.f30857a) {
            case 0:
                return new o0(this.f30859c, this.f30860d, cVar, 0);
            default:
                return new o0(this.f30859c, this.f30860d, cVar, 1);
        }
    }

    @Override // kg.c
    public final Object invoke(Object obj) {
        ag.c cVar = (ag.c) obj;
        switch (this.f30857a) {
            case 0:
                break;
        }
        return ((o0) create(cVar)).invokeSuspend(vf.r.f34459a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0051, code lost:
    
        if (r11 == null) goto L22;
     */
    @Override // cg.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r11) throws java.lang.Exception {
        /*
            Method dump skipped, instruction units count: 406
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: qf.o0.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
