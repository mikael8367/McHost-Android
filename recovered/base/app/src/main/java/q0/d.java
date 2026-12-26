package q0;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class d implements Iterator, lg.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n[] f30133a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f30134b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f30135c = true;

    public d(m mVar, n[] nVarArr) {
        this.f30133a = nVarArr;
        nVarArr[0].a(mVar.f30156d, Integer.bitCount(mVar.f30153a) * 2, 0);
        this.f30134b = 0;
        a();
    }

    public final void a() {
        int i4 = this.f30134b;
        n[] nVarArr = this.f30133a;
        n nVar = nVarArr[i4];
        if (nVar.f30159c < nVar.f30158b) {
            return;
        }
        while (-1 < i4) {
            int iC = c(i4);
            if (iC == -1) {
                n nVar2 = nVarArr[i4];
                int i10 = nVar2.f30159c;
                Object[] objArr = nVar2.f30157a;
                if (i10 < objArr.length) {
                    int length = objArr.length;
                    nVar2.f30159c = i10 + 1;
                    iC = c(i4);
                }
            }
            if (iC != -1) {
                this.f30134b = iC;
                return;
            }
            if (i4 > 0) {
                n nVar3 = nVarArr[i4 - 1];
                int i11 = nVar3.f30159c;
                int length2 = nVar3.f30157a.length;
                nVar3.f30159c = i11 + 1;
            }
            nVarArr[i4].a(m.f30152e.f30156d, 0, 0);
            i4--;
        }
        this.f30135c = false;
    }

    public final int c(int i4) {
        n[] nVarArr = this.f30133a;
        n nVar = nVarArr[i4];
        int i10 = nVar.f30159c;
        if (i10 < nVar.f30158b) {
            return i4;
        }
        Object[] objArr = nVar.f30157a;
        if (i10 >= objArr.length) {
            return -1;
        }
        int length = objArr.length;
        Object obj = objArr[i10];
        kotlin.jvm.internal.m.d(obj, "null cannot be cast to non-null type androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode<K of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNodeBaseIterator, V of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNodeBaseIterator>");
        m mVar = (m) obj;
        if (i4 == 6) {
            n nVar2 = nVarArr[i4 + 1];
            Object[] objArr2 = mVar.f30156d;
            nVar2.a(objArr2, objArr2.length, 0);
        } else {
            nVarArr[i4 + 1].a(mVar.f30156d, Integer.bitCount(mVar.f30153a) * 2, 0);
        }
        return c(i4 + 1);
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f30135c;
    }

    @Override // java.util.Iterator
    public Object next() {
        if (!this.f30135c) {
            throw new NoSuchElementException();
        }
        Object next = this.f30133a[this.f30134b].next();
        a();
        return next;
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
