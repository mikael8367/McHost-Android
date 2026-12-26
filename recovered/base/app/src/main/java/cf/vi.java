package cf;

import java.util.LinkedHashMap;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class vi {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f5115a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final aj f5116b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final LinkedHashMap f5117c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List f5118d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f5119e;

    public vi(boolean z2, aj ajVar, LinkedHashMap linkedHashMap, xf.b missingKeys, String str) {
        kotlin.jvm.internal.m.f(missingKeys, "missingKeys");
        this.f5115a = z2;
        this.f5116b = ajVar;
        this.f5117c = linkedHashMap;
        this.f5118d = missingKeys;
        this.f5119e = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vi)) {
            return false;
        }
        vi viVar = (vi) obj;
        return this.f5115a == viVar.f5115a && this.f5116b.equals(viVar.f5116b) && this.f5117c.equals(viVar.f5117c) && kotlin.jvm.internal.m.a(this.f5118d, viVar.f5118d) && kotlin.jvm.internal.m.a(this.f5119e, viVar.f5119e);
    }

    public final int hashCode() {
        int iE = com.google.android.recaptcha.internal.a.e(this.f5118d, (this.f5117c.hashCode() + ((this.f5116b.hashCode() + (Boolean.hashCode(this.f5115a) * 31)) * 31)) * 31, 31);
        String str = this.f5119e;
        return iE + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("ServerPackCreatorAnalysis(isSupported=");
        sb2.append(this.f5115a);
        sb2.append(", variables=");
        sb2.append(this.f5116b);
        sb2.append(", rawVariables=");
        sb2.append(this.f5117c);
        sb2.append(", missingKeys=");
        sb2.append(this.f5118d);
        sb2.append(", reason=");
        return l.c.m(sb2, this.f5119e, ')');
    }
}
