package fe;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public enum f {
    TERMINATOR(new int[]{0, 0, 0}, 0),
    NUMERIC(new int[]{10, 12, 14}, 1),
    ALPHANUMERIC(new int[]{9, 11, 13}, 2),
    STRUCTURED_APPEND(new int[]{0, 0, 0}, 3),
    BYTE(new int[]{8, 16, 16}, 4),
    ECI(new int[]{0, 0, 0}, 7),
    KANJI(new int[]{8, 10, 12}, 8),
    FNC1_FIRST_POSITION(new int[]{0, 0, 0}, 5),
    FNC1_SECOND_POSITION(new int[]{0, 0, 0}, 9),
    HANZI(new int[]{8, 10, 12}, 13);


    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int[] f21724a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f21725b;

    f(int[] iArr, int i4) {
        this.f21724a = iArr;
        this.f21725b = i4;
    }

    public final int a(h hVar) {
        char c10;
        int i4 = hVar.f21728a;
        if (i4 <= 9) {
            c10 = 0;
        } else {
            c10 = i4 <= 26 ? (char) 1 : (char) 2;
        }
        return this.f21724a[c10];
    }
}
