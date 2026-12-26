package sg;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class c implements rg.j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CharSequence f32183a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f32184b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final kg.e f32185c;

    public c(CharSequence input, int i4, kg.e eVar) {
        kotlin.jvm.internal.m.f(input, "input");
        this.f32183a = input;
        this.f32184b = i4;
        this.f32185c = eVar;
    }

    @Override // rg.j
    public final Iterator iterator() {
        return new b(this);
    }
}
