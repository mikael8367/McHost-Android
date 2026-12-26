package gf;

import com.unity3d.services.UnityAdsConstants;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class b3 extends kotlin.jvm.internal.k implements kg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b3 f22329a = new b3(1, c3.class, "slowPaperStart", "slowPaperStart(J)Z", 1);

    @Override // kg.c
    public final Object invoke(Object obj) {
        return Boolean.valueOf(((Number) obj).longValue() >= UnityAdsConstants.Timeout.INIT_TIMEOUT_MS);
    }
}
