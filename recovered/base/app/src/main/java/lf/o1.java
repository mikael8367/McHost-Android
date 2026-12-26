package lf;

import cf.th;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class o1 implements kg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f27258a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f27259b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f27260c;

    public /* synthetic */ o1(Object obj, int i4, int i10) {
        this.f27258a = i10;
        this.f27259b = obj;
        this.f27260c = i4;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0089  */
    /* JADX WARN: Code duplicated, block: B:29:0x008c  */
    /* JADX WARN: Code duplicated, block: B:32:0x009b A[LOOP:2: B:30:0x0095->B:32:0x009b, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:37:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:39:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:43:0x0101  */
    /* JADX WARN: Code duplicated, block: B:63:0x010f A[SYNTHETIC] */
    @Override // kg.c
    public final Object invoke(Object obj) {
        double d10;
        double d11;
        double dW0;
        double dMax;
        Iterator it;
        ArrayList arrayList;
        Object next;
        Iterable iterable;
        int i4;
        int i10;
        Double d12;
        f1.d dVar;
        double d13;
        int i11;
        switch (this.f27258a) {
            case 0:
                return Integer.valueOf(((jf.i) this.f27259b).f25035b ? 0 : this.f27260c * (((Integer) obj).intValue() / 20));
            case 1:
                return Integer.valueOf(((jf.i) this.f27259b).f25035b ? 0 : ((-((Integer) obj).intValue()) / 20) * this.f27260c);
            default:
                List list = (List) this.f27259b;
                f1.d Canvas = (f1.d) obj;
                kotlin.jvm.internal.m.f(Canvas, "$this$Canvas");
                ArrayList arrayListI0 = wf.m.i0(list);
                if (arrayListI0.size() >= 2) {
                    int i12 = this.f27260c;
                    if (i12 == 1) {
                        Iterator it2 = arrayListI0.iterator();
                        if (!it2.hasNext()) {
                            throw new NoSuchElementException();
                        }
                        double dDoubleValue = ((Number) it2.next()).doubleValue();
                        while (it2.hasNext()) {
                            dDoubleValue = Math.min(dDoubleValue, ((Number) it2.next()).doubleValue());
                        }
                        d10 = dDoubleValue * 0.95d;
                    } else {
                        d10 = 0.0d;
                    }
                    if (i12 != 0) {
                        if (i12 != 2) {
                            d11 = ((double) 1) + d10;
                            dW0 = wf.m.w0(arrayListI0) * 1.05d;
                        } else {
                            d11 = 20.0d;
                        }
                        dMax = Math.max(d11, dW0);
                        it = list.iterator();
                        if (it.hasNext()) {
                            arrayList = new ArrayList();
                            next = it.next();
                            while (it.hasNext()) {
                                Object next2 = it.next();
                                arrayList.add(new vf.g(next, next2));
                                next = next2;
                            }
                            iterable = arrayList;
                        } else {
                            iterable = wf.t.f35060a;
                        }
                        i4 = 0;
                        for (Object obj2 : iterable) {
                            i10 = i4 + 1;
                            if (i4 >= 0) {
                                th.N();
                                throw null;
                            }
                            vf.g gVar = (vf.g) obj2;
                            d12 = (Double) gVar.f34445a;
                            Double d14 = (Double) gVar.f34446b;
                            if (d12 != null || d14 == null) {
                                dVar = Canvas;
                                d13 = d10;
                                i11 = i10;
                            } else {
                                long jC = d1.u.c(0.65f, of.k.f28729f);
                                double d15 = d10;
                                long jE = jf.a.e(Canvas, list, d15, dMax, i4, d12.doubleValue());
                                long jE2 = jf.a.e(Canvas, list, d15, dMax, i10, d14.doubleValue());
                                d13 = d15;
                                dVar = Canvas;
                                i11 = i10;
                                dVar.C(jC, jE, jE2, dVar.W((float) 1.5d), (496 & 16) != 0 ? 0 : 1);
                            }
                            f1.d dVar2 = dVar;
                            i4 = i11;
                            Canvas = dVar2;
                            d10 = d13;
                            dMax = dMax;
                        }
                    } else {
                        d11 = 100.0d;
                    }
                    dW0 = wf.m.w0(arrayListI0);
                    dMax = Math.max(d11, dW0);
                    it = list.iterator();
                    if (it.hasNext()) {
                        iterable = wf.t.f35060a;
                    } else {
                        arrayList = new ArrayList();
                        next = it.next();
                        while (it.hasNext()) {
                            Object next3 = it.next();
                            arrayList.add(new vf.g(next, next3));
                            next = next3;
                        }
                        iterable = arrayList;
                    }
                    i4 = 0;
                    while (r1.hasNext()) {
                        i10 = i4 + 1;
                        if (i4 >= 0) {
                            th.N();
                            throw null;
                        }
                        vf.g gVar2 = (vf.g) obj2;
                        d12 = (Double) gVar2.f34445a;
                        Double d16 = (Double) gVar2.f34446b;
                        if (d12 != null) {
                            dVar = Canvas;
                            d13 = d10;
                            i11 = i10;
                        } else {
                            dVar = Canvas;
                            d13 = d10;
                            i11 = i10;
                        }
                        f1.d dVar3 = dVar;
                        i4 = i11;
                        Canvas = dVar3;
                        d10 = d13;
                        dMax = dMax;
                    }
                }
                return vf.r.f34459a;
        }
    }
}
