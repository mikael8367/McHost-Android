package ef;

import cf.n5;
import gf.l2;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class f0 extends cg.i implements kg.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ z1 f20950a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f20951b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ l2 f20952c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f20953d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f20954e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ l0.t0 f20955f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f0(z1 z1Var, boolean z2, l2 l2Var, boolean z8, String str, l0.t0 t0Var, ag.c cVar) {
        super(2, cVar);
        this.f20950a = z1Var;
        this.f20951b = z2;
        this.f20952c = l2Var;
        this.f20953d = z8;
        this.f20954e = str;
        this.f20955f = t0Var;
    }

    @Override // cg.a
    public final ag.c create(Object obj, ag.c cVar) {
        return new f0(this.f20950a, this.f20951b, this.f20952c, this.f20953d, this.f20954e, this.f20955f, cVar);
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) {
        f0 f0Var = (f0) create((ug.c0) obj, (ag.c) obj2);
        vf.r rVar = vf.r.f34459a;
        f0Var.invokeSuspend(rVar);
        return rVar;
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        String str;
        bg.a aVar = bg.a.f2840a;
        n5.y(obj);
        this.f20950a.g();
        float f10 = h0.f20976a;
        if (!((Boolean) this.f20955f.getValue()).booleanValue() && !this.f20951b) {
            if (this.f20953d) {
                str = "offer_slots_shown";
            } else {
                str = this.f20954e != null ? "offer_nudge_shown" : "offer_keep_playing_shown";
            }
            this.f20952c.W(str);
        }
        return vf.r.f34459a;
    }
}
