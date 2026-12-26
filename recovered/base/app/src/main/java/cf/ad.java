package cf;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class ad extends IOException {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final zc f3230a;

    public /* synthetic */ ad(zc zcVar) {
        this(zcVar, null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ad(zc reason, Throwable th2) {
        super(reason.a(), th2);
        kotlin.jvm.internal.m.f(reason, "reason");
        this.f3230a = reason;
    }
}
