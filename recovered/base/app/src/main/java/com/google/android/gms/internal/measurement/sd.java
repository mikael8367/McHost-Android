package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class sd implements Runnable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ sd f17640b = new sd(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ sd f17641c = new sd(1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f17642a;

    public /* synthetic */ sd(int i4) {
        this.f17642a = i4;
    }

    @Override // java.lang.Runnable
    public final /* synthetic */ void run() {
        switch (this.f17642a) {
            case 0:
                return;
            default:
                throw new IllegalStateException("Span was closed by an invalid call to SpanEndSignal.run()");
        }
    }

    private final /* synthetic */ void a() {
    }
}
