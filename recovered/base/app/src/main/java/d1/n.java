package d1;

import android.graphics.BlendMode;
import android.graphics.BlendModeColorFilter;
import android.view.WindowInsets;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class n {
    public static /* synthetic */ BlendModeColorFilter d(int i4, BlendMode blendMode) {
        return new BlendModeColorFilter(i4, blendMode);
    }

    public static /* synthetic */ WindowInsets.Builder f() {
        return new WindowInsets.Builder();
    }

    public static /* synthetic */ WindowInsets.Builder g(WindowInsets windowInsets) {
        return new WindowInsets.Builder(windowInsets);
    }

    public static /* synthetic */ void l() {
    }
}
