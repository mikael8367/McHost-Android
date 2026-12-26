package o1;

import com.unity3d.services.UnityAdsConstants;
import java.util.ArrayList;
import java.util.List;
import l0.a1;
import l0.o0;
import l0.p;
import n1.o;
import n1.q;
import wf.t;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a1 f28526a = p.M(Boolean.FALSE, o0.f26392e);

    public static final void a(b bVar, q qVar) {
        boolean zBooleanValue = ((Boolean) f28526a.getValue()).booleanValue();
        List list = t.f35060a;
        int i4 = 0;
        if (zBooleanValue) {
            boolean zA = o.a(qVar);
            long j = qVar.f28318b;
            if (zA) {
                bVar.b();
            }
            if (!o.c(qVar)) {
                ArrayList arrayList = qVar.f28326k;
                if (arrayList != null) {
                    list = arrayList;
                }
                int size = list.size();
                while (i4 < size) {
                    n1.c cVar = (n1.c) list.get(i4);
                    bVar.a(cVar.f28286a, cVar.f28288c);
                    i4++;
                }
                bVar.a(j, qVar.f28327l);
            }
            if (o.c(qVar) && j - bVar.f28525d > 40) {
                bVar.b();
            }
            bVar.f28525d = j;
            return;
        }
        boolean zA2 = o.a(qVar);
        long j10 = qVar.f28319c;
        if (zA2) {
            bVar.f28524c = j10;
            bVar.b();
        }
        long j11 = qVar.f28323g;
        ArrayList arrayList2 = qVar.f28326k;
        if (arrayList2 != null) {
            list = arrayList2;
        }
        int size2 = list.size();
        while (i4 < size2) {
            n1.c cVar2 = (n1.c) list.get(i4);
            long jF = c1.c.f(cVar2.f28287b, j11);
            long j12 = cVar2.f28287b;
            long jG = c1.c.g(bVar.f28524c, jF);
            bVar.f28524c = jG;
            bVar.a(cVar2.f28286a, jG);
            i4++;
            j11 = j12;
        }
        long jG2 = c1.c.g(bVar.f28524c, c1.c.f(j10, j11));
        bVar.f28524c = jG2;
        bVar.a(qVar.f28318b, jG2);
    }

    public static final float b(float[] fArr, float[] fArr2) {
        int length = fArr.length;
        float f10 = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        for (int i4 = 0; i4 < length; i4++) {
            f10 += fArr[i4] * fArr2[i4];
        }
        return f10;
    }

    public static final void c(float[] fArr, float[] fArr2, int i4, float[] fArr3) {
        if (i4 == 0) {
            throw new IllegalArgumentException("At least one point must be provided");
        }
        int i10 = 2 >= i4 ? i4 - 1 : 2;
        int i11 = i10 + 1;
        float[][] fArr4 = new float[i11][];
        for (int i12 = 0; i12 < i11; i12++) {
            fArr4[i12] = new float[i4];
        }
        for (int i13 = 0; i13 < i4; i13++) {
            fArr4[0][i13] = 1.0f;
            for (int i14 = 1; i14 < i11; i14++) {
                fArr4[i14][i13] = fArr4[i14 - 1][i13] * fArr[i13];
            }
        }
        float[][] fArr5 = new float[i11][];
        for (int i15 = 0; i15 < i11; i15++) {
            fArr5[i15] = new float[i4];
        }
        float[][] fArr6 = new float[i11][];
        for (int i16 = 0; i16 < i11; i16++) {
            fArr6[i16] = new float[i11];
        }
        int i17 = 0;
        while (i17 < i11) {
            float[] fArr7 = fArr5[i17];
            float[] fArr8 = fArr4[i17];
            for (int i18 = 0; i18 < i4; i18++) {
                fArr7[i18] = fArr8[i18];
            }
            for (int i19 = 0; i19 < i17; i19++) {
                float[] fArr9 = fArr5[i19];
                float fB = b(fArr7, fArr9);
                for (int i20 = 0; i20 < i4; i20++) {
                    fArr7[i20] = fArr7[i20] - (fArr9[i20] * fB);
                }
            }
            float fSqrt = (float) Math.sqrt(b(fArr7, fArr7));
            if (fSqrt < 1.0E-6f) {
                throw new IllegalArgumentException("Vectors are linearly dependent or zero so no solution. TODO(shepshapard), actually determine what this means");
            }
            float f10 = 1.0f / fSqrt;
            for (int i21 = 0; i21 < i4; i21++) {
                fArr7[i21] = fArr7[i21] * f10;
            }
            float[] fArr10 = fArr6[i17];
            int i22 = 0;
            while (i22 < i11) {
                fArr10[i22] = i22 < i17 ? UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT : b(fArr7, fArr4[i22]);
                i22++;
            }
            i17++;
        }
        for (int i23 = i10; -1 < i23; i23--) {
            fArr3[i23] = b(fArr5[i23], fArr2);
            int i24 = i23 + 1;
            if (i24 <= i10) {
                int i25 = i10;
                while (true) {
                    fArr3[i23] = fArr3[i23] - (fArr6[i23][i25] * fArr3[i25]);
                    if (i25 != i24) {
                        i25--;
                    }
                }
            }
            fArr3[i23] = fArr3[i23] / fArr6[i23][i23];
        }
    }
}
