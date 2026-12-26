package lf;

import cf.bd;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public abstract /* synthetic */ class j2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f27073a;

    static {
        int[] iArr = new int[bd.values().length];
        try {
            cf.d dVar = bd.f3305a;
            iArr[3] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            cf.d dVar2 = bd.f3305a;
            iArr[4] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            cf.d dVar3 = bd.f3305a;
            iArr[5] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        f27073a = iArr;
    }
}
