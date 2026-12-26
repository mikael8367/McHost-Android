package u;

import cf.n5;
import com.google.android.gms.internal.ads.w00;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class p extends cg.i implements kg.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public w.m f33147a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f33148b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ kg.a f33149c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f33150d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ w.k f33151e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ w00 f33152f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(kg.a aVar, long j, w.k kVar, w00 w00Var, ag.c cVar) {
        super(2, cVar);
        this.f33149c = aVar;
        this.f33150d = j;
        this.f33151e = kVar;
        this.f33152f = w00Var;
    }

    @Override // cg.a
    public final ag.c create(Object obj, ag.c cVar) {
        return new p(this.f33149c, this.f33150d, this.f33151e, this.f33152f, cVar);
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) {
        return ((p) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        w.m mVar;
        bg.a aVar = bg.a.f2840a;
        int i4 = this.f33148b;
        if (i4 == 0) {
            n5.y(obj);
            if (((Boolean) this.f33149c.invoke()).booleanValue()) {
                long j = v.f33173a;
                this.f33148b = 1;
                if (ug.e0.n(j, this) != aVar) {
                }
            }
            return aVar;
        }
        if (i4 == 1) {
            n5.y(obj);
        } else {
            if (i4 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            mVar = this.f33147a;
            n5.y(obj);
        }
        this.f33152f.f14026c = mVar;
        return vf.r.f34459a;
        w.m mVar2 = new w.m(this.f33150d);
        this.f33147a = mVar2;
        this.f33148b = 2;
        if (this.f33151e.a(mVar2, this) != aVar) {
            mVar = mVar2;
            this.f33152f.f14026c = mVar;
            return vf.r.f34459a;
        }
        return aVar;
    }
}
