package ua;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f33382a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final b f33383b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final b f33384c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final b f33385d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ b[] f33386e;

    static {
        b bVar = new b("AD_STORAGE", 0);
        f33382a = bVar;
        b bVar2 = new b("ANALYTICS_STORAGE", 1);
        f33383b = bVar2;
        b bVar3 = new b("AD_USER_DATA", 2);
        f33384c = bVar3;
        b bVar4 = new b("AD_PERSONALIZATION", 3);
        f33385d = bVar4;
        f33386e = new b[]{bVar, bVar2, bVar3, bVar4};
    }

    public static b valueOf(String str) {
        return (b) Enum.valueOf(b.class, str);
    }

    public static b[] values() {
        return (b[]) f33386e.clone();
    }
}
