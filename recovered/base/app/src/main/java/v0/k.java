package v0;

import java.util.ArrayList;
import java.util.Iterator;
import kb.a2;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class k implements Iterable, lg.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final k f33938e = new k(0, 0, 0, null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f33939a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f33940b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f33941c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int[] f33942d;

    public k(long j, long j10, int i4, int[] iArr) {
        this.f33939a = j;
        this.f33940b = j10;
        this.f33941c = i4;
        this.f33942d = iArr;
    }

    public final k a(k kVar) {
        k kVar2 = f33938e;
        if (kVar == kVar2) {
            return this;
        }
        if (this == kVar2) {
            return kVar2;
        }
        int i4 = kVar.f33941c;
        int i10 = this.f33941c;
        if (i4 == i10) {
            int[] iArr = kVar.f33942d;
            int[] iArr2 = this.f33942d;
            if (iArr == iArr2) {
                return new k((~kVar.f33939a) & this.f33939a, (~kVar.f33940b) & this.f33940b, i10, iArr2);
            }
        }
        Iterator it = kVar.iterator();
        k kVarD = this;
        while (it.hasNext()) {
            kVarD = kVarD.d(((Number) it.next()).intValue());
        }
        return kVarD;
    }

    public final k d(int i4) {
        int[] iArr;
        int iC;
        int i10 = this.f33941c;
        int i11 = i4 - i10;
        if (i11 >= 0 && i11 < 64) {
            long j = 1 << i11;
            long j10 = this.f33940b;
            if ((j10 & j) != 0) {
                return new k(this.f33939a, j10 & (~j), i10, this.f33942d);
            }
        } else if (i11 >= 64 && i11 < 128) {
            long j11 = 1 << (i11 - 64);
            long j12 = this.f33939a;
            if ((j12 & j11) != 0) {
                return new k((~j11) & j12, this.f33940b, i10, this.f33942d);
            }
        } else if (i11 < 0 && (iArr = this.f33942d) != null && (iC = s.c(iArr, i4)) >= 0) {
            int length = iArr.length;
            int i12 = length - 1;
            if (i12 == 0) {
                return new k(this.f33939a, this.f33940b, this.f33941c, null);
            }
            int[] iArr2 = new int[i12];
            if (iC > 0) {
                wf.l.x(0, 0, iC, iArr, iArr2);
            }
            if (iC < i12) {
                wf.l.x(iC, iC + 1, length, iArr, iArr2);
            }
            return new k(this.f33939a, this.f33940b, this.f33941c, iArr2);
        }
        return this;
    }

    public final boolean e(int i4) {
        int[] iArr;
        int i10 = i4 - this.f33941c;
        if (i10 >= 0 && i10 < 64) {
            return ((1 << i10) & this.f33940b) != 0;
        }
        if (i10 < 64 || i10 >= 128) {
            return i10 <= 0 && (iArr = this.f33942d) != null && s.c(iArr, i4) >= 0;
        }
        return ((1 << (i10 - 64)) & this.f33939a) != 0;
    }

    public final k f(k kVar) {
        k kVar2 = f33938e;
        if (kVar == kVar2) {
            return this;
        }
        if (this == kVar2) {
            return kVar;
        }
        int i4 = kVar.f33941c;
        int i10 = this.f33941c;
        if (i4 == i10) {
            int[] iArr = kVar.f33942d;
            int[] iArr2 = this.f33942d;
            if (iArr == iArr2) {
                return new k(this.f33939a | kVar.f33939a, this.f33940b | kVar.f33940b, i10, iArr2);
            }
        }
        if (this.f33942d == null) {
            Iterator it = iterator();
            while (it.hasNext()) {
                kVar = kVar.g(((Number) it.next()).intValue());
            }
            return kVar;
        }
        Iterator it2 = kVar.iterator();
        k kVarG = this;
        while (it2.hasNext()) {
            kVarG = kVarG.g(((Number) it2.next()).intValue());
        }
        return kVarG;
    }

    public final k g(int i4) {
        long j;
        int i10;
        long j10;
        int i11 = this.f33941c;
        int i12 = i4 - i11;
        long j11 = this.f33939a;
        long j12 = this.f33940b;
        int[] iArr = this.f33942d;
        long j13 = 1;
        if (i12 >= 0 && i12 < 64) {
            long j14 = 1 << i12;
            if ((j12 & j14) == 0) {
                return new k(j11, j12 | j14, i11, iArr);
            }
        } else if (i12 >= 64 && i12 < 128) {
            long j15 = 1 << (i12 - 64);
            if ((j11 & j15) == 0) {
                return new k(j15 | j11, j12, i11, iArr);
            }
        } else if (i12 < 128) {
            if (iArr == null) {
                return new k(j11, j12, i11, new int[]{i4});
            }
            int iC = s.c(iArr, i4);
            if (iC < 0) {
                int i13 = -(iC + 1);
                int length = iArr.length;
                int[] iArr2 = new int[length + 1];
                wf.l.x(0, 0, i13, iArr, iArr2);
                wf.l.x(i13 + 1, i13, length, iArr, iArr2);
                iArr2[i13] = i4;
                return new k(this.f33939a, this.f33940b, this.f33941c, iArr2);
            }
        } else if (!e(i4)) {
            int i14 = ((i4 + 1) / 64) * 64;
            int i15 = this.f33941c;
            ArrayList arrayList = null;
            long j16 = j11;
            while (true) {
                if (i15 >= i14) {
                    j = j12;
                    i10 = i15;
                    break;
                }
                if (j12 != 0) {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                        if (iArr != null) {
                            int length2 = iArr.length;
                            int i16 = 0;
                            while (i16 < length2) {
                                arrayList.add(Integer.valueOf(iArr[i16]));
                                i16++;
                                j13 = j13;
                            }
                        }
                    }
                    j10 = j13;
                    for (int i17 = 0; i17 < 64; i17++) {
                        if (((j10 << i17) & j12) != 0) {
                            arrayList.add(Integer.valueOf(i17 + i15));
                        }
                    }
                } else {
                    j10 = j13;
                }
                if (j16 == 0) {
                    i10 = i14;
                    j = 0;
                    break;
                }
                i15 += 64;
                j12 = j16;
                j13 = j10;
                j16 = 0;
            }
            return new k(j16, j, i10, arrayList != null ? wf.m.M0(arrayList) : iArr).g(i4);
        }
        return this;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return a2.i(new j(this, null));
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(super.toString());
        sb2.append(" [");
        ArrayList arrayList = new ArrayList(wf.n.T(this, 10));
        Iterator it = iterator();
        while (it.hasNext()) {
            arrayList.add(String.valueOf(((Number) it.next()).intValue()));
        }
        StringBuilder sb3 = new StringBuilder();
        sb3.append((CharSequence) "");
        int size = arrayList.size();
        int i4 = 0;
        for (int i10 = 0; i10 < size; i10++) {
            Object obj = arrayList.get(i10);
            i4++;
            if (i4 > 1) {
                sb3.append((CharSequence) ", ");
            }
            if (obj != null ? obj instanceof CharSequence : true) {
                sb3.append((CharSequence) obj);
            } else if (obj instanceof Character) {
                sb3.append(((Character) obj).charValue());
            } else {
                sb3.append((CharSequence) String.valueOf(obj));
            }
        }
        sb3.append((CharSequence) "");
        sb2.append(sb3.toString());
        sb2.append(']');
        return sb2.toString();
    }
}
