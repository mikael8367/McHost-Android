package j0;

import cf.th;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class y1 implements q2.x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f24749a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final m2.b f24750b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f24751c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final z f24752d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final g f24753e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final g f24754f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final e7 f24755g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final e7 f24756h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final h f24757i;
    public final h j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final h f24758k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final f7 f24759l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final f7 f24760m;

    public y1(long j, m2.b bVar, z zVar) {
        int iD0 = bVar.d0(d3.f24039a);
        this.f24749a = j;
        this.f24750b = bVar;
        this.f24751c = iD0;
        this.f24752d = zVar;
        int iD1 = bVar.d0(m2.f.a(j));
        x0.e eVar = x0.b.H;
        this.f24753e = new g(eVar, eVar, iD1);
        x0.e eVar2 = x0.b.J;
        this.f24754f = new g(eVar2, eVar2, iD1);
        this.f24755g = new e7(x0.a.f35282a);
        this.f24756h = new e7(x0.a.f35283b);
        int iD2 = bVar.d0(m2.f.b(j));
        x0.f fVar = x0.b.E;
        x0.f fVar2 = x0.b.G;
        this.f24757i = new h(fVar, fVar2, iD2);
        this.j = new h(fVar2, fVar, iD2);
        this.f24758k = new h(x0.b.F, fVar, iD2);
        this.f24759l = new f7(fVar, iD0);
        this.f24760m = new f7(fVar2, iD0);
    }

    @Override // q2.x
    public final long a(m2.j jVar, long j, m2.l lVar, long j10) throws Throwable {
        int i4;
        Object obj;
        Object obj2;
        int i10 = jVar.f28113a;
        int i11 = jVar.f28115c;
        char c10 = 2;
        int i12 = jVar.f28114b;
        int i13 = jVar.f28116d;
        long jA = cf.c1.a(((i11 - i10) / 2) + i10, ((i13 - i12) / 2) + i12);
        int i14 = m2.i.f28111c;
        int i15 = (int) (j >> 32);
        int i16 = 0;
        List listF = th.F(this.f24753e, this.f24754f, ((int) (jA >> 32)) < i15 / 2 ? this.f24755g : this.f24756h);
        ArrayList arrayList = new ArrayList(listF.size());
        int i17 = 0;
        for (int size = listF.size(); i17 < size; size = size) {
            int i18 = i12;
            ArrayList arrayList2 = arrayList;
            arrayList2.add(Integer.valueOf(((e3) listF.get(i17)).a(jVar, j, (int) (j10 >> 32), lVar)));
            i17++;
            listF = listF;
            arrayList = arrayList2;
            c10 = c10;
            i12 = i18;
        }
        char c11 = c10;
        int i19 = i12;
        ArrayList arrayList3 = arrayList;
        int size2 = arrayList3.size();
        int i20 = 0;
        while (true) {
            if (i20 >= size2) {
                i4 = i11;
                obj = null;
                break;
            }
            obj = arrayList3.get(i20);
            int iIntValue = ((Number) obj).intValue();
            i4 = i11;
            if (iIntValue >= 0 && iIntValue + ((int) (j10 >> 32)) <= i15) {
                break;
            }
            i20++;
            i11 = i4;
        }
        Integer num = (Integer) obj;
        int iIntValue2 = num != null ? num.intValue() : ((Number) wf.m.t0(arrayList3)).intValue();
        int i21 = jVar.f28113a;
        long j11 = 4294967295L;
        int i22 = (int) (j & 4294967295L);
        f7 f7Var = ((int) (cf.c1.a(((i4 - i21) / 2) + i21, ((i13 - i19) / 2) + i19) & 4294967295L)) < i22 / 2 ? this.f24759l : this.f24760m;
        f3[] f3VarArr = new f3[4];
        f3VarArr[0] = this.f24757i;
        f3VarArr[1] = this.j;
        f3VarArr[c11] = this.f24758k;
        f3VarArr[3] = f7Var;
        List listF2 = th.F(f3VarArr);
        ArrayList arrayList4 = new ArrayList(listF2.size());
        int size3 = listF2.size();
        int i23 = 0;
        while (i23 < size3) {
            long j12 = j11;
            arrayList4.add(Integer.valueOf(((f3) listF2.get(i23)).a(jVar, j, (int) (j10 & j12))));
            i23++;
            j11 = j12;
        }
        long j13 = j11;
        int size4 = arrayList4.size();
        while (true) {
            if (i16 >= size4) {
                obj2 = null;
                break;
            }
            Object obj3 = arrayList4.get(i16);
            int iIntValue3 = ((Number) obj3).intValue();
            int i24 = this.f24751c;
            if (iIntValue3 >= i24 && iIntValue3 + ((int) (j10 & j13)) <= i22 - i24) {
                obj2 = obj3;
                break;
            }
            i16++;
        }
        Integer num2 = (Integer) obj2;
        long jA2 = cf.c1.a(iIntValue2, num2 != null ? num2.intValue() : ((Number) wf.m.t0(arrayList4)).intValue());
        int i25 = m2.i.f28111c;
        int i26 = (int) (jA2 >> 32);
        int i27 = (int) (jA2 & j13);
        this.f24752d.invoke(jVar, new m2.j(i26, i27, ((int) (j10 >> 32)) + i26, ((int) (j10 & j13)) + i27));
        return jA2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof y1)) {
            return false;
        }
        y1 y1Var = (y1) obj;
        long j = y1Var.f24749a;
        int i4 = m2.f.f28103c;
        return this.f24749a == j && kotlin.jvm.internal.m.a(this.f24750b, y1Var.f24750b) && this.f24751c == y1Var.f24751c && kotlin.jvm.internal.m.a(this.f24752d, y1Var.f24752d);
    }

    public final int hashCode() {
        int i4 = m2.f.f28103c;
        return this.f24752d.hashCode() + com.google.android.recaptcha.internal.a.u(this.f24751c, (this.f24750b.hashCode() + (Long.hashCode(this.f24749a) * 31)) * 31, 31);
    }

    public final String toString() {
        return "DropdownMenuPositionProvider(contentOffset=" + ((Object) m2.f.c(this.f24749a)) + ", density=" + this.f24750b + ", verticalMargin=" + this.f24751c + ", onPositionCalculated=" + this.f24752d + ')';
    }
}
