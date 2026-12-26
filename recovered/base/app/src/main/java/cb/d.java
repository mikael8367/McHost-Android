package cb;

import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class d implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3098a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ g f3099b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Runnable f3100c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f3101d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f3102e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ TimeUnit f3103f;

    public /* synthetic */ d(g gVar, Runnable runnable, long j, long j10, TimeUnit timeUnit, int i4) {
        this.f3098a = i4;
        this.f3099b = gVar;
        this.f3100c = runnable;
        this.f3101d = j;
        this.f3102e = j10;
        this.f3103f = timeUnit;
    }

    @Override // cb.h
    public final ScheduledFuture b(xc.c cVar) {
        switch (this.f3098a) {
            case 0:
                g gVar = this.f3099b;
                return gVar.f3113b.scheduleAtFixedRate(new e(gVar, this.f3100c, cVar, 0), this.f3101d, this.f3102e, this.f3103f);
            default:
                g gVar2 = this.f3099b;
                return gVar2.f3113b.scheduleWithFixedDelay(new e(gVar2, this.f3100c, cVar, 2), this.f3101d, this.f3102e, this.f3103f);
        }
    }
}
