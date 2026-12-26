package bb;

import s.f0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public class m extends RuntimeException {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int f2260b = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2261a;

    public /* synthetic */ m(int i4, byte b10) {
        this.f2261a = i4;
    }

    public static m a(String str, int i4, int i10, String str2) {
        return new m(c(str, i4, i10, str2), 10);
    }

    public static m b(String str, int i4, String str2) {
        return new m(c(str, i4, i4 + 1, str2), 10);
    }

    public static String c(String str, int i4, int i10, String str2) {
        if (i10 < 0) {
            i10 = str2.length();
        }
        StringBuilder sb2 = new StringBuilder(str);
        sb2.append(": ");
        if (i4 > 8) {
            sb2.append("...");
            sb2.append((CharSequence) str2, i4 - 5, i4);
        } else {
            sb2.append((CharSequence) str2, 0, i4);
        }
        sb2.append('[');
        sb2.append(str2.substring(i4, i10));
        sb2.append(']');
        if (str2.length() - i10 > 8) {
            sb2.append((CharSequence) str2, i10, i10 + 5);
            sb2.append("...");
        } else {
            sb2.append((CharSequence) str2, i10, str2.length());
        }
        return sb2.toString();
    }

    @Override // java.lang.Throwable
    public synchronized Throwable fillInStackTrace() {
        switch (this.f2261a) {
            case 10:
                synchronized (this) {
                }
                return this;
            default:
                return super.fillInStackTrace();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ m(int i4, String str, Throwable th2) {
        super(str, th2);
        this.f2261a = i4;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ m(int i4, Throwable th2) {
        super(th2);
        this.f2261a = i4;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ m(String str, int i4) {
        super(str);
        this.f2261a = i4;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ m(String str, boolean z2) {
        super(str);
        this.f2261a = 2;
    }

    public /* synthetic */ m(boolean z2) {
        this.f2261a = 19;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(int i4) {
        super(f0.m(i4, "r: ", new StringBuilder(String.valueOf(i4).length() + 3)));
        this.f2261a = 3;
    }
}
