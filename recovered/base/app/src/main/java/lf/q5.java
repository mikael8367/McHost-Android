package lf;

import cf.jg;
import java.io.File;
import java.util.Comparator;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class q5 implements Comparator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f27455a;

    public /* synthetic */ q5(int i4) {
        this.f27455a = i4;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.f27455a) {
            case 0:
                String str = ((xe.g) obj).f35955b;
                Locale locale = Locale.ROOT;
                String lowerCase = str.toLowerCase(locale);
                kotlin.jvm.internal.m.e(lowerCase, "toLowerCase(...)");
                String lowerCase2 = ((xe.g) obj2).f35955b.toLowerCase(locale);
                kotlin.jvm.internal.m.e(lowerCase2, "toLowerCase(...)");
                return jg.i(lowerCase, lowerCase2);
            default:
                return jg.i(Long.valueOf(((File) obj2).lastModified()), Long.valueOf(((File) obj).lastModified()));
        }
    }
}
