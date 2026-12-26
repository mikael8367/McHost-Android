package id;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class a {
    public static final a C;
    public static final a D;
    public static final a E;
    public static final a F;
    public static final a G;
    public static final a H;
    public static final a I;
    public static final a J;
    public static final a K;
    public static final a L;
    public static final a M;
    public static final /* synthetic */ a[] N;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f23834a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f23835b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f23836c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final a f23837d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final a f23838e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final a f23839f;

    static {
        a aVar = new a("AZTEC", 0);
        f23834a = aVar;
        a aVar2 = new a("CODABAR", 1);
        f23835b = aVar2;
        a aVar3 = new a("CODE_39", 2);
        f23836c = aVar3;
        a aVar4 = new a("CODE_93", 3);
        f23837d = aVar4;
        a aVar5 = new a("CODE_128", 4);
        f23838e = aVar5;
        a aVar6 = new a("DATA_MATRIX", 5);
        f23839f = aVar6;
        a aVar7 = new a("EAN_8", 6);
        C = aVar7;
        a aVar8 = new a("EAN_13", 7);
        D = aVar8;
        a aVar9 = new a("ITF", 8);
        E = aVar9;
        a aVar10 = new a("MAXICODE", 9);
        F = aVar10;
        a aVar11 = new a("PDF_417", 10);
        G = aVar11;
        a aVar12 = new a("QR_CODE", 11);
        H = aVar12;
        a aVar13 = new a("RSS_14", 12);
        I = aVar13;
        a aVar14 = new a("RSS_EXPANDED", 13);
        J = aVar14;
        a aVar15 = new a("UPC_A", 14);
        K = aVar15;
        a aVar16 = new a("UPC_E", 15);
        L = aVar16;
        a aVar17 = new a("UPC_EAN_EXTENSION", 16);
        M = aVar17;
        N = new a[]{aVar, aVar2, aVar3, aVar4, aVar5, aVar6, aVar7, aVar8, aVar9, aVar10, aVar11, aVar12, aVar13, aVar14, aVar15, aVar16, aVar17};
    }

    public static a valueOf(String str) {
        return (a) Enum.valueOf(a.class, str);
    }

    public static a[] values() {
        return (a[]) N.clone();
    }
}
