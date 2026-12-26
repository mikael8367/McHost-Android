package k6;

import android.content.Context;
import cf.n5;
import java.util.List;
import p6.i;
import p6.j;
import p6.k;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final i f25467a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List f25468b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f25469c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final i f25470d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final q6.g f25471e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final e6.c f25472f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f25473g;

    public h(i iVar, List list, int i4, i iVar2, q6.g gVar, e6.c cVar, boolean z2) {
        this.f25467a = iVar;
        this.f25468b = list;
        this.f25469c = i4;
        this.f25470d = iVar2;
        this.f25471e = gVar;
        this.f25472f = cVar;
        this.f25473g = z2;
    }

    public final void a(i iVar, f fVar) {
        Context context = iVar.f29677a;
        i iVar2 = this.f25467a;
        if (context != iVar2.f29677a) {
            throw new IllegalStateException(("Interceptor '" + fVar + "' cannot modify the request's context.").toString());
        }
        if (iVar.f29678b == k.f29702a) {
            throw new IllegalStateException(("Interceptor '" + fVar + "' cannot set the request's data to null.").toString());
        }
        if (iVar.f29679c != iVar2.f29679c) {
            throw new IllegalStateException(("Interceptor '" + fVar + "' cannot modify the request's target.").toString());
        }
        if (iVar.f29696u != iVar2.f29696u) {
            throw new IllegalStateException(("Interceptor '" + fVar + "' cannot modify the request's lifecycle.").toString());
        }
        if (iVar.f29697v == iVar2.f29697v) {
            return;
        }
        throw new IllegalStateException(("Interceptor '" + fVar + "' cannot modify the request's size resolver. Use `Interceptor.Chain.withSize` instead.").toString());
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(i iVar, cg.c cVar) {
        g gVar;
        f fVar;
        h hVar;
        if (cVar instanceof g) {
            gVar = (g) cVar;
            int i4 = gVar.f25466e;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                gVar.f25466e = i4 - Integer.MIN_VALUE;
            } else {
                gVar = new g(this, cVar);
            }
        } else {
            gVar = new g(this, cVar);
        }
        Object obj = gVar.f25464c;
        bg.a aVar = bg.a.f2840a;
        int i10 = gVar.f25466e;
        if (i10 == 0) {
            n5.y(obj);
            List list = this.f25468b;
            int i11 = this.f25469c;
            if (i11 > 0) {
                a(iVar, (f) list.get(i11 - 1));
            }
            f fVar2 = (f) list.get(i11);
            h hVar2 = new h(this.f25467a, this.f25468b, i11 + 1, iVar, this.f25471e, this.f25472f, this.f25473g);
            gVar.f25462a = this;
            gVar.f25463b = fVar2;
            gVar.f25466e = 1;
            Object objD = fVar2.d(hVar2, gVar);
            if (objD == aVar) {
                return aVar;
            }
            obj = objD;
            fVar = fVar2;
            hVar = this;
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fVar = gVar.f25463b;
            hVar = gVar.f25462a;
            n5.y(obj);
        }
        j jVar = (j) obj;
        hVar.a(jVar.b(), fVar);
        return jVar;
    }
}
