package l0;

import cf.hj;
import cf.n5;
import cf.sj;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class f implements p0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a2.a f26262a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Throwable f26264c;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f26263b = new Object();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ArrayList f26265d = new ArrayList();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ArrayList f26266e = new ArrayList();

    public f(a2.a aVar) {
        this.f26262a = aVar;
    }

    @Override // l0.p0
    public final Object X(kg.c cVar, cg.c cVar2) {
        ug.m mVar = new ug.m(1, hj.l(cVar2));
        mVar.s();
        kotlin.jvm.internal.c0 c0Var = new kotlin.jvm.internal.c0();
        synchronized (this.f26263b) {
            Throwable th2 = this.f26264c;
            if (th2 != null) {
                mVar.resumeWith(n5.i(th2));
            } else {
                c0Var.f26126a = new e(cVar, mVar);
                boolean zIsEmpty = this.f26265d.isEmpty();
                ArrayList arrayList = this.f26265d;
                Object obj = c0Var.f26126a;
                if (obj == null) {
                    kotlin.jvm.internal.m.l("awaiter");
                    throw null;
                }
                arrayList.add((e) obj);
                mVar.u(new af.x1(20, this, c0Var));
                if (zIsEmpty) {
                    try {
                        this.f26262a.invoke();
                    } catch (Throwable th3) {
                        synchronized (this.f26263b) {
                            try {
                                if (this.f26264c == null) {
                                    this.f26264c = th3;
                                    ArrayList arrayList2 = this.f26265d;
                                    int size = arrayList2.size();
                                    for (int i4 = 0; i4 < size; i4++) {
                                        ((e) arrayList2.get(i4)).f26258b.resumeWith(n5.i(th3));
                                    }
                                    this.f26265d.clear();
                                }
                            } catch (Throwable th4) {
                                throw th4;
                            }
                        }
                    }
                }
            }
        }
        Object objR = mVar.r();
        bg.a aVar = bg.a.f2840a;
        return objR;
    }

    public final void a(long j) {
        Object objI;
        synchronized (this.f26263b) {
            try {
                ArrayList arrayList = this.f26265d;
                this.f26265d = this.f26266e;
                this.f26266e = arrayList;
                int size = arrayList.size();
                for (int i4 = 0; i4 < size; i4++) {
                    e eVar = (e) arrayList.get(i4);
                    ug.m mVar = eVar.f26258b;
                    try {
                        objI = eVar.f26257a.invoke(Long.valueOf(j));
                    } catch (Throwable th2) {
                        objI = n5.i(th2);
                    }
                    mVar.resumeWith(objI);
                }
                arrayList.clear();
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }

    @Override // ag.h
    public final Object fold(Object obj, kg.e eVar) {
        return eVar.invoke(obj, this);
    }

    @Override // ag.h
    public final ag.f get(ag.g gVar) {
        return sj.h(this, gVar);
    }

    @Override // ag.h
    public final ag.h minusKey(ag.g gVar) {
        return sj.m(this, gVar);
    }

    @Override // ag.h
    public final ag.h plus(ag.h hVar) {
        return sj.q(this, hVar);
    }
}
