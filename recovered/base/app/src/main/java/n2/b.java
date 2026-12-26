package n2;

import com.unity3d.services.UnityAdsConstants;
import q.k;
import q.v;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final float[] f28361a = {8.0f, 10.0f, 12.0f, 14.0f, 18.0f, 20.0f, 24.0f, 30.0f, 100.0f};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static volatile v f28362b = new v(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Object[] f28363c;

    static {
        Object[] objArr = new Object[0];
        f28363c = objArr;
        synchronized (objArr) {
            f28362b.f((int) 115.0f, new c(new float[]{8.0f, 10.0f, 12.0f, 14.0f, 18.0f, 20.0f, 24.0f, 30.0f, 100.0f}, new float[]{9.2f, 11.5f, 13.8f, 16.4f, 19.8f, 21.8f, 25.2f, 30.0f, 100.0f}));
            f28362b.f((int) 130.0f, new c(new float[]{8.0f, 10.0f, 12.0f, 14.0f, 18.0f, 20.0f, 24.0f, 30.0f, 100.0f}, new float[]{10.4f, 13.0f, 15.6f, 18.8f, 21.6f, 23.6f, 26.4f, 30.0f, 100.0f}));
            f28362b.f((int) 150.0f, new c(new float[]{8.0f, 10.0f, 12.0f, 14.0f, 18.0f, 20.0f, 24.0f, 30.0f, 100.0f}, new float[]{12.0f, 15.0f, 18.0f, 22.0f, 24.0f, 26.0f, 28.0f, 30.0f, 100.0f}));
            f28362b.f((int) 180.0f, new c(new float[]{8.0f, 10.0f, 12.0f, 14.0f, 18.0f, 20.0f, 24.0f, 30.0f, 100.0f}, new float[]{14.4f, 18.0f, 21.6f, 24.4f, 27.6f, 30.8f, 32.8f, 34.8f, 100.0f}));
            f28362b.f((int) 200.0f, new c(new float[]{8.0f, 10.0f, 12.0f, 14.0f, 18.0f, 20.0f, 24.0f, 30.0f, 100.0f}, new float[]{16.0f, 20.0f, 24.0f, 26.0f, 30.0f, 34.0f, 36.0f, 38.0f, 100.0f}));
        }
        if ((f28362b.e(0) / 100.0f) - 0.01f <= 1.03f) {
            throw new IllegalStateException("You should only apply non-linear scaling to font scales > 1");
        }
    }

    public static a a(float f10) {
        float fE;
        a cVar;
        float[] fArr = f28361a;
        if (f10 < 1.03f) {
            return null;
        }
        int i4 = (int) (f10 * 100.0f);
        a aVar = (a) f28362b.d(i4);
        if (aVar != null) {
            return aVar;
        }
        v vVar = f28362b;
        if (vVar.f30120a) {
            k.a(vVar);
        }
        int iA = r.a.a(vVar.f30123d, i4, vVar.f30121b);
        if (iA >= 0) {
            return (a) f28362b.h(iA);
        }
        int i10 = -(iA + 1);
        int i11 = i10 - 1;
        if (i10 >= f28362b.g()) {
            c cVar2 = new c(new float[]{1.0f}, new float[]{f10});
            b(f10, cVar2);
            return cVar2;
        }
        if (i11 < 0) {
            cVar = new c(fArr, fArr);
            fE = 1.0f;
        } else {
            fE = f28362b.e(i11) / 100.0f;
            cVar = (a) f28362b.h(i11);
        }
        float fE2 = f28362b.e(i10) / 100.0f;
        float fMax = (Math.max(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, Math.min(1.0f, fE == fE2 ? 0.0f : (f10 - fE) / (fE2 - fE))) * 1.0f) + UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        a aVar2 = (a) f28362b.h(i10);
        float[] fArr2 = new float[9];
        for (int i12 = 0; i12 < 9; i12++) {
            float f11 = fArr[i12];
            float fB = cVar.b(f11);
            fArr2[i12] = ((aVar2.b(f11) - fB) * fMax) + fB;
        }
        c cVar3 = new c(fArr, fArr2);
        b(f10, cVar3);
        return cVar3;
    }

    public static void b(float f10, c cVar) {
        synchronized (f28363c) {
            v vVarClone = f28362b.clone();
            vVarClone.f((int) (f10 * 100.0f), cVar);
            f28362b = vVarClone;
        }
    }
}
