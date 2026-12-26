package hf;

import android.content.Context;
import androidx.lifecycle.o;
import androidx.lifecycle.p;
import androidx.lifecycle.v;
import cf.n5;
import df.i3;
import l0.t0;
import qf.a3;
import ug.c0;
import vf.r;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class k extends cg.i implements kg.e {
    public final /* synthetic */ Context C;
    public final /* synthetic */ boolean D;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f23417a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ xe.i f23418b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f23419c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f23420d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ v f23421e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ t0 f23422f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(xe.i iVar, boolean z2, boolean z8, v vVar, t0 t0Var, Context context, boolean z10, ag.c cVar) {
        super(2, cVar);
        this.f23418b = iVar;
        this.f23419c = z2;
        this.f23420d = z8;
        this.f23421e = vVar;
        this.f23422f = t0Var;
        this.C = context;
        this.D = z10;
    }

    @Override // cg.a
    public final ag.c create(Object obj, ag.c cVar) {
        return new k(this.f23418b, this.f23419c, this.f23420d, this.f23421e, this.f23422f, this.C, this.D, cVar);
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) {
        return ((k) create((c0) obj, (ag.c) obj2)).invokeSuspend(r.f34459a);
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        bg.a aVar = bg.a.f2840a;
        int i4 = this.f23417a;
        r rVar = r.f34459a;
        if (i4 != 0) {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            n5.y(obj);
            return rVar;
        }
        n5.y(obj);
        xe.i state = this.f23418b;
        kotlin.jvm.internal.m.f(state, "state");
        if (state == xe.i.f35980a && !this.f23419c && ((a3) this.f23422f.getValue()) == null && this.f23420d) {
            p lifecycle = this.f23421e.getLifecycle();
            i3 i3Var = new i3(this.C, this.D, null, 1);
            this.f23417a = 1;
            if (androidx.lifecycle.t0.k(lifecycle, o.f1482e, i3Var, this) == aVar) {
                return aVar;
            }
        }
        return rVar;
    }
}
