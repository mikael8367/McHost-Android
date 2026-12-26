package v;

import cf.n5;
import com.google.android.gms.internal.ads.ow0;
import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class m extends cg.i implements kg.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public kotlin.jvm.internal.z f33762a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public t.i f33763b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f33764c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ float f33765d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ n f33766e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ k1 f33767f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(float f10, n nVar, k1 k1Var, ag.c cVar) {
        super(2, cVar);
        this.f33765d = f10;
        this.f33766e = nVar;
        this.f33767f = k1Var;
    }

    @Override // cg.a
    public final ag.c create(Object obj, ag.c cVar) {
        return new m(this.f33765d, this.f33766e, this.f33767f, cVar);
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) {
        return ((m) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        float f10;
        kotlin.jvm.internal.z zVar;
        t.i iVar;
        Object obj2 = bg.a.f2840a;
        int i4 = this.f33764c;
        if (i4 == 0) {
            n5.y(obj);
            f10 = this.f33765d;
            if (Math.abs(f10) > 1.0f) {
                zVar = new kotlin.jvm.internal.z();
                zVar.f26134a = f10;
                kotlin.jvm.internal.z zVar2 = new kotlin.jvm.internal.z();
                t.i iVarB = t.c.b(28, f10);
                try {
                    n nVar = this.f33766e;
                    t.r rVar = nVar.f33775a;
                    b1.e eVar = new b1.e(zVar2, this.f33767f, zVar, nVar);
                    this.f33762a = zVar;
                    this.f33763b = iVarB;
                    this.f33764c = 1;
                    Object objD = t.c.d(iVarB, new ow0(rVar, t.d1.f32361a, iVarB.f32389b.getValue(), iVarB.f32390c), Long.MIN_VALUE, eVar, this);
                    if (objD != obj2) {
                        objD = vf.r.f34459a;
                    }
                    if (objD == obj2) {
                        return obj2;
                    }
                } catch (CancellationException unused) {
                    iVar = iVarB;
                    zVar.f26134a = ((Number) iVar.f32388a.f32355b.invoke(iVar.f32390c)).floatValue();
                }
                f10 = zVar.f26134a;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            iVar = this.f33763b;
            zVar = this.f33762a;
            try {
                n5.y(obj);
            } catch (CancellationException unused2) {
                zVar.f26134a = ((Number) iVar.f32388a.f32355b.invoke(iVar.f32390c)).floatValue();
            }
            f10 = zVar.f26134a;
        }
        return new Float(f10);
    }
}
