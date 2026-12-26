package cf;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public class be extends IOException {
    public /* synthetic */ be(String str) {
        this(str, null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public be(String message, be beVar) {
        super(message, beVar);
        kotlin.jvm.internal.m.f(message, "message");
    }
}
