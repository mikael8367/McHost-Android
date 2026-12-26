package be;

import com.unity3d.services.UnityAdsConstants;
import java.lang.reflect.Array;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final float[][] f2299a = (float[][]) Array.newInstance((Class<?>) Float.TYPE, 2787, 8);

    static {
        int i4;
        for (int i10 = 0; i10 < 2787; i10++) {
            int i11 = ae.a.f401b[i10];
            int i12 = i11 & 1;
            int i13 = 0;
            while (i13 < 8) {
                float f10 = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
                while (true) {
                    i4 = i11 & 1;
                    if (i4 == i12) {
                        f10 += 1.0f;
                        i11 >>= 1;
                    }
                }
                f2299a[i10][7 - i13] = f10 / 17.0f;
                i13++;
                i12 = i4;
            }
        }
    }
}
