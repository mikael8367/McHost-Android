package g6;

import af.w;
import cf.n5;
import ug.e0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n f22066a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p6.m f22067b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final dh.d f22068c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final j f22069d;

    public e(n nVar, p6.m mVar, dh.d dVar, j jVar) {
        this.f22066a = nVar;
        this.f22067b = mVar;
        this.f22068c = dVar;
        this.f22069d = jVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    public final Object a(cg.c cVar) throws Throwable {
        d dVar;
        e eVar;
        Object obj;
        Object obj2;
        Throwable th2;
        if (cVar instanceof d) {
            dVar = (d) cVar;
            int i4 = dVar.f22065e;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                dVar.f22065e = i4 - Integer.MIN_VALUE;
            } else {
                dVar = new d(this, cVar);
            }
        } else {
            dVar = new d(this, cVar);
        }
        Object obj3 = dVar.f22063c;
        bg.a aVar = bg.a.f2840a;
        int i10 = dVar.f22065e;
        try {
            if (i10 == 0) {
                n5.y(obj3);
                dVar.f22061a = this;
                dh.d dVar2 = this.f22068c;
                dVar.f22062b = dVar2;
                dVar.f22065e = 1;
                if (((dh.g) dVar2).a(dVar) != aVar) {
                    eVar = this;
                    obj = dVar2;
                }
                return aVar;
            }
            if (i10 != 1) {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                obj2 = (dh.d) dVar.f22061a;
                try {
                    n5.y(obj3);
                    obj2 = obj2;
                    g gVar = (g) obj3;
                    ((dh.g) obj2).c();
                    return gVar;
                } catch (Throwable th3) {
                    th2 = th3;
                    ((dh.g) obj2).c();
                    throw th2;
                }
            }
            Object obj4 = dVar.f22062b;
            eVar = (e) dVar.f22061a;
            n5.y(obj3);
            obj = obj4;
            a2.a aVar2 = new a2.a(eVar, 14);
            dVar.f22061a = obj;
            dVar.f22062b = null;
            dVar.f22065e = 2;
            Object objP = e0.P(ag.i.f965a, new w(aVar2, null, 23), dVar);
            if (objP != aVar) {
                obj2 = obj;
                obj3 = objP;
                g gVar2 = (g) obj3;
                ((dh.g) obj2).c();
                return gVar2;
            }
            return aVar;
        } catch (Throwable th4) {
            obj2 = obj;
            th2 = th4;
            ((dh.g) obj2).c();
            throw th2;
        }
    }
}
