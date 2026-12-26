package df;

import cf.n5;
import java.io.File;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Set f19777a = wf.l.W(new String[]{"/background", "/system-background", "/restricted"});

    public static long a() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        while (true) {
            String group = b(null);
            kotlin.jvm.internal.m.f(group, "group");
            if (!f19777a.contains(group) || System.currentTimeMillis() - jCurrentTimeMillis >= 3000) {
                break;
            }
            Thread.sleep(100L);
        }
        return System.currentTimeMillis() - jCurrentTimeMillis;
    }

    public static String b(Integer num) {
        Object objI;
        String str;
        try {
            if (num == null) {
                str = "/proc/self/cpuset";
            } else {
                str = "/proc/" + num.intValue() + "/cpuset";
            }
            objI = sg.k.V0(hg.l.A(new File(str))).toString();
        } catch (Throwable th2) {
            objI = n5.i(th2);
        }
        if (objI instanceof vf.h) {
            objI = "?";
        }
        return (String) objI;
    }
}
