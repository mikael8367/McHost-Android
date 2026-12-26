package cf;

import java.io.File;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class g8 extends i8 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f3767b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final File f3768c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g8(File file, String host) {
        super("HOST:".concat(host));
        kotlin.jvm.internal.m.f(host, "host");
        this.f3767b = host;
        this.f3768c = file;
    }
}
