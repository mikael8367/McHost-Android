package cf;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class bd {
    public static final bd C;
    public static final /* synthetic */ bd[] D;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d f3305a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final bd f3306b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final bd f3307c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final bd f3308d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final bd f3309e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final bd f3310f;

    static {
        bd bdVar = new bd("RESOLVING", 0);
        f3306b = bdVar;
        bd bdVar2 = new bd("DOWNLOADING", 1);
        f3307c = bdVar2;
        bd bdVar3 = new bd("VERIFYING", 2);
        f3308d = bdVar3;
        bd bdVar4 = new bd("READY", 3);
        f3309e = bdVar4;
        bd bdVar5 = new bd("FAILED", 4);
        f3310f = bdVar5;
        bd bdVar6 = new bd("CANCELLED", 5);
        C = bdVar6;
        bd[] bdVarArr = {bdVar, bdVar2, bdVar3, bdVar4, bdVar5, bdVar6};
        D = bdVarArr;
        j3.h(bdVarArr);
        f3305a = new d();
    }

    public static bd valueOf(String str) {
        return (bd) Enum.valueOf(bd.class, str);
    }

    public static bd[] values() {
        return (bd[]) D.clone();
    }

    public final boolean a(bd bdVar) {
        if (bdVar == this) {
            return true;
        }
        bd bdVar2 = f3309e;
        bd bdVar3 = f3310f;
        bd bdVar4 = C;
        if (wf.l.W(new bd[]{bdVar2, bdVar3, bdVar4}).contains(this)) {
            return false;
        }
        if (wf.l.W(new bd[]{bdVar3, bdVar4}).contains(bdVar)) {
            return true;
        }
        bd bdVar5 = f3306b;
        bd bdVar6 = f3307c;
        if (this == bdVar5) {
            return bdVar == bdVar6;
        }
        bd bdVar7 = f3308d;
        if (this == bdVar6) {
            return bdVar == bdVar7;
        }
        return this == bdVar7 && bdVar == bdVar2;
    }
}
