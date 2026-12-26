package cf;

import java.io.IOException;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class sc extends IOException {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f4845a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Map f4846b;

    public /* synthetic */ sc(String str, String str2) {
        this(str, str2, wf.u.f35061a);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sc(String str, String message, Map details) {
        super(message);
        kotlin.jvm.internal.m.f(message, "message");
        kotlin.jvm.internal.m.f(details, "details");
        this.f4845a = str;
        this.f4846b = details;
    }
}
