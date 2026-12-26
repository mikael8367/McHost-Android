package df;

import cf.kj;
import cf.n5;
import com.mcdroid.service.ServerService;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class v2 extends cg.i implements kg.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f20237a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ String f20238b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ String f20239c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ServerService f20240d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ xe.g f20241e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v2(ServerService serverService, xe.g gVar, ag.c cVar) {
        super(3, cVar);
        this.f20240d = serverService;
        this.f20241e = gVar;
    }

    @Override // kg.f
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        v2 v2Var = new v2(this.f20240d, this.f20241e, (ag.c) obj3);
        v2Var.f20238b = (String) obj;
        v2Var.f20239c = (String) obj2;
        return v2Var.invokeSuspend(vf.r.f34459a);
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        Object objM;
        String str = this.f20238b;
        String str2 = this.f20239c;
        bg.a aVar = bg.a.f2840a;
        int i4 = this.f20237a;
        ServerService serverService = this.f20240d;
        if (i4 != 0) {
            if (i4 == 1) {
                n5.y(obj);
                objM = obj;
            } else {
                if (i4 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                n5.y(obj);
            }
            return vf.r.f34459a;
        }
        n5.y(obj);
        kj kjVar = serverService.J;
        if (kjVar == null) {
            kotlin.jvm.internal.m.l("serverRepository");
            throw null;
        }
        String str3 = this.f20241e.f35954a;
        this.f20238b = str;
        this.f20239c = str2;
        this.f20237a = 1;
        objM = kjVar.f4173a.m(str3, this);
        if (objM == aVar) {
            return aVar;
        }
        xe.g gVar = (xe.g) objM;
        if (gVar != null) {
            kj kjVar2 = serverService.J;
            if (kjVar2 == null) {
                kotlin.jvm.internal.m.l("serverRepository");
                throw null;
            }
            xe.g gVarA = xe.g.a(gVar, null, 0L, 0L, null, 0, 0, 0, 0, null, null, null, false, false, null, false, 0, str2, null, false, null, null, null, null, null, null, null, null, null, str, null, -524289, 59);
            this.f20238b = null;
            this.f20239c = null;
            this.f20237a = 2;
            if (kjVar2.e(gVarA, this) == aVar) {
                return aVar;
            }
        }
        return vf.r.f34459a;
    }
}
