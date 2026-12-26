package l3;

import j3.e;
import kotlin.jvm.internal.m;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class b extends e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ int f26534d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ int f26535e = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f26536c;

    /* JADX WARN: Illegal instructions before constructor call */
    public b(k3.a aVar, String str) {
        String type = "androidx.credentials.TYPE_GET_PUBLIC_KEY_CREDENTIAL_DOM_EXCEPTION/".concat(aVar.f25423a);
        m.f(type, "type");
        super(str, type);
        this.f26536c = type;
        if (type.length() <= 0) {
            throw new IllegalArgumentException("type must not be empty");
        }
    }

    @Override // j3.e
    public final String a() {
        return this.f26536c;
    }
}
