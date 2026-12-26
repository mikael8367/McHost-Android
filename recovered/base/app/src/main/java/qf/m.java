package qf;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class m {
    public static final /* synthetic */ m[] C;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final m f30812a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final m f30813b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final m f30814c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final m f30815d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final m f30816e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final m f30817f;

    static {
        m mVar = new m("NOT_ACKNOWLEDGED", 0);
        f30812a = mVar;
        m mVar2 = new m("SAME_PLAN", 1);
        f30813b = mVar2;
        m mVar3 = new m("PLAN_UNKNOWN", 2);
        f30814c = mVar3;
        m mVar4 = new m("NOT_OWN", 3);
        f30815d = mVar4;
        m mVar5 = new m("SUSPENDED", 4);
        f30816e = mVar5;
        m mVar6 = new m("OWNED", 5);
        f30817f = mVar6;
        m[] mVarArr = {mVar, mVar2, mVar3, mVar4, mVar5, mVar6};
        C = mVarArr;
        cf.j3.h(mVarArr);
    }

    public static m valueOf(String str) {
        return (m) Enum.valueOf(m.class, str);
    }

    public static m[] values() {
        return (m[]) C.clone();
    }
}
