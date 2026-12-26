package id;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class n {
    public static final n C;
    public static final n D;
    public static final n E;
    public static final n F;
    public static final /* synthetic */ n[] G;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final n f23867a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final n f23868b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final n f23869c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final n f23870d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final n f23871e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final n f23872f;

    /* JADX INFO: Fake field, exist only in values array */
    n EF0;

    static {
        n nVar = new n("OTHER", 0);
        n nVar2 = new n("ORIENTATION", 1);
        f23867a = nVar2;
        n nVar3 = new n("BYTE_SEGMENTS", 2);
        f23868b = nVar3;
        n nVar4 = new n("ERROR_CORRECTION_LEVEL", 3);
        f23869c = nVar4;
        n nVar5 = new n("ISSUE_NUMBER", 4);
        f23870d = nVar5;
        n nVar6 = new n("SUGGESTED_PRICE", 5);
        f23871e = nVar6;
        n nVar7 = new n("POSSIBLE_COUNTRY", 6);
        f23872f = nVar7;
        n nVar8 = new n("UPC_EAN_EXTENSION", 7);
        C = nVar8;
        n nVar9 = new n("PDF417_EXTRA_METADATA", 8);
        D = nVar9;
        n nVar10 = new n("STRUCTURED_APPEND_SEQUENCE", 9);
        E = nVar10;
        n nVar11 = new n("STRUCTURED_APPEND_PARITY", 10);
        F = nVar11;
        G = new n[]{nVar, nVar2, nVar3, nVar4, nVar5, nVar6, nVar7, nVar8, nVar9, nVar10, nVar11};
    }

    public static n valueOf(String str) {
        return (n) Enum.valueOf(n.class, str);
    }

    public static n[] values() {
        return (n[]) G.clone();
    }
}
