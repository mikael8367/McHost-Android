package rh;

import com.google.android.gms.internal.ads.f7;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public abstract class l extends p {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final f7 f31659d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final com.google.android.gms.common.api.internal.m f31660e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final uh.b f31661f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public m f31662g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f31663h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ArrayList f31664i;
    public boolean j;

    public l(com.google.android.gms.common.api.internal.m mVar) {
        f7 f7Var = new f7();
        f7Var.f7901a = false;
        f7Var.f7902b = -1;
        this.f31659d = f7Var;
        uh.b bVar = new uh.b();
        this.f31661f = bVar;
        bVar.b(0);
        this.f31663h = true;
        this.f31660e = null;
        f7Var.f7901a = false;
        f7Var.f7904d = null;
        f7Var.f7902b = -1;
        this.f31662g = null;
        this.j = false;
        ArrayList arrayList = this.f31664i;
        if (arrayList != null && arrayList.remove((Object) null) && this.f31664i.isEmpty()) {
            this.f31664i = null;
        }
        Arrays.fill(bVar.f33632a, 0, bVar.f33633b, 0);
        bVar.f33633b = 0;
        bVar.b(0);
        sh.g gVar = this.f31674b;
        if (gVar != null) {
            gVar.a();
        }
        this.f31660e = mVar;
    }

    public final void b() {
        c cVarF = f();
        if (cVarF.f31637a != -1) {
            this.f31660e.e();
        }
        int i4 = 0;
        ArrayList arrayList = this.f31664i;
        boolean z2 = (arrayList == null || arrayList.isEmpty()) ? false : true;
        if (this.f31663h || z2) {
            if (!this.f31659d.f7901a) {
                m mVar = this.f31662g;
                vh.c cVar = new vh.c(cVarF);
                mVar.getClass();
                mVar.b(cVar);
                ArrayList arrayList2 = this.f31664i;
                if (arrayList2 == null || arrayList2.size() <= 0) {
                    return;
                }
                ((k) arrayList2.get(0)).getClass();
                cVarF.toString();
                throw null;
            }
            m mVar2 = this.f31662g;
            vh.a aVar = new vh.a(cVarF);
            mVar2.getClass();
            mVar2.b(aVar);
            ArrayList arrayList3 = this.f31664i;
            if (arrayList3 != null) {
                int size = arrayList3.size();
                while (i4 < size) {
                    Object obj = arrayList3.get(i4);
                    i4++;
                    ((k) obj).getClass();
                }
            }
        }
    }

    public final void c(m mVar) {
        m mVar2;
        m mVar3;
        if (this.f31663h && (mVar2 = this.f31662g) != mVar && (mVar3 = mVar2.f31676a) != null) {
            ArrayList arrayList = mVar3.f31666c;
            if (arrayList != null) {
                arrayList.remove(arrayList.size() - 1);
            }
            mVar3.b(mVar);
        }
        this.f31662g = mVar;
    }

    public final void d(m mVar, int i4) {
        m mVar2;
        m mVar3;
        this.f31675c = i4;
        this.f31662g = mVar;
        mVar.f31667d = this.f31660e.b(1);
        if (this.f31663h && (mVar3 = (mVar2 = this.f31662g).f31676a) != null) {
            mVar3.b(mVar2);
        }
        ArrayList arrayList = this.f31664i;
        if (arrayList == null || arrayList.size() <= 0) {
            return;
        }
        throw null;
    }

    public final void e() {
        int size;
        if (this.j) {
            m mVar = this.f31662g;
            this.f31660e.b(1);
            mVar.getClass();
        } else {
            m mVar2 = this.f31662g;
            this.f31660e.b(-1);
            mVar2.getClass();
        }
        ArrayList arrayList = this.f31664i;
        if (arrayList != null && (size = arrayList.size() - 1) >= 0) {
            this.f31662g.getClass();
            throw null;
        }
        m mVar3 = this.f31662g;
        this.f31675c = mVar3.f31677b;
        this.f31662g = mVar3.f31676a;
    }

    public final c f() {
        return this.f31660e.b(1);
    }

    public final uh.d g() {
        return ni.k.f28488o.b(this.f31675c, this.f31662g);
    }

    public final void h(int i4) {
        int i10 = f().f31637a;
        f7 f7Var = this.f31659d;
        if (i10 == i4) {
            if (i4 == -1) {
                this.j = true;
            }
            f7Var.f7901a = false;
            f7Var.f7904d = null;
            f7Var.f7902b = -1;
            b();
            return;
        }
        c cVarF = f7Var.f((ni.k) this);
        if (this.f31663h && cVarF.C == -1) {
            m mVar = this.f31662g;
            vh.a aVar = new vh.a(cVarF);
            mVar.getClass();
            mVar.b(aVar);
        }
    }

    public final void i(c cVar, String str, n nVar) {
        int i4 = cVar.f31638b;
        int i10 = cVar.f31639c;
        o oVar = this.f31673a;
        if (oVar == null) {
            throw new NullPointerException("delegates");
        }
        Iterator<E> it = oVar.iterator();
        while (it.hasNext()) {
            ((a) it.next()).d(this, cVar, i4, i10, str, nVar);
        }
    }

    public final boolean j(int i4) {
        uh.b bVar = this.f31661f;
        int i10 = bVar.f33633b;
        int i11 = i10 - 1;
        if (i11 < 0 || i11 >= i10) {
            throw new IndexOutOfBoundsException();
        }
        return i4 >= bVar.f33632a[i11];
    }
}
