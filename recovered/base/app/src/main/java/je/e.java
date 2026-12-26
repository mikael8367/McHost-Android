package je;

/* JADX INFO: loaded from: classes.dex */
public enum e {
    HTML("html"),
    /* JADX INFO: Fake field, exist only in values array */
    NATIVE("native"),
    JAVASCRIPT("javascript");


    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f24985a;

    e(String str) {
        this.f24985a = str;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return this.f24985a;
    }
}
