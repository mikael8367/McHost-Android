package h2;

import java.util.Locale;
import kotlin.jvm.internal.m;
import r8.i;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final i f23073a;

    public a(i iVar) {
        this.f23073a = iVar;
    }

    public final boolean equals(Object obj) {
        if (obj == null || !(obj instanceof a)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        return m.a(((Locale) this.f23073a.f31512a).toLanguageTag(), ((Locale) ((a) obj).f23073a.f31512a).toLanguageTag());
    }

    public final int hashCode() {
        return ((Locale) this.f23073a.f31512a).toLanguageTag().hashCode();
    }

    public final String toString() {
        return ((Locale) this.f23073a.f31512a).toLanguageTag();
    }
}
