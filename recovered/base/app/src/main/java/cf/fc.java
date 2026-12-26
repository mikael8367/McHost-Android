package cf;

import java.io.File;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class fc extends cg.i implements kg.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3696a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f3697b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ o0 f3698c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ File f3699d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ k9.e f3700e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ fc(k9.e eVar, ag.c cVar, int i4) {
        super(3, cVar);
        this.f3696a = i4;
        this.f3700e = eVar;
    }

    @Override // kg.f
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        o0 o0Var = (o0) obj;
        File file = (File) obj2;
        ag.c cVar = (ag.c) obj3;
        switch (this.f3696a) {
            case 0:
                fc fcVar = new fc(this.f3700e, cVar, 0);
                fcVar.f3698c = o0Var;
                fcVar.f3699d = file;
                return fcVar.invokeSuspend(vf.r.f34459a);
            default:
                fc fcVar2 = new fc(this.f3700e, cVar, 1);
                fcVar2.f3698c = o0Var;
                fcVar2.f3699d = file;
                return fcVar2.invokeSuspend(vf.r.f34459a);
        }
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        switch (this.f3696a) {
            case 0:
                o0 o0Var = this.f3698c;
                File file = this.f3699d;
                bg.a aVar = bg.a.f2840a;
                int i4 = this.f3697b;
                if (i4 == 0) {
                    n5.y(obj);
                    z6 z6Var = (z6) this.f3700e.f25507c;
                    String str = o0Var.f4475a;
                    long j = o0Var.f4477c;
                    a aVar2 = o0Var.f4478d;
                    this.f3698c = null;
                    this.f3699d = null;
                    this.f3697b = 1;
                    if (z6.c(z6Var, str, j, file, aVar2, this) == aVar) {
                        return aVar;
                    }
                } else {
                    if (i4 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    n5.y(obj);
                }
                return vf.r.f34459a;
            default:
                o0 o0Var2 = this.f3698c;
                File file2 = this.f3699d;
                bg.a aVar3 = bg.a.f2840a;
                int i10 = this.f3697b;
                if (i10 == 0) {
                    n5.y(obj);
                    z6 z6Var2 = (z6) this.f3700e.f25507c;
                    String str2 = o0Var2.f4475a;
                    long j10 = o0Var2.f4477c;
                    a aVar4 = o0Var2.f4478d;
                    ab abVar = new ab(14);
                    this.f3698c = null;
                    this.f3699d = null;
                    this.f3697b = 1;
                    if (z6Var2.b(str2, j10, file2, aVar4, abVar, new h2(3, null, 2), this) == aVar3) {
                        return aVar3;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    n5.y(obj);
                }
                return vf.r.f34459a;
        }
    }
}
