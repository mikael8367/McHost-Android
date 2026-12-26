package qf;

import cf.jg;
import java.io.File;
import java.util.Comparator;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class v implements Comparator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f31049a;

    public /* synthetic */ v(int i4) {
        this.f31049a = i4;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.f31049a) {
            case 0:
                return jg.i(Long.valueOf(((u) obj2).f31029b), Long.valueOf(((u) obj).f31029b));
            case 1:
                String str = (String) ((vf.g) obj2).f34445a;
                Boolean boolValueOf = Boolean.valueOf(sg.r.Y(str, "wlan", false) || sg.r.Y(str, "eth", false) || sg.r.Y(str, "ap", false));
                String str2 = (String) ((vf.g) obj).f34445a;
                return jg.i(boolValueOf, Boolean.valueOf(sg.r.Y(str2, "wlan", false) || sg.r.Y(str2, "eth", false) || sg.r.Y(str2, "ap", false)));
            case 2:
                return jg.i(Boolean.valueOf(((d3) obj).b()), Boolean.valueOf(((d3) obj2).b()));
            case 3:
                return jg.i(Long.valueOf(((p5) obj2).f30938b), Long.valueOf(((p5) obj).f30938b));
            case 4:
                return jg.i(Long.valueOf(((b1) obj).f30531d), Long.valueOf(((b1) obj2).f30531d));
            default:
                return jg.i(Long.valueOf(((File) obj2).lastModified()), Long.valueOf(((File) obj).lastModified()));
        }
    }
}
