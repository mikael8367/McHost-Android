package h4;

import g4.m;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class e extends RuntimeException {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final m f23102a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(m fragment, String str) {
        super(str);
        kotlin.jvm.internal.m.f(fragment, "fragment");
        this.f23102a = fragment;
    }
}
