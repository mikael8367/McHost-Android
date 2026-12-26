package z7;

import android.app.Activity;
import android.graphics.Rect;
import android.media.AudioManager;
import android.text.TextUtils;
import android.view.DisplayCutout;
import android.view.View;
import android.view.Window;
import android.view.WindowInsets;
import android.view.WindowManager;
import com.google.android.gms.internal.ads.ey;
import com.google.android.gms.internal.ads.yl;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public class g0 extends e0 {
    @Override // z7.e0
    public final void w(final Activity activity) {
        if (((Boolean) v7.r.f34166e.f34169c.a(yl.Z1)).booleanValue() && u7.k.C.f33314h.g().q() == null && !activity.isInMultiWindowMode()) {
            Window window = activity.getWindow();
            WindowManager.LayoutParams attributes = window.getAttributes();
            if (1 != attributes.layoutInDisplayCutoutMode) {
                attributes.layoutInDisplayCutoutMode = 1;
                window.setAttributes(attributes);
            }
            activity.getWindow().getDecorView().setOnApplyWindowInsetsListener(new View.OnApplyWindowInsetsListener() { // from class: z7.f0
                @Override // android.view.View.OnApplyWindowInsetsListener
                public final WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
                    ey eyVar = u7.k.C.f33314h;
                    if (eyVar.g().q() == null) {
                        DisplayCutout displayCutout = windowInsets.getDisplayCutout();
                        String strConcat = "";
                        if (displayCutout != null) {
                            b0 b0VarG = eyVar.g();
                            for (Rect rect : displayCutout.getBoundingRects()) {
                                Locale locale = Locale.US;
                                int i4 = rect.left;
                                int i10 = rect.top;
                                int i11 = rect.right;
                                int i12 = rect.bottom;
                                StringBuilder sb2 = new StringBuilder();
                                sb2.append(i4);
                                sb2.append(",");
                                sb2.append(i10);
                                sb2.append(",");
                                sb2.append(i11);
                                String strM = s.f0.m(i12, ",", sb2);
                                if (!TextUtils.isEmpty(strConcat)) {
                                    strConcat = strConcat.concat("|");
                                }
                                strConcat = strConcat.concat(strM);
                            }
                            b0VarG.r(strConcat);
                        } else {
                            eyVar.g().r("");
                        }
                    }
                    Window window2 = activity.getWindow();
                    WindowManager.LayoutParams attributes2 = window2.getAttributes();
                    if (2 != attributes2.layoutInDisplayCutoutMode) {
                        attributes2.layoutInDisplayCutoutMode = 2;
                        window2.setAttributes(attributes2);
                    }
                    return view.onApplyWindowInsets(windowInsets);
                }
            });
        }
    }

    @Override // z7.e0
    public final int x(AudioManager audioManager) {
        return audioManager.getStreamMinVolume(3);
    }
}
