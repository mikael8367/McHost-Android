package j0;

import com.google.android.gms.internal.p000firebaseauthapi.j7;
import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class r extends cg.i implements kg.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24498a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f24499b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f24500c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Serializable f24501d;

    public /* synthetic */ r(int i4, ag.c cVar) {
        super(i4, cVar);
    }

    /* JADX WARN: Type inference failed for: r4v5, types: [java.io.Serializable, java.lang.Object[]] */
    @Override // kg.f
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        switch (this.f24498a) {
            case 0:
                return new r((j7) this.f24500c, (v.c) this.f24501d, (ag.c) obj3).invokeSuspend(vf.r.f34459a);
            default:
                r rVar = new r(3, (ag.c) obj3);
                rVar.f24500c = (xg.h) obj;
                rVar.f24501d = (Object[]) obj2;
                return rVar.invokeSuspend(vf.r.f34459a);
        }
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        w5.c cVar;
        w5.c cVar2;
        switch (this.f24498a) {
            case 0:
                bg.a aVar = bg.a.f2840a;
                int i4 = this.f24499b;
                if (i4 == 0) {
                    cf.n5.y(obj);
                    s sVar = (s) ((j7) this.f24500c).f16542b;
                    v.c cVar3 = (v.c) this.f24501d;
                    this.f24499b = 1;
                    if (cVar3.invoke(sVar, this) == aVar) {
                        return aVar;
                    }
                } else {
                    if (i4 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    cf.n5.y(obj);
                }
                return vf.r.f34459a;
            default:
                bg.a aVar2 = bg.a.f2840a;
                int i10 = this.f24499b;
                if (i10 == 0) {
                    cf.n5.y(obj);
                    xg.h hVar = (xg.h) this.f24500c;
                    w5.c[] cVarArr = (w5.c[]) ((Object[]) this.f24501d);
                    int length = cVarArr.length;
                    int i11 = 0;
                    while (true) {
                        cVar = w5.a.f34719a;
                        if (i11 < length) {
                            cVar2 = cVarArr[i11];
                            if (kotlin.jvm.internal.m.a(cVar2, cVar)) {
                                i11++;
                            }
                        } else {
                            cVar2 = null;
                        }
                    }
                    if (cVar2 != null) {
                        cVar = cVar2;
                    }
                    this.f24499b = 1;
                    if (hVar.emit(cVar, this) == aVar2) {
                        return aVar2;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    cf.n5.y(obj);
                }
                return vf.r.f34459a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(j7 j7Var, v.c cVar, ag.c cVar2) {
        super(3, cVar2);
        this.f24500c = j7Var;
        this.f24501d = cVar;
    }
}
