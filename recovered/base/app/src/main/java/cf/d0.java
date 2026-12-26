package cf;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d0 f3465a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ d0[] f3466b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ dg.b f3467c;

    static {
        d0 d0Var = new d0("RELEVANCE", 0);
        f3465a = d0Var;
        d0[] d0VarArr = {d0Var, new d0("DOWNLOADS", 1), new d0("NEWEST", 2), new d0("UPDATED", 3)};
        f3466b = d0VarArr;
        f3467c = j3.h(d0VarArr);
    }

    public static d0 valueOf(String str) {
        return (d0) Enum.valueOf(d0.class, str);
    }

    public static d0[] values() {
        return (d0[]) f3466b.clone();
    }
}
