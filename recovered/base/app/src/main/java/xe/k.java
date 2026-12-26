package xe;

import cf.j3;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class k {
    public static final /* synthetic */ k[] C;
    public static final /* synthetic */ dg.b D;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final k f35995a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final k f35996b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final k f35997c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final k f35998d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final k f35999e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final k f36000f;

    static {
        k kVar = new k("PAPER", 0);
        f35995a = kVar;
        k kVar2 = new k("CUSTOM_JAR", 1);
        f35996b = kVar2;
        k kVar3 = new k("MINESTOM", 2);
        f35997c = kVar3;
        k kVar4 = new k("CUBERITE", 3);
        f35998d = kVar4;
        k kVar5 = new k("BEDROCK", 4);
        f35999e = kVar5;
        k kVar6 = new k("PUMPKIN", 5);
        f36000f = kVar6;
        k[] kVarArr = {kVar, kVar2, kVar3, kVar4, kVar5, kVar6};
        C = kVarArr;
        D = j3.h(kVarArr);
    }

    public static k valueOf(String str) {
        return (k) Enum.valueOf(k.class, str);
    }

    public static k[] values() {
        return (k[]) C.clone();
    }
}
