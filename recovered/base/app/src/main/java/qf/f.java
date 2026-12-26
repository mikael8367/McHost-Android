package qf;

import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import com.google.android.gms.ads.initialization.AdapterStatus;
import com.google.android.gms.ads.initialization.InitializationStatus;
import com.google.android.gms.ads.initialization.OnInitializationCompleteListener;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class f implements OnInitializationCompleteListener {
    @Override // com.google.android.gms.ads.initialization.OnInitializationCompleteListener
    public final void onInitializationComplete(InitializationStatus status) {
        List listN0;
        kotlin.jvm.internal.m.f(status, "status");
        Map<String, AdapterStatus> adapterStatusMap = status.getAdapterStatusMap();
        kotlin.jvm.internal.m.e(adapterStatusMap, "getAdapterStatusMap(...)");
        for (Map.Entry<String, AdapterStatus> entry : adapterStatusMap.entrySet()) {
            String key = entry.getKey();
            AdapterStatus value = entry.getValue();
            StringBuilder sb2 = new StringBuilder("adapter ");
            kotlin.jvm.internal.m.c(key);
            sb2.append(sg.k.M0('.', key, key));
            sb2.append(' ');
            sb2.append(value.getInitializationState());
            sb2.append(' ');
            sb2.append(value.getDescription());
            Log.i("MChostAds", sb2.toString());
        }
        synchronized (g.f30646a) {
            g.f30649d = true;
            ArrayList arrayList = g.f30647b;
            listN0 = wf.m.N0(arrayList);
            arrayList.clear();
        }
        new Handler(Looper.getMainLooper()).post(new androidx.lifecycle.h0(listN0, 15));
    }
}
