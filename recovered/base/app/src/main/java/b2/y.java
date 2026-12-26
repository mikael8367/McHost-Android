package b2;

import android.text.TextDirectionHeuristic;
import android.text.TextDirectionHeuristics;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final w f1909a = new w();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final long f1910b;

    static {
        long j = 0;
        f1910b = (j & 4294967295L) | (j << 32);
    }

    public static final TextDirectionHeuristic a(int i4) {
        if (i4 == 0) {
            return TextDirectionHeuristics.LTR;
        }
        if (i4 == 1) {
            return TextDirectionHeuristics.RTL;
        }
        if (i4 == 2) {
            return TextDirectionHeuristics.FIRSTSTRONG_LTR;
        }
        if (i4 == 3) {
            return TextDirectionHeuristics.FIRSTSTRONG_RTL;
        }
        if (i4 != 4) {
            return i4 != 5 ? TextDirectionHeuristics.FIRSTSTRONG_LTR : TextDirectionHeuristics.LOCALE;
        }
        return TextDirectionHeuristics.ANYRTL_LTR;
    }
}
