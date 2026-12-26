package cf;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class tc {
    public static final tc C;
    public static final tc D;
    public static final tc E;
    public static final tc F;
    public static final tc G;
    public static final tc H;
    public static final tc I;
    public static final tc J;
    public static final tc K;
    public static final tc L;
    public static final /* synthetic */ tc[] M;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final tc f4931a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final tc f4932b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final tc f4933c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final tc f4934d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final tc f4935e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final tc f4936f;

    /* JADX INFO: Fake field, exist only in values array */
    tc EF1;

    static {
        tc tcVar = new tc("RESOLVING", 0);
        tc tcVar2 = new tc("PREFLIGHT", 1);
        f4931a = tcVar2;
        tc tcVar3 = new tc("DOWNLOADING", 2);
        f4932b = tcVar3;
        tc tcVar4 = new tc("VERIFYING", 3);
        f4933c = tcVar4;
        tc tcVar5 = new tc("EXTRACTING", 4);
        f4934d = tcVar5;
        tc tcVar6 = new tc("INSPECTING", 5);
        f4935e = tcVar6;
        tc tcVar7 = new tc("READING_MANIFEST", 6);
        f4936f = tcVar7;
        tc tcVar8 = new tc("DOWNLOADING_FILES", 7);
        C = tcVar8;
        tc tcVar9 = new tc("APPLYING_OVERRIDES", 8);
        D = tcVar9;
        tc tcVar10 = new tc("INSTALLING_LOADER", 9);
        E = tcVar10;
        tc tcVar11 = new tc("VALIDATING", 10);
        F = tcVar11;
        tc tcVar12 = new tc("COMMITTING", 11);
        G = tcVar12;
        tc tcVar13 = new tc("READY", 12);
        H = tcVar13;
        tc tcVar14 = new tc("FAILED", 13);
        I = tcVar14;
        tc tcVar15 = new tc("CANCELLED", 14);
        J = tcVar15;
        tc tcVar16 = new tc("INTERRUPTED", 15);
        K = tcVar16;
        tc tcVar17 = new tc("UNSUPPORTED", 16);
        L = tcVar17;
        tc[] tcVarArr = {tcVar, tcVar2, tcVar3, tcVar4, tcVar5, tcVar6, tcVar7, tcVar8, tcVar9, tcVar10, tcVar11, tcVar12, tcVar13, tcVar14, tcVar15, tcVar16, tcVar17};
        M = tcVarArr;
        j3.h(tcVarArr);
    }

    public static tc valueOf(String str) {
        return (tc) Enum.valueOf(tc.class, str);
    }

    public static tc[] values() {
        return (tc[]) M.clone();
    }
}
