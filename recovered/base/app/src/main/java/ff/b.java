package ff;

import cf.j3;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f21738a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final b f21739b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ b[] f21740c;

    static {
        b bVar = new b("BANNER", 0);
        f21738a = bVar;
        b bVar2 = new b("REWARDED", 1);
        f21739b = bVar2;
        b[] bVarArr = {bVar, bVar2};
        f21740c = bVarArr;
        j3.h(bVarArr);
    }

    public static b valueOf(String str) {
        return (b) Enum.valueOf(b.class, str);
    }

    public static b[] values() {
        return (b[]) f21740c.clone();
    }
}
