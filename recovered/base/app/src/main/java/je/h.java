package je;

/* JADX INFO: loaded from: classes.dex */
public enum h {
    NATIVE("native"),
    JAVASCRIPT("javascript"),
    NONE("none");


    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f25002a;

    h(String str) {
        this.f25002a = str;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return this.f25002a;
    }
}
