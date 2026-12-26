package t;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f32372a = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, 62, 63, 64, 65};

    public static /* synthetic */ int a(int i4, int i10) {
        if (i4 == 0 || i10 == 0) {
            throw null;
        }
        return i4 - i10;
    }

    public static /* synthetic */ boolean b(int i4, int i10) {
        if (i4 != 0) {
            return i4 == i10;
        }
        throw null;
    }

    public static Object c(int i4, int i10, l0.o oVar) {
        oVar.W(i4);
        oVar.W(i10);
        return oVar.M();
    }

    public static /* synthetic */ int d(int i4) {
        if (i4 != 0) {
            return i4 - 1;
        }
        throw null;
    }

    public static /* synthetic */ int[] e(int i4) {
        int[] iArr = new int[i4];
        System.arraycopy(f32372a, 0, iArr, 0, i4);
        return iArr;
    }
}
