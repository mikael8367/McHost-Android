package z0;

import android.graphics.Canvas;
import android.graphics.Point;
import android.view.View;
import c1.f;
import d1.s;
import m2.l;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class a extends View.DragShadowBuilder {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final m2.c f36885a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f36886b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final kg.c f36887c;

    public a(m2.c cVar, long j, kg.c cVar2) {
        this.f36885a = cVar;
        this.f36886b = j;
        this.f36887c = cVar2;
    }

    @Override // android.view.View.DragShadowBuilder
    public final void onDrawShadow(Canvas canvas) {
        f1.b bVar = new f1.b();
        Canvas canvas2 = d1.e.f19299a;
        d1.d dVar = new d1.d();
        dVar.f19295a = canvas;
        f1.a aVar = bVar.f21507a;
        m2.b bVar2 = aVar.f21503a;
        l lVar = aVar.f21504b;
        s sVar = aVar.f21505c;
        long j = aVar.f21506d;
        aVar.f21503a = this.f36885a;
        aVar.f21504b = l.f28118a;
        aVar.f21505c = dVar;
        aVar.f21506d = this.f36886b;
        dVar.g();
        this.f36887c.invoke(bVar);
        dVar.q();
        aVar.f21503a = bVar2;
        aVar.f21504b = lVar;
        aVar.f21505c = sVar;
        aVar.f21506d = j;
    }

    @Override // android.view.View.DragShadowBuilder
    public final void onProvideShadowMetrics(Point point, Point point2) {
        long j = this.f36886b;
        float fD = f.d(j);
        m2.c cVar = this.f36885a;
        point.set(cVar.d0(fD / cVar.b()), cVar.d0(f.b(j) / cVar.b()));
        point2.set(point.x / 2, point.y / 2);
    }
}
