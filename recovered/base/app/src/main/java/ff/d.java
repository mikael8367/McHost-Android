package ff;

import cf.j3;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class d {
    public static final d C;
    public static final d D;
    public static final d E;
    public static final d F;
    public static final d G;
    public static final d H;
    public static final /* synthetic */ d[] I;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d f21745a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final d f21746b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final d f21747c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final d f21748d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final d f21749e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final d f21750f;

    static {
        d dVar = new d("LOAD_REQUEST", 0);
        f21745a = dVar;
        d dVar2 = new d("LOADED", 1);
        f21746b = dVar2;
        d dVar3 = new d("LOAD_FAILED", 2);
        f21747c = dVar3;
        d dVar4 = new d("SHOW_REQUEST", 3);
        f21748d = dVar4;
        d dVar5 = new d("SHOW_STARTED", 4);
        f21749e = dVar5;
        d dVar6 = new d("SHOW_FAILED", 5);
        f21750f = dVar6;
        d dVar7 = new d("IMPRESSION", 6);
        C = dVar7;
        d dVar8 = new d("SDK_REWARD", 7);
        D = dVar8;
        d dVar9 = new d("CREDIT_CONFIRMED", 8);
        E = dVar9;
        d dVar10 = new d("CREDIT_PENDING", 9);
        F = dVar10;
        d dVar11 = new d("PREPARE_FAILED", 10);
        G = dVar11;
        d dVar12 = new d("WAIT_TIMEOUT", 11);
        H = dVar12;
        d[] dVarArr = {dVar, dVar2, dVar3, dVar4, dVar5, dVar6, dVar7, dVar8, dVar9, dVar10, dVar11, dVar12};
        I = dVarArr;
        j3.h(dVarArr);
    }

    public static d valueOf(String str) {
        return (d) Enum.valueOf(d.class, str);
    }

    public static d[] values() {
        return (d[]) I.clone();
    }
}
