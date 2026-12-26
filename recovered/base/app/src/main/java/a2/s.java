package a2;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class s {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final s f121b = new s(false);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f122a;

    public s() {
        this.f122a = false;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof s) {
            return this.f122a == ((s) obj).f122a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(0) + (Boolean.hashCode(this.f122a) * 31);
    }

    public final String toString() {
        return "PlatformParagraphStyle(includeFontPadding=" + this.f122a + ", emojiSupportMatch=EmojiSupportMatch.Default)";
    }

    public s(boolean z2) {
        this.f122a = z2;
    }
}
