package j3;

import kotlin.jvm.internal.m;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class e extends Exception {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int f24817b = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f24818a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(CharSequence charSequence, String type) {
        super(charSequence != null ? charSequence.toString() : null);
        m.f(type, "type");
        this.f24818a = type;
    }

    public String a() {
        return this.f24818a;
    }
}
