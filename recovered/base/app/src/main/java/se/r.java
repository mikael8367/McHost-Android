package se;

import android.content.Context;
import android.view.OrientationEventListener;
import android.view.WindowManager;
import androidx.lifecycle.h0;
import com.journeyapps.barcodescanner.BarcodeView;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class r extends OrientationEventListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ u8.m f32148a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(u8.m mVar, Context context) {
        super(context, 3);
        this.f32148a = mVar;
    }

    @Override // android.view.OrientationEventListener
    public final void onOrientationChanged(int i4) {
        int rotation;
        u8.m mVar = this.f32148a;
        WindowManager windowManager = (WindowManager) mVar.f33375c;
        n6.a aVar = (n6.a) mVar.f33377e;
        if (windowManager == null || aVar == null || (rotation = windowManager.getDefaultDisplay().getRotation()) == mVar.f33374b) {
            return;
        }
        mVar.f33374b = rotation;
        ((BarcodeView) aVar.f28395b).f32121c.postDelayed(new h0(aVar, 17), 250L);
    }
}
