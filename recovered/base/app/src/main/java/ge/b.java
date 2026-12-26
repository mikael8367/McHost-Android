package ge;

import id.p;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final od.b f22270a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f22272c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f22273d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f22274e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f22275f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float f22276g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final p f22278i;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f22271b = new ArrayList(5);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int[] f22277h = new int[3];

    public b(od.b bVar, int i4, int i10, int i11, int i12, float f10, p pVar) {
        this.f22270a = bVar;
        this.f22272c = i4;
        this.f22273d = i10;
        this.f22274e = i11;
        this.f22275f = i12;
        this.f22276g = f10;
        this.f22278i = pVar;
    }

    public final boolean a(int[] iArr) {
        float f10 = this.f22276g;
        float f11 = f10 / 2.0f;
        for (int i4 = 0; i4 < 3; i4++) {
            if (Math.abs(f10 - iArr[i4]) >= f11) {
                return false;
            }
        }
        return true;
    }

    public final a b(int i4, int i10, int[] iArr) {
        int i11 = 0;
        int i12 = iArr[0];
        int i13 = iArr[1];
        int i14 = iArr[2];
        int i15 = i12 + i13 + i14;
        float f10 = (i10 - i14) - (i13 / 2.0f);
        int i16 = (int) f10;
        int i17 = i13 * 2;
        od.b bVar = this.f22270a;
        int i18 = bVar.f28607b;
        int[] iArr2 = this.f22277h;
        iArr2[0] = 0;
        iArr2[1] = 0;
        iArr2[2] = 0;
        int i19 = i4;
        while (i19 >= 0 && bVar.c(i16, i19)) {
            int i20 = iArr2[1];
            if (i20 > i17) {
                break;
            }
            iArr2[1] = i20 + 1;
            i19--;
        }
        float f11 = Float.NaN;
        if (i19 >= 0 && iArr2[1] <= i17) {
            while (i19 >= 0 && !bVar.c(i16, i19)) {
                int i21 = iArr2[0];
                if (i21 > i17) {
                    break;
                }
                iArr2[0] = i21 + 1;
                i19--;
            }
            if (iArr2[0] <= i17) {
                int i22 = i4 + 1;
                while (i22 < i18 && bVar.c(i16, i22)) {
                    int i23 = iArr2[1];
                    if (i23 > i17) {
                        break;
                    }
                    iArr2[1] = i23 + 1;
                    i22++;
                }
                if (i22 != i18 && iArr2[1] <= i17) {
                    while (i22 < i18 && !bVar.c(i16, i22)) {
                        int i24 = iArr2[2];
                        if (i24 > i17) {
                            break;
                        }
                        iArr2[2] = i24 + 1;
                        i22++;
                    }
                    int i25 = iArr2[2];
                    if (i25 <= i17 && Math.abs(((iArr2[0] + iArr2[1]) + i25) - i15) * 5 < i15 * 2 && a(iArr2)) {
                        f11 = (i22 - iArr2[2]) - (iArr2[1] / 2.0f);
                    }
                }
            }
        }
        if (Float.isNaN(f11)) {
            return null;
        }
        float f12 = ((iArr[0] + iArr[1]) + iArr[2]) / 3.0f;
        ArrayList arrayList = this.f22271b;
        int size = arrayList.size();
        while (i11 < size) {
            Object obj = arrayList.get(i11);
            i11++;
            a aVar = (a) obj;
            float f13 = aVar.f22269c;
            float f14 = aVar.f23873a;
            float f15 = aVar.f23874b;
            if (Math.abs(f11 - f15) <= f12 && Math.abs(f10 - f14) <= f12) {
                float fAbs = Math.abs(f12 - f13);
                if (fAbs <= 1.0f || fAbs <= f13) {
                    return new a((f14 + f10) / 2.0f, (f15 + f11) / 2.0f, (aVar.f22269c + f12) / 2.0f);
                }
            }
        }
        a aVar2 = new a(f10, f11, f12);
        arrayList.add(aVar2);
        p pVar = this.f22278i;
        if (pVar == null) {
            return null;
        }
        pVar.a(aVar2);
        return null;
    }
}
