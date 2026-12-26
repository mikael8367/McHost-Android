package a7;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d f270a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final d f271b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final d f272c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ d[] f273d;

    static {
        d dVar = new d("DEFAULT", 0);
        f270a = dVar;
        d dVar2 = new d("VERY_LOW", 1);
        f271b = dVar2;
        d dVar3 = new d("HIGHEST", 2);
        f272c = dVar3;
        f273d = new d[]{dVar, dVar2, dVar3};
    }

    public static d valueOf(String str) {
        return (d) Enum.valueOf(d.class, str);
    }

    public static d[] values() {
        return (d[]) f273d.clone();
    }
}
