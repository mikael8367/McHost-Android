package cf;

import java.io.File;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class oi extends kotlin.jvm.internal.k implements kg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4527a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ File f4528b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oi(File file, int i4) {
        super(1, kotlin.jvm.internal.l.class, "path", "arguments$path(Ljava/io/File;Ljava/lang/String;)Ljava/lang/String;", 0);
        this.f4527a = i4;
        switch (i4) {
            case 1:
                this.f4528b = file;
                super(1, kotlin.jvm.internal.l.class, "path", "arguments$path(Ljava/io/File;Ljava/lang/String;)Ljava/lang/String;", 0);
                break;
            default:
                this.f4528b = file;
                break;
        }
    }

    @Override // kg.c
    public final Object invoke(Object obj) {
        switch (this.f4527a) {
            case 0:
                String p10 = (String) obj;
                kotlin.jvm.internal.m.f(p10, "p0");
                return pi.a(this.f4528b, p10);
            default:
                String p11 = (String) obj;
                kotlin.jvm.internal.m.f(p11, "p0");
                return pi.a(this.f4528b, p11);
        }
    }
}
