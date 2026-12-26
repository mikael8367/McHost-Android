package b2;

import android.text.StaticLayout;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class p {
    public static final boolean a(StaticLayout staticLayout) {
        return staticLayout.isFallbackLineSpacingEnabled();
    }

    public static final void b(StaticLayout.Builder builder, int i4, int i10) {
        builder.setLineBreakConfig(a.h().setLineBreakStyle(i4).setLineBreakWordStyle(i10).build());
    }
}
