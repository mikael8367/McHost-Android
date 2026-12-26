package cf;

import java.io.File;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class gd extends cg.i implements kg.c {
    public final /* synthetic */ File C;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f3793a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ od f3794b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ xc f3795c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f3796d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ File f3797e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ a0.j f3798f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gd(od odVar, xc xcVar, boolean z2, File file, a0.j jVar, File file2, ag.c cVar) {
        super(1, cVar);
        this.f3794b = odVar;
        this.f3795c = xcVar;
        this.f3796d = z2;
        this.f3797e = file;
        this.f3798f = jVar;
        this.C = file2;
    }

    @Override // cg.a
    public final ag.c create(ag.c cVar) {
        return new gd(this.f3794b, this.f3795c, this.f3796d, this.f3797e, this.f3798f, this.C, cVar);
    }

    @Override // kg.c
    public final Object invoke(Object obj) {
        return ((gd) create((ag.c) obj)).invokeSuspend(vf.r.f34459a);
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        androidx.room.h hVar;
        bg.a aVar = bg.a.f2840a;
        int i4 = this.f3793a;
        if (i4 == 0) {
            n5.y(obj);
            xc xcVar = this.f3795c;
            String str = xcVar.f5278c;
            if (this.f3796d) {
                hVar = new androidx.room.h(1, df.f3539a, df.class, "url", "url(Ljava/lang/String;)Lokhttp3/HttpUrl;", 0, 7);
            } else {
                hVar = new androidx.room.h(1, yc.f5358a, yc.class, "url", "url(Ljava/lang/String;)Lokhttp3/HttpUrl;", 0, 8);
            }
            fd fdVar = new fd(xcVar, this.f3797e, this.f3798f, this.f3794b, this.C, (ag.c) null);
            this.f3793a = 1;
            List list = od.f4513g;
            od odVar = this.f3794b;
            odVar.getClass();
            if (ug.e0.m(new ld(hVar, str, odVar, fdVar, null), this) == aVar) {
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
