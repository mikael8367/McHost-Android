package i1;

import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import kotlin.jvm.internal.m;
import org.xmlpull.v1.XmlPullParser;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final XmlPullParser f23595a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f23596b = 0;

    public a(XmlResourceParser xmlResourceParser) {
        this.f23595a = xmlResourceParser;
    }

    public final float a(TypedArray typedArray, String str, int i4, float f10) {
        if (w2.b.b(this.f23595a, str)) {
            f10 = typedArray.getFloat(i4, f10);
        }
        b(typedArray.getChangingConfigurations());
        return f10;
    }

    public final void b(int i4) {
        this.f23596b = i4 | this.f23596b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return m.a(this.f23595a, aVar.f23595a) && this.f23596b == aVar.f23596b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f23596b) + (this.f23595a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("AndroidVectorParser(xmlParser=");
        sb2.append(this.f23595a);
        sb2.append(", config=");
        return com.google.android.recaptcha.internal.a.n(sb2, this.f23596b, ')');
    }
}
