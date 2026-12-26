package q0;

import cf.a5;
import java.util.ConcurrentModificationException;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.f0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public class f extends d {
    public int C;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final e f30142d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f30143e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f30144f;

    public f(e eVar, n[] nVarArr) {
        super(eVar.f30138c, nVarArr);
        this.f30142d = eVar;
        this.C = eVar.f30140e;
    }

    public final void d(int i4, m mVar, Object obj, int i10) {
        int i11 = i10 * 5;
        n[] nVarArr = this.f30133a;
        if (i11 <= 30) {
            int iP = 1 << a5.p(i4, i11);
            if (mVar.h(iP)) {
                nVarArr[i10].a(mVar.f30156d, Integer.bitCount(mVar.f30153a) * 2, mVar.f(iP));
                this.f30134b = i10;
                return;
            } else {
                int iT = mVar.t(iP);
                m mVarS = mVar.s(iT);
                nVarArr[i10].a(mVar.f30156d, Integer.bitCount(mVar.f30153a) * 2, iT);
                d(i4, mVarS, obj, i10 + 1);
                return;
            }
        }
        n nVar = nVarArr[i10];
        Object[] objArr = mVar.f30156d;
        nVar.a(objArr, objArr.length, 0);
        while (true) {
            n nVar2 = nVarArr[i10];
            if (kotlin.jvm.internal.m.a(nVar2.f30157a[nVar2.f30159c], obj)) {
                this.f30134b = i10;
                return;
            } else {
                nVarArr[i10].f30159c += 2;
            }
        }
    }

    @Override // q0.d, java.util.Iterator
    public final Object next() {
        if (this.f30142d.f30140e != this.C) {
            throw new ConcurrentModificationException();
        }
        if (!this.f30135c) {
            throw new NoSuchElementException();
        }
        n nVar = this.f30133a[this.f30134b];
        this.f30143e = nVar.f30157a[nVar.f30159c];
        this.f30144f = true;
        return super.next();
    }

    @Override // q0.d, java.util.Iterator
    public final void remove() {
        if (!this.f30144f) {
            throw new IllegalStateException();
        }
        boolean z2 = this.f30135c;
        e eVar = this.f30142d;
        if (!z2) {
            f0.b(eVar).remove(this.f30143e);
        } else {
            if (!z2) {
                throw new NoSuchElementException();
            }
            n nVar = this.f30133a[this.f30134b];
            Object obj = nVar.f30157a[nVar.f30159c];
            f0.b(eVar).remove(this.f30143e);
            d(obj != null ? obj.hashCode() : 0, eVar.f30138c, obj, 0);
        }
        this.f30143e = null;
        this.f30144f = false;
        this.C = eVar.f30140e;
    }
}
