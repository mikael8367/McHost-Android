package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public class ur extends Exception {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13666a;

    @Override // java.lang.Throwable
    public synchronized Throwable fillInStackTrace() {
        switch (this.f13666a) {
            case 5:
                synchronized (this) {
                    setStackTrace(new StackTraceElement[0]);
                }
                return this;
            default:
                return super.fillInStackTrace();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ur(String str, int i4) {
        super(str);
        this.f13666a = i4;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ur(String str) {
        super(str);
        this.f13666a = 10;
        w8.z.f(str, "Detail message must not be empty");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ur(int i4, String str, Throwable th2) {
        super(str, th2);
        this.f13666a = i4;
        switch (i4) {
            case 11:
                super(str, th2);
                break;
            default:
                w8.z.f(str, "Detail message must not be empty");
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ur(String str, String str2) {
        super(str2 != null ? str2.toString() : null);
        this.f13666a = 8;
    }
}
