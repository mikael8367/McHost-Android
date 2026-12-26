package cf;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class kb extends cg.i implements kg.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f4141a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ long f4142b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ long f4143c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kg.h f4144d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f4145e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ List f4146f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kb(kg.h hVar, int i4, List list, ag.c cVar) {
        super(3, cVar);
        this.f4144d = hVar;
        this.f4145e = i4;
        this.f4146f = list;
    }

    @Override // kg.f
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        long jLongValue = ((Number) obj).longValue();
        long jLongValue2 = ((Number) obj2).longValue();
        int i4 = this.f4145e;
        List list = this.f4146f;
        kb kbVar = new kb(this.f4144d, i4, list, (ag.c) obj3);
        kbVar.f4142b = jLongValue;
        kbVar.f4143c = jLongValue2;
        return kbVar.invokeSuspend(vf.r.f34459a);
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        long j = this.f4142b;
        long j10 = this.f4143c;
        bg.a aVar = bg.a.f2840a;
        int i4 = this.f4141a;
        if (i4 == 0) {
            n5.y(obj);
            tc tcVar = tc.C;
            Long l10 = new Long(j);
            Long l11 = new Long(j10);
            String str = "Downloading server files " + (this.f4145e + 1) + " / " + this.f4146f.size();
            this.f4142b = j;
            this.f4143c = j10;
            this.f4141a = 1;
            if (this.f4144d.a(tcVar, l10, l11, str, this) == aVar) {
                return aVar;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            n5.y(obj);
        }
        return vf.r.f34459a;
    }
}
